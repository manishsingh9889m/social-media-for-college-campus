package com.srgian.app.data.repository;

import com.srgian.app.core.SessionManager;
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
public final class AuthRepositoryImpl_Factory implements Factory<AuthRepositoryImpl> {
  private final Provider<HttpClient> httpClientProvider;

  private final Provider<SessionManager> sessionManagerProvider;

  public AuthRepositoryImpl_Factory(Provider<HttpClient> httpClientProvider,
      Provider<SessionManager> sessionManagerProvider) {
    this.httpClientProvider = httpClientProvider;
    this.sessionManagerProvider = sessionManagerProvider;
  }

  @Override
  public AuthRepositoryImpl get() {
    return newInstance(httpClientProvider.get(), sessionManagerProvider.get());
  }

  public static AuthRepositoryImpl_Factory create(
      javax.inject.Provider<HttpClient> httpClientProvider,
      javax.inject.Provider<SessionManager> sessionManagerProvider) {
    return new AuthRepositoryImpl_Factory(Providers.asDaggerProvider(httpClientProvider), Providers.asDaggerProvider(sessionManagerProvider));
  }

  public static AuthRepositoryImpl_Factory create(Provider<HttpClient> httpClientProvider,
      Provider<SessionManager> sessionManagerProvider) {
    return new AuthRepositoryImpl_Factory(httpClientProvider, sessionManagerProvider);
  }

  public static AuthRepositoryImpl newInstance(HttpClient httpClient,
      SessionManager sessionManager) {
    return new AuthRepositoryImpl(httpClient, sessionManager);
  }
}
