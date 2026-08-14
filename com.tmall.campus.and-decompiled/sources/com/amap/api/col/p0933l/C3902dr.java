package com.amap.api.col.p0933l;

import android.content.Context;
import android.content.res.AssetManager;
import java.io.File;

/* JADX INFO: renamed from: com.amap.api.col.3l.dr */
/* JADX INFO: compiled from: ResourcesUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3902dr {

    /* JADX INFO: renamed from: a */
    public static boolean f6308a = new File("/system/framework/amap.jar").exists();

    /* JADX INFO: renamed from: a */
    public static AssetManager m3890a(Context context) {
        if (context == null) {
            return null;
        }
        AssetManager assets = context.getAssets();
        if (f6308a) {
            try {
                assets.getClass().getDeclaredMethod("addAssetPath", String.class).invoke(assets, "/system/framework/amap.jar");
            } catch (Throwable th) {
                C3987gv.m4789b(th, "ResourcesUtil", "getSelfAssets");
            }
        }
        return assets;
    }

    /* JADX INFO: renamed from: a */
    public static int m3889a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
