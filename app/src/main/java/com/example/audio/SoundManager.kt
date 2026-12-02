package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.speech.tts.TextToSpeech
import java.util.Locale
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SoundManager(context: Context) {
  private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
  private var tts: TextToSpeech? = null
  private var ttsReady = false

  private val _pashtoTtsAvailable = MutableStateFlow(false)
  val pashtoTtsAvailable: StateFlow<Boolean> = _pashtoTtsAvailable.asStateFlow()

  private val _englishTtsAvailable = MutableStateFlow(false)
  val englishTtsAvailable: StateFlow<Boolean> = _englishTtsAvailable.asStateFlow()

  @Volatile var soundEnabled: Boolean = true
  @Volatile var musicEnabled: Boolean = true
  @Volatile var masterVolume: Float = 0.8f

  private var musicJob: Job? = null
  private var bgTrack: AudioTrack? = null
  private var isForeground: Boolean = true

  init {
    tts =
      TextToSpeech(context.applicationContext) { status ->
        if (status == TextToSpeech.SUCCESS) {
          ttsReady = true
          val enStatus = tts?.isLanguageAvailable(Locale.US) ?: TextToSpeech.LANG_NOT_SUPPORTED
          _englishTtsAvailable.value = enStatus >= TextToSpeech.LANG_AVAILABLE

          val psStatus = tts?.isLanguageAvailable(Locale("ps")) ?: TextToSpeech.LANG_NOT_SUPPORTED
          val psAfStatus = tts?.isLanguageAvailable(Locale("ps", "AF")) ?: TextToSpeech.LANG_NOT_SUPPORTED
          _pashtoTtsAvailable.value =
            psStatus >= TextToSpeech.LANG_AVAILABLE || psAfStatus >= TextToSpeech.LANG_AVAILABLE
        }
      }
  }

  fun updateAudioSettings(sound: Boolean, music: Boolean, volume: Float) {
    val musicChanged = musicEnabled != music
    val volumeChanged = kotlin.math.abs(masterVolume - volume.coerceIn(0f, 1f)) > 0.02f
    soundEnabled = sound
    musicEnabled = music
    masterVolume = volume.coerceIn(0f, 1f)

    if (!musicEnabled || !isForeground) {
      stopBackgroundMusic()
    } else if (musicChanged || volumeChanged || bgTrack == null) {
      stopBackgroundMusic()
      startBackgroundMusicIfNeeded()
    }
  }

  fun onAppForegrounded() {
    isForeground = true
    if (musicEnabled) startBackgroundMusicIfNeeded()
  }

  fun onAppBackgrounded() {
    isForeground = false
    stopBackgroundMusic()
  }

  fun speakEnglish(text: String): Boolean {
    if (!soundEnabled || !ttsReady || !_englishTtsAvailable.value) return false
    tts?.language = Locale.US
    tts?.setSpeechRate(0.9f)
    tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "en_${System.currentTimeMillis()}")
    return true
  }

  fun speakPashto(text: String): Boolean {
    if (!soundEnabled || !ttsReady || !_pashtoTtsAvailable.value) return false
    val psAf = Locale("ps", "AF")
    val targetLocale =
      if ((tts?.isLanguageAvailable(psAf) ?: TextToSpeech.LANG_NOT_SUPPORTED) >= TextToSpeech.LANG_AVAILABLE) {
        psAf
      } else {
        Locale("ps")
      }
    tts?.language = targetLocale
    tts?.setSpeechRate(0.88f)
    tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "ps_${System.currentTimeMillis()}")
    return true
  }

  fun playTapSound() {
    if (!soundEnabled || masterVolume <= 0.01f) return
    scope.launch { playNotes(listOf(660.0 to 55), amplitudeScale = 0.25f) }
  }

  fun playCorrectSound() {
    if (!soundEnabled || masterVolume <= 0.01f) return
    scope.launch {
      playNotes(listOf(523.25 to 90, 659.25 to 90, 783.99 to 150), amplitudeScale = 0.45f)
    }
  }

  fun playIncorrectSound() {
    if (!soundEnabled || masterVolume <= 0.01f) return
    scope.launch {
      playNotes(listOf(280.0 to 110, 220.0 to 140), amplitudeScale = 0.35f)
    }
  }

  fun playCelebrationSound() {
    if (!soundEnabled || masterVolume <= 0.01f) return
    scope.launch {
      playNotes(
        listOf(523.25 to 95, 659.25 to 95, 783.99 to 95, 1046.50 to 240),
        amplitudeScale = 0.5f,
      )
    }
  }

  fun playAbcMelody() {
    if (!soundEnabled || masterVolume <= 0.01f) return
    scope.launch {
      val notes =
        listOf(
          261.63 to 220,
          261.63 to 220,
          392.00 to 220,
          392.00 to 220,
          440.00 to 220,
          440.00 to 220,
          392.00 to 380,
          349.23 to 220,
          349.23 to 220,
          329.63 to 220,
          329.63 to 220,
          293.66 to 220,
          293.66 to 220,
          261.63 to 420,
        )
      playNotes(notes, amplitudeScale = 0.42f)
    }
  }

  private fun startBackgroundMusicIfNeeded() {
    if (musicJob?.isActive == true || !musicEnabled || !isForeground || masterVolume <= 0.02f) return
    musicJob =
      scope.launch {
        val melody =
          listOf(
            523.25 to 420,
            659.25 to 420,
            587.33 to 420,
            783.99 to 540,
            659.25 to 420,
            523.25 to 420,
            440.00 to 420,
            523.25 to 680,
          )
        val buffer = synthesizeNotes(melody, amplitudeScale = 0.07f) ?: return@launch
        val sampleRate = 22050
        runCatching {
          val minBuf = AudioTrack.getMinBufferSize(
            sampleRate,
            AudioFormat.CHANNEL_OUT_MONO,
            AudioFormat.ENCODING_PCM_16BIT,
          )
          val track =
            AudioTrack.Builder()
              .setAudioAttributes(
                AudioAttributes.Builder()
                  .setUsage(AudioAttributes.USAGE_GAME)
                  .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                  .build()
              )
              .setAudioFormat(
                AudioFormat.Builder()
                  .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                  .setSampleRate(sampleRate)
                  .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                  .build()
              )
              .setBufferSizeInBytes(maxOf(minBuf, buffer.size * 2))
              .setTransferMode(AudioTrack.MODE_STATIC)
              .build()

          if (track.state == AudioTrack.STATE_INITIALIZED) {
            track.write(buffer, 0, buffer.size)
            track.setLoopPoints(0, buffer.size, -1)
            bgTrack = track
            if (musicEnabled && isForeground) {
              track.play()
            } else {
              track.release()
              bgTrack = null
            }
          } else {
            track.release()
          }
        }
      }
  }

  private fun stopBackgroundMusic() {
    musicJob?.cancel()
    musicJob = null
    val track = bgTrack
    bgTrack = null
    if (track != null) {
      runCatching {
        if (track.playState == AudioTrack.PLAYSTATE_PLAYING) {
          track.stop()
        }
        track.release()
      }
    }
  }

  private fun synthesizeNotes(notes: List<Pair<Double, Int>>, amplitudeScale: Float): ShortArray? {
    val sampleRate = 22050
    val totalSamples = notes.sumOf { (_, ms) -> (sampleRate * ms) / 1000 }
    if (totalSamples <= 0) return null

    val buffer = ShortArray(totalSamples)
    var offset = 0
    val vol = (masterVolume * amplitudeScale).coerceIn(0f, 0.8f)

    for ((freq, ms) in notes) {
      val count = (sampleRate * ms) / 1000
      for (i in 0 until count) {
        val t = i.toDouble() / sampleRate
        val progress = i.toDouble() / count
        val attack = (i / 180.0).coerceAtMost(1.0)
        val decay = exp(-3.5 * progress)
        val sample = sin(2.0 * PI * freq * t) * attack * decay
        buffer[offset + i] = (sample * Short.MAX_VALUE * vol).toInt().toShort()
      }
      offset += count
    }
    return buffer
  }

  private suspend fun playNotes(notes: List<Pair<Double, Int>>, amplitudeScale: Float) {
    val buffer = synthesizeNotes(notes, amplitudeScale) ?: return
    val sampleRate = 22050
    val totalMs = notes.sumOf { it.second }.toLong() + 40L

    var track: AudioTrack? = null
    try {
      withContext(Dispatchers.IO) {
        val minBuf = AudioTrack.getMinBufferSize(
          sampleRate,
          AudioFormat.CHANNEL_OUT_MONO,
          AudioFormat.ENCODING_PCM_16BIT,
        )
        val created =
          AudioTrack.Builder()
            .setAudioAttributes(
              AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build()
            )
            .setAudioFormat(
              AudioFormat.Builder()
                .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                .setSampleRate(sampleRate)
                .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                .build()
            )
            .setBufferSizeInBytes(maxOf(minBuf, buffer.size * 2))
            .setTransferMode(AudioTrack.MODE_STATIC)
            .build()

        if (created.state == AudioTrack.STATE_INITIALIZED) {
          track = created
          created.write(buffer, 0, buffer.size)
          created.play()
        } else {
          created.release()
        }
      }
      if (track != null) {
        delay(totalMs)
      }
    } catch (_: Throwable) {
      // Safe fallback when audio hardware is busy
    } finally {
      runCatching {
        track?.let {
          if (it.playState == AudioTrack.PLAYSTATE_PLAYING) it.stop()
          it.release()
        }
      }
    }
  }

  fun shutdown() {
    stopBackgroundMusic()
    tts?.stop()
    tts?.shutdown()
  }
}
