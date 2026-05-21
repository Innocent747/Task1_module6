package com.example.task1module6.data.repository;

import com.example.task1module6.data.remote.api.PicsumApi;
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
public final class PhotoRepositoryImpl_Factory implements Factory<PhotoRepositoryImpl> {
  private final Provider<PicsumApi> apiProvider;

  public PhotoRepositoryImpl_Factory(Provider<PicsumApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public PhotoRepositoryImpl get() {
    return newInstance(apiProvider.get());
  }

  public static PhotoRepositoryImpl_Factory create(javax.inject.Provider<PicsumApi> apiProvider) {
    return new PhotoRepositoryImpl_Factory(Providers.asDaggerProvider(apiProvider));
  }

  public static PhotoRepositoryImpl_Factory create(Provider<PicsumApi> apiProvider) {
    return new PhotoRepositoryImpl_Factory(apiProvider);
  }

  public static PhotoRepositoryImpl newInstance(PicsumApi api) {
    return new PhotoRepositoryImpl(api);
  }
}
