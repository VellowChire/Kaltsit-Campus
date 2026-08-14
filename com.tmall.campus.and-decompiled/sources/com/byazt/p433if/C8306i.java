package com.byazt.p433if;

import android.content.Context;
import android.os.Trace;
import com.byazt.p368fk.C7781a;
import com.byazt.p368fk.C7784mj;
import com.byazt.p368fk.C7788y;
import com.byazt.p368fk.InterfaceC7783i;
import com.byazt.p368fk.InterfaceC7787w;
import com.byazt.p545nl.C9151a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;

/* JADX INFO: renamed from: com.byazt.if.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 307, 73})
public class C8306i {

    /* JADX INFO: renamed from: a */
    public static boolean f36580a = false;

    /* JADX INFO: renamed from: dt */
    public static boolean f36581dt = true;

    /* JADX INFO: renamed from: fo */
    public static InterfaceC7783i f36582fo = null;

    /* JADX INFO: renamed from: g */
    public static InterfaceC7787w f36583g = null;

    /* JADX INFO: renamed from: i */
    public static String[] f36584i = null;

    /* JADX INFO: renamed from: l */
    public static volatile C7784mj f36585l = null;

    /* JADX INFO: renamed from: mj */
    public static int f36586mj = 0;

    /* JADX INFO: renamed from: t */
    public static boolean f36587t = true;

    /* JADX INFO: renamed from: vf */
    public static boolean f36588vf = false;

    /* JADX INFO: renamed from: w */
    public static long[] f36589w;

    /* JADX INFO: renamed from: y */
    public static int f36590y;

    /* JADX INFO: renamed from: z */
    public static volatile C7788y f36591z;

    /* JADX INFO: renamed from: vf */
    public static void m37978vf(String str) {
        if (f36580a) {
            int i = f36586mj;
            if (i == 20) {
                f36590y++;
                return;
            }
            f36584i[i] = str;
            f36589w[i] = System.nanoTime();
            Trace.beginSection(str);
            f36586mj++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static float m37975a(String str) {
        int i = f36590y;
        if (i > 0) {
            f36590y = i - 1;
            return 0.0f;
        }
        if (!f36580a) {
            return 0.0f;
        }
        int i2 = f36586mj - 1;
        f36586mj = i2;
        if (i2 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (!str.equals(f36584i[i2])) {
            throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + f36584i[f36586mj] + ".");
        }
        Trace.endSection();
        return (System.nanoTime() - f36589w[f36586mj]) / 1000000.0f;
    }

    /* JADX INFO: renamed from: vf */
    public static C7788y m37977vf(Context context) {
        C7788y c7788y = f36591z;
        if (c7788y == null) {
            synchronized (C7788y.class) {
                try {
                    c7788y = f36591z;
                    if (c7788y == null) {
                        C7784mj c7784mjM37976a = m37976a(context);
                        InterfaceC7787w c7781a = f36583g;
                        if (c7781a == null) {
                            c7781a = new C7781a();
                        }
                        c7788y = new C7788y(c7784mjM37976a, c7781a);
                        f36591z = c7788y;
                    }
                } finally {
                }
            }
        }
        return c7788y;
    }

    /* JADX INFO: renamed from: a */
    public static C7784mj m37976a(Context context) {
        if (!f36587t) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        C7784mj c7784mj = f36585l;
        if (c7784mj == null) {
            synchronized (C7784mj.class) {
                try {
                    c7784mj = f36585l;
                    if (c7784mj == null) {
                        InterfaceC7783i interfaceC7783i = f36582fo;
                        if (interfaceC7783i == null) {
                            interfaceC7783i = new InterfaceC7783i() { // from class: com.byazt.if.i.1
                                @Override // com.byazt.p368fk.InterfaceC7783i
                                /* JADX INFO: renamed from: vf */
                                public File mo34293vf() {
                                    return new File(C9151a.m42943a(applicationContext), "lottie_network_cache");
                                }
                            };
                        }
                        c7784mj = new C7784mj(interfaceC7783i);
                        f36585l = c7784mj;
                    }
                } finally {
                }
            }
        }
        return c7784mj;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m37979vf() {
        return f36581dt;
    }
}
