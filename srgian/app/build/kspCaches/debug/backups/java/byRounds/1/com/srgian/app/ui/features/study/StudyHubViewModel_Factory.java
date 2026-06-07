package com.srgian.app.ui.features.study;

import com.srgian.app.domain.repository.StudyRepository;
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
public final class StudyHubViewModel_Factory implements Factory<StudyHubViewModel> {
  private final Provider<StudyRepository> studyRepositoryProvider;

  public StudyHubViewModel_Factory(Provider<StudyRepository> studyRepositoryProvider) {
    this.studyRepositoryProvider = studyRepositoryProvider;
  }

  @Override
  public StudyHubViewModel get() {
    return newInstance(studyRepositoryProvider.get());
  }

  public static StudyHubViewModel_Factory create(
      javax.inject.Provider<StudyRepository> studyRepositoryProvider) {
    return new StudyHubViewModel_Factory(Providers.asDaggerProvider(studyRepositoryProvider));
  }

  public static StudyHubViewModel_Factory create(
      Provider<StudyRepository> studyRepositoryProvider) {
    return new StudyHubViewModel_Factory(studyRepositoryProvider);
  }

  public static StudyHubViewModel newInstance(StudyRepository studyRepository) {
    return new StudyHubViewModel(studyRepository);
  }
}
