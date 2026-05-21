package com.example.task1module6.di;

import com.example.task1module6.data.remote.api.PicsumApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import retrofit2.Retrofit;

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
public final class AppModule_ProvidePicsumApiFactory implements Factory<PicsumApi> {
  private final Provider<Retrofit> retrofitProvider;

  public AppModule_ProvidePicsumApiFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public PicsumApi get() {
    return providePicsumApi(retrofitProvider.get());
  }

  public static AppModule_ProvidePicsumApiFactory create(
      javax.inject.Provider<Retrofit> retrofitProvider) {
    return new AppModule_ProvidePicsumApiFactory(Providers.asDaggerProvider(retrofitProvider));
  }

  public static AppModule_ProvidePicsumApiFactory create(Provider<Retrofit> retrofitProvider) {
    return new AppModule_ProvidePicsumApiFactory(retrofitProvider);
  }

  public static PicsumApi providePicsumApi(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.providePicsumApi(retrofit));
  }
}
