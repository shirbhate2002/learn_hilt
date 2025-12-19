package dev.vaidilya.learnhilt

import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent
import javax.inject.Named

@InstallIn(ActivityComponent::class)
@Module
abstract class UserModule {

    @Named("firebase")
    @Binds
    abstract fun provideUserFireBaseRepository(userFirebaseRepository :UserFirebaseRepository): UserRepository


}