import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat.enableEdgeToEdge
import androidx.core.view.WindowInsetsCompat
import com.example.androidiscool.MessageActivity
import com.hfad.androidiscool.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Настройка edge-to-edge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val displayButton = findViewById<Button>(R.id.display)
        val shareButton = findViewById<Button>(R.id.share)

        // Явный Intent - открытие MessageActivity
        displayButton.setOnClickListener {
            val displayIntent = Intent(this, MessageActivity::class.java)
            displayIntent.putExtra("MESSAGE_TEXT", "Привет, Android разработка — это круто! 🚀")
            startActivity(displayIntent)
        }

        // Неявный Intent - отправка письма
        shareButton.setOnClickListener {
            val message = "Привет, Android разработка — это круто!"
            val shareIntent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:")
                putExtra(Intent.EXTRA_EMAIL, arrayOf("yourEmail@ya.ru"))
                putExtra(Intent.EXTRA_SUBJECT, "Android - это круто!")
                putExtra(Intent.EXTRA_TEXT, message)
            }

            if (shareIntent.resolveActivity(packageManager) != null) {
                startActivity(shareIntent)
            } else {
                Toast.makeText(this, "Установите почтовое приложение", Toast.LENGTH_LONG).show()
            }
        }
    }
}