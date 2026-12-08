package com.abach42.designpatterns.structural.bridge.geom;

public record Rectangle3D(Point3D topLeft, double width, double height) implements Shape3D {

}
