package mx.itson.edu.examenu1 // Asegúrate que este sea tu paquete [cite: 5]

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Conectamos los EditText con sus IDs
        val etC: EditText = findViewById(R.id.etC)
        val etF: EditText = findViewById(R.id.etF)
        val etK: EditText = findViewById(R.id.etK)

        // Conectamos los Botones con sus IDs
        val btnGC: Button = findViewById(R.id.btnGC)
        val btnGF: Button = findViewById(R.id.btnGF)
        val btnGK: Button = findViewById(R.id.btnGK)

        //CONVERTIR A CELSIUS
        btnGC.setOnClickListener {
            val valorF = etF.text.toString()
            val valorK = etK.text.toString()

            if (valorF.isNotEmpty()) {
                // De Fahrenheit a Celsius: C = (F - 32) / 1.8
                val resultado = (valorF.toDouble() - 32) / 1.8
                etC.setText(resultado.toString())
                etF.setText("")
                etK.setText("")
            } else if (valorK.isNotEmpty()) {
                // De Kelvin a Celsius: C = K - 273.15
                val resultado = valorK.toDouble() - 273.15
                etC.setText(resultado.toString())
                etF.setText("")
                etK.setText("")
            }
        }

        //CONVERTIR A FAHRENHEIT
        btnGF.setOnClickListener {
            val valorC = etC.text.toString()
            val valorK = etK.text.toString()

            if (valorC.isNotEmpty()) {
                // De Celsius a Fahrenheit: F = C * 1.8 + 32
                val resultado = (valorC.toDouble() * 1.8) + 32
                etF.setText(resultado.toString())
                etC.setText("")
                etK.setText("")
            } else if (valorK.isNotEmpty()) {
                // De Kelvin a Fahrenheit: F = 9(K - 273.15)/5 + 32
                val resultado = ((9 * (valorK.toDouble() - 273.15)) / 5) + 32
                etF.setText(resultado.toString())
                etC.setText("")
                etK.setText("")
            }
        }

        //CONVERTIR A KELVIN
        btnGK.setOnClickListener {
            val valorC = etC.text.toString()
            val valorF = etF.text.toString()

            if (valorC.isNotEmpty()) {
                // De Celsius a Kelvin: K = C + 273.15
                val resultado = valorC.toDouble() + 273.15
                etK.setText(resultado.toString())
                etC.setText("")
                etF.setText("")
            } else if (valorF.isNotEmpty()) {
                // De Fahrenheit a Kelvin: K = 5(F - 32)/9 + 273.15
                val resultado = ((5 * (valorF.toDouble() - 32)) / 9) + 273.15
                etK.setText(resultado.toString())
                etC.setText("")
                etF.setText("")
            }
        }
    }
}