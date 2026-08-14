package com.amap.api.col.p0933l;

import android.content.Context;
import android.os.Build;
import com.byazt.p549nr.BaseConstants;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.3l.gw */
/* JADX INFO: compiled from: ErrorLogManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class C3988gw {

    /* JADX INFO: renamed from: a */
    public static WeakReference<C4023id> f7121a = null;

    /* JADX INFO: renamed from: b */
    public static boolean f7122b = true;

    /* JADX INFO: renamed from: c */
    public static WeakReference<AbstractC4043ix> f7123c = null;

    /* JADX INFO: renamed from: d */
    public static WeakReference<AbstractC4043ix> f7124d = null;

    /* JADX INFO: renamed from: e */
    public static String[] f7125e = new String[10];

    /* JADX INFO: renamed from: f */
    public static int f7126f = 0;

    /* JADX INFO: renamed from: g */
    public static boolean f7127g = false;

    /* JADX INFO: renamed from: h */
    public static int f7128h;

    /* JADX INFO: renamed from: i */
    public static C3956fr f7129i;

    /* JADX INFO: renamed from: com.amap.api.col.3l.gw$a */
    /* JADX INFO: compiled from: ErrorLogManager.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo4677a(int i);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4804a(C3956fr c3956fr) {
        return c3956fr != null && c3956fr.m4510e();
    }

    /* JADX INFO: renamed from: a */
    public static void m4797a(Context context, C3956fr c3956fr, int i, String str, String str2) {
        String str3;
        String strM5100a = C4030ik.m5100a();
        String strM5101a = C4030ik.m5101a(context, c3956fr);
        C3945fg.m4284a(context);
        String strM5102a = C4030ik.m5102a(strM5101a, strM5100a, i, str, str2);
        if (strM5102a == null || "".equals(strM5102a)) {
            return;
        }
        String strM4468c = C3952fn.m4468c(str2);
        if (i == 1) {
            str3 = C3985gt.f7099b;
        } else if (i == 2) {
            str3 = C3985gt.f7101d;
        } else if (i != 0) {
            return;
        } else {
            str3 = C3985gt.f7100c;
        }
        String str4 = str3;
        C4023id c4023idM5099a = C4030ik.m5099a(f7121a);
        C4030ik.m5104a(context, c4023idM5099a, str4, 1000, 4096000, "1");
        if (c4023idM5099a.f7391e == null) {
            c4023idM5099a.f7391e = new C4003hk(new C4004hl(new C4006hn(new C4007ho())));
        }
        try {
            C4024ie.m5074a(strM4468c, C3957fs.m4537a(strM5102a.replaceAll("\n", "<br/>")), c4023idM5099a);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4796a(Context context) {
        String strM4794a;
        C3956fr c3956fr;
        List<C3956fr> listM4771a = C3985gt.m4771a();
        if (listM4771a == null || listM4771a.size() == 0 || (strM4794a = m4794a(listM4771a)) == null || "".equals(strM4794a) || (c3956fr = f7129i) == null) {
            return;
        }
        m4797a(context, c3956fr, 2, "ANR", strM4794a);
    }

    /* JADX INFO: renamed from: a */
    public static void m4798a(Context context, C3956fr c3956fr, String str, int i, String str2, String str3) {
        if (str2 == null || "".equals(str2)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("class:");
        sb.append(str2);
        if (str3 != null) {
            sb.append(" method:");
            sb.append(str3);
            sb.append("$<br/>");
        }
        sb.append(str);
        m4797a(context, c3956fr, i, str2, sb.toString());
    }

    /* JADX INFO: renamed from: a */
    public static void m4802a(Context context, Throwable th, int i, String str, String str2) {
        String strM4526a = C3957fs.m4526a(th);
        C3956fr c3956frM4792a = m4792a(strM4526a);
        if (m4804a(c3956frM4792a)) {
            String strReplaceAll = strM4526a.replaceAll("\n", "<br/>");
            String string = th.toString();
            if (string == null || "".equals(string)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            if (str != null) {
                sb.append("class:");
                sb.append(str);
            }
            if (str2 != null) {
                sb.append(" method:");
                sb.append(str2);
                sb.append("$<br/>");
            }
            sb.append(strReplaceAll);
            m4797a(context, c3956frM4792a, i, string, sb.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4803a(C3956fr c3956fr, Context context, String str, String str2) {
        if (!m4804a(c3956fr) || str == null || "".equals(str)) {
            return;
        }
        m4797a(context, c3956fr, 1, str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static void m4799a(final Context context, final C3956fr c3956fr, final String str, final C4023id c4023id, final String str2) {
        try {
            C4047ja.m5149a().m5156a(new AbstractRunnableC4048jb() { // from class: com.amap.api.col.3l.gw.1
                @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
                public final void runTask() {
                    String strM4793a = C3988gw.m4793a(context, c3956fr, str, str2);
                    C4023id c4023id2 = c4023id;
                    if (c4023id2.f7391e == null) {
                        c4023id2.f7391e = new C4003hk(new C4004hl(new C4006hn(new C4007ho())));
                    }
                    try {
                        C4024ie.m5074a(C3952fn.m4468c(strM4793a), C3957fs.m4537a(strM4793a), c4023id);
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m4806b(Context context) {
        C4041iv c4041iv = new C4041iv(f7122b);
        f7122b = false;
        m4801a(context, c4041iv, C3985gt.f7100c);
    }

    /* JADX INFO: renamed from: c */
    public static void m4807c(Context context) {
        WeakReference<AbstractC4043ix> weakReference = f7123c;
        if (weakReference == null || weakReference.get() == null) {
            f7123c = new WeakReference<>(new C4042iw(context, BaseConstants.Time.HOUR, "hKey", new C4044iy(context, false)));
        }
        m4801a(context, f7123c.get(), C3985gt.f7101d);
    }

    /* JADX INFO: renamed from: d */
    public static void m4808d(Context context) {
        WeakReference<AbstractC4043ix> weakReference = f7124d;
        if (weakReference == null || weakReference.get() == null) {
            f7124d = new WeakReference<>(new C4042iw(context, BaseConstants.Time.HOUR, "gKey", new C4044iy(context, false)));
        }
        m4801a(context, f7124d.get(), C3985gt.f7099b);
    }

    /* JADX INFO: renamed from: a */
    public static void m4801a(final Context context, final AbstractC4043ix abstractC4043ix, final String str) {
        C4047ja.m5149a().m5156a(new AbstractRunnableC4048jb() { // from class: com.amap.api.col.3l.gw.2
            @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
            public final void runTask() {
                try {
                    synchronized (C3988gw.class) {
                        try {
                            C4023id c4023idM5099a = C4030ik.m5099a(C3988gw.f7121a);
                            C4030ik.m5104a(context, c4023idM5099a, str, 1000, 4096000, "1");
                            c4023idM5099a.f7392f = abstractC4043ix;
                            if (c4023idM5099a.f7393g == null) {
                                c4023idM5099a.f7393g = new C4034io(new C4033in(context, new C4038is(), new C4004hl(new C4006hn(new C4007ho())), "QImtleSI6IiVzIiwicGxhdGZvcm0iOiJhbmRyb2lkIiwiZGl1IjoiJXMiLCJhZGl1IjoiJXMiLCJwa2ciOiIlcyIsIm1vZGVsIjoiJXMiLCJhcHBuYW1lIjoiJXMiLCJhcHB2ZXJzaW9uIjoiJXMiLCJzeXN2ZXJzaW9uIjoiJXMi", C3945fg.m4293f(context), C3948fj.m4409g(), C3948fj.m4427t(context), C3945fg.m4290c(context), Build.MODEL, C3945fg.m4288b(context), C3945fg.m4291d(context), Build.VERSION.RELEASE));
                            }
                            c4023idM5099a.f7394h = BaseConstants.Time.HOUR;
                            C4024ie.m5072a(c4023idM5099a);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    C3987gv.m4789b(th2, "lg", "pul");
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m4800a(final Context context, final C4023id c4023id, final a aVar) {
        try {
            C4047ja.m5149a().m5156a(new AbstractRunnableC4048jb() { // from class: com.amap.api.col.3l.gw.3
                @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
                public final void runTask() {
                    try {
                        synchronized (C3988gw.class) {
                            try {
                                C4023id c4023id2 = c4023id;
                                if (c4023id2.f7393g == null) {
                                    c4023id2.f7393g = new C4034io(new C4033in(context, new C4038is(), new C4004hl(new C4006hn(new C4007ho())), "QImtleSI6IiVzIiwicGxhdGZvcm0iOiJhbmRyb2lkIiwiZGl1IjoiJXMiLCJhZGl1IjoiJXMiLCJwa2ciOiIlcyIsIm1vZGVsIjoiJXMiLCJhcHBuYW1lIjoiJXMiLCJhcHB2ZXJzaW9uIjoiJXMiLCJzeXN2ZXJzaW9uIjoiJXMi", C3945fg.m4293f(context), C3948fj.m4409g(), C3948fj.m4427t(context), C3945fg.m4290c(context), Build.MODEL, C3945fg.m4288b(context), C3945fg.m4291d(context), Build.VERSION.RELEASE));
                                }
                                int iM5072a = C4024ie.m5072a(c4023id);
                                a aVar2 = aVar;
                                if (aVar2 != null) {
                                    aVar2.mo4677a(iM5072a);
                                }
                            } finally {
                            }
                        }
                    } catch (Throwable th) {
                        C3987gv.m4789b(th, "lg", "pul");
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3956fr m4792a(String str) {
        List<C3956fr> listM4771a = C3985gt.m4771a();
        if (listM4771a == null) {
            listM4771a = new ArrayList();
        }
        if (str != null && !"".equals(str)) {
            for (C3956fr c3956fr : listM4771a) {
                if (C3985gt.m4775a(c3956fr.m4511f(), str)) {
                    return c3956fr;
                }
            }
            if (str.contains("com.amap.api.col")) {
                try {
                    return C3957fs.m4522a();
                } catch (C3944ff e) {
                    e.printStackTrace();
                }
            }
            if (str.contains("com.amap.co") || str.contains("com.amap.opensdk.co") || str.contains("com.amap.location")) {
                try {
                    C3956fr c3956frM4538b = C3957fs.m4538b();
                    c3956frM4538b.m4506a(true);
                    return c3956frM4538b;
                } catch (C3944ff e2) {
                    e2.printStackTrace();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0104 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00b8 -> B:107:0x00fb). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m4794a(List<C3956fr> list) {
        C4010hr c4010hr;
        FileInputStream fileInputStream;
        File file;
        try {
            try {
                file = new File("/data/anr/traces.txt");
            } catch (Throwable th) {
                C3987gv.m4789b(th, "alg", "getA");
            }
        } catch (FileNotFoundException unused) {
            c4010hr = null;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            c4010hr = null;
            fileInputStream = null;
        }
        if (!file.exists()) {
            return null;
        }
        fileInputStream = new FileInputStream(file);
        try {
            if (fileInputStream.available() > 1024000) {
                fileInputStream.skip(r3 - 1024000);
            }
            c4010hr = new C4010hr(fileInputStream, C4009hq.f7202b);
            boolean z = false;
            while (true) {
                try {
                    String strTrim = c4010hr.m4961a().trim();
                    if (strTrim.contains("pid")) {
                        while (!strTrim.startsWith("\"main\"")) {
                            strTrim = c4010hr.m4961a();
                        }
                        z = true;
                    }
                    if (!strTrim.equals("") || !z) {
                        if (z) {
                            try {
                                if (f7126f > 9) {
                                    f7126f = 0;
                                }
                                String[] strArr = f7125e;
                                int i = f7126f;
                                strArr[i] = strTrim;
                                f7126f = i + 1;
                            } catch (Throwable th3) {
                                C3987gv.m4789b(th3, "alg", "aDa");
                            }
                            int i2 = f7128h;
                            if (i2 == 5) {
                                break;
                            }
                            if (f7127g) {
                                f7128h = i2 + 1;
                            } else {
                                Iterator<C3956fr> it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        C3956fr next = it.next();
                                        boolean zM4777b = C3985gt.m4777b(next.m4511f(), strTrim);
                                        f7127g = zM4777b;
                                        if (zM4777b) {
                                            f7129i = next;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (EOFException unused2) {
                } catch (FileNotFoundException unused3) {
                } catch (Throwable th4) {
                    th = th4;
                    try {
                        C3987gv.m4789b(th, "alg", "getA");
                        if (c4010hr != null) {
                            try {
                                c4010hr.close();
                            } catch (Throwable th5) {
                                C3987gv.m4789b(th5, "alg", "getA");
                            }
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        if (f7127g) {
                        }
                    } finally {
                    }
                }
            }
            try {
                c4010hr.close();
            } catch (Throwable th6) {
                C3987gv.m4789b(th6, "alg", "getA");
            }
            fileInputStream.close();
            break;
        } catch (FileNotFoundException unused4) {
            c4010hr = null;
        } catch (Throwable th7) {
            th = th7;
            c4010hr = null;
        }
        if (f7127g) {
            return m4805b();
        }
        return null;
        if (c4010hr != null) {
            try {
                c4010hr.close();
            } catch (Throwable th8) {
                C3987gv.m4789b(th8, "alg", "getA");
            }
        }
        if (fileInputStream != null) {
            fileInputStream.close();
        }
        if (f7127g) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m4805b() {
        StringBuilder sb = new StringBuilder();
        try {
            for (int i = f7126f; i < 10 && i <= 9; i++) {
                sb.append(f7125e[i]);
            }
            for (int i2 = 0; i2 < f7126f; i2++) {
                sb.append(f7125e[i2]);
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "alg", "gLI");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m4793a(Context context, C3956fr c3956fr, String str, String str2) {
        String strM5100a = C4030ik.m5100a();
        String strM5101a = C4030ik.m5101a(context, c3956fr);
        C3945fg.m4284a(context);
        return C4030ik.m5103a(strM5101a, strM5100a, str, str2);
    }
}
