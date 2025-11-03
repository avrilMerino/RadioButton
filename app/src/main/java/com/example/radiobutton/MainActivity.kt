package com.example.radiobutton

import android.os.Bundle
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var valor1: EditText
    private lateinit var valor2: EditText
    private lateinit var radioGroup: RadioGroup
    private lateinit var txtResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) //cargamos el diseño activity_main.xml

        //conectamos las variables con los elementos del XML usando sus IDs
        valor1 = findViewById(R.id.valor1)
        valor2 = findViewById(R.id.valor2)
        radioGroup = findViewById(R.id.radioGroup)
        txtResultado = findViewById(R.id.txtResultado)

        //aquí le decimos al RadioGroup que "escuche" cuando se selecciona uno de los RadioButton
        //setOnCheckedChangeListener es un tipo de "listener" (escuchador)
        //que se ejecuta automáticamente cada vez que se cambia de opción.
        //Los dos guiones bajos (_, _) significan que hay dos parámetros que no vamos a usar
        radioGroup.setOnCheckedChangeListener { _, _ ->
            calcular() // Cada vez que se pulsa un RadioButton, llamamos a la función calcular()
        }

        // Con esta línea elegimos por defecto el botón "Suma" al abrir la app
        // Es como si el usuario lo hubiera marcado manualmente
        radioGroup.check(R.id.btnSuma)

        // hacemos un primer cálculo inicial (por si hay valores ya puestos).
        calcular()
    }
    private fun calcular() {

        // Obtenemos los números que el usuario haya escrito en los EditText.
        // toDoubleOrNull() convierte el texto a número decimal si puede.
        // Si el usuario no ha puesto nada o mete letras, devuelve null.
        // El operador ?: pone 0.0 si el valor es null (evita errores).
        val a = valor1.text.toString().toDoubleOrNull() ?: 0.0
        val b = valor2.text.toString().toDoubleOrNull() ?: 0.0

        // radioGroup.checkedRadioButtonId devuelve el ID del RadioButton marcado
        // Así sabemos cuál está activo (Suma, Resta, Multiplicación o División)
        val res = when (radioGroup.checkedRadioButtonId) {
            R.id.btnSuma -> a + b //si está marcada la opc suma

            R.id.btnResta -> a - b//si está marcada la opc resta

            R.id.btnMultiplicacion -> a * b//si está marcada la opc multiplicacion

            R.id.btnDivision -> if (b == 0.0) null else a / b // antes de dividir comprobamos que b no sea 0 (para no tener error)
            // Si no hay ninguno seleccionado (q no debería pasar), el resultado será null
            else -> null
        }

        // Ahora mostramos el resultado en el TextView.
        // res?.let { ... } solo se ejecuta si res NO es null.
        // Dentro del let, convertimos el número en texto:
            //   - Si el resultado es un número entero (por ejemplo 5.0), mostramos "5"
            //   - Si tiene decimales (por ejemplo 5.5), mostramos "5.5"
            // Si res era null (por ejemplo, división por 0), mostramos un guion "-"
        txtResultado.text = res?.let {
            val i = it.toLong()
            if (it == i.toDouble()) i.toString() else it.toString()
        } ?: "-"
    }
}
