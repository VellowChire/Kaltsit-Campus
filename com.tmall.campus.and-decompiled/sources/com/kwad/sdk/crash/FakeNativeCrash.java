package com.kwad.sdk.crash;

import androidx.annotation.Keep;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class FakeNativeCrash {
    public static final String TAG = "FakeNativeCrash";

    @Keep
    public static native void init(boolean z, int i);

    @Keep
    public static void upload(int i, int i2, String str) {
        C14994c.m68249e(TAG, "upload: signal=" + i + ", code=" + i2 + ", nativeBacktraceStr=" + str);
    }
}
