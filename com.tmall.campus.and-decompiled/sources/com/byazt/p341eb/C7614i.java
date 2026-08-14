package com.byazt.p341eb;

import android.content.Context;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.eb.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 462, 73})
public class C7614i {

    /* JADX INFO: renamed from: vf */
    public static String f32451vf = "com.bytedance.openadsdk";

    /* JADX INFO: renamed from: a */
    public static String f32450a = "content://" + f32451vf + ".TTMultiProvider";

    static {
        m32977vf();
    }

    /* JADX INFO: renamed from: vf */
    public static void m32977vf() {
        Context context = C7612a.getContext();
        if (context != null) {
            f32451vf = context.getPackageName();
            f32450a = "content://" + f32451vf + ".TTMultiProvider";
        }
    }
}
