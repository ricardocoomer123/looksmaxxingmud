package com.looksmaxxing.physics;

import net.minecraft.util.math.Vec3d;

public class PhysicsBone {
    public String name;
    public Vec3d position;
    public Vec3d velocity;
    public Vec3d oldPosition;
    public float radius; // For collision
    public float mass;
    
    public PhysicsBone(String name, Vec3d initialPos, float radius, float mass) {
        this.name = name;
        this.position = initialPos;
        this.velocity = new Vec3d(0, 0, 0);
        this.oldPosition = initialPos;
        this.radius = radius;
        this.mass = mass;
    }
    
    public void update() {
        // Verlet integration for physics
        Vec3d displacement = position.subtract(oldPosition);
        oldPosition = position;
        position = position.add(displacement);
    }
    
    public void applyForce(Vec3d force) {
        Vec3d acceleration = force.multiply(1.0 / mass);
        velocity = velocity.add(acceleration);
    }
}
