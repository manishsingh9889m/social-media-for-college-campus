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
public final class ProfileRepositoryImpl_Factory implements Factory<ProfileRepositoryImpl> {
  private final Provider<HttpClient> httpClientProvider;

  public ProfileRepositoryImpl_Factory(Provider<HttpClient> httpClientProvider) {
    this.httpClientProvider = httpClientProvider;
  }

  @Override
  public ProfileRepositoryImpl get() {
    return newInstance(httpClientProvider.get());
  }

  public static ProfileRepositoryImpl_Factory create(
      javax.inject.Provider<HttpClient> httpClientProvider) {
    return new ProfileRepositoryImpl_Factory(Providers.asDaggerProvider(httpClientProvider));
  }

  public static ProfileRepositoryImpl_Factory create(Provider<HttpClient> httpClientProvider) {
    return new ProfileRepositoryImpl_Factory(httpClientProvider);
  }

  public static ProfileRepositoryImpl newInstance(HttpClient httpClient) {
    return new ProfileRepositoryImpl(httpClient);
  }
}
