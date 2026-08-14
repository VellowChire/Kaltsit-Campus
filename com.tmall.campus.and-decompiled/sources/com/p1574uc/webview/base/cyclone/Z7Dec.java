package com.p1574uc.webview.base.cyclone;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public class Z7Dec {
    public static int dec(String str, String str2) {
        int i = C23690a.f74078a;
        return i != -1000 ? i : decImpl(str, str2);
    }

    private static native int decImpl(String str, String str2);
}
