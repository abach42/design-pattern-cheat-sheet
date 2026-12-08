package com.abach42.designpatterns.structural.composite;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CompositeTest {

    private Folder root;

    @BeforeEach
    void setUp() {
        Folder documents = new Folder("documents");
        documents.addComponent(new FileLeaf("file1.txt", 120));
        documents.addComponent(new FileLeaf("file2.txt", 200));

        root = new Folder("root");
        root.addComponent(documents);
        root.addComponent(new FileLeaf("file3.txt", 50));
    }

    @Test
    @DisplayName("a folder adds up the size of everything inside")
    void folderAddsUpSize() {
        assertEquals(370, root.getSizeKb());
    }

    @Test
    @DisplayName("a folder shows the whole tree")
    void folderShowsTree() {
        String expected = """
                Folder: root
                  Folder: documents
                    File: file1.txt (120 KB)
                    File: file2.txt (200 KB)
                  File: file3.txt (50 KB)
                """;

        assertEquals(expected, root.showDetails());
    }
}
