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
public final class FeedRepositoryImpl_Factory implements Factory<FeedRepositoryImpl> {
  private final Provider<HttpClient> httpClientProvider;

  public FeedRepositoryImpl_Factory(Provider<HttpClient> httpClientProvider) {
    this.httpClientProvider = httpClientProvider;
  }

  @Override
  public FeedRepositoryImpl get() {
    return newInstance(httpClientProvider.get());
  }

  public static FeedRepositoryImpl_Factory create(
      javax.inject.Provider<HttpClient> httpClientProvider) {
    return new FeedRepositoryImpl_Factory(Providers.asDaggerProvider(httpClientProvider));
  }

  public static FeedRepositoryImpl_Factory create(Provider<HttpClient> httpClientProvider) {
    return new FeedRepositoryImpl_Factory(httpClientProvider);
  }

  public static FeedRepositoryImpl newInstance(HttpClient httpClient) {
    return new FeedRepositoryImpl(httpClient);
  }
}
