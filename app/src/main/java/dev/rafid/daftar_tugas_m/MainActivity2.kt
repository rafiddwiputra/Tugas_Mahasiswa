package dev.rafid.daftar_tugas_m
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
class MainActivity2 : AppCompatActivity(), View.OnClickListener {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val editTextUsername: EditText = findViewById(R.id.editTextTextEmailAddress)
        val editTextPassword = findViewById<EditText>(R.id.editTextNumberPassword)
        val buttonLogin = findViewById<Button>(R.id.buttonLogin)

        // Pakai Lambda Function
        buttonLogin.setOnClickListener {
            val username = editTextUsername.text.toString()
            if (editTextUsername.text.toString() == "jimma@gmail.com" &&
                editTextPassword.text.toString() == "123") {
                val intent = Intent(this, MainActivity::class.java)
                intent.putExtra(KEY_USERNAME, username)
                startActivity(intent)
                Toast.makeText(this, "Login Berhasil", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Login Gagal", Toast.LENGTH_SHORT).show()
            }
        }
    }
    override fun onClick(view: View?) {
    }
    companion object {
        const val KEY_USERNAME = "Username"
    }
}
