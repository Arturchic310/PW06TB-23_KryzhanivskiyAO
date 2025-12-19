package com.example.calculator6

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.calculator6.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var b: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityMainBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.btnCalc.setOnClickListener {

            val PnGrinder = b.pnGrinder.text.toString().toDoubleOrNull() ?: 0.0
            val kvPolish = b.kvPolish.text.toString().toDoubleOrNull() ?: 0.0
            val tgSaw = b.tgSaw.text.toString().toDoubleOrNull() ?: 0.0

            val res = Calculator.calc(PnGrinder, kvPolish, tgSaw)

            b.result.text = """
                Результати розрахунку:

                Активне навантаження Pp: ${"%.2f".format(res.Pp)} кВт
                Реактивне навантаження Qp: ${"%.2f".format(res.Qp)} квар
                Повна потужність Sp: ${"%.2f".format(res.Sp)} кВА
                Струм Ip: ${"%.2f".format(res.Ip)} А
                Груповий коефіцієнт використання Kv: ${"%.2f".format(res.Kv)}
                Ефективна кількість електроприймачів ne: ${"%.2f".format(res.ne)}
            """.trimIndent()
        }
    }
}
