package university.fefu.trainingappfefu

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.text.SpannableString
import android.text.Spanned
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.view.View
import android.widget.Toast
import android.text.TextPaint
import androidx.appcompat.app.AppCompatActivity
import university.fefu.trainingappfefu.databinding.ActivityRegisterBinding
import androidx.core.graphics.toColorInt
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import university.fefu.trainingappfefu.data.ActivityUserEntity

class Activity_Registration : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnBack.setOnClickListener { finish() }

        val genders = listOf("Мужской", "Женский")
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, genders)
        binding.actGender.setAdapter(adapter)

        makeAgreementSpan()

        binding.btnContinue.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            val email = binding.etLogin.text.toString().trim()
            val password = binding.etPass.text.toString()
            binding.etRepeat.text.toString()
            val gender = binding.actGender.text.toString()

            val db = (application as Activity_App).database
            lifecycleScope.launch {
                db.userDao().isEmailExistsForRegistration(email)

                val user = ActivityUserEntity(
                    name = name,
                    email = email,
                    password = password,
                    gender = gender
                )
                val userId = db.userDao().insert(user).toInt()
                getSharedPreferences("app_prefs", MODE_PRIVATE)
                    .edit().putInt("user_id", userId).apply()
                startActivity(Intent(this@Activity_Registration, Main_Activity::class.java))
                finish()
            }
        }
    }

    private fun makeAgreementSpan() {
        val full = getString(R.string.agreement_full)
        val privacy = getString(R.string.privacy)
        val agreement = getString(R.string.agreement)

        val span = SpannableString(full)
        val color = "#6200EE".toColorInt()

        val startPrivacy = full.indexOf(privacy)
        val endPrivacy = startPrivacy + privacy.length

        val privacySpan = object : ClickableSpan() {
            override fun onClick(widget: View) {
            }

            override fun updateDrawState(ds: TextPaint) {
                super.updateDrawState(ds)
                ds.color = color
                ds.isUnderlineText = false
            }
        }
        span.setSpan(privacySpan, startPrivacy, endPrivacy, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)

        val startAgreement = full.indexOf(agreement)
        val endAgreement = startAgreement + agreement.length

        val agreementSpan = object : ClickableSpan() {
            override fun onClick(widget: View) {
            }

            override fun updateDrawState(ds: TextPaint) {
                super.updateDrawState(ds)
                ds.color = color
                ds.isUnderlineText = false
            }
        }
        span.setSpan(agreementSpan, startAgreement, endAgreement, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)

        binding.tvAgreement.text = span
        binding.tvAgreement.movementMethod = LinkMovementMethod.getInstance()
    }

}
