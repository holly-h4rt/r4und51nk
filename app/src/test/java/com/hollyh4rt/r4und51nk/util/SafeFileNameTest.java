package com.hollyh4rt.r4und51nk.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class SafeFileNameTest {
    @Test
    public void stripsDirectoryComponents() {
        assertEquals("file.txt", SafeFileName.from("../../file.txt"));
        assertEquals("file.txt", SafeFileName.from("/sdcard/file.txt"));
    }

    @Test
    public void rejectsTraversalAndInvalidNames() {
        assertNull(SafeFileName.from(null));
        assertNull(SafeFileName.from(""));
        assertNull(SafeFileName.from("."));
        assertNull(SafeFileName.from(".."));
        assertNull(SafeFileName.from("..\\file.txt"));
        assertNull(SafeFileName.from("bad" + '\0' + "name"));
    }

    @Test
    public void keepsNormalNames() {
        assertEquals("file.txt", SafeFileName.from("file.txt"));
        assertEquals("file name.txt", SafeFileName.from("file name.txt"));
    }
}
