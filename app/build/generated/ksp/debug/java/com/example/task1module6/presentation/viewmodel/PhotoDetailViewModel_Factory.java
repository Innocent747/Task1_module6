package com.example.task1module6.presentation.viewmodel;

import androidx.lifecycle.SavedStateHandle;
import com.example.task1module6.domain.usecase.GetPhotosUseCase;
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
public final class PhotoDetailViewModel_Factory implements Factory<PhotoDetailViewModel> {
  private final Provider<GetPhotosUseCase> getPhotosUseCaseProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public PhotoDetailViewModel_Factory(Provider<GetPhotosUseCase> getPhotosUseCaseProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.getPhotosUseCaseProvider = getPhotosUseCaseProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public PhotoDetailViewModel get() {
    return newInstance(getPhotosUseCaseProvider.get(), savedStateHandleProvider.get());
  }

  public static PhotoDetailViewModel_Factory create(
      javax.inject.Provider<GetPhotosUseCase> getPhotosUseCaseProvider,
      javax.inject.Provider<SavedStateHandle> savedStateHandleProvider) {
    return new PhotoDetailViewModel_Factory(Providers.asDaggerProvider(getPhotosUseCaseProvider), Providers.asDaggerProvider(savedStateHandleProvider));
  }

  public static PhotoDetailViewModel_Factory create(
      Provider<GetPhotosUseCase> getPhotosUseCaseProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new PhotoDetailViewModel_Factory(getPhotosUseCaseProvider, savedStateHandleProvider);
  }

  public static PhotoDetailViewModel newInstance(GetPhotosUseCase getPhotosUseCase,
      SavedStateHandle savedStateHandle) {
    return new PhotoDetailViewModel(getPhotosUseCase, savedStateHandle);
  }
}
