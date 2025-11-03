package com.example.login002v.data.repository

import com.example.login002v.data.model.Credential
import com.example.login002v.data.model.Credential.Companion.userList

class AuthRepository (
    private val validCredential: List<Credential> =Credential.userList
){
    fun login(username:String,password:String):Boolean {
        return userList.any { user ->
            user.username == username && user.password == password
        }
    }
}