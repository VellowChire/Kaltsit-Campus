package com.kwad.sdk.api.loader;

import android.os.Process;

/* JADX INFO: renamed from: com.kwad.sdk.api.loader.ac */
/* JADX INFO: loaded from: classes5.dex */
final class C14411ac {
    public static boolean is64Bit() {
        return Process.is64Bit();
    }

    /* JADX INFO: renamed from: Ex */
    public static String m66443Ex() {
        return is64Bit() ? "arm64-v8a" : "armeabi-v7a";
    }
}
