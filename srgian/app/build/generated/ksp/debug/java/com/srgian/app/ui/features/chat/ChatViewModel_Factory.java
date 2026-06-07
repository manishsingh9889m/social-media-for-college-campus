package com.srgian.app.ui.features.chat;

import com.srgian.app.domain.repository.ChatRepository;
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
public final class ChatViewModel_Factory implements Factory<ChatViewModel> {
  private final Provider<ChatRepository> chatRepositoryProvider;

  public ChatViewModel_Factory(Provider<ChatRepository> chatRepositoryProvider) {
    this.chatRepositoryProvider = chatRepositoryProvider;
  }

  @Override
  public ChatViewModel get() {
    return newInstance(chatRepositoryProvider.get());
  }

  public static ChatViewModel_Factory create(
      javax.inject.Provider<ChatRepository> chatRepositoryProvider) {
    return new ChatViewModel_Factory(Providers.asDaggerProvider(chatRepositoryProvider));
  }

  public static ChatViewModel_Factory create(Provider<ChatRepository> chatRepositoryProvider) {
    return new ChatViewModel_Factory(chatRepositoryProvider);
  }

  public static ChatViewModel newInstance(ChatRepository chatRepository) {
    return new ChatViewModel(chatRepository);
  }
}
