package com.motionease.core.motion;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
    "KotlinInternalInJava"
})
public final class MotionProcessor_Factory implements Factory<MotionProcessor> {
  @Override
  public MotionProcessor get() {
    return newInstance();
  }

  public static MotionProcessor_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static MotionProcessor newInstance() {
    return new MotionProcessor();
  }

  private static final class InstanceHolder {
    private static final MotionProcessor_Factory INSTANCE = new MotionProcessor_Factory();
  }
}
