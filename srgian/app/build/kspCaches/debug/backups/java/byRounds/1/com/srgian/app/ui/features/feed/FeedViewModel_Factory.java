package com.srgian.app.ui.features.feed;

import com.srgian.app.domain.repository.FeedRepository;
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
public final class FeedViewModel_Factory implements Factory<FeedViewModel> {
  private final Provider<FeedRepository> feedRepositoryProvider;

  public FeedViewModel_Factory(Provider<FeedRepository> feedRepositoryProvider) {
    this.feedRepositoryProvider = feedRepositoryProvider;
  }

  @Override
  public FeedViewModel get() {
    return newInstance(feedRepositoryProvider.get());
  }

  public static FeedViewModel_Factory create(
      javax.inject.Provider<FeedRepository> feedRepositoryProvider) {
    return new FeedViewModel_Factory(Providers.asDaggerProvider(feedRepositoryProvider));
  }

  public static FeedViewModel_Factory create(Provider<FeedRepository> feedRepositoryProvider) {
    return new FeedViewModel_Factory(feedRepositoryProvider);
  }

  public static FeedViewModel newInstance(FeedRepository feedRepository) {
    return new FeedViewModel(feedRepository);
  }
}
