package com.example.login002v.data.model

data class Credential(val username:String, val password:String){
    // objeto que permite accedr a la instancia de la clase
    companion object {
        // En lugar de un solo 'Admin', crea una lista de usuarios
        val userList: List<Credential> = listOf(
            Credential(username = "admin", password = "123"),
            Credential(username = "bas.urrutiaf@duocuc.cl", password = "Contra_1"),
            Credential(username = "mat.sanchezl@duocuc.cl", password = "Contra_2"),
            Credential(username = "cliente", password = "abc")
        )
    }
}