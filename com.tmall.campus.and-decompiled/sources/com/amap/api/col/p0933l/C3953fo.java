package com.amap.api.col.p0933l;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.fo */
/* JADX INFO: compiled from: Privacy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3953fo {

    /* JADX INFO: renamed from: a */
    public static volatile b f6840a = b.Unknow;

    /* JADX INFO: renamed from: b */
    public static volatile d f6841b = d.Unknow;

    /* JADX INFO: renamed from: c */
    public static volatile String f6842c = "";

    /* JADX INFO: renamed from: d */
    public static volatile String f6843d = "";

    /* JADX INFO: renamed from: e */
    public static volatile long f6844e = -1;

    /* JADX INFO: renamed from: f */
    public static volatile a f6845f = a.Unknow;

    /* JADX INFO: renamed from: g */
    public static volatile long f6846g = -1;

    /* JADX INFO: renamed from: h */
    public static volatile String f6847h = "";

    /* JADX INFO: renamed from: i */
    public static volatile String f6848i = "";

    /* JADX INFO: renamed from: j */
    public static volatile long f6849j = 0;

    /* JADX INFO: renamed from: k */
    public static volatile long f6850k = 0;

    /* JADX INFO: renamed from: l */
    public static volatile boolean f6851l = false;

    /* JADX INFO: renamed from: m */
    public static volatile boolean f6852m = true;

    /* JADX INFO: renamed from: com.amap.api.col.3l.fo$d */
    /* JADX INFO: compiled from: Privacy.java */
    public enum d {
        Unknow(-1),
        NotShow(0),
        DidShow(1);


        /* JADX INFO: renamed from: d */
        private int f6883d;

        d(int i) {
            this.f6883d = i;
        }

        /* JADX INFO: renamed from: a */
        public final int m4499a() {
            return this.f6883d;
        }

        /* JADX INFO: renamed from: a */
        public static d m4498a(int i) {
            d dVar = NotShow;
            if (i == dVar.m4499a()) {
                return dVar;
            }
            d dVar2 = DidShow;
            return i == dVar2.m4499a() ? dVar2 : Unknow;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.fo$b */
    /* JADX INFO: compiled from: Privacy.java */
    public enum b {
        Unknow(-1),
        NotContain(0),
        DidContain(1);


        /* JADX INFO: renamed from: d */
        private int f6867d;

        b(int i) {
            this.f6867d = i;
        }

        /* JADX INFO: renamed from: a */
        public final int m4496a() {
            return this.f6867d;
        }

        /* JADX INFO: renamed from: a */
        public static b m4495a(int i) {
            b bVar = NotContain;
            if (i == bVar.m4496a()) {
                return bVar;
            }
            b bVar2 = DidContain;
            return i == bVar2.m4496a() ? bVar2 : Unknow;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.fo$a */
    /* JADX INFO: compiled from: Privacy.java */
    public enum a {
        Unknow(-1),
        NotAgree(0),
        DidAgree(1);


        /* JADX INFO: renamed from: d */
        private int f6862d;

        a(int i) {
            this.f6862d = i;
        }

        /* JADX INFO: renamed from: a */
        public final int m4494a() {
            return this.f6862d;
        }

        /* JADX INFO: renamed from: a */
        public static a m4493a(int i) {
            a aVar = NotAgree;
            if (i == aVar.m4494a()) {
                return aVar;
            }
            a aVar2 = DidAgree;
            return i == aVar2.m4494a() ? aVar2 : Unknow;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.fo$c */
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
        private final int f6878j;

        c(int i) {
            this.f6878j = i;
        }

        /* JADX INFO: renamed from: a */
        public final int m4497a() {
            return this.f6878j;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4481a(Context context, boolean z, boolean z2, C3956fr c3956fr) {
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
        m4477a(context, dVar, bVar, c3956fr);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m4477a(Context context, d dVar, b bVar, C3956fr c3956fr) {
        if (context == null || c3956fr == null) {
            return;
        }
        try {
            if (!f6851l) {
                m4490e(context);
                f6851l = true;
            }
            Boolean bool = Boolean.FALSE;
            if (dVar != f6841b) {
                bool = Boolean.TRUE;
                f6841b = dVar;
            }
            if (bVar != f6840a) {
                bool = Boolean.TRUE;
                f6840a = bVar;
            }
            if (bool.booleanValue()) {
                f6842c = c3956fr.m4505a();
                f6843d = c3956fr.m4507b();
                long jCurrentTimeMillis = System.currentTimeMillis();
                f6844e = jCurrentTimeMillis;
                f6849j = jCurrentTimeMillis;
                m4489d(context);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4480a(Context context, boolean z, C3956fr c3956fr) {
        a aVar;
        if (z) {
            aVar = a.DidAgree;
        } else {
            aVar = a.NotAgree;
        }
        m4476a(context, aVar, c3956fr);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m4476a(Context context, a aVar, C3956fr c3956fr) {
        if (context == null || c3956fr == null) {
            return;
        }
        try {
            if (!f6851l) {
                m4490e(context);
                f6851l = true;
            }
            if (aVar != f6845f) {
                f6845f = aVar;
                f6847h = c3956fr.m4505a();
                f6848i = c3956fr.m4507b();
                long jCurrentTimeMillis = System.currentTimeMillis();
                f6846g = jCurrentTimeMillis;
                f6849j = jCurrentTimeMillis;
                m4489d(context);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C3954fp m4472a(final Context context, C3956fr c3956fr) {
        boolean z;
        try {
            if (context == null || c3956fr == null) {
                return new C3954fp(c.IllegalArgument, c3956fr);
            }
            if (!f6851l) {
                m4490e(context);
                f6851l = true;
            }
            C3954fp c3954fp = null;
            if (f6841b != d.DidShow) {
                if (f6841b == d.Unknow) {
                    c3954fp = new C3954fp(c.ShowUnknowCode, c3956fr);
                } else if (f6841b == d.NotShow) {
                    c3954fp = new C3954fp(c.ShowNoShowCode, c3956fr);
                }
                z = false;
            } else {
                z = true;
            }
            if (z && f6840a != b.DidContain) {
                if (f6840a == b.Unknow) {
                    c3954fp = new C3954fp(c.InfoUnknowCode, c3956fr);
                } else if (f6840a == b.NotContain) {
                    c3954fp = new C3954fp(c.InfoNotContainCode, c3956fr);
                }
                z = false;
            }
            if (z && f6845f != a.DidAgree) {
                if (f6845f == a.Unknow) {
                    c3954fp = new C3954fp(c.AgreeUnknowCode, c3956fr);
                } else if (f6845f == a.NotAgree) {
                    c3954fp = new C3954fp(c.AgreeNotAgreeCode, c3956fr);
                }
                z = false;
            }
            if (f6850k != f6849j) {
                final long j = f6849j;
                f6850k = f6849j;
                try {
                    final JSONObject jSONObject = new JSONObject();
                    jSONObject.put("privacyInfo", f6840a.m4496a());
                    jSONObject.put("privacyShow", f6841b.m4499a());
                    jSONObject.put("showTime", f6844e);
                    jSONObject.put("show2SDK", f6842c);
                    jSONObject.put("show2SDKVer", f6843d);
                    jSONObject.put("privacyAgree", f6845f.m4494a());
                    jSONObject.put("agreeTime", f6846g);
                    jSONObject.put("agree2SDK", f6847h);
                    jSONObject.put("agree2SDKVer", f6848i);
                    final boolean z2 = f6852m;
                    C4047ja.m5149a().m5156a(new AbstractRunnableC4048jb() { // from class: com.amap.api.col.3l.fo.2
                        @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
                        public final void runTask() {
                            if (z2) {
                                Iterator it = C3953fo.m4484b(C3953fo.m4491f(context)).iterator();
                                while (it.hasNext()) {
                                    C3953fo.m4478a(context, ((File) it.next()).getName());
                                }
                            }
                            C3953fo.m4489d(context);
                            C3953fo.m4479a(context, jSONObject, j);
                            boolean zM4487b = C3953fo.m4487b(context, jSONObject);
                            if (zM4487b) {
                                C3953fo.m4486b(context, C3953fo.m4483b(j));
                            }
                            if (z2) {
                                C3953fo.m4485b(context);
                            }
                            if (zM4487b) {
                                return;
                            }
                            C3953fo.m4478a(context, C3953fo.m4483b(j));
                        }
                    });
                } catch (Throwable unused) {
                }
            } else if (f6852m) {
                C4047ja.m5149a().m5156a(new AbstractRunnableC4048jb() { // from class: com.amap.api.col.3l.fo.1
                    @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
                    public final void runTask() {
                        Iterator it = C3953fo.m4484b(C3953fo.m4491f(context)).iterator();
                        while (it.hasNext()) {
                            C3953fo.m4478a(context, ((File) it.next()).getName());
                        }
                        C3953fo.m4485b(context);
                    }
                });
            }
            f6852m = false;
            String strM4293f = C3945fg.m4293f(context);
            if (strM4293f == null || strM4293f.length() <= 0) {
                c3954fp = new C3954fp(c.InvaildUserKeyCode, c3956fr);
                Log.e(c3956fr.m4505a(), String.format("获取apikey失败：\nerrorCode : %d\n原因：%s", Integer.valueOf(c3954fp.f6884a.m4497a()), c3954fp.f6885b));
            }
            if (z) {
                c3954fp = new C3954fp(c.SuccessCode, c3956fr);
            } else {
                Log.e(c3956fr.m4505a(), String.format("隐私合规校验失败：\nerrorCode : %d\n原因：%s", Integer.valueOf(c3954fp.f6884a.m4497a()), c3954fp.f6885b));
            }
            return c3954fp;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public static synchronized void m4489d(Context context) {
        if (context == null) {
            return;
        }
        if (!f6851l) {
            m4490e(context);
            f6851l = true;
        }
        try {
            C4001hi.m4890a(context, "AMap.privacy.data", "AMap.privacy.data", String.format("%d&%d&%d&%s&%s&%d&%d&%s&%s&%d&%d", Integer.valueOf(f6840a.m4496a()), Integer.valueOf(f6841b.m4499a()), Long.valueOf(f6844e), f6842c, f6843d, Integer.valueOf(f6845f.m4494a()), Long.valueOf(f6846g), f6847h, f6848i, Long.valueOf(f6849j), Long.valueOf(f6850k)));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m4490e(Context context) {
        String strM4889a;
        if (context == null) {
            return;
        }
        try {
            strM4889a = C4001hi.m4889a(context, "AMap.privacy.data", "AMap.privacy.data");
        } catch (Throwable th) {
            th.printStackTrace();
            strM4889a = null;
        }
        if (strM4889a == null) {
            return;
        }
        String[] strArrSplit = strM4889a.split("&");
        if (strArrSplit.length != 11) {
            return;
        }
        try {
            f6840a = b.m4495a(Integer.parseInt(strArrSplit[0]));
            f6841b = d.m4498a(Integer.parseInt(strArrSplit[1]));
            f6844e = Long.parseLong(strArrSplit[2]);
            f6843d = strArrSplit[3];
            f6843d = strArrSplit[4];
            f6845f = a.m4493a(Integer.parseInt(strArrSplit[5]));
            f6846g = Long.parseLong(strArrSplit[6]);
            f6847h = strArrSplit[7];
            f6848i = strArrSplit[8];
            f6849j = Long.parseLong(strArrSplit[9]);
            f6850k = Long.parseLong(strArrSplit[10]);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4487b(Context context, JSONObject jSONObject) {
        try {
            C3995hc c3995hc = new C3995hc();
            c3995hc.f7190b = context;
            c3995hc.f7189a = jSONObject;
            new C4012ht();
            C4021ib c4021ibM4966a = C4012ht.m4966a(c3995hc);
            if (c4021ibM4966a == null) {
                return false;
            }
            JSONObject jSONObject2 = new JSONObject(C3957fs.m4528a(c4021ibM4966a.f7381a));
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
    public static String m4483b(long j) {
        return String.format("%d-%s", Long.valueOf(j), "privacy.data");
    }

    /* JADX INFO: renamed from: f */
    public static String m4491f(Context context) {
        return context.getFilesDir().getAbsolutePath() + "/AMap/Privacy/Upload";
    }

    /* JADX INFO: renamed from: g */
    public static String m4492g(Context context) {
        return context.getFilesDir().getAbsolutePath() + "/AMap/Privacy/Reload";
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList<File> m4484b(String str) {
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
    public static /* synthetic */ void m4478a(Context context, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            File file = new File(m4491f(context) + "/" + str);
            if (file.exists()) {
                File file2 = new File(m4492g(context) + "/" + str);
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
    public static /* synthetic */ void m4485b(Context context) {
        try {
            for (File file : m4484b(m4492g(context))) {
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
                            if (m4487b(context, new JSONObject(new String(C4001hi.m4902b(context, bArr))))) {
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
    public static /* synthetic */ void m4479a(Context context, JSONObject jSONObject, long j) {
        byte[] bArrM4899a;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            bArrM4899a = C4001hi.m4899a(context, jSONObject.toString().getBytes());
            String strM4483b = m4483b(j);
            File file = new File(m4491f(context) + "/" + strM4483b);
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStream.write(bArrM4899a);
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
    public static /* synthetic */ void m4486b(Context context, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            File file = new File(m4491f(context) + "/" + str);
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
