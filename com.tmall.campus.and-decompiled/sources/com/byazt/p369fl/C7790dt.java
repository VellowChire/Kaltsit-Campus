package com.byazt.p369fl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.byazt.fl.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 705, 71})
public final class C7790dt {

    /* JADX INFO: renamed from: a */
    public static Resources f33269a;

    /* JADX INFO: renamed from: t */
    @SuppressLint({"StaticFieldLeak"})
    public static Context f33270t;

    /* JADX INFO: renamed from: vf */
    public static String f33271vf;

    /* JADX INFO: renamed from: vf */
    private static String m34316vf(Context context) {
        if (f33271vf == null) {
            f33271vf = context.getPackageName();
        }
        return f33271vf;
    }

    /* JADX INFO: renamed from: vf */
    private static int m34315vf(Context context, String str, String str2) {
        if (f33269a == null) {
            f33269a = context.getResources();
        }
        return f33269a.getIdentifier(str, str2, m34316vf(context));
    }

    /* JADX INFO: renamed from: vf */
    public static int m34314vf(Context context, String str) {
        return m34315vf(context, str, AtomString.ATOM_raw);
    }

    /* JADX INFO: renamed from: a */
    public static int m34313a(Context context, String str) {
        return m34315vf(context, str, "drawable");
    }
}
