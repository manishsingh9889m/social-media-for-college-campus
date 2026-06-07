package com.srgian.app.ui.features.profile;

import com.srgian.app.domain.repository.ProfileRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class ProfileViewModel_Factory implements Factory<ProfileViewModel> {
  private final Provider<ProfileRepository> profileRepositoryProvider;

  public ProfileViewModel_Factory(Provider<ProfileRepository> profileRepositoryProvider) {
    this.profileRepositoryProvider = profileRepositoryProvider;
  }

  @Override
  public ProfileViewModel get() {
    return newInstance(profileRepositoryProvider.get());
  }

  public static ProfileViewModel_Factory create(
      javax.inject.Provider<ProfileRepository> profileRepositoryProvider) {
    return new ProfileViewModel_Factory(Providers.asDaggerProvider(profileRepositoryProvider));
  }

  public static ProfileViewModel_Factory create(
      Provider<ProfileRepository> profileRepositoryProvider) {
    return new ProfileViewModel_Factory(profileRepositoryProvider);
  }

  public static ProfileViewModel newInstance(ProfileRepository profileRepository) {
    return new ProfileViewModel(profileRepository);
  }
}
