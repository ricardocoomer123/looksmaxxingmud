package com.looksmaxxing.client;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import com.looksmaxxing.physics.RagdollController;

public class RagdollAnimationBlender {
    
    /**
     * Calculate animation blend between normal and ragdoll
     * Returns 0 = full normal animation, 1 = full ragdoll
     */
    public static float getAnimationBlend(LivingEntity entity) {
        return RagdollController.getRagdollBlend(entity);
    }
    
    /**
     * Get head rotation affected by ragdoll physics
     */
    public static float[] getHeadRotation(LivingEntity entity, float blend) {
        if (blend <= 0) return new float[]{0, 0, 0};
        
        // Get physics-based rotation
        float[] physicsRot = RagdollController.getRagdoll(entity).physics.getBoneRotation("head");
        
        // Blend with normal rotation
        float normalYaw = entity.headYaw;
        float normalPitch = entity.getPitch();
        
        float blendedYaw = normalYaw + (physicsRot[1] * blend);
        float blendedPitch = normalPitch + (physicsRot[0] * blend);
        
        return new float[]{blendedPitch, blendedYaw, 0};
    }
    
    /**
     * Get arm rotation affected by ragdoll
     */
    public static float getArmRotation(LivingEntity entity, String arm, float blend) {
        if (blend <= 0) return 0;
        
        String boneName = arm.equals("left") ? "left_elbow" : "right_elbow";
        Vec3d bonePos = RagdollController.getBonePosition(entity, boneName);
        
        // Arm rotation based on bone position
        double rotation = Math.atan2(bonePos.y, Math.sqrt(bonePos.x * bonePos.x + bonePos.z * bonePos.z));
        
        return (float) rotation * blend;
    }
    
    /**
     * Get leg rotation affected by ragdoll
     */
    public static float getLegRotation(LivingEntity entity, String leg, float blend) {
        if (blend <= 0) return 0;
        
        String boneName = leg.equals("left") ? "left_knee" : "right_knee";
        Vec3d bonePos = RagdollController.getBonePosition(entity, boneName);
        
        // Leg bending based on position
        double rotation = Math.atan2(-bonePos.y, bonePos.x * 0.5f);
        
        return (float) rotation * blend;
    }
    
    /**
     * Get body tilt/sway from ragdoll effects
     */
    public static float getBodyTilt(LivingEntity entity, float blend) {
        if (blend <= 0) return 0;
        
        Vec3d torsoPos = RagdollController.getBonePosition(entity, "torso");
        
        // Calculate body tilt from torso position
        double tilt = Math.atan2(torsoPos.x, torsoPos.y);
        
        return (float) tilt * blend * 0.5f;
    }
    
    /**
     * Check if entity is in ragdoll state (for animation blocking)
     */
    public static boolean isRagdolling(LivingEntity entity) {
        return RagdollController.isRagdolling(entity);
    }
}
