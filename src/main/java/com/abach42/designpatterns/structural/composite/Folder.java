package com.abach42.designpatterns.structural.composite;

import java.util.ArrayList;
import java.util.List;

// "Composite": delegates to its children, whether they are files or folders
public class Folder implements FileSystemComponent {

    private static final String INDENT = "  ";

    private final String name;
    private final List<FileSystemComponent> components = new ArrayList<>();

    public Folder(String name) {
        this.name = name;
    }

    public void addComponent(FileSystemComponent component) {
        components.add(component);
    }

    public void removeComponent(FileSystemComponent component) {
        components.remove(component);
    }

    @Override
    public int getSizeKb() {
        return components.stream()
                .mapToInt(FileSystemComponent::getSizeKb)
                .sum();
    }

    @Override
    public String showDetails(String indent) {
        StringBuilder details = new StringBuilder(indent + "Folder: " + name + "\n");
        String childIndent = indent + INDENT;
        for (FileSystemComponent component : components) {
            String childDetails = component.showDetails(childIndent);
            details.append(childDetails);
        }
        return details.toString();
    }
}
