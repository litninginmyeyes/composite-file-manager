package org.example.task13;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FolderTest {

    @Test
    public void testFolderSize() throws ComponentException {
        File file1 = new File(150.0, "document.txt");
        File file2 = new File(200.0, "photo.jpg");
        Folder folder = new Folder("Документы");
        folder.add(file1);
        folder.add(file2);
        assertEquals(350.0, folder.getSize());
    }

    @Test
    public void testNestedFolderSize() throws ComponentException {
        File file1 = new File(100.0, "report.docx");
        Folder inner = new Folder("Рабочие");
        inner.add(file1);

        File file2 = new File(150.0, "photo.jpg");
        Folder outer = new Folder("Документы");
        outer.add(file2);
        outer.add(inner);

        assertEquals(250.0, outer.getSize());
    }

    @Test
    public void testFileAddThrowsException() {
        File file = new File(100.0, "document.txt");
        assertThrows(ComponentException.class, () ->
                file.add(new File(50.0, "other.txt")));
    }

    @Test
    public void testEmptyFolderSize() {
        Folder folder = new Folder("Пустая");
        assertEquals(0.0, folder.getSize());
    }
}