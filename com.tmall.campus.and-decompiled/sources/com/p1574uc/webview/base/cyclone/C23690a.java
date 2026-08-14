package com.p1574uc.webview.base.cyclone;

import android.util.Log;

/* JADX INFO: renamed from: com.uc.webview.base.cyclone.a */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23690a {

    /* JADX INFO: renamed from: a */
    public static final int f74078a;

    static {
        int i;
        try {
            System.loadLibrary("cycloneuc");
            e = null;
            i = -1000;
        } catch (NullPointerException e) {
            e = e;
            i = -1004;
        } catch (SecurityException e2) {
            e = e2;
            i = -1002;
        } catch (UnsatisfiedLinkError e3) {
            e = e3;
            i = -1003;
        } catch (Throwable th) {
            e = th;
            i = -1001;
        }
        if (e != null) {
            Log.e("ucbs.cyclone", "load libcycloneuc.so exception: " + e);
        }
        f74078a = i;
    }
}
