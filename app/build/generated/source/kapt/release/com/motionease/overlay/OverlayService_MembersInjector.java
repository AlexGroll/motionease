package com.motionease.overlay;

import com.motionease.core.motion.MotionProcessor;
import com.motionease.core.sensor.SensorReader;
import com.motionease.overlay.particle.ParticleSystem;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class OverlayService_MembersInjector implements MembersInjector<OverlayService> {
  private final Provider<SensorReader> sensorReaderProvider;

  private final Provider<MotionProcessor> motionProcessorProvider;

  private final Provider<ParticleSystem> particleSystemProvider;

  public OverlayService_MembersInjector(Provider<SensorReader> sensorReaderProvider,
      Provider<MotionProcessor> motionProcessorProvider,
      Provider<ParticleSystem> particleSystemProvider) {
    this.sensorReaderProvider = sensorReaderProvider;
    this.motionProcessorProvider = motionProcessorProvider;
    this.particleSystemProvider = particleSystemProvider;
  }

  public static MembersInjector<OverlayService> create(Provider<SensorReader> sensorReaderProvider,
      Provider<MotionProcessor> motionProcessorProvider,
      Provider<ParticleSystem> particleSystemProvider) {
    return new OverlayService_MembersInjector(sensorReaderProvider, motionProcessorProvider, particleSystemProvider);
  }

  @Override
  public void injectMembers(OverlayService instance) {
    injectSensorReader(instance, sensorReaderProvider.get());
    injectMotionProcessor(instance, motionProcessorProvider.get());
    injectParticleSystem(instance, particleSystemProvider.get());
  }

  @InjectedFieldSignature("com.motionease.overlay.OverlayService.sensorReader")
  public static void injectSensorReader(OverlayService instance, SensorReader sensorReader) {
    instance.sensorReader = sensorReader;
  }

  @InjectedFieldSignature("com.motionease.overlay.OverlayService.motionProcessor")
  public static void injectMotionProcessor(OverlayService instance,
      MotionProcessor motionProcessor) {
    instance.motionProcessor = motionProcessor;
  }

  @InjectedFieldSignature("com.motionease.overlay.OverlayService.particleSystem")
  public static void injectParticleSystem(OverlayService instance, ParticleSystem particleSystem) {
    instance.particleSystem = particleSystem;
  }
}
