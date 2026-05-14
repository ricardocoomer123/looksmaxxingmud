package com.looksmaxxing.physics;

import net.minecraft.util.math.Vec3d;
import java.util.*;

public class PhysicsEngine {
    
    private static final float GRAVITY = 0.98f;
    private static final float AIR_RESISTANCE = 0.99f;
    private static final float FRICTION = 0.8f;
    
    private List<PhysicsBone> bones = new ArrayList<>();
    private List<BoneConstraint> constraints = new ArrayList<>();
    private Vec3d gravity = new Vec3d(0, -GRAVITY, 0);
    
    // Ragdoll state
    private float ragdollIntensity = 0f; // 0 = none, 1 = full ragdoll
    private float ragdollRecovery = 0f; // Recovery timer
    private static final float MAX_RAGDOLL_TIME = 20f; // ticks
    
    public PhysicsEngine() {
        initializeHumanoidSkeleton();
    }
    
    /**
     * Initialize humanoid skeleton with bones for head, torso, arms, legs
     */
    private void initializeHumanoidSkeleton() {
        // Torso bones (center of mass)
        addBone("torso", new Vec3d(0, 0.4, 0), 0.8f, 8.0f);
        addBone("chest", new Vec3d(0, 0.6, 0), 0.6f, 6.0f);
        
        // Head
        addBone("head", new Vec3d(0, 1.1, 0), 0.4f, 3.0f);
        
        // Left arm
        addBone("left_shoulder", new Vec3d(-0.4, 0.8, 0), 0.3f, 1.5f);
        addBone("left_elbow", new Vec3d(-0.7, 0.5, 0), 0.25f, 1.0f);
        addBone("left_hand", new Vec3d(-0.9, 0.2, 0), 0.2f, 0.5f);
        
        // Right arm
        addBone("right_shoulder", new Vec3d(0.4, 0.8, 0), 0.3f, 1.5f);
        addBone("right_elbow", new Vec3d(0.7, 0.5, 0), 0.25f, 1.0f);
        addBone("right_hand", new Vec3d(0.9, 0.2, 0), 0.2f, 0.5f);
        
        // Left leg
        addBone("left_hip", new Vec3d(-0.2, 0.2, 0), 0.35f, 2.0f);
        addBone("left_knee", new Vec3d(-0.2, -0.2, 0), 0.3f, 1.5f);
        addBone("left_foot", new Vec3d(-0.2, -0.6, 0), 0.25f, 1.0f);
        
        // Right leg
        addBone("right_hip", new Vec3d(0.2, 0.2, 0), 0.35f, 2.0f);
        addBone("right_knee", new Vec3d(0.2, -0.2, 0), 0.3f, 1.5f);
        addBone("right_foot", new Vec3d(0.2, -0.6, 0), 0.25f, 1.0f);
        
        // Add constraints (joint connections)
        addConstraint("head", "chest", 0.3f);
        
        addConstraint("chest", "torso", 0.2f);
        addConstraint("chest", "left_shoulder", 0.4f);
        addConstraint("chest", "right_shoulder", 0.4f);
        addConstraint("torso", "left_hip", 0.35f);
        addConstraint("torso", "right_hip", 0.35f);
        
        addConstraint("left_shoulder", "left_elbow", 0.4f);
        addConstraint("left_elbow", "left_hand", 0.3f);
        addConstraint("right_shoulder", "right_elbow", 0.4f);
        addConstraint("right_elbow", "right_hand", 0.3f);
        
        addConstraint("left_hip", "left_knee", 0.5f);
        addConstraint("left_knee", "left_foot", 0.4f);
        addConstraint("right_hip", "right_knee", 0.5f);
        addConstraint("right_knee", "right_foot", 0.4f);
    }
    
    public void addBone(String name, Vec3d offset, float radius, float mass) {
        bones.add(new PhysicsBone(name, offset, radius, mass));
    }
    
    public void addConstraint(String bone1, String bone2, float maxDistance) {
        constraints.add(new BoneConstraint(bone1, bone2, maxDistance));
    }
    
    /**
     * Apply impact force to the ragdoll system
     * Used when player takes damage, falls, or gets knocked back
     */
    public void applyImpactForce(Vec3d direction, float force) {
        if (ragdollIntensity >= 1.0f) return; // Already fully ragdolled
        
        // Increase ragdoll intensity based on impact force
        ragdollIntensity = Math.min(1.0f, ragdollIntensity + (force * 0.1f));
        ragdollRecovery = MAX_RAGDOLL_TIME;
        
        // Apply directional force to bones
        for (PhysicsBone bone : bones) {
            Vec3d impulse = direction.multiply(force / bone.mass);
            bone.velocity = bone.velocity.add(impulse);
        }
    }
    
    /**
     * Apply fall damage impact (vertical impact)
     */
    public void applyFallImpact(float fallDistance) {
        float impactForce = Math.min(3.0f, fallDistance * 0.5f);
        applyImpactForce(new Vec3d(0, -1, 0), impactForce);
    }
    
    /**
     * Update physics simulation each tick
     */
    public void tick() {
        if (ragdollIntensity <= 0f) return;
        
        // Apply gravity to all bones
        for (PhysicsBone bone : bones) {
            bone.velocity = bone.velocity.add(gravity);
            bone.velocity = bone.velocity.multiply(AIR_RESISTANCE);
            bone.position = bone.position.add(bone.velocity);
        }
        
        // Solve constraints (keep bones connected)
        for (int i = 0; i < 3; i++) {
            for (BoneConstraint constraint : constraints) {
                constraint.solve(bones);
            }
        }
        
        // Apply friction when on ground
        PhysicsBone torso = getBone("torso");
        if (torso != null && torso.position.y < 0.1f) {
            torso.velocity = torso.velocity.multiply(FRICTION);
        }
        
        // Recovery system - gradually return to normal
        if (ragdollRecovery > 0) {
            ragdollRecovery--;
        } else {
            ragdollIntensity *= 0.95f; // Fade out ragdoll effect
        }
    }
    
    /**
     * Get ragdoll state for animation blending
     * 0 = no ragdoll, 1 = full ragdoll
     */
    public float getRagdollBlend() {
        return ragdollIntensity;
    }
    
    /**
     * Get position of a specific bone
     */
    public Vec3d getBonePosition(String name) {
        PhysicsBone bone = getBone(name);
        return bone != null ? bone.position : new Vec3d(0, 0, 0);
    }
    
    /**
     * Get rotation of a specific bone based on physics
     */
    public float[] getBoneRotation(String name) {
        PhysicsBone bone = getBone(name);
        if (bone == null) return new float[]{0, 0, 0};
        
        // Calculate rotation based on velocity direction
        double yaw = Math.atan2(bone.velocity.x, bone.velocity.z);
        double pitch = Math.atan2(bone.velocity.y, 
            Math.sqrt(bone.velocity.x * bone.velocity.x + bone.velocity.z * bone.velocity.z));
        
        return new float[]{(float) pitch, (float) yaw, 0};
    }
    
    public PhysicsBone getBone(String name) {
        return bones.stream()
            .filter(b -> b.name.equals(name))
            .findFirst()
            .orElse(null);
    }
    
    /**
     * Reset ragdoll to neutral state
     */
    public void resetRagdoll() {
        ragdollIntensity = 0f;
        ragdollRecovery = 0f;
        for (PhysicsBone bone : bones) {
            bone.velocity = new Vec3d(0, 0, 0);
        }
    }
    
    public List<PhysicsBone> getBones() {
        return bones;
    }
    
    public boolean isRagdolling() {
        return ragdollIntensity > 0.1f;
    }
}
