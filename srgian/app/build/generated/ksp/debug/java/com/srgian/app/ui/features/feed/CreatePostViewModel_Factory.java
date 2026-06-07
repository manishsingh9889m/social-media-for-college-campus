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
public final class CreatePostViewModel_Factory implements Factory<CreatePostViewModel> {
  private final Provider<FeedRepository> feedRepositoryProvider;

  public CreatePostViewModel_Factory(Provider<FeedRepository> feedRepositoryProvider) {
    this.feedRepositoryProvider = feedRepositoryProvider;
  }

  @Override
  public CreatePostViewModel get() {
    return newInstance(feedRepositoryProvider.get());
  }

  public static CreatePostViewModel_Factory create(
      javax.inject.Provider<FeedRepository> feedRepositoryProvider) {
    return new CreatePostViewModel_Factory(Providers.asDaggerProvider(feedRepositoryProvider));
  }

  public static CreatePostViewModel_Factory create(
      Provider<FeedRepository> feedRepositoryProvider) {
    return new CreatePostViewModel_Factory(feedRepositoryProvider);
  }

  public static CreatePostViewModel newInstance(FeedRepository feedRepository) {
    return new CreatePostViewModel(feedRepository);
  }
}
