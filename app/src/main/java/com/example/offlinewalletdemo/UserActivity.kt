package com.example.offlinewalletdemo

import android.graphics.Bitmap
import android.graphics.Color
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter
import org.json.JSONObject

class UserActivity : AppCompatActivity() {

    private var balance = 500

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user)

        val  txtBalance = findViewById<TextView>(R.id.txtBalance)
        val edtAmount = findViewById<EditText>(R.id.edtAmount)
        val btnTopUp = findViewById<Button>(R.id.btnTopUp)
        val btnGenerateQR = findViewById<Button>(R.id.btnGenerateQR)
        val imgQR = findViewById<ImageView>(R.id.imgQR)

        fun updateBalance() {
            txtBalance.text = "Balance: $balance ฿"
        }

        updateBalance()

        btnTopUp.setOnClickListener {
            balance += 100
            updateBalance()
        }

        btnGenerateQR.setOnClickListener {
            val amount = edtAmount.text.toString().toIntOrNull()
            if (amount == null || amount <= 0) {
                Toast.makeText(this, "กรุณากรอกจำนวนเงิน", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (amount > balance) {
                Toast.makeText(this, "ยอดไม่เพียงพอ", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val data = JSONObject().apply {
                put("walletId", "USER123")
                put("amount", amount)
                put("timestamp", System.currentTimeMillis())
            }.toString()

            imgQR.setImageBitmap(generateQR(data))
        }
    }

    private fun generateQR(text: String): Bitmap {
        val writer = QRCodeWriter()
        val bitMatrix = writer.encode(text, BarcodeFormat.QR_CODE, 600, 600)

        val bmp = Bitmap.createBitmap(600, 600, Bitmap.Config.RGB_565)
        for (x in 0 until 600) {
            for (y in 0 until 600) {
                bmp.setPixel(x, y, if (bitMatrix[x, y]) Color.BLACK else Color.WHITE)
            }
        }
        return bmp
    }
}
