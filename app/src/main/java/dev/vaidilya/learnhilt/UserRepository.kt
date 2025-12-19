package dev.vaidilya.learnhilt

import android.util.Log
import javax.inject.Inject


//This is constructor injection
//Where we are asking hilt to get me the logger object
//then hilt will check if he can make the object of it
//less it will show you the error
class UserRepository @Inject constructor(private val loggerService:LoggerService){

    fun saveUser(email: String, password: String) {
        loggerService.log("UserRepository"+"User saved with email: $email and password: $password")
    }

}