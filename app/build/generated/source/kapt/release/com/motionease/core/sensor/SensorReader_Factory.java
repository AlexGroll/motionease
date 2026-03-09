package com.motionease.core.sensor;

import android.hardware.SensorManager;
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
public final class SensorReader_Factory implements Factory<SensorReader> {
  private final Provider<SensorManager> sensorManagerProvider;

  public SensorReader_Factory(Provider<SensorManager> sensorManagerProvider) {
    this.sensorManagerProvider = sensorManagerProvider;
  }

  @Override
  public SensorReader get() {
    return newInstance(sensorManagerProvider.get());
  }

  public static SensorReader_Factory create(Provider<SensorManager> sensorManagerProvider) {
    return new SensorReader_Factory(sensorManagerProvider);
  }

  public static SensorReader newInstance(SensorManager sensorManager) {
    return new SensorReader(sensorManager);
  }
}
