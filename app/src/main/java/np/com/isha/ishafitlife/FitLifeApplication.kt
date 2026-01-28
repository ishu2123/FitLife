package np.com.isha.ishafitlife

import android.app.Application

class FitLifeApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        // DataManager is an object, so it's initialized automatically when accessed
        // We don't need to call getInstance(this) since we reverted to the object implementation
    }
}