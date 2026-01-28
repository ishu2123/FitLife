package np.com.isha.ishafitlife

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import np.com.isha.ishafitlife.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.btnRegister.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()
            val confirmPassword = binding.etConfirmPassword.text.toString().trim()

            if (validateInput(name, email, password, confirmPassword)) {
                // Save registration details
                SharedPrefManager.getInstance(this).saveRegisteredUser(email, password)
                
                Toast.makeText(this, "Registration successful! Please login.", Toast.LENGTH_SHORT).show()
                navigateToLogin()
            }
        }

        binding.tvLogin.setOnClickListener {
            onBackPressed()
        }
    }

    private fun validateInput(name: String, email: String, password: String, confirmPassword: String): Boolean {
        return when {
            name.isEmpty() -> {
                binding.etName.error = "Name required"
                false
            }
            email.isEmpty() -> {
                binding.etEmail.error = "Email required"
                false
            }
            password.isEmpty() -> {
                binding.etPassword.error = "Password required"
                false
            }
            password.length < 6 -> {
                binding.etPassword.error = "Password must be 6+ characters"
                false
            }
            password != confirmPassword -> {
                binding.etConfirmPassword.error = "Passwords don't match"
                false
            }
            else -> true
        }
    }

    private fun navigateToLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
    }
}