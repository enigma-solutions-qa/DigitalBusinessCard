package com.enigmasolutions.businesscard

import android.graphics.Bitmap
import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.enigmasolutions.businesscard.databinding.ActivityMainBinding
import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize view binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // vCard data for QR code
        val vCardData = """
            BEGIN:VCARD
            VERSION:3.0
            FN:Enigma Solutions
            ORG:Enigma Solutions
            TEL;TYPE=WORK:+353899779477
            EMAIL;TYPE=INTERNET:nikolai@enigmasolutions.ai
            URL:https://www.enigmasolutions.ai
            NOTE: Met @ TestCon | Blockchain Testing | Performance Testing | Penetration Testing
            PHOTO;VALUE=URI:https://cdn.prod.website-files.com/68306f93697d20dda748485a/68b1579ce3257ab437524e18_business_card.png
            END:VCARD
        """.trimIndent()

        // Generate QR code bitmap and set it
        val bitmap = generateQRCode(vCardData)
        binding.qrCodeImage.setImageBitmap(bitmap)
    }

    private fun generateQRCode(data: String, size: Int = 512): Bitmap {
        val writer = QRCodeWriter()
        val bitMatrix = writer.encode(data, BarcodeFormat.QR_CODE, size, size)
        val width = bitMatrix.width
        val height = bitMatrix.height
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565)
        for (x in 0 until width) {
            for (y in 0 until height) {
                bitmap.setPixel(x, y, if (bitMatrix[x, y]) Color.BLACK else Color.WHITE)
            }
        }
        return bitmap
    }
}

