package com.looksmaxxing.config;

public class RagdollConfig {
    
    // Physics parameters
    public static final float GRAVITY = 0.98f;
    public static final float AIR_RESISTANCE = 0.99f;
    public static final float FRICTION = 0.8f;
    
    // Impact parameters
    public static final float DAMAGE_TO_FORCE = 0.15f; // Multiplier for damage → physics force
    public static final float KNOCKBACK_MULTIPLIER = 2.0f;
    public static final float FALL_DAMAGE_MULTIPLIER = 0.5f;
    
    // Ragdoll behavior
    public static final float MAX_RAGDOLL_TIME = 20f; // ticks before recovery
    public static final float RAGDOLL_RECOVERY_RATE = 0.95f; // How fast to recover (0-1, lower = faster)
    
    // Performance
    public static final int MAX_ACTIVE_RAGDOLLS = 12;
    public static final int RAGDOLL_LIFETIME = 600; // ticks before removal
    
    // Animation blending
    public static final boolean BLEND_HEAD_ROTATION = true;
    public static final boolean BLEND_ARM_ROTATION = true;
    public static final boolean BLEND_LEG_ROTATION = true;
    public static final boolean BLEND_BODY_TILT = true;
    
    // Debug
    public static final boolean DEBUG_PHYSICS = false;
    public static final boolean DEBUG_RAGDOLLS = false;
}
