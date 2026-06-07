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
public final class ChatRepositoryImpl_Factory implements Factory<ChatRepositoryImpl> {
  private final Provider<HttpClient> httpClientProvider;

  public ChatRepositoryImpl_Factory(Provider<HttpClient> httpClientProvider) {
    this.httpClientProvider = httpClientProvider;
  }

  @Override
  public ChatRepositoryImpl get() {
    return newInstance(httpClientProvider.get());
  }

  public static ChatRepositoryImpl_Factory create(
      javax.inject.Provider<HttpClient> httpClientProvider) {
    return new ChatRepositoryImpl_Factory(Providers.asDaggerProvider(httpClientProvider));
  }

  public static ChatRepositoryImpl_Factory create(Provider<HttpClient> httpClientProvider) {
    return new ChatRepositoryImpl_Factory(httpClientProvider);
  }

  public static ChatRepositoryImpl newInstance(HttpClient httpClient) {
    return new ChatRepositoryImpl(httpClient);
  }
}
