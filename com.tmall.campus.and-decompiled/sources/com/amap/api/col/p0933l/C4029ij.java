package com.amap.api.col.p0933l;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p549nr.BaseConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Random;

/* JADX INFO: renamed from: com.amap.api.col.3l.ij */
/* JADX INFO: compiled from: StatisticsManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class C4029ij {

    /* JADX INFO: renamed from: a */
    public static boolean f7416a = false;

    /* JADX INFO: renamed from: b */
    public static int f7417b = 20;

    /* JADX INFO: renamed from: c */
    public static int f7418c = 20;

    /* JADX INFO: renamed from: d */
    public static WeakReference<C4023id> f7419d;

    /* JADX INFO: renamed from: e */
    public static int f7420e;

    /* JADX INFO: renamed from: a */
    public static synchronized void m5095a(boolean z, int i) {
        f7416a = z;
        f7420e = Math.max(0, i);
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.ij$a */
    /* JADX INFO: compiled from: StatisticsManager.java */
    public static class a extends AbstractRunnableC4048jb {

        /* JADX INFO: renamed from: a */
        public static int f7421a = 1;

        /* JADX INFO: renamed from: b */
        public static int f7422b = 2;

        /* JADX INFO: renamed from: c */
        public static int f7423c = 3;

        /* JADX INFO: renamed from: d */
        public Context f7424d;

        /* JADX INFO: renamed from: e */
        public C4028ii f7425e;

        /* JADX INFO: renamed from: g */
        public int f7426g;

        /* JADX INFO: renamed from: h */
        public List<C4028ii> f7427h;

        public a(Context context, int i) {
            this.f7424d = context;
            this.f7426g = i;
        }

        public a(Context context, int i, List<C4028ii> list) {
            this(context, i);
            this.f7427h = list;
        }

        public a(Context context, int i, C4028ii c4028ii) {
            this(context, i);
            this.f7425e = c4028ii;
        }

        @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
        public final void runTask() {
            C4028ii c4028ii;
            Throwable th;
            int i = this.f7426g;
            if (i == 1) {
                try {
                    if (this.f7424d != null && this.f7425e != null) {
                        synchronized (C4029ij.class) {
                            try {
                                Context context = this.f7424d;
                                if (context != null && (c4028ii = this.f7425e) != null) {
                                    C4029ij.m5092a(context, c4028ii.m5088a());
                                    return;
                                }
                                return;
                            } finally {
                            }
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    C3987gv.m4789b(th2, "stm", "as");
                    return;
                }
            }
            if (i != 2) {
                if (i == 3) {
                    try {
                        if (this.f7424d == null) {
                            return;
                        }
                        C4023id c4023idM5099a = C4030ik.m5099a(C4029ij.f7419d);
                        C4030ik.m5104a(this.f7424d, c4023idM5099a, C3985gt.f7102h, 1000, 307200, "2");
                        if (c4023idM5099a.f7393g == null) {
                            c4023idM5099a.f7393g = new C4031il(new C4035ip(this.f7424d, new C4032im(new C4036iq(new C4038is()))));
                        }
                        c4023idM5099a.f7394h = BaseConstants.Time.HOUR;
                        if (TextUtils.isEmpty(c4023idM5099a.f7395i)) {
                            c4023idM5099a.f7395i = "cKey";
                        }
                        if (c4023idM5099a.f7392f == null) {
                            Context context2 = this.f7424d;
                            c4023idM5099a.f7392f = new C4042iw(context2, c4023idM5099a.f7394h, c4023idM5099a.f7395i, new C4039it(c4023idM5099a.f7387a, new C4040iu(context2, C4029ij.f7416a, C4029ij.f7418c * 1024, C4029ij.f7417b * 1024, "staticUpdate", C4029ij.f7420e * 1024)));
                        }
                        C4024ie.m5072a(c4023idM5099a);
                        return;
                    } catch (Throwable th3) {
                        C3987gv.m4789b(th3, "stm", "usd");
                        return;
                    }
                }
                return;
            }
            try {
                synchronized (C4029ij.class) {
                    if (this.f7427h != null && this.f7424d != null) {
                        byte[] byteArray = new byte[0];
                        ByteArrayOutputStream byteArrayOutputStream = null;
                        try {
                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                            try {
                                for (C4028ii c4028ii2 : this.f7427h) {
                                    if (c4028ii2 != null) {
                                        byteArrayOutputStream2.write(c4028ii2.m5088a());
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
                                    C3987gv.m4789b(th, "stm", "aStB");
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
                        C4029ij.m5092a(this.f7424d, byteArray);
                    }
                }
            } catch (Throwable th8) {
                C3987gv.m4789b(th8, "stm", "apb");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m5093a(C4028ii c4028ii, Context context) {
        C4047ja.m5149a().m5156a(new a(context, a.f7421a, c4028ii));
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m5094a(List<C4028ii> list, Context context) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    C4047ja.m5149a().m5156a(new a(context, a.f7422b, list));
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized void m5097b(List<C4028ii> list, Context context) {
        try {
            List<C4028ii> listM5000b = C4015hw.m5000b();
            if (listM5000b != null && listM5000b.size() > 0) {
                list.addAll(listM5000b);
            }
        } catch (Throwable unused) {
        }
        m5094a(list, context);
    }

    /* JADX INFO: renamed from: a */
    public static void m5091a(Context context) {
        C4047ja.m5149a().m5156a(new a(context, a.f7423c));
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m5092a(Context context, byte[] bArr) throws IOException {
        C4023id c4023idM5099a = C4030ik.m5099a(f7419d);
        C4030ik.m5104a(context, c4023idM5099a, C3985gt.f7102h, 1000, 307200, "2");
        if (c4023idM5099a.f7391e == null) {
            c4023idM5099a.f7391e = new C4002hj();
        }
        try {
            C4024ie.m5074a(Integer.toString(new Random().nextInt(100)) + Long.toString(System.nanoTime()), bArr, c4023idM5099a);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "stm", "wts");
        }
    }
}
