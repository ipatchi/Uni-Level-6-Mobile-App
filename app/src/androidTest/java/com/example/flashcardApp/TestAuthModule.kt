package com.example.flashcardApp

import com.example.flashcardApp.data.AuthRepo
import com.example.flashcardApp.data.card.CardRepo
import com.example.flashcardApp.data.user.UserRepo
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import dagger.Module
import dagger.Provides
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn
import org.mockito.Mockito
import javax.inject.Singleton

@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [AuthModule::class]
)
object TestAuthModule {

    @Provides
    @Singleton
    fun provideAuthRepo(): AuthRepo = Mockito.mock(AuthRepo::class.java)

    @Provides
    @Singleton
    fun provideCardRepo(): CardRepo = Mockito.mock(CardRepo::class.java)

    @Provides
    @Singleton
    fun provideUserRepo(): UserRepo = Mockito.mock(UserRepo::class.java)

    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = Mockito.mock(FirebaseAuth::class.java)

    @Provides
    @Singleton
    fun provideFirestore(): FirebaseFirestore = Mockito.mock(FirebaseFirestore::class.java)
}
