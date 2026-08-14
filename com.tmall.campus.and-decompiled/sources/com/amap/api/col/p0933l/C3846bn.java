package com.amap.api.col.p0933l;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.3l.bn */
/* JADX INFO: compiled from: OfflineDBOperation.java */
/* JADX INFO: loaded from: classes2.dex */
public class C3846bn {

    /* JADX INFO: renamed from: a */
    public static volatile C3846bn f6072a;

    /* JADX INFO: renamed from: b */
    public static C3997he f6073b;

    /* JADX INFO: renamed from: c */
    public Context f6074c;

    /* JADX INFO: renamed from: a */
    public static C3846bn m3561a(Context context) {
        if (f6072a == null) {
            synchronized (C3846bn.class) {
                try {
                    if (f6072a == null) {
                        f6072a = new C3846bn(context);
                    }
                } finally {
                }
            }
        }
        return f6072a;
    }

    public C3846bn(Context context) {
        this.f6074c = context;
        f6073b = m3564b(context);
    }

    /* JADX INFO: renamed from: b */
    public static C3997he m3564b(Context context) {
        try {
            return new C3997he(context, C3845bm.m3556a());
        } catch (Throwable th) {
            C3987gv.m4789b(th, "OfflineDB", "getDB");
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m3572b() {
        if (f6073b == null) {
            f6073b = m3564b(this.f6074c);
        }
        return f6073b != null;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList<C3841bi> m3566a() {
        ArrayList<C3841bi> arrayList = new ArrayList<>();
        if (!m3572b()) {
            return arrayList;
        }
        Iterator it = f6073b.m4878b("", C3841bi.class).iterator();
        while (it.hasNext()) {
            arrayList.add((C3841bi) it.next());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C3841bi m3565a(String str) {
        if (!m3572b()) {
            return null;
        }
        List listM4878b = f6073b.m4878b(C3844bl.m3546e(str), C3841bi.class);
        if (listM4878b.size() <= 0) {
            return null;
        }
        return (C3841bi) listM4878b.get(0);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m3567a(C3841bi c3841bi) {
        if (m3572b()) {
            f6073b.m4873a(c3841bi, C3844bl.m3547f(c3841bi.m3555h()));
            m3563a(c3841bi.m3552e(), c3841bi.m3538a());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3563a(String str, String str2) {
        if (str2 == null || str2.length() <= 0) {
            return;
        }
        String strM3544a = C3843bk.m3544a(str);
        if (f6073b.m4878b(strM3544a, C3843bk.class).size() > 0) {
            f6073b.m4874a(strM3544a, C3843bk.class);
        }
        String[] strArrSplit = str2.split(";");
        ArrayList arrayList = new ArrayList();
        for (String str3 : strArrSplit) {
            arrayList.add(new C3843bk(str, str3));
        }
        f6073b.m4876a((List) arrayList);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized List<String> m3570b(String str) {
        ArrayList arrayList = new ArrayList();
        if (!m3572b()) {
            return arrayList;
        }
        arrayList.addAll(m3562a((List<C3843bk>) f6073b.m4878b(C3843bk.m3544a(str), C3843bk.class)));
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static List<String> m3562a(List<C3843bk> list) {
        ArrayList arrayList = new ArrayList();
        if (list.size() > 0) {
            Iterator<C3843bk> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().m3545a());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m3573c(String str) {
        if (m3572b()) {
            f6073b.m4874a(C3844bl.m3546e(str), C3844bl.class);
            f6073b.m4874a(C3843bk.m3544a(str), C3843bk.class);
            f6073b.m4874a(C3842bj.m3543a(str), C3842bj.class);
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m3571b(C3841bi c3841bi) {
        if (m3572b()) {
            f6073b.m4874a(C3844bl.m3547f(c3841bi.m3555h()), C3844bl.class);
            f6073b.m4874a(C3843bk.m3544a(c3841bi.m3552e()), C3843bk.class);
            f6073b.m4874a(C3842bj.m3543a(c3841bi.m3552e()), C3842bj.class);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3568a(String str, int i, long j, long j2, long j3) {
        if (m3572b()) {
            m3569a(str, i, j, new long[]{j2, 0, 0, 0, 0}, new long[]{j3, 0, 0, 0, 0});
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m3569a(String str, int i, long j, long[] jArr, long[] jArr2) {
        if (m3572b()) {
            f6073b.m4873a(new C3842bj(str, j, i, jArr[0], jArr2[0]), C3842bj.m3543a(str));
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized String m3574d(String str) {
        if (!m3572b()) {
            return null;
        }
        List listM4878b = f6073b.m4878b(C3844bl.m3547f(str), C3844bl.class);
        return listM4878b.size() > 0 ? ((C3844bl) listM4878b.get(0)).m3550d() : null;
    }
}
