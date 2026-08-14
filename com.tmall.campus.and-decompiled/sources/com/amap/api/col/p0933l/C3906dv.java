package com.amap.api.col.p0933l;

/* JADX INFO: renamed from: com.amap.api.col.3l.dv */
/* JADX INFO: compiled from: ThreadUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public class C3906dv {

    /* JADX INFO: renamed from: b */
    public static volatile C3906dv f6322b;

    /* JADX INFO: renamed from: a */
    public C4047ja f6323a;

    /* JADX INFO: renamed from: a */
    public static C3906dv m3917a() {
        if (f6322b == null) {
            synchronized (C3906dv.class) {
                try {
                    if (f6322b == null) {
                        f6322b = new C3906dv();
                    }
                } finally {
                }
            }
        }
        return f6322b;
    }

    /* JADX INFO: renamed from: b */
    public static void m3918b() {
        if (f6322b != null) {
            try {
                if (f6322b.f6323a != null) {
                    f6322b.f6323a.m5161e();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            f6322b.f6323a = null;
            f6322b = null;
        }
    }

    public C3906dv() {
        this.f6323a = null;
        this.f6323a = C3907dw.m3922a("AMapThreadUtil");
    }

    /* JADX INFO: renamed from: a */
    public final void m3920a(AbstractRunnableC4048jb abstractRunnableC4048jb) {
        try {
            this.f6323a.m5156a(abstractRunnableC4048jb);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m3919b(AbstractRunnableC4048jb abstractRunnableC4048jb) {
        if (abstractRunnableC4048jb != null) {
            try {
                abstractRunnableC4048jb.cancelTask();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
