package com.hollyh4rt.r4und51nk.util;

import java.io.File;

public final class SafeFileName {
    private SafeFileName() {}

    public static String from(String name) {
        if (name == null) {
            return null;
        }
        String base = new File(name).getName();
        if (base.isEmpty() || ".".equals(base) || "..".equals(base)
                || base.indexOf('\0') >= 0 || base.indexOf('\\') >= 0) {
            return null;
        }
        return base;
    }
}
