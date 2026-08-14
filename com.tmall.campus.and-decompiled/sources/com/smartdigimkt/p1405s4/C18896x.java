package com.smartdigimkt.p1405s4;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.s4.x */
/* JADX INFO: loaded from: classes6.dex */
public final class C18896x {

    /* JADX INFO: renamed from: d */
    public static final ConcurrentHashMap f68950d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final String f68951a;

    /* JADX INFO: renamed from: b */
    public final String f68952b;

    /* JADX INFO: renamed from: c */
    public boolean f68953c = false;

    public C18896x(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        File filesDir = (applicationContext != null ? applicationContext : context).getFilesDir();
        if (filesDir == null) {
            return;
        }
        this.f68951a = filesDir.getAbsolutePath() + "/tktp/";
        this.f68952b = str;
    }
}
