package com.example.task1module6.domain.usecase;

import com.example.task1module6.domain.repository.PhotoRepository;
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
public final class GetPhotosUseCase_Factory implements Factory<GetPhotosUseCase> {
  private final Provider<PhotoRepository> repositoryProvider;

  public GetPhotosUseCase_Factory(Provider<PhotoRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetPhotosUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetPhotosUseCase_Factory create(
      javax.inject.Provider<PhotoRepository> repositoryProvider) {
    return new GetPhotosUseCase_Factory(Providers.asDaggerProvider(repositoryProvider));
  }

  public static GetPhotosUseCase_Factory create(Provider<PhotoRepository> repositoryProvider) {
    return new GetPhotosUseCase_Factory(repositoryProvider);
  }

  public static GetPhotosUseCase newInstance(PhotoRepository repository) {
    return new GetPhotosUseCase(repository);
  }
}
