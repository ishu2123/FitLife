package np.com.isha.ishafitlife

import android.content.Context
import android.content.SharedPreferences

class SharedPrefManager private constructor(context: Context) {

    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("FitLifePrefs", Context.MODE_PRIVATE)

    companion object {
        @Volatile
        private var instance: SharedPrefManager? = null

        fun getInstance(context: Context): SharedPrefManager {
            return instance ?: synchronized(this) {
                instance ?: SharedPrefManager(context).also { instance = it }
            }
        }
    }

    // Save user session (login)
    fun saveUser(email: String) {
        sharedPreferences.edit().apply {
            putString("user_email", email)
            putBoolean("is_logged_in", true)
            commit()
        }
    }

    // Save registration details
    fun saveRegisteredUser(email: String, password: String) {
        sharedPreferences.edit().apply {
            putString("registered_email", email)
            putString("registered_password", password)
            commit()
        }
    }

    fun getRegisteredEmail(): String? {
        return sharedPreferences.getString("registered_email", null)
    }

    fun getRegisteredPassword(): String? {
        return sharedPreferences.getString("registered_password", null)
    }

    fun getUserEmail(): String? {
        return sharedPreferences.getString("user_email", null)
    }

    fun isLoggedIn(): Boolean {
        return sharedPreferences.getBoolean("is_logged_in", false)
    }

    fun logout() {
        sharedPreferences.edit().apply {
            // We verify against registered data, so we don't clear everything, just the session
            remove("is_logged_in")
            remove("user_email")
            commit()
        }
    }
}