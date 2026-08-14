package com.kwad.sdk.utils;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.sdk.utils.az */
/* JADX INFO: loaded from: classes5.dex */
public final class C15571az {
    /* JADX INFO: renamed from: a */
    private static void m71060a(RuntimeException runtimeException) {
        C14994c.printStackTrace(runtimeException);
    }

    public static <T> T checkNotNull(T t) {
        return (T) m71063g(t, "");
    }

    /* JADX INFO: renamed from: g */
    public static <T> T m71063g(T t, @Nullable String str) {
        if (t == null) {
            m71060a(new NullPointerException("Argument cannot be null " + str));
        }
        return t;
    }

    /* JADX INFO: renamed from: hY */
    public static String m71064hY(String str) {
        return m71061aC(str, "");
    }

    /* JADX INFO: renamed from: aC */
    public static String m71061aC(String str, @Nullable String str2) {
        if (TextUtils.isEmpty(str)) {
            m71060a(new NullPointerException("Argument cannot be null " + str2));
        }
        return str;
    }

    /* JADX INFO: renamed from: d */
    public static void m71062d(Object... objArr) {
        for (int i = 0; i < 2; i++) {
            checkNotNull(objArr[i]);
        }
    }

    public static void checkArgument(boolean z, @Nullable Object obj) {
        if (z) {
            return;
        }
        m71060a(new IllegalArgumentException("Expression cannot be false " + obj));
    }
}
