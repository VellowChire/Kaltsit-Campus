package com.meishu.sdk.core.utils;

import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16085h0;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.r */
/* JADX INFO: compiled from: FilePreferences.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16114r {

    /* JADX INFO: renamed from: d */
    public static volatile C16114r f60259d;

    /* JADX INFO: renamed from: e */
    public static long f60260e;

    /* JADX INFO: renamed from: f */
    public static long f60261f;

    /* JADX INFO: renamed from: a */
    public File f60262a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap<String, Object> f60263b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c */
    public final C16107o1 f60264c = new C16107o1();

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.r$a */
    /* JADX INFO: compiled from: FilePreferences.java */
    public class a extends RunnableC16036l {
        public a() {
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            C16114r.this.m71961b();
        }
    }

    public C16114r() {
        try {
            f60260e = System.currentTimeMillis();
            this.f60262a = new File(AdSdk.getContext().getFilesDir(), "file_preferences.json");
            m71965c();
            f60261f = System.currentTimeMillis();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static C16114r m71956a() {
        if (f60259d == null) {
            synchronized (C16114r.class) {
                try {
                    if (f60259d == null) {
                        AdSdk.getContext();
                        f60259d = new C16114r();
                    }
                } finally {
                }
            }
        }
        return f60259d;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m71961b() {
        try {
            FileWriter fileWriter = new FileWriter(this.f60262a);
            try {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, Object> entry : this.f60263b.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                fileWriter.write(jSONObject.toString());
                fileWriter.close();
            } finally {
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m71965c() {
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (!this.f60262a.exists()) {
            try {
                this.f60262a.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(this.f60262a));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        sb.append(line);
                    }
                } catch (Throwable th2) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
            bufferedReader.close();
            if (sb.length() > 0) {
                try {
                    JSONObject jSONObject = new JSONObject(sb.toString());
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        this.f60263b.put(next, jSONObject.get(next));
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
            return;
        }
        th.printStackTrace();
    }

    /* JADX INFO: renamed from: d */
    public final void m71966d() {
        int size;
        if (C16115r0.f60283r != 0) {
            m71961b();
            return;
        }
        C16107o1 c16107o1 = this.f60264c;
        a aVar = new a();
        c16107o1.getClass();
        try {
            size = c16107o1.f60240a.size();
        } catch (Exception unused) {
            size = 0;
        }
        if (size >= c16107o1.f60242c) {
            return;
        }
        c16107o1.f60240a.add(aVar);
        if (c16107o1.f60243d) {
            return;
        }
        c16107o1.f60243d = true;
        ExecutorService executorService = C16085h0.f60202a;
        if (C16085h0.b.f60206a.m71901a(new C16104n1(c16107o1))) {
            return;
        }
        c16107o1.f60243d = false;
        c16107o1.m71937a();
    }

    /* JADX INFO: renamed from: a */
    public String m71959a(String str, String str2) {
        try {
            Object obj = this.f60263b.get(str);
            return obj instanceof String ? (String) obj : str2;
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m71957a(String str, int i) {
        try {
            Object obj = this.f60263b.get(str);
            if (obj instanceof Number) {
                return ((Number) obj).intValue();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return i;
    }

    /* JADX INFO: renamed from: b */
    public void m71964b(String str, String str2) {
        try {
            this.f60263b.put(str, str2);
            m71966d();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public long m71958a(String str, long j) {
        try {
            Object obj = this.f60263b.get(str);
            if (obj instanceof Number) {
                return ((Number) obj).longValue();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return j;
    }

    /* JADX INFO: renamed from: b */
    public void m71962b(String str, int i) {
        try {
            this.f60263b.put(str, Integer.valueOf(i));
            m71966d();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m71963b(String str, long j) {
        try {
            this.f60263b.put(str, Long.valueOf(j));
            m71966d();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m71960a(String str) {
        try {
            return this.f60263b.containsKey(str);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
