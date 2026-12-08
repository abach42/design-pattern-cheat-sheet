package com.abach42.designpatterns.structural.bridge.geom;

// plain value types, not part of the pattern
public sealed interface Shape3D permits Circle3D, Rectangle3D {

}
