package com.amap.api.col.p094s;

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

/* JADX INFO: renamed from: com.amap.api.col.s.db */
/* JADX INFO: compiled from: ErrorLogManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class C4199db {

    /* JADX INFO: renamed from: a */
    public static WeakReference<C4220dw> f8691a = null;

    /* JADX INFO: renamed from: b */
    public static boolean f8692b = true;

    /* JADX INFO: renamed from: c */
    public static WeakReference<AbstractC4239ep> f8693c = null;

    /* JADX INFO: renamed from: d */
    public static WeakReference<AbstractC4239ep> f8694d = null;

    /* JADX INFO: renamed from: e */
    public static String[] f8695e = new String[10];

    /* JADX INFO: renamed from: f */
    public static int f8696f = 0;

    /* JADX INFO: renamed from: g */
    public static boolean f8697g = false;

    /* JADX INFO: renamed from: h */
    public static int f8698h;

    /* JADX INFO: renamed from: i */
    public static C4173cc f8699i;

    /* JADX INFO: renamed from: a */
    public static boolean m6331a(C4173cc c4173cc) {
        return c4173cc != null && c4173cc.m6134f();
    }

    /* JADX INFO: renamed from: a */
    public static void m6327a(Context context, C4173cc c4173cc, int i, String str, String str2) {
        String str3;
        String strM6542a = C4226ec.m6542a();
        String strM6543a = C4226ec.m6543a(context, c4173cc);
        C4161br.m5917a(context);
        String strM6544a = C4226ec.m6544a(strM6543a, strM6542a, i, str, str2);
        if (strM6544a == null || "".equals(strM6544a)) {
            return;
        }
        String strM6094b = C4169bz.m6094b(str2);
        if (i == 1) {
            str3 = C4195cy.f8672b;
        } else if (i == 2) {
            str3 = C4195cy.f8674d;
        } else if (i != 0) {
            return;
        } else {
            str3 = C4195cy.f8673c;
        }
        String str4 = str3;
        C4220dw c4220dwM6541a = C4226ec.m6541a(f8691a);
        C4226ec.m6545a(context, c4220dwM6541a, str4, 1000, 4096000, "1");
        if (c4220dwM6541a.f8884e == null) {
            c4220dwM6541a.f8884e = new C4203df(new C4204dg(new C4206di(new C4207dj())));
        }
        try {
            C4221dx.m6524a(strM6094b, C4174cd.m6162a(strM6544a.replaceAll("\n", "<br/>")), c4220dwM6541a);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6326a(Context context) {
        String strM6324a;
        C4173cc c4173cc;
        List<C4173cc> listM6303a = C4195cy.m6303a();
        if (listM6303a == null || listM6303a.size() == 0 || (strM6324a = m6324a(listM6303a)) == null || "".equals(strM6324a) || (c4173cc = f8699i) == null) {
            return;
        }
        m6327a(context, c4173cc, 2, "ANR", strM6324a);
    }

    /* JADX INFO: renamed from: a */
    public static void m6329a(Context context, Throwable th, int i, String str, String str2) {
        String strM6151a = C4174cd.m6151a(th);
        C4173cc c4173ccM6323a = m6323a(strM6151a);
        if (m6331a(c4173ccM6323a)) {
            String strReplaceAll = strM6151a.replaceAll("\n", "<br/>");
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
            m6327a(context, c4173ccM6323a, i, string, sb.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6330a(C4173cc c4173cc, Context context, String str, String str2) {
        if (!m6331a(c4173cc) || str == null || "".equals(str)) {
            return;
        }
        m6327a(context, c4173cc, 1, str, str2);
    }

    /* JADX INFO: renamed from: b */
    public static void m6333b(Context context) {
        C4237en c4237en = new C4237en(f8692b);
        f8692b = false;
        m6328a(context, c4237en, C4195cy.f8673c);
    }

    /* JADX INFO: renamed from: c */
    public static void m6334c(Context context) {
        WeakReference<AbstractC4239ep> weakReference = f8693c;
        if (weakReference == null || weakReference.get() == null) {
            f8693c = new WeakReference<>(new C4238eo(context, BaseConstants.Time.HOUR, "hKey", new C4240eq(context)));
        }
        m6328a(context, f8693c.get(), C4195cy.f8674d);
    }

    /* JADX INFO: renamed from: d */
    public static void m6335d(Context context) {
        WeakReference<AbstractC4239ep> weakReference = f8694d;
        if (weakReference == null || weakReference.get() == null) {
            f8694d = new WeakReference<>(new C4238eo(context, BaseConstants.Time.HOUR, "gKey", new C4240eq(context)));
        }
        m6328a(context, f8694d.get(), C4195cy.f8672b);
    }

    /* JADX INFO: renamed from: a */
    public static void m6328a(final Context context, final AbstractC4239ep abstractC4239ep, final String str) {
        C4242es.m6581a().m6585b(new AbstractRunnableC4243et() { // from class: com.amap.api.col.s.db.1
            @Override // com.amap.api.col.p094s.AbstractRunnableC4243et
            /* JADX INFO: renamed from: a */
            public final void mo5975a() {
                try {
                    synchronized (C4199db.class) {
                        try {
                            C4220dw c4220dwM6541a = C4226ec.m6541a(C4199db.f8691a);
                            C4226ec.m6545a(context, c4220dwM6541a, str, 1000, 4096000, "1");
                            c4220dwM6541a.f8885f = abstractC4239ep;
                            if (c4220dwM6541a.f8886g == null) {
                                c4220dwM6541a.f8886g = new C4230eg(new C4229ef(context, new C4234ek(), new C4204dg(new C4206di(new C4207dj())), "QImtleSI6IiVzIiwicGxhdGZvcm0iOiJhbmRyb2lkIiwiZGl1IjoiJXMiLCJhZGl1IjoiJXMiLCJwa2ciOiIlcyIsIm1vZGVsIjoiJXMiLCJhcHBuYW1lIjoiJXMiLCJhcHB2ZXJzaW9uIjoiJXMiLCJzeXN2ZXJzaW9uIjoiJXMi", C4161br.m5925f(context), C4165bv.m6034g(), C4165bv.m6048p(context), C4161br.m5922c(context), Build.MODEL, C4161br.m5920b(context), C4161br.m5923d(context), Build.VERSION.RELEASE));
                            }
                            c4220dwM6541a.f8887h = BaseConstants.Time.HOUR;
                            C4221dx.m6522a(c4220dwM6541a);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    C4198da.m6321c(th2, "lg", "pul");
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static C4173cc m6323a(String str) {
        List<C4173cc> listM6303a = C4195cy.m6303a();
        if (listM6303a == null) {
            listM6303a = new ArrayList();
        }
        if (str != null && !"".equals(str)) {
            for (C4173cc c4173cc : listM6303a) {
                if (C4195cy.m6307a(c4173cc.m6135g(), str)) {
                    return c4173cc;
                }
            }
            if (str.contains("com.amap.api.col")) {
                try {
                    return C4174cd.m6147a();
                } catch (C4160bq e) {
                    e.printStackTrace();
                }
            }
            if (str.contains("com.amap.co") || str.contains("com.amap.opensdk.co") || str.contains("com.amap.location")) {
                try {
                    C4173cc c4173ccM6163b = C4174cd.m6163b();
                    c4173ccM6163b.m6129a();
                    return c4173ccM6163b;
                } catch (C4160bq e2) {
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
    public static String m6324a(List<C4173cc> list) {
        C4210dm c4210dm;
        FileInputStream fileInputStream;
        File file;
        try {
            try {
                file = new File("/data/anr/traces.txt");
            } catch (Throwable th) {
                C4198da.m6321c(th, "alg", "getA");
            }
        } catch (FileNotFoundException unused) {
            c4210dm = null;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            c4210dm = null;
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
            c4210dm = new C4210dm(fileInputStream, C4209dl.f8711b);
            boolean z = false;
            while (true) {
                try {
                    String strTrim = c4210dm.m6410a().trim();
                    if (strTrim.contains("pid")) {
                        while (!strTrim.startsWith("\"main\"")) {
                            strTrim = c4210dm.m6410a();
                        }
                        z = true;
                    }
                    if (!strTrim.equals("") || !z) {
                        if (z) {
                            try {
                                if (f8696f > 9) {
                                    f8696f = 0;
                                }
                                String[] strArr = f8695e;
                                int i = f8696f;
                                strArr[i] = strTrim;
                                f8696f = i + 1;
                            } catch (Throwable th3) {
                                C4198da.m6321c(th3, "alg", "aDa");
                            }
                            int i2 = f8698h;
                            if (i2 == 5) {
                                break;
                            }
                            if (f8697g) {
                                f8698h = i2 + 1;
                            } else {
                                Iterator<C4173cc> it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        C4173cc next = it.next();
                                        boolean zM6309b = C4195cy.m6309b(next.m6135g(), strTrim);
                                        f8697g = zM6309b;
                                        if (zM6309b) {
                                            f8699i = next;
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
                        C4198da.m6321c(th, "alg", "getA");
                        if (c4210dm != null) {
                            try {
                                c4210dm.close();
                            } catch (Throwable th5) {
                                C4198da.m6321c(th5, "alg", "getA");
                            }
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        if (f8697g) {
                        }
                    } finally {
                    }
                }
            }
            try {
                c4210dm.close();
            } catch (Throwable th6) {
                C4198da.m6321c(th6, "alg", "getA");
            }
            fileInputStream.close();
            break;
        } catch (FileNotFoundException unused4) {
            c4210dm = null;
        } catch (Throwable th7) {
            th = th7;
            c4210dm = null;
        }
        if (f8697g) {
            return m6332b();
        }
        return null;
        if (c4210dm != null) {
            try {
                c4210dm.close();
            } catch (Throwable th8) {
                C4198da.m6321c(th8, "alg", "getA");
            }
        }
        if (fileInputStream != null) {
            fileInputStream.close();
        }
        if (f8697g) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m6332b() {
        StringBuilder sb = new StringBuilder();
        try {
            for (int i = f8696f; i < 10 && i <= 9; i++) {
                sb.append(f8695e[i]);
            }
            for (int i2 = 0; i2 < f8696f; i2++) {
                sb.append(f8695e[i2]);
            }
        } catch (Throwable th) {
            C4198da.m6321c(th, "alg", "gLI");
        }
        return sb.toString();
    }
}
