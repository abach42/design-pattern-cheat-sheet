package com.abach42.designpatterns.structural.composite;

// "Leaf"
public class FileLeaf implements FileSystemComponent {

    private final String name;
    private final int sizeKb;

    public FileLeaf(String name, int sizeKb) {
        this.name = name;
        this.sizeKb = sizeKb;
    }

    @Override
    public int getSizeKb() {
        return sizeKb;
    }

    @Override
    public String showDetails(String indent) {
        return indent + "File: " + name + " (" + sizeKb + " KB)\n";
    }
}
