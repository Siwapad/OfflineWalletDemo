package com.example.offlinewalletdemo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.zxing.integration.android.IntentIntegrator
import org.json.JSONObject

class MerchantActivity : AppCompatActivity() {

    private lateinit var txtResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_merchant)

        txtResult = findViewById(R.id.txtResult)
        val btnScan = findViewById<Button>(R.id.btnScan)

        btnScan.setOnClickListener {
            val integrator = IntentIntegrator(this)
            integrator.setDesiredBarcodeFormats(IntentIntegrator.QR_CODE)
            integrator.setPrompt("Scan payment QR")
            integrator.setBeepEnabled(false)
            integrator.setOrientationLocked(false)
            integrator.initiateScan()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        val result = IntentIntegrator.parseActivityResult(requestCode, resultCode, data)
        if (result != null && result.contents != null) {
            val json = JSONObject(result.contents)
            val user = json.getString("walletId")
            val amount = json.getInt("amount")

            txtResult.text = "รับเงินจาก $user จำนวน $amount ฿ (offline, pending)"
        }
        super.onActivityResult(requestCode, resultCode, data)
    }
}
