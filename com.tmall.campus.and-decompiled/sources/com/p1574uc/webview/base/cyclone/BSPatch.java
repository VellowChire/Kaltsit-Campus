package com.p1574uc.webview.base.cyclone;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public class BSPatch {
    public static BSPatchResult patch(String str, String str2, String str3, String str4) {
        return patch(str, null, str2, str3, str4, null);
    }

    public static BSPatchResult patch(String str, String str2, String str3, String str4, String str5, String str6) {
        int i = C23690a.f74078a;
        return i != -1000 ? new BSPatchResult(i) : new BSPatchResult(patchImpl(str, str2, str3, str4, str5, str6));
    }

    private static native int[] patchImpl(String str, String str2, String str3, String str4, String str5, String str6);
}
