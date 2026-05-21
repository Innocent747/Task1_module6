package com.example.task1module6.di;

import com.example.task1module6.data.repository.PhotoRepositoryImpl;
import com.example.task1module6.domain.repository.PhotoRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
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
public final class AppModule_ProvidePhotoRepositoryFactory implements Factory<PhotoRepository> {
  private final Provider<PhotoRepositoryImpl> implProvider;

  public AppModule_ProvidePhotoRepositoryFactory(Provider<PhotoRepositoryImpl> implProvider) {
    this.implProvider = implProvider;
  }

  @Override
  public PhotoRepository get() {
    return providePhotoRepository(implProvider.get());
  }

  public static AppModule_ProvidePhotoRepositoryFactory create(
      javax.inject.Provider<PhotoRepositoryImpl> implProvider) {
    return new AppModule_ProvidePhotoRepositoryFactory(Providers.asDaggerProvider(implProvider));
  }

  public static AppModule_ProvidePhotoRepositoryFactory create(
      Provider<PhotoRepositoryImpl> implProvider) {
    return new AppModule_ProvidePhotoRepositoryFactory(implProvider);
  }

  public static PhotoRepository providePhotoRepository(PhotoRepositoryImpl impl) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.providePhotoRepository(impl));
  }
}
