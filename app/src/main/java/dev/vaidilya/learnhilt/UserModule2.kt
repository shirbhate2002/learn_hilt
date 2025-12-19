package dev.vaidilya.learnhilt

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent


@InstallIn(ActivityComponent::class)
@Module
class UserModule2 {

    @UserLocalQualifier
    @Provides
    fun provideUserLocalRepository(): UserRepository {
        return UserLocalRepository()
    }

}