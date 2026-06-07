package com.srgian.app.data.repository;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.ktor.client.HttpClient;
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
public final class StudyRepositoryImpl_Factory implements Factory<StudyRepositoryImpl> {
  private final Provider<HttpClient> httpClientProvider;

  public StudyRepositoryImpl_Factory(Provider<HttpClient> httpClientProvider) {
    this.httpClientProvider = httpClientProvider;
  }

  @Override
  public StudyRepositoryImpl get() {
    return newInstance(httpClientProvider.get());
  }

  public static StudyRepositoryImpl_Factory create(
      javax.inject.Provider<HttpClient> httpClientProvider) {
    return new StudyRepositoryImpl_Factory(Providers.asDaggerProvider(httpClientProvider));
  }

  public static StudyRepositoryImpl_Factory create(Provider<HttpClient> httpClientProvider) {
    return new StudyRepositoryImpl_Factory(httpClientProvider);
  }

  public static StudyRepositoryImpl newInstance(HttpClient httpClient) {
    return new StudyRepositoryImpl(httpClient);
  }
}
