package com.amap.api.col.p094s;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.ca */
/* JADX INFO: compiled from: Privacy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4171ca {

    /* JADX INFO: renamed from: a */
    public static volatile b f8480a = b.Unknow;

    /* JADX INFO: renamed from: b */
    public static volatile d f8481b = d.Unknow;

    /* JADX INFO: renamed from: c */
    public static volatile String f8482c = "";

    /* JADX INFO: renamed from: d */
    public static volatile String f8483d = "";

    /* JADX INFO: renamed from: e */
    public static volatile long f8484e = -1;

    /* JADX INFO: renamed from: f */
    public static volatile a f8485f = a.Unknow;

    /* JADX INFO: renamed from: g */
    public static volatile long f8486g = -1;

    /* JADX INFO: renamed from: h */
    public static volatile String f8487h = "";

    /* JADX INFO: renamed from: i */
    public static volatile String f8488i = "";

    /* JADX INFO: renamed from: j */
    public static volatile long f8489j = 0;

    /* JADX INFO: renamed from: k */
    public static volatile long f8490k = 0;

    /* JADX INFO: renamed from: l */
    public static volatile boolean f8491l = false;

    /* JADX INFO: renamed from: m */
    public static volatile boolean f8492m = true;

    /* JADX INFO: renamed from: com.amap.api.col.s.ca$d */
    /* JADX INFO: compiled from: Privacy.java */
    public enum d {
        Unknow(-1),
        NotShow(0),
        DidShow(1);


        /* JADX INFO: renamed from: d */
        private int f8523d;

        d(int i) {
            this.f8523d = i;
        }

        /* JADX INFO: renamed from: a */
        public final int m6126a() {
            return this.f8523d;
        }

        /* JADX INFO: renamed from: a */
        public static d m6125a(int i) {
            d dVar = NotShow;
            if (i == dVar.m6126a()) {
                return dVar;
            }
            d dVar2 = DidShow;
            return i == dVar2.m6126a() ? dVar2 : Unknow;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.ca$b */
    /* JADX INFO: compiled from: Privacy.java */
    public enum b {
        Unknow(-1),
        NotContain(0),
        DidContain(1);


        /* JADX INFO: renamed from: d */
        private int f8507d;

        b(int i) {
            this.f8507d = i;
        }

        /* JADX INFO: renamed from: a */
        public final int m6123a() {
            return this.f8507d;
        }

        /* JADX INFO: renamed from: a */
        public static b m6122a(int i) {
            b bVar = NotContain;
            if (i == bVar.m6123a()) {
                return bVar;
            }
            b bVar2 = DidContain;
            return i == bVar2.m6123a() ? bVar2 : Unknow;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.ca$a */
    /* JADX INFO: compiled from: Privacy.java */
    public enum a {
        Unknow(-1),
        NotAgree(0),
        DidAgree(1);


        /* JADX INFO: renamed from: d */
        private int f8502d;

        a(int i) {
            this.f8502d = i;
        }

        /* JADX INFO: renamed from: a */
        public final int m6121a() {
            return this.f8502d;
        }

        /* JADX INFO: renamed from: a */
        public static a m6120a(int i) {
            a aVar = NotAgree;
            if (i == aVar.m6121a()) {
                return aVar;
            }
            a aVar2 = DidAgree;
            return i == aVar2.m6121a() ? aVar2 : Unknow;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.ca$c */
    /* JADX INFO: compiled from: Privacy.java */
    public enum c {
        SuccessCode(0),
        ShowUnknowCode(555570),
        ShowNoShowCode(555571),
        InfoUnknowCode(555572),
        InfoNotContainCode(555573),
        AgreeUnknowCode(555574),
        AgreeNotAgreeCode(555575),
        InvaildUserKeyCode(10001),
        IllegalArgument(20001);


        /* JADX INFO: renamed from: j */
        private final int f8518j;

        c(int i) {
            this.f8518j = i;
        }

        /* JADX INFO: renamed from: a */
        public final int m6124a() {
            return this.f8518j;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6108a(Context context, boolean z, boolean z2, C4173cc c4173cc) {
        d dVar;
        b bVar;
        if (z2) {
            dVar = d.DidShow;
        } else {
            dVar = d.NotShow;
        }
        if (z) {
            bVar = b.DidContain;
        } else {
            bVar = b.NotContain;
        }
        m6104a(context, dVar, bVar, c4173cc);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m6104a(Context context, d dVar, b bVar, C4173cc c4173cc) {
        if (context == null || c4173cc == null) {
            return;
        }
        try {
            if (!f8491l) {
                m6117e(context);
                f8491l = true;
            }
            Boolean bool = Boolean.FALSE;
            if (dVar != f8481b) {
                bool = Boolean.TRUE;
                f8481b = dVar;
            }
            if (bVar != f8480a) {
                bool = Boolean.TRUE;
                f8480a = bVar;
            }
            if (bool.booleanValue()) {
                f8482c = c4173cc.m6130b();
                f8483d = c4173cc.m6131c();
                long jCurrentTimeMillis = System.currentTimeMillis();
                f8484e = jCurrentTimeMillis;
                f8489j = jCurrentTimeMillis;
                m6116d(context);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6107a(Context context, boolean z, C4173cc c4173cc) {
        a aVar;
        if (z) {
            aVar = a.DidAgree;
        } else {
            aVar = a.NotAgree;
        }
        m6103a(context, aVar, c4173cc);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m6103a(Context context, a aVar, C4173cc c4173cc) {
        if (context == null || c4173cc == null) {
            return;
        }
        try {
            if (!f8491l) {
                m6117e(context);
                f8491l = true;
            }
            if (aVar != f8485f) {
                f8485f = aVar;
                f8487h = c4173cc.m6130b();
                f8488i = c4173cc.m6131c();
                long jCurrentTimeMillis = System.currentTimeMillis();
                f8486g = jCurrentTimeMillis;
                f8489j = jCurrentTimeMillis;
                m6116d(context);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C4172cb m6099a(final Context context, C4173cc c4173cc) {
        boolean z;
        try {
            if (context == null || c4173cc == null) {
                return new C4172cb(c.IllegalArgument, c4173cc);
            }
            if (!f8491l) {
                m6117e(context);
                f8491l = true;
            }
            C4172cb c4172cb = null;
            if (f8481b != d.DidShow) {
                if (f8481b == d.Unknow) {
                    c4172cb = new C4172cb(c.ShowUnknowCode, c4173cc);
                } else if (f8481b == d.NotShow) {
                    c4172cb = new C4172cb(c.ShowNoShowCode, c4173cc);
                }
                z = false;
            } else {
                z = true;
            }
            if (z && f8480a != b.DidContain) {
                if (f8480a == b.Unknow) {
                    c4172cb = new C4172cb(c.InfoUnknowCode, c4173cc);
                } else if (f8480a == b.NotContain) {
                    c4172cb = new C4172cb(c.InfoNotContainCode, c4173cc);
                }
                z = false;
            }
            if (z && f8485f != a.DidAgree) {
                if (f8485f == a.Unknow) {
                    c4172cb = new C4172cb(c.AgreeUnknowCode, c4173cc);
                } else if (f8485f == a.NotAgree) {
                    c4172cb = new C4172cb(c.AgreeNotAgreeCode, c4173cc);
                }
                z = false;
            }
            if (f8490k != f8489j) {
                final long j = f8489j;
                f8490k = f8489j;
                try {
                    final JSONObject jSONObject = new JSONObject();
                    jSONObject.put("privacyInfo", f8480a.m6123a());
                    jSONObject.put("privacyShow", f8481b.m6126a());
                    jSONObject.put("showTime", f8484e);
                    jSONObject.put("show2SDK", f8482c);
                    jSONObject.put("show2SDKVer", f8483d);
                    jSONObject.put("privacyAgree", f8485f.m6121a());
                    jSONObject.put("agreeTime", f8486g);
                    jSONObject.put("agree2SDK", f8487h);
                    jSONObject.put("agree2SDKVer", f8488i);
                    final boolean z2 = f8492m;
                    C4242es.m6581a().m6585b(new AbstractRunnableC4243et() { // from class: com.amap.api.col.s.ca.2
                        @Override // com.amap.api.col.p094s.AbstractRunnableC4243et
                        /* JADX INFO: renamed from: a */
                        public final void mo5975a() {
                            if (z2) {
                                Iterator it = C4171ca.m6111b(C4171ca.m6118f(context)).iterator();
                                while (it.hasNext()) {
                                    C4171ca.m6105a(context, ((File) it.next()).getName());
                                }
                            }
                            C4171ca.m6116d(context);
                            C4171ca.m6106a(context, jSONObject, j);
                            boolean zM6114b = C4171ca.m6114b(context, jSONObject);
                            if (zM6114b) {
                                C4171ca.m6113b(context, C4171ca.m6110b(j));
                            }
                            if (z2) {
                                C4171ca.m6112b(context);
                            }
                            if (zM6114b) {
                                return;
                            }
                            C4171ca.m6105a(context, C4171ca.m6110b(j));
                        }
                    });
                } catch (Throwable unused) {
                }
            } else if (f8492m) {
                C4242es.m6581a().m6585b(new AbstractRunnableC4243et() { // from class: com.amap.api.col.s.ca.1
                    @Override // com.amap.api.col.p094s.AbstractRunnableC4243et
                    /* JADX INFO: renamed from: a */
                    public final void mo5975a() {
                        Iterator it = C4171ca.m6111b(C4171ca.m6118f(context)).iterator();
                        while (it.hasNext()) {
                            C4171ca.m6105a(context, ((File) it.next()).getName());
                        }
                        C4171ca.m6112b(context);
                    }
                });
            }
            f8492m = false;
            String strM5925f = C4161br.m5925f(context);
            if (strM5925f == null || strM5925f.length() <= 0) {
                c4172cb = new C4172cb(c.InvaildUserKeyCode, c4173cc);
                Log.e(c4173cc.m6130b(), String.format("获取apikey失败：\nerrorCode : %d\n原因：%s", Integer.valueOf(c4172cb.f8524a.m6124a()), c4172cb.f8525b));
            }
            if (z) {
                c4172cb = new C4172cb(c.SuccessCode, c4173cc);
            } else {
                Log.e(c4173cc.m6130b(), String.format("隐私合规校验失败：\nerrorCode : %d\n原因：%s", Integer.valueOf(c4172cb.f8524a.m6124a()), c4172cb.f8525b));
            }
            return c4172cb;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public static synchronized void m6116d(Context context) {
        if (context == null) {
            return;
        }
        if (!f8491l) {
            m6117e(context);
            f8491l = true;
        }
        try {
            C4201dd.m6340a(context, "AMap.privacy.data", "AMap.privacy.data", String.format("%d&%d&%d&%s&%s&%d&%d&%s&%s&%d&%d", Integer.valueOf(f8480a.m6123a()), Integer.valueOf(f8481b.m6126a()), Long.valueOf(f8484e), f8482c, f8483d, Integer.valueOf(f8485f.m6121a()), Long.valueOf(f8486g), f8487h, f8488i, Long.valueOf(f8489j), Long.valueOf(f8490k)));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m6117e(Context context) {
        String strM6339a;
        if (context == null) {
            return;
        }
        try {
            strM6339a = C4201dd.m6339a(context, "AMap.privacy.data", "AMap.privacy.data");
        } catch (Throwable th) {
            th.printStackTrace();
            strM6339a = null;
        }
        if (strM6339a == null) {
            return;
        }
        String[] strArrSplit = strM6339a.split("&");
        if (strArrSplit.length != 11) {
            return;
        }
        try {
            f8480a = b.m6122a(Integer.parseInt(strArrSplit[0]));
            f8481b = d.m6125a(Integer.parseInt(strArrSplit[1]));
            f8484e = Long.parseLong(strArrSplit[2]);
            f8483d = strArrSplit[3];
            f8483d = strArrSplit[4];
            f8485f = a.m6120a(Integer.parseInt(strArrSplit[5]));
            f8486g = Long.parseLong(strArrSplit[6]);
            f8487h = strArrSplit[7];
            f8488i = strArrSplit[8];
            f8489j = Long.parseLong(strArrSplit[9]);
            f8490k = Long.parseLong(strArrSplit[10]);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6114b(Context context, JSONObject jSONObject) {
        try {
            C4200dc c4200dc = new C4200dc();
            c4200dc.f8704b = context;
            c4200dc.f8703a = jSONObject;
            new C4212do();
            C4219dv c4219dvM6415a = C4212do.m6415a(c4200dc);
            if (c4219dvM6415a == null) {
                return false;
            }
            JSONObject jSONObject2 = new JSONObject(C4174cd.m6153a(c4219dvM6415a.f8874a));
            if (jSONObject2.has("status")) {
                return jSONObject2.getInt("status") == 1;
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m6110b(long j) {
        return String.format("%d-%s", Long.valueOf(j), "privacy.data");
    }

    /* JADX INFO: renamed from: f */
    public static String m6118f(Context context) {
        return context.getFilesDir().getAbsolutePath() + "/AMap/Privacy/Upload";
    }

    /* JADX INFO: renamed from: g */
    public static String m6119g(Context context) {
        return context.getFilesDir().getAbsolutePath() + "/AMap/Privacy/Reload";
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList<File> m6111b(String str) {
        ArrayList<File> arrayList = new ArrayList<>();
        if (str != null && str.length() != 0) {
            File file = new File(str);
            if (!file.exists()) {
                return arrayList;
            }
            File[] fileArrListFiles = file.listFiles();
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    arrayList.add(file2);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m6105a(Context context, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            File file = new File(m6118f(context) + "/" + str);
            if (file.exists()) {
                File file2 = new File(m6119g(context) + "/" + str);
                if (!file2.getParentFile().exists()) {
                    file2.getParentFile().mkdirs();
                }
                file.renameTo(file2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m6112b(Context context) {
        try {
            for (File file : m6111b(m6119g(context))) {
                try {
                    String name = file.getName();
                    if (!name.endsWith("-privacy.data")) {
                        file.delete();
                    } else {
                        String[] strArrSplit = name.split("-");
                        if (strArrSplit == null && strArrSplit.length != 2) {
                            file.delete();
                        } else if (Long.parseLong(strArrSplit[0]) <= 0) {
                            file.delete();
                        } else {
                            FileInputStream fileInputStream = new FileInputStream(file);
                            byte[] bArr = new byte[fileInputStream.available()];
                            fileInputStream.read(bArr);
                            if (m6114b(context, new JSONObject(new String(C4201dd.m6352b(context, bArr))))) {
                                file.delete();
                            }
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m6106a(Context context, JSONObject jSONObject, long j) {
        byte[] bArrM6349a;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            bArrM6349a = C4201dd.m6349a(context, jSONObject.toString().getBytes());
            String strM6110b = m6110b(j);
            File file = new File(m6118f(context) + "/" + strM6110b);
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStream.write(bArrM6349a);
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        } catch (Throwable th3) {
            fileOutputStream2 = fileOutputStream;
            th = th3;
            try {
                th.printStackTrace();
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                }
            } catch (Throwable th5) {
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (Throwable th6) {
                        th6.printStackTrace();
                    }
                }
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m6113b(Context context, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            File file = new File(m6118f(context) + "/" + str);
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
