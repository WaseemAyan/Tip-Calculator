package com.example.myapplication

import android.nfc.Tag
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.util.Log

private const val TAG = "MainActivity"
private const val INITIAL_TIP_Per = 15

class MainActivity : AppCompatActivity() {
    private lateinit var BaseAmount: EditText
    private lateinit var SelectTip: SeekBar
    private lateinit var TipPer: TextView
    private lateinit var TipAmount: TextView
    private lateinit var TotalAmountTip: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        BaseAmount = findViewById(R.id.BaseAmount)
        SelectTip = findViewById(R.id.SelectTip)
        TipPer = findViewById(R.id.TipPer)
        TipAmount = findViewById(R.id.TipAmount)
        TotalAmountTip = findViewById(R.id.TotalAmountTip)

        SelectTip.progress = INITIAL_TIP_Per
        TipPer.text = "$INITIAL_TIP_Per%"

        SelectTip.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                Log.i(TAG, "onProgressChanged $progress")
                TipPer.text = "$progress%"
                computeTipandTotal()
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {

            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {

            }
        })
        BaseAmount.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                Log.i(TAG, "afterTextChanged $s")
                computeTipandTotal()
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int ) {
            }
        })
    }
    private fun computeTipandTotal() {
        if(BaseAmount.text.isEmpty()){
            TipAmount.text=""
            TotalAmountTip.text = ""
            return
        }
        // 1. Get the value of the base and Tip Amount
        val edbaseamount = BaseAmount.text.toString().toDouble()
        val NTipAmount = SelectTip.progress

        // 2. Compute the Amount
        val NewTipAmount = edbaseamount * NTipAmount / 100
        val NewTotalAmount = edbaseamount + NewTipAmount

        //3 Upadate the UI
        TipAmount.text = "%.2f".format(NewTipAmount)
        TotalAmountTip.text = "%.2f".format(NewTotalAmount)
    }
}