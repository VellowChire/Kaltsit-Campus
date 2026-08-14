package com.ali.user.open.core.util;

/* JADX INFO: loaded from: classes2.dex */
public class Validate {
    public static void notNull(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw new NullPointerException("Argument '" + str + "' cannot be null");
    }
}
