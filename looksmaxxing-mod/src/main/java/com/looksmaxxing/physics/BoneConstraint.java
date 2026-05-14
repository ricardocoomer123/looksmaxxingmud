package com.looksmaxxing.physics;

import net.minecraft.util.math.Vec3d;
import java.util.List;

public class BoneConstraint {
    private String bone1Name;
    private String bone2Name;
    private float maxDistance;
    private float restDistance;
    
    public BoneConstraint(String bone1, String bone2, float maxDistance) {
        this.bone1Name = bone1;
        this.bone2Name = bone2;
        this.maxDistance = maxDistance;
        this.restDistance = maxDistance * 0.9f; // Bones naturally want to be slightly apart
    }
    
    /**
     * Solve constraint by adjusting bone positions
     * This keeps connected bones from getting too far apart
     */
    public void solve(List<PhysicsBone> bones) {
        PhysicsBone bone1 = findBone(bones, bone1Name);
        PhysicsBone bone2 = findBone(bones, bone2Name);
        
        if (bone1 == null || bone2 == null) return;
        
        Vec3d delta = bone2.position.subtract(bone1.position);
        float distance = (float) delta.length();
        
        // If bones are too far apart, pull them closer
        if (distance > maxDistance) {
            float correction = (distance - maxDistance) / distance;
            Vec3d offset = delta.multiply(correction * 0.5f);
            
            bone1.position = bone1.position.add(offset);
            bone2.position = bone2.position.subtract(offset);
        }
        
        // Maintain joint flexibility - allow some bend
        if (distance < restDistance * 0.5f) {
            float correction = (restDistance * 0.5f - distance) / (restDistance * 0.5f);
            Vec3d offset = delta.multiply(correction * 0.3f);
            
            bone1.position = bone1.position.subtract(offset);
            bone2.position = bone2.position.add(offset);
        }
    }
    
    private PhysicsBone findBone(List<PhysicsBone> bones, String name) {
        return bones.stream()
            .filter(b -> b.name.equals(name))
            .findFirst()
            .orElse(null);
    }
}
