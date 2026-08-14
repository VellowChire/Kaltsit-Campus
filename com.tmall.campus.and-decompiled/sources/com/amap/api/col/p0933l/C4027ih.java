package com.amap.api.col.p0933l;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.amap.api.col.3l.ih */
/* JADX INFO: compiled from: OfflineLocManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class C4027ih {

    /* JADX INFO: renamed from: a */
    public static int f7402a = 1000;

    /* JADX INFO: renamed from: b */
    public static boolean f7403b = false;

    /* JADX INFO: renamed from: c */
    public static int f7404c = 20;

    /* JADX INFO: renamed from: d */
    public static int f7405d = 0;

    /* JADX INFO: renamed from: e */
    public static WeakReference<C4023id> f7406e = null;

    /* JADX INFO: renamed from: f */
    public static int f7407f = 10;

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static synchronized void m5081a(int i, boolean z) {
        f7402a = i;
        f7403b = z;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m5082a(int i, boolean z, int i2, int i3) {
        try {
            f7402a = i;
            f7403b = z;
            if (i2 < 10 || i2 > 100) {
                i2 = 20;
            }
            f7404c = i2;
            if (i2 / 5 > f7407f) {
                f7407f = i2 / 5;
            }
            f7405d = i3;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.ih$a */
    /* JADX INFO: compiled from: OfflineLocManager.java */
    public static class a extends AbstractRunnableC4048jb {

        /* JADX INFO: renamed from: a */
        public int f7408a;

        /* JADX INFO: renamed from: b */
        public Context f7409b;

        /* JADX INFO: renamed from: c */
        public C4026ig f7410c;

        public a(Context context, int i) {
            this.f7409b = context;
            this.f7408a = i;
        }

        public a(Context context, C4026ig c4026ig) {
            this(context, 1);
            this.f7410c = c4026ig;
        }

        @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
        public final void runTask() {
            int i = this.f7408a;
            if (i == 1) {
                try {
                    synchronized (C4027ih.class) {
                        try {
                            String string = Long.toString(System.currentTimeMillis());
                            C4023id c4023idM5099a = C4030ik.m5099a(C4027ih.f7406e);
                            C4030ik.m5104a(this.f7409b, c4023idM5099a, C3985gt.f7103i, C4027ih.f7402a, 2097152, "6");
                            if (c4023idM5099a.f7391e == null) {
                                c4023idM5099a.f7391e = new C4004hl(new C4006hn(new C4007ho(new C4006hn())));
                            }
                            C4024ie.m5074a(string, this.f7410c.m5079a(), c4023idM5099a);
                        } finally {
                        }
                    }
                    return;
                } catch (Throwable th) {
                    C3987gv.m4789b(th, "ofm", "aple");
                    return;
                }
            }
            if (i == 2) {
                try {
                    C4023id c4023idM5099a2 = C4030ik.m5099a(C4027ih.f7406e);
                    C4030ik.m5104a(this.f7409b, c4023idM5099a2, C3985gt.f7103i, C4027ih.f7402a, 2097152, "6");
                    c4023idM5099a2.f7394h = 14400000;
                    if (c4023idM5099a2.f7393g == null) {
                        c4023idM5099a2.f7393g = new C4034io(new C4033in(this.f7409b, new C4038is(), new C4004hl(new C4006hn(new C4007ho())), new String(C3972gg.m4703a(10)), C3945fg.m4293f(this.f7409b), C3948fj.m4409g(), C3948fj.m4404d(), C3948fj.m4411h(this.f7409b), C3948fj.m4390a(), Build.MANUFACTURER, Build.DEVICE, C3948fj.m4430w(this.f7409b), C3945fg.m4290c(this.f7409b), Build.MODEL, C3945fg.m4291d(this.f7409b), C3945fg.m4288b(this.f7409b), C3948fj.m4410g(this.f7409b), C3948fj.m4391a(this.f7409b), String.valueOf(Build.VERSION.SDK_INT), C3962fx.m4598a(this.f7409b).m4603a()));
                    }
                    if (TextUtils.isEmpty(c4023idM5099a2.f7395i)) {
                        c4023idM5099a2.f7395i = "fKey";
                    }
                    Context context = this.f7409b;
                    c4023idM5099a2.f7392f = new C4042iw(context, c4023idM5099a2.f7394h, c4023idM5099a2.f7395i, new C4040iu(context, C4027ih.f7403b, C4027ih.f7407f * 1024, C4027ih.f7404c * 1024, "offLocKey", C4027ih.f7405d * 1024));
                    C4024ie.m5072a(c4023idM5099a2);
                } catch (Throwable th2) {
                    C3987gv.m4789b(th2, "ofm", "uold");
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m5084a(C4026ig c4026ig, Context context) {
        C4047ja.m5149a().m5156a(new a(context, c4026ig));
    }

    /* JADX INFO: renamed from: a */
    public static void m5083a(Context context) {
        C4047ja.m5149a().m5156a(new a(context, 2));
    }
}
