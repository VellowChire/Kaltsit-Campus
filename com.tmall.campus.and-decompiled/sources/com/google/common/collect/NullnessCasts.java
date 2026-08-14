package com.google.common.collect;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
public final class NullnessCasts {
    public static <T> T uncheckedCastNullableTToT(@CheckForNull T t) {
        return t;
    }

    public static <T> T unsafeNull() {
        return null;
    }
}
