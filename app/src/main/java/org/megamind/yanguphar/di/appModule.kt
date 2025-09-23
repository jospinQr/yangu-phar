package org.megamind.yanguphar.di

import android.content.Context
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import org.megamind.yanguphar.data.repositoryImpl.AuthRepositoryImp
import org.megamind.yanguphar.data.service.AuthManager
import org.megamind.yanguphar.data.service.AuthService
import org.megamind.yanguphar.domain.repository.AuthRepository
import org.megamind.yanguphar.ui.theme.screen.auth.SignInViewModel


val appModule = module {

    single { FirebaseAuth.getInstance() }
    single { FirebaseFirestore.getInstance() }

    single { AuthManager(androidContext(), get()) }
    single { AuthService(get(), get()) }
    single<AuthRepository> { AuthRepositoryImp(get()) }


    viewModel { SignInViewModel(get(), get()) }

}