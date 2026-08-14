package org.apache.commons.lang3.concurrent;

import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: classes8.dex */
public class ConcurrentUtils {
    public static Throwable checkedException(Throwable th) {
        Validate.isTrue((th == null || (th instanceof RuntimeException) || (th instanceof Error)) ? false : true, "Not a checked exception: " + th, new Object[0]);
        return th;
    }
}
