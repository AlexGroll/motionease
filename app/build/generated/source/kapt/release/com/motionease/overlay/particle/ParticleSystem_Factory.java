package com.motionease.overlay.particle;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
    "KotlinInternalInJava"
})
public final class ParticleSystem_Factory implements Factory<ParticleSystem> {
  @Override
  public ParticleSystem get() {
    return newInstance();
  }

  public static ParticleSystem_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static ParticleSystem newInstance() {
    return new ParticleSystem();
  }

  private static final class InstanceHolder {
    private static final ParticleSystem_Factory INSTANCE = new ParticleSystem_Factory();
  }
}
