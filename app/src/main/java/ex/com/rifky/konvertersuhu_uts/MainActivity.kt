// DIUBAH: Sesuaikan nama paket ini dengan namespace proyek Anda
package ex.com.rifky.konvertersuhu_uts

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
// Baris ini mungkin tidak diperlukan jika nama paket sudah benar,
// tetapi jika error masih ada, tambahkan import ini secara manual.
// import ex.com.rifky.konvertersuhu_uts.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Sekarang 'R' akan ditemukan dengan benar
        setContentView(R.layout.activity_main)

        val inputFahrenheit = findViewById<EditText>(R.id.inputFahrenheit)
        val btnConvert = findViewById<Button>(R.id.btnConvert)
        val resultCelsius = findViewById<TextView>(R.id.resultCelsius)

        btnConvert.setOnClickListener {
            val inputText = inputFahrenheit.text.toString()

            if (inputText.isEmpty()) {
                Toast.makeText(this, "Masukkan suhu terlebih dahulu!", Toast.LENGTH_SHORT).show()
            } else {
                // Menggunakan .toDoubleOrNull() lebih aman untuk menghindari crash jika input tidak valid
                val fahrenheit = inputText.toDoubleOrNull()
                if (fahrenheit == null) {
                    Toast.makeText(this, "Format suhu tidak valid!", Toast.LENGTH_SHORT).show()
                } else {
                    val celsius = (fahrenheit - 32) * 5 / 9
                    resultCelsius.text = "Hasil: %.2f °C".format(celsius)
                }
            }
        }
    }
}
