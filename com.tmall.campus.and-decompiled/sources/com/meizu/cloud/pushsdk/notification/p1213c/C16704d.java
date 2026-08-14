package com.meizu.cloud.pushsdk.notification.p1213c;

import android.content.Context;
import android.content.res.AssetManager;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.notification.c.d */
/* JADX INFO: loaded from: classes5.dex */
public class C16704d {

    /* JADX INFO: renamed from: a */
    public static C16704d f62097a;

    /* JADX INFO: renamed from: b */
    public AssetManager f62098b;

    public C16704d(Context context) {
        m73168b(context);
    }

    /* JADX INFO: renamed from: a */
    public static C16704d m73166a(Context context) {
        if (f62097a == null) {
            f62097a = new C16704d(context);
        }
        return f62097a;
    }

    /* JADX INFO: renamed from: a */
    public int m73167a(Context context, String str, String str2) {
        DebugLogger.m72307i("ResourceReader", "Get resource type " + str2 + TextNode.PADDING_TEXT + str);
        return context.getResources().getIdentifier(str, str2, context.getApplicationInfo().packageName);
    }

    /* JADX INFO: renamed from: b */
    public final void m73168b(Context context) {
        this.f62098b = context.getAssets();
    }
}
