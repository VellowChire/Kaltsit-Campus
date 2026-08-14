package com.byazt.p505ln;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ln.p */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, 751})
public final class C8824p {

    /* JADX INFO: renamed from: a */
    public static Resources f39134a = null;

    /* JADX INFO: renamed from: dt */
    public static boolean f39135dt = false;

    /* JADX INFO: renamed from: t */
    public static boolean f39136t = false;

    /* JADX INFO: renamed from: vf */
    @SuppressLint({"StaticFieldLeak"})
    public static Context f39137vf;

    /* JADX INFO: renamed from: vf */
    public static Resources m41062vf(Context context) {
        Resources resources = f39134a;
        if (resources == null) {
            resources = null;
        }
        Context context2 = f39137vf;
        if (context2 != null) {
            resources = context2.getResources();
        }
        return resources == null ? context.getResources() : resources;
    }
}
