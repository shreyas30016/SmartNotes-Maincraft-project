package com.smartnotes.viewmodel;

import androidx.lifecycle.SavedStateHandle;
import com.smartnotes.data.repository.NoteRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
    "KotlinInternalInJava"
})
public final class NotesViewModel_Factory implements Factory<NotesViewModel> {
  private final Provider<NoteRepository> repositoryProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public NotesViewModel_Factory(Provider<NoteRepository> repositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.repositoryProvider = repositoryProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public NotesViewModel get() {
    return newInstance(repositoryProvider.get(), savedStateHandleProvider.get());
  }

  public static NotesViewModel_Factory create(Provider<NoteRepository> repositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new NotesViewModel_Factory(repositoryProvider, savedStateHandleProvider);
  }

  public static NotesViewModel newInstance(NoteRepository repository,
      SavedStateHandle savedStateHandle) {
    return new NotesViewModel(repository, savedStateHandle);
  }
}
