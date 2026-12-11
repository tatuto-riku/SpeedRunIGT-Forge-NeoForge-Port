package com.redlimerl.speedrunigt.api;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a NeoForge-side {@link SpeedRunIGTApi} implementation for automatic
 * discovery. The annotated class must have a public no-argument constructor.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface SpeedRunIGTEntrypoint {
    /**
     * Provider mod id. This may be omitted when the containing jar declares
     * exactly one mod.
     */
    String modId() default "";
}
