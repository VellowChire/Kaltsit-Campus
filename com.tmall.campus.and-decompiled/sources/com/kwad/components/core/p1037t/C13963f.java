package com.kwad.components.core.p1037t;

import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.kwad.components.core.t.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13963f {
    /* JADX INFO: renamed from: bl */
    public static boolean m64696bl(@Nullable String str) {
        if (str == null) {
            return false;
        }
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            if (m64695a(stackTraceElement).equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static String m64695a(StackTraceElement stackTraceElement) {
        return stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
    }
}
