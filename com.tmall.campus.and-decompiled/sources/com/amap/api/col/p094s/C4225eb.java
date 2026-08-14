package com.amap.api.col.p094s;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p549nr.BaseConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Random;

/* JADX INFO: renamed from: com.amap.api.col.s.eb */
/* JADX INFO: compiled from: StatisticsManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class C4225eb {

    /* JADX INFO: renamed from: a */
    public static boolean f8905a = false;

    /* JADX INFO: renamed from: b */
    public static int f8906b = 20;

    /* JADX INFO: renamed from: c */
    public static int f8907c = 20;

    /* JADX INFO: renamed from: d */
    public static WeakReference<C4220dw> f8908d;

    /* JADX INFO: renamed from: e */
    public static int f8909e;

    /* JADX INFO: renamed from: com.amap.api.col.s.eb$a */
    /* JADX INFO: compiled from: StatisticsManager.java */
    public static class a extends AbstractRunnableC4243et {

        /* JADX INFO: renamed from: a */
        public static int f8910a = 1;

        /* JADX INFO: renamed from: b */
        public static int f8911b = 2;

        /* JADX INFO: renamed from: c */
        public static int f8912c = 3;

        /* JADX INFO: renamed from: d */
        public Context f8913d;

        /* JADX INFO: renamed from: f */
        public C4224ea f8914f;

        /* JADX INFO: renamed from: g */
        public int f8915g;

        /* JADX INFO: renamed from: h */
        public List<C4224ea> f8916h;

        public a(Context context, int i) {
            this.f8913d = context;
            this.f8915g = i;
        }

        public a(Context context, int i, List<C4224ea> list) {
            this(context, i);
            this.f8916h = list;
        }

        public a(Context context, int i, C4224ea c4224ea) {
            this(context, i);
            this.f8914f = c4224ea;
        }

        @Override // com.amap.api.col.p094s.AbstractRunnableC4243et
        /* JADX INFO: renamed from: a */
        public final void mo5975a() {
            C4224ea c4224ea;
            Throwable th;
            int i = this.f8915g;
            if (i == 1) {
                try {
                    if (this.f8913d != null && this.f8914f != null) {
                        synchronized (C4225eb.class) {
                            try {
                                Context context = this.f8913d;
                                if (context != null && (c4224ea = this.f8914f) != null) {
                                    C4225eb.m6536a(context, c4224ea.m6532a());
                                    return;
                                }
                                return;
                            } finally {
                            }
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    C4198da.m6321c(th2, "stm", "as");
                    return;
                }
            }
            if (i != 2) {
                if (i == 3) {
                    try {
                        if (this.f8913d == null) {
                            return;
                        }
                        C4220dw c4220dwM6541a = C4226ec.m6541a(C4225eb.f8908d);
                        C4226ec.m6545a(this.f8913d, c4220dwM6541a, C4195cy.f8675h, 1000, 307200, "2");
                        if (c4220dwM6541a.f8886g == null) {
                            c4220dwM6541a.f8886g = new C4227ed(new C4231eh(this.f8913d, new C4228ee(new C4232ei(new C4234ek()))));
                        }
                        c4220dwM6541a.f8887h = BaseConstants.Time.HOUR;
                        if (TextUtils.isEmpty(c4220dwM6541a.f8888i)) {
                            c4220dwM6541a.f8888i = "cKey";
                        }
                        if (c4220dwM6541a.f8885f == null) {
                            Context context2 = this.f8913d;
                            c4220dwM6541a.f8885f = new C4238eo(context2, c4220dwM6541a.f8887h, c4220dwM6541a.f8888i, new C4235el(c4220dwM6541a.f8880a, new C4236em(context2, C4225eb.f8905a, C4225eb.f8907c * 1024, C4225eb.f8906b * 1024, "staticUpdate", C4225eb.f8909e * 1024)));
                        }
                        C4221dx.m6522a(c4220dwM6541a);
                        return;
                    } catch (Throwable th3) {
                        C4198da.m6321c(th3, "stm", "usd");
                        return;
                    }
                }
                return;
            }
            try {
                synchronized (C4225eb.class) {
                    if (this.f8916h != null && this.f8913d != null) {
                        byte[] byteArray = new byte[0];
                        ByteArrayOutputStream byteArrayOutputStream = null;
                        try {
                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                            try {
                                for (C4224ea c4224ea2 : this.f8916h) {
                                    if (c4224ea2 != null) {
                                        byteArrayOutputStream2.write(c4224ea2.m6532a());
                                    }
                                }
                                byteArray = byteArrayOutputStream2.toByteArray();
                                try {
                                    byteArrayOutputStream2.close();
                                } catch (Throwable th4) {
                                    th = th4;
                                    th.printStackTrace();
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                byteArrayOutputStream = byteArrayOutputStream2;
                                try {
                                    C4198da.m6321c(th, "stm", "aStB");
                                    if (byteArrayOutputStream != null) {
                                        try {
                                            byteArrayOutputStream.close();
                                        } catch (Throwable th6) {
                                            th = th6;
                                            th.printStackTrace();
                                        }
                                    }
                                } finally {
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                        }
                        C4225eb.m6536a(this.f8913d, byteArray);
                    }
                }
            } catch (Throwable th8) {
                C4198da.m6321c(th8, "stm", "apb");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m6537a(C4224ea c4224ea, Context context) {
        C4242es.m6581a().m6585b(new a(context, a.f8910a, c4224ea));
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m6538a(List<C4224ea> list, Context context) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    C4242es.m6581a().m6585b(new a(context, a.f8911b, list));
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6535a(Context context) {
        C4242es.m6581a().m6585b(new a(context, a.f8912c));
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m6536a(Context context, byte[] bArr) throws IOException {
        C4220dw c4220dwM6541a = C4226ec.m6541a(f8908d);
        C4226ec.m6545a(context, c4220dwM6541a, C4195cy.f8675h, 1000, 307200, "2");
        if (c4220dwM6541a.f8884e == null) {
            c4220dwM6541a.f8884e = new C4202de();
        }
        try {
            C4221dx.m6524a(Integer.toString(new Random().nextInt(100)) + Long.toString(System.nanoTime()), bArr, c4220dwM6541a);
        } catch (Throwable th) {
            C4198da.m6321c(th, "stm", "wts");
        }
    }
}
