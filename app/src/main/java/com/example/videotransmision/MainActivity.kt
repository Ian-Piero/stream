package com.example.videotransmision

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.pedro.rtplibrary.rtmp.RtmpCamera2
import com.pedro.rtplibrary.view.OpenGlView
import com.pedro.rtmp.utils.ConnectCheckerRtmp

class MainActivity : AppCompatActivity() {

    private lateinit var rtmpCamera: RtmpCamera2
    private lateinit var openGlView: OpenGlView

    private val streamUrl = "rtmp://18.191.205.219/live/cam1"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        openGlView = findViewById(R.id.openGlView)
        val btnStream = findViewById<Button>(R.id.btnStream)

        rtmpCamera = RtmpCamera2(openGlView, object : ConnectCheckerRtmp {

            override fun onConnectionStartedRtmp(rtmpUrl: String) {}

            override fun onConnectionSuccessRtmp() {
                runOnUiThread {
                    Toast.makeText(this@MainActivity, "Transmisión iniciada", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onConnectionFailedRtmp(reason: String) {
                runOnUiThread {
                    Toast.makeText(
                        this@MainActivity,
                        "Error RTMP: $reason",
                        Toast.LENGTH_LONG
                    ).show()
                }
                rtmpCamera.stopStream()
            }

            override fun onNewBitrateRtmp(bitrate: Long) {
                // Opcional: puedes mostrar el bitrate si quieres
            }

            override fun onDisconnectRtmp() {
                runOnUiThread {
                    Toast.makeText(this@MainActivity, "Transmisión detenida", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onAuthErrorRtmp() {}

            override fun onAuthSuccessRtmp() {}
        })

        btnStream.setOnClickListener {
            if (!rtmpCamera.isStreaming) {
                if (rtmpCamera.prepareVideo() && rtmpCamera.prepareAudio()) {
                    rtmpCamera.startStream(streamUrl)
                    btnStream.text = "Detener"
                } else {
                    Toast.makeText(this, "Error preparando cámara", Toast.LENGTH_SHORT).show()
                }
            } else {
                rtmpCamera.stopStream()
                btnStream.text = "Emitir"
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        if (rtmpCamera.isStreaming) {
            rtmpCamera.stopStream()
        }
        rtmpCamera.stopPreview()
    }
}
