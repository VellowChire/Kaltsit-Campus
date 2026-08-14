package com.ubixnow.ooooo;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: UbixDataContentObserver.java */
/* JADX INFO: loaded from: classes8.dex */
public class oO0o0000 extends ContentObserver {
    public static boolean OooO00o = false;
    public static boolean OooO0O0 = false;
    public static boolean OooO0OO = false;

    public oO0o0000() {
        super(new Handler(Looper.getMainLooper()));
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
    }
}
