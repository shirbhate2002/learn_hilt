package dev.vaidilya.learnhilt

import android.util.Log
import javax.inject.Inject


interface UserRepository{
    fun saveUser(email: String, password: String)
}


class UserFirebaseRepository @Inject constructor(private val loggerService:LoggerService):
    UserRepository{

    override fun saveUser(email: String, password: String) {
        loggerService.log("UserRepository"+"User saved to Firebase with email: $email and password: $password")
    }
}


class UserLocalRepository @Inject constructor(): UserRepository{

    override fun saveUser(email: String, password: String) {
        Log.d("UserRepository","User saved to local with email: $email and password: $password")
    }

}