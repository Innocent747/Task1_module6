package com.example.task1module6.presentation.viewmodel;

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
public final class PhotoListViewModel_Factory implements Factory<PhotoListViewModel> {
  private final Provider<GetPhotosUseCase> getPhotosUseCaseProvider;

  public PhotoListViewModel_Factory(Provider<GetPhotosUseCase> getPhotosUseCaseProvider) {
    this.getPhotosUseCaseProvider = getPhotosUseCaseProvider;
  }

  @Override
  public PhotoListViewModel get() {
    return newInstance(getPhotosUseCaseProvider.get());
  }

  public static PhotoListViewModel_Factory create(
      javax.inject.Provider<GetPhotosUseCase> getPhotosUseCaseProvider) {
    return new PhotoListViewModel_Factory(Providers.asDaggerProvider(getPhotosUseCaseProvider));
  }

  public static PhotoListViewModel_Factory create(
      Provider<GetPhotosUseCase> getPhotosUseCaseProvider) {
    return new PhotoListViewModel_Factory(getPhotosUseCaseProvider);
  }

  public static PhotoListViewModel newInstance(GetPhotosUseCase getPhotosUseCase) {
    return new PhotoListViewModel(getPhotosUseCase);
  }
}
