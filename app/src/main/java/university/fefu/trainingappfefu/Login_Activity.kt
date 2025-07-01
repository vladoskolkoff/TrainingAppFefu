package university.fefu.trainingappfefu

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import university.fefu.trainingappfefu.databinding.ActivityLoginBinding
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class Login_Activity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btnBack.setOnClickListener {
            finish()
        }
        binding.btnContinue.setOnClickListener {
            val email = binding.etLogin.text.toString()
            val password = binding.etPass.text.toString()

            val db = (application as Activity_App).database
            lifecycleScope.launch {
                val user = db.userDao().getUserByEmail(email)
                if (user == null || user.password != password) {
                } else {
                    getSharedPreferences("app_prefs", MODE_PRIVATE)
                        .edit().putInt("user_id", user.id).apply()
                    startActivity(Intent(this@Login_Activity, Main_Activity::class.java))
                    finish()
                }
            }

        }
    }
}
