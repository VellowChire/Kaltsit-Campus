package com.byazt.aju;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p378fv.C7898l;
import com.byazt.p505ln.C8821mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.aju.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 714, 63})
public class C6995a {

    /* JADX INFO: renamed from: a */
    public static Context f28402a = null;

    /* JADX INFO: renamed from: dt */
    public static boolean f28403dt = false;

    /* JADX INFO: renamed from: i */
    public static C7898l f28404i = null;

    /* JADX INFO: renamed from: t */
    public static String f28405t = null;

    /* JADX INFO: renamed from: vf */
    public static boolean f28406vf = false;

    /* JADX INFO: renamed from: w */
    public static int f28407w = 1;

    public static Context getContext() {
        return f28402a;
    }

    /* JADX INFO: renamed from: vf */
    public static String m26879vf() {
        if (TextUtils.isEmpty(f28405t)) {
            try {
                File file = new File(C8821mj.m41059vf(getContext(), false, null), "ttad_dir");
                if (!file.exists()) {
                    file.mkdirs();
                }
                f28405t = file.getAbsolutePath();
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        return f28405t;
    }

    /* JADX INFO: renamed from: vf */
    public static void m26880vf(Context context, String str) {
        f28402a = context.getApplicationContext();
        f28405t = str;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m26875a() {
        return f28403dt;
    }

    /* JADX INFO: renamed from: vf */
    public static void m26882vf(boolean z) {
        f28403dt = z;
    }

    /* JADX INFO: renamed from: t */
    public static C7898l m26878t() {
        if (f28404i == null) {
            C7898l.vf vfVar = new C7898l.vf("v_config");
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            f28404i = vfVar.m34938vf(10000L, timeUnit).m34936a(10000L, timeUnit).m34937t(10000L, timeUnit).m34944vf();
        }
        return f28404i;
    }

    /* JADX INFO: renamed from: vf */
    public static void m26881vf(C7898l c7898l) {
        f28404i = c7898l;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m26876dt() {
        return f28406vf;
    }

    /* JADX INFO: renamed from: i */
    public static int m26877i() {
        return f28407w;
    }
}
