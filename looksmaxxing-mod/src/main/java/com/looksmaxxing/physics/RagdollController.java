package com.looksmaxxing.physics;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class RagdollController {
    private static final Map<UUID, EntityRagdoll> activeRagdolls = new HashMap<>();
    private static final int MAX_RAGDOLLS = 12; // Performance limit
    
    public static class EntityRagdoll {
        public LivingEntity entity;
        public PhysicsEngine physics;
        public float lastHealth;
        public int ticksAlive;
        
        public EntityRagdoll(LivingEntity entity) {
            this.entity = entity;
            this.physics = new PhysicsEngine();
            this.lastHealth = entity.getHealth();
            this.ticksAlive = 0;
        }
    }
    
    /**
     * Get or create ragdoll for an entity
     */
    public static EntityRagdoll getRagdoll(LivingEntity entity) {
        UUID uuid = entity.getUuid();
        return activeRagdolls.computeIfAbsent(uuid, k -> new EntityRagdoll(entity));
    }
    
    /**
     * Apply damage impact to entity's ragdoll
     */
    public static void applyDamageImpact(LivingEntity entity, float damageAmount, Vec3d knockback) {
        EntityRagdoll ragdoll = getRagdoll(entity);
        
        // Fall damage: vertical impact
        if (damageAmount > 2.0f) {
            ragdoll.physics.applyFallImpact(damageAmount * 2);
        } else {
            // Regular damage: directional impact
            ragdoll.physics.applyImpactForce(knockback.normalize(), damageAmount);
        }
    }
    
    /**
     * Apply knockback to entity
     */
    public static void applyKnockback(LivingEntity entity, Vec3d direction, float force) {
        EntityRagdoll ragdoll = getRagdoll(entity);
        ragdoll.physics.applyImpactForce(direction, force);
    }
    
    /**
     * Tick all active ragdolls
     */
    public static void tickAllRagdolls() {
        activeRagdolls.values().forEach(ragdoll -> {
            ragdoll.physics.tick();
            ragdoll.ticksAlive++;
            
            // Clean up dead entities or those too far away
            if (!ragdoll.entity.isAlive() || ragdoll.ticksAlive > 600) {
                removeRagdoll(ragdoll.entity);
            }
        });
    }
    
    /**
     * Remove ragdoll when entity dies or despawns
     */
    public static void removeRagdoll(LivingEntity entity) {
        activeRagdolls.remove(entity.getUuid());
    }
    
    /**
     * Get ragdoll blend amount (for animation mixing)
     */
    public static float getRagdollBlend(LivingEntity entity) {
        EntityRagdoll ragdoll = activeRagdolls.get(entity.getUuid());
        return ragdoll != null ? ragdoll.physics.getRagdollBlend() : 0f;
    }
    
    /**
     * Check if entity is actively ragdolling
     */
    public static boolean isRagdolling(LivingEntity entity) {
        EntityRagdoll ragdoll = activeRagdolls.get(entity.getUuid());
        return ragdoll != null && ragdoll.physics.isRagdolling();
    }
    
    /**
     * Get bone position for animation purposes
     */
    public static Vec3d getBonePosition(LivingEntity entity, String boneName) {
        EntityRagdoll ragdoll = activeRagdolls.get(entity.getUuid());
        return ragdoll != null ? ragdoll.physics.getBonePosition(boneName) : new Vec3d(0, 0, 0);
    }
    
    /**
     * Performance management - limit active ragdolls
     */
    public static void pruneIfNeeded() {
        if (activeRagdolls.size() > MAX_RAGDOLLS) {
            // Remove oldest ragdolls first
            activeRagdolls.values().stream()
                .min((a, b) -> Integer.compare(a.ticksAlive, b.ticksAlive))
                .ifPresent(ragdoll -> removeRagdoll(ragdoll.entity));
        }
    }
    
    public static int getActiveRagdollCount() {
        return activeRagdolls.size();
    }
}
