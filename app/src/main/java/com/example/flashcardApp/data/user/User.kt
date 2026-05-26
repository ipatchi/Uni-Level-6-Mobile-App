package com.example.flashcardApp.data.user

import com.google.firebase.firestore.DocumentId

data class User(
    @DocumentId val uid: String = "",
    val firstName: String = "",
    val surname: String = "",
    val email: String = "",
    val role: UserRole = UserRole.STUDENT
){
    override fun toString(): String = "$firstName \n $surname $email $role"
}