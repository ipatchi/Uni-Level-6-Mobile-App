package com.example.flashcardApp.navigation
import com.example.flashcardApp.R
enum class NavScreen(var icon:Int,
                     var route:String){
    LOGIN(R.drawable.home, "Login"), //image not visible
    HOME(R.drawable.home,"Home"),
    TEACHER_HOME(R.drawable.home,"TeacherHome"),
    EDIT_CARD(R.drawable.home, "EditCard"), //image not visible
    VIEW_CARD(R.drawable.home, "ViewCard"), //image not visible
    ADD(R.drawable.add, "Add"),
    SIGNUP(R.drawable.home, "SignUp"), //image not visible
    EXIT(R.drawable.logout, "Exit")
}