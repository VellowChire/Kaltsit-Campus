package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.amap.api.col.s.dz */
/* JADX INFO: compiled from: OfflineLocManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class C4222dz {

    /* JADX INFO: renamed from: a */
    public static int f8889a = 1000;

    /* JADX INFO: renamed from: b */
    public static boolean f8890b = false;

    /* JADX INFO: renamed from: c */
    public static int f8891c = 20;

    /* JADX INFO: renamed from: d */
    public static int f8892d = 0;

    /* JADX INFO: renamed from: e */
    public static WeakReference<C4220dw> f8893e = null;

    /* JADX INFO: renamed from: f */
    public static int f8894f = 10;

    /* JADX INFO: renamed from: com.amap.api.col.s.dz$a */
    /* JADX INFO: compiled from: OfflineLocManager.java */
    public static class a extends AbstractRunnableC4243et {

        /* JADX INFO: renamed from: a */
        public int f8895a = 2;

        /* JADX INFO: renamed from: b */
        public Context f8896b;

        public a(Context context) {
            this.f8896b = context;
        }

        @Override // com.amap.api.col.p094s.AbstractRunnableC4243et
        /* JADX INFO: renamed from: a */
        public final void mo5975a() {
            int i = this.f8895a;
            if (i == 1) {
                try {
                    synchronized (C4222dz.class) {
                        try {
                            Long.toString(System.currentTimeMillis());
                            C4220dw c4220dwM6541a = C4226ec.m6541a(C4222dz.f8893e);
                            C4226ec.m6545a(this.f8896b, c4220dwM6541a, C4195cy.f8676i, C4222dz.f8889a, 2097152, "6");
                            if (c4220dwM6541a.f8884e == null) {
                                c4220dwM6541a.f8884e = new C4204dg(new C4206di(new C4207dj(new C4206di())));
                            }
                            throw null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    C4198da.m6321c(th2, "ofm", "aple");
                    return;
                }
            }
            if (i == 2) {
                try {
                    C4220dw c4220dwM6541a2 = C4226ec.m6541a(C4222dz.f8893e);
                    C4226ec.m6545a(this.f8896b, c4220dwM6541a2, C4195cy.f8676i, C4222dz.f8889a, 2097152, "6");
                    c4220dwM6541a2.f8887h = 14400000;
                    if (c4220dwM6541a2.f8886g == null) {
                        c4220dwM6541a2.f8886g = new C4230eg(new C4229ef(this.f8896b, new C4234ek(), new C4204dg(new C4206di(new C4207dj())), new String(C4183cm.m6236a(10)), C4161br.m5925f(this.f8896b), C4165bv.m6034g(), C4165bv.m6029d(), C4165bv.m6037h(this.f8896b), C4165bv.m6016a(), Build.MANUFACTURER, Build.DEVICE, C4165bv.m6050r(this.f8896b), C4161br.m5922c(this.f8896b), Build.MODEL, C4161br.m5923d(this.f8896b), C4161br.m5920b(this.f8896b), C4165bv.m6035g(this.f8896b), C4165bv.m6017a(this.f8896b), String.valueOf(Build.VERSION.SDK_INT), C4179ci.m6221a(this.f8896b).m6226a()));
                    }
                    if (TextUtils.isEmpty(c4220dwM6541a2.f8888i)) {
                        c4220dwM6541a2.f8888i = "fKey";
                    }
                    Context context = this.f8896b;
                    c4220dwM6541a2.f8885f = new C4238eo(context, c4220dwM6541a2.f8887h, c4220dwM6541a2.f8888i, new C4236em(context, C4222dz.f8890b, C4222dz.f8894f * 1024, C4222dz.f8891c * 1024, "offLocKey", C4222dz.f8892d * 1024));
                    C4221dx.m6522a(c4220dwM6541a2);
                } catch (Throwable th3) {
                    C4198da.m6321c(th3, "ofm", "uold");
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6528a(Context context) {
        C4242es.m6581a().m6585b(new a(context));
    }
}
