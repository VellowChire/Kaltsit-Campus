package com.kwad.sdk.utils;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.utils.ar */
/* JADX INFO: loaded from: classes5.dex */
public final class C15563ar {
    public static void checkUiThread() {
        SystemUtil.checkUiThread();
    }

    /* JADX INFO: renamed from: Z */
    public static boolean m71002Z(@Nullable List<?> list) {
        return (list == null || list.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: R */
    public static boolean m71001R(@Nullable List<?> list) {
        return list == null || list.isEmpty();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m71003a(@Nullable Object obj, @Nullable Object obj2) {
        return obj != null && obj.equals(obj2);
    }
}
