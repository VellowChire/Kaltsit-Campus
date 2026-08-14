package com.kwad.components.offline.api.core.utils;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class SafeUtils {
    public static boolean isDebugPkg(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }
}
