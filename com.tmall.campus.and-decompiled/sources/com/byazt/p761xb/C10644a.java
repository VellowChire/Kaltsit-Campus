package com.byazt.p761xb;

import android.content.Context;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.byazt.xb.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 162, 63})
public class C10644a {
    /* JADX INFO: renamed from: vf */
    public static int m51908vf(Context context, String str) {
        try {
            return context.getResources().getIdentifier(str, "drawable", context.getPackageName());
        } catch (Exception e) {
            C7565w.m32366vf(e);
            return 0;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static int m51909vf(Context context, String str, String str2) {
        try {
            return context.getResources().getIdentifier(str, "drawable", str2);
        } catch (Exception e) {
            C7565w.m32366vf(e);
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m51905a(Context context, String str) {
        try {
            return context.getResources().getIdentifier(str, "style", "android");
        } catch (Exception e) {
            C7565w.m32366vf(e);
            return 0;
        }
    }

    /* JADX INFO: renamed from: t */
    public static int m51907t(Context context, String str) {
        try {
            return context.getResources().getIdentifier(str, "id", context.getPackageName());
        } catch (Exception e) {
            C7565w.m32366vf(e);
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m51906a(Context context, String str, String str2) {
        try {
            return context.getResources().getIdentifier(str, AtomString.ATOM_EXT_attr, str2);
        } catch (Exception e) {
            C7565w.m32366vf(e);
            return 0;
        }
    }
}
