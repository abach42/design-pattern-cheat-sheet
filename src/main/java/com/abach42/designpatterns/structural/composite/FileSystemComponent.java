package com.abach42.designpatterns.structural.composite;

// "Component": leaves and composites are used the same way
public interface FileSystemComponent {

    int getSizeKb();

    String showDetails(String indent);

    default String showDetails() {
        return showDetails("");
    }
}
