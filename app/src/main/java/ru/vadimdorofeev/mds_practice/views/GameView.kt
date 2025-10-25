package ru.vadimdorofeev.mds_practice.views

import android.app.AlertDialog
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.media.AudioAttributes
import android.media.SoundPool
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import androidx.fragment.app.findFragment
import androidx.preference.PreferenceManager
import kotlinx.coroutines.*
import ru.vadimdorofeev.mds_practice.R
import ru.vadimdorofeev.mds_practice.entity.Level
import ru.vadimdorofeev.mds_practice.entity.Level.Difficulty
import ru.vadimdorofeev.mds_practice.fragments.GameFragment
import kotlin.random.Random

class GameView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private companion object {
        const val MOUSE_RADIUS = 60f
        const val CHEESE_RADIUS = 40f
        const val CAT_SIZE = 1.5f * MOUSE_RADIUS

        const val MOUSE_CHEESE_COLLISION_DISTANCE = MOUSE_RADIUS + CHEESE_RADIUS - 10f
        const val MOUSE_CAT_COLLISION_DISTANCE = MOUSE_RADIUS + CAT_SIZE

        const val MOUSE_FOLLOW_SPEED = 0.2f

        const val CHEESE_SPAWN_INTERVAL = 2000L
        const val CHEESE_LIFETIME = 3000L
        const val FRAME_DELAY_MS = 15L
    }
    private val CAT_SPEED: Float by lazy {
        val fragment = findFragment<GameFragment>()
        return@lazy when(fragment.selectedLevel.difficulty) {
            Difficulty.EASY -> 4f
            Difficulty.MEDIUM -> 8f
            Difficulty.HARD -> 16f
        }
    } // пикселей за кадр

    private val gameScope = CoroutineScope(Dispatchers.Main + SupervisorJob())

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = 64f
        color = Color.BLACK
    }

    private var cheeseCount = 0
    private var isGameOver = false

    private val shouldPlaySound: Boolean
    private val soundIds = mutableListOf<Int>()
    private val soundPool: SoundPool
    private val cheeseSoundId: Int
        get() {
            val n = Random.nextInt(4)
            return soundIds[n]
        }

    private val displayMetrics = context.resources.displayMetrics
    private var mouseX = displayMetrics.widthPixels / 2f
    private var mouseY = displayMetrics.heightPixels / 2f
    private var targetX = mouseX
    private var targetY = mouseY

    private var catX = displayMetrics.widthPixels - 100f
    private var catY = displayMetrics.heightPixels - 100f

    private val cheeses = mutableListOf<Cheese>()

    init {
        val audioAttributes = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_GAME)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()

        soundPool = SoundPool.Builder()
            .setMaxStreams(3)
            .setAudioAttributes(audioAttributes)
            .build()

        soundIds.add(soundPool.load(context, R.raw.chew1, 1))
        soundIds.add(soundPool.load(context, R.raw.chew2, 1))
        soundIds.add(soundPool.load(context, R.raw.chew3, 1))
        soundIds.add(soundPool.load(context, R.raw.chew4, 1))

        val prefs = PreferenceManager.getDefaultSharedPreferences(context)
        val soundKey = context.getString(R.string.pref_key_sounds)
        val soundPref = prefs.getBoolean(soundKey, false)
        shouldPlaySound = soundPref

        setLayerType(LAYER_TYPE_SOFTWARE, null)
        startGame()
    }

    private fun startGame() {
        startGameLoop()
        startCheeseSpawner()
    }

    private fun startGameLoop() = gameScope.launch {
        while (true) {
            if (!isGameOver) {
                updateMousePosition()
                updateCatPosition()
                checkCheeseCollisions()
                invalidate()
            }
            delay(FRAME_DELAY_MS)
        }
    }

    private fun startCheeseSpawner() = gameScope.launch {
        while (isActive && !isGameOver) {
            delay(CHEESE_SPAWN_INTERVAL)
            if (!isGameOver) {
                spawnCheese()
            }
        }
    }

    private fun updateMousePosition() {
        mouseX += (targetX - mouseX) * MOUSE_FOLLOW_SPEED
        mouseY += (targetY - mouseY) * MOUSE_FOLLOW_SPEED
    }

    private fun updateCatPosition() {
        val dx = mouseX - catX
        val dy = mouseY - catY
        val distance = kotlin.math.sqrt(dx * dx + dy * dy)
        if (distance < MOUSE_CAT_COLLISION_DISTANCE) {
            onGameOver()
        } else {
            catX += (dx / distance) * CAT_SPEED
            catY += (dy / distance) * CAT_SPEED
        }
    }

    private fun checkCheeseCollisions() {
        cheeses.removeIf { cheese ->
            if (!cheese.isActive) return@removeIf false
            val dx = mouseX - cheese.x
            val dy = mouseY - cheese.y
            val distance = kotlin.math.sqrt(dx * dx + dy * dy)
            if (distance < MOUSE_CHEESE_COLLISION_DISTANCE) {
                cheese.isActive = false
                cheeseCount++
                cheese.animateDisappearance {
                    if (!shouldPlaySound) return@animateDisappearance
                    soundPool.play(cheeseSoundId, 1f, 1f, 0, 0, 1f)
                }
                true
            } else false
        }
    }

    private fun onGameOver() {
        isGameOver = true
        AlertDialog.Builder(context)
            .setTitle("Игра окончена!")
            .setMessage("Вы собрали $cheeseCount кусочков сыра!")
            .setPositiveButton("Играть снова") { _, _ ->
                resetGame()
                startGameLoop()
                startCheeseSpawner()
            }
            .setNegativeButton("Выйти в меню") {_, _ ->
                val fragment = findFragment<GameFragment>()
                fragment.saveRecord(cheeseCount)
                fragment.parentFragmentManager.popBackStack()
            }
            .setCancelable(false)
            .show()
    }

    private fun resetGame() {
        cheeseCount = 0
        isGameOver = false
        cheeses.clear()
        mouseX = displayMetrics.widthPixels / 2f
        mouseY = displayMetrics.heightPixels / 2f
        targetX = mouseX
        targetY = mouseY
        catX = displayMetrics.widthPixels - 100f
        catY = displayMetrics.heightPixels - 100f
    }

    private fun spawnCheese() {
        if (width <= 0 || height <= 0) return
        val padding = 50f
        val x = Random.nextFloat() * (width - 2 * padding) + padding
        val y = Random.nextFloat() * (height - 2 * padding) + padding
        val cheese = Cheese(x, y)
        cheeses.add(cheese)
        cheese.animateAppearance()
        gameScope.launch {
            delay(CHEESE_LIFETIME)
            if (!isGameOver && cheeses.contains(cheese) && cheese.isActive) {
                cheese.animateDisappearance { cheeses.remove(cheese) }
            }
        }
    }

    private fun drawCat(canvas: Canvas) {
        paint.color = context.getColor(R.color.cat)
        paint.style = Paint.Style.FILL

        canvas.drawCircle(catX, catY, CAT_SIZE, paint)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        if (!isGameOver) {
            paint.color = context.getColor(R.color.game_text)
            canvas.drawText("Сыр: $cheeseCount", 40f, 80f, paint)

            paint.color = context.getColor(R.color.mouse)
            canvas.drawCircle(mouseX, mouseY, MOUSE_RADIUS, paint)

            for (cheese in cheeses) {
                if (!cheese.isActive) continue
                paint.color = context.getColor(R.color.cheese)
                paint.alpha = (cheese.alpha * 255).toInt()
                canvas.drawCircle(cheese.x, cheese.y, CHEESE_RADIUS * cheese.scale, paint)
            }

            drawCat(canvas)
        }
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (isGameOver) return true
        targetX = event.x.coerceIn(MOUSE_RADIUS, width - MOUSE_RADIUS)
        targetY = event.y.coerceIn(MOUSE_RADIUS, height - MOUSE_RADIUS)
        return true
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        gameScope.cancel()
        soundPool.release()
    }

    inner class Cheese(val x: Float, val y: Float) {
        var alpha = 0f
        var scale = 0f
        var isActive = true

        fun animateAppearance() {
            android.animation.ValueAnimator.ofFloat(0f, 1f).apply {
                duration = 300
                interpolator = AccelerateDecelerateInterpolator()
                addUpdateListener { anim ->
                    val v = anim.animatedValue as Float
                    alpha = v
                    scale = v
                    invalidate()
                }
                start()
            }
        }

        fun animateDisappearance(onEnd: () -> Unit) {
            android.animation.ValueAnimator.ofFloat(scale, 0f).apply {
                duration = 500
                interpolator = AccelerateDecelerateInterpolator()
                addUpdateListener { anim ->
                    val v = anim.animatedValue as Float
                    alpha = v
                    scale = v
                    invalidate()
                }
                addListener(object : android.animation.AnimatorListenerAdapter() {
                    override fun onAnimationEnd(animation: android.animation.Animator) {
                        onEnd()
                    }
                })
                start()
            }
        }
    }
}