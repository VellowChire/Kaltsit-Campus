package com.yxcorp.kuaishou.addfp.android.p1586a;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.yxcorp.kuaishou.addfp.android.p1587b.C24567b;
import com.yxcorp.kuaishou.addfp.android.p1587b.C24571f;
import com.yxcorp.kuaishou.addfp.p1588c.p1589a.C24573a;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yxcorp.kuaishou.addfp.android.a.d */
/* JADX INFO: loaded from: classes8.dex */
public class C24564d {

    /* JADX INFO: renamed from: e */
    private static volatile C24564d f78195e;

    /* JADX INFO: renamed from: a */
    private C24565e f78196a;

    /* JADX INFO: renamed from: b */
    private ConcurrentHashMap f78197b = new ConcurrentHashMap(10);

    /* JADX INFO: renamed from: c */
    private Context f78198c;

    /* JADX INFO: renamed from: d */
    private int f78199d;

    private C24564d(Context context) {
        this.f78196a = null;
        this.f78199d = 0;
        try {
            this.f78198c = context;
            this.f78196a = new C24565e(context);
            if (Build.VERSION.SDK_INT >= 30) {
                this.f78199d = this.f78198c.getApplicationInfo().targetSdkVersion;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static C24564d m86386a(Context context) {
        if (f78195e == null) {
            synchronized (C24564d.class) {
                try {
                    if (f78195e == null) {
                        f78195e = new C24564d(context);
                    }
                } finally {
                }
            }
        }
        return f78195e;
    }

    /* JADX INFO: renamed from: a */
    private String m86387a(HashMap map) {
        ObjectOutputStream objectOutputStream;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeObject(map);
                String str = new String(Base64.encode(C24567b.m86401c(byteArrayOutputStream.toByteArray(), "20212102sjcudiab".getBytes()), 0));
                try {
                    objectOutputStream.close();
                } catch (IOException unused) {
                }
                return str;
            } catch (Throwable th) {
                th = th;
                try {
                    th.printStackTrace();
                    if (objectOutputStream == null) {
                        return "";
                    }
                    try {
                        objectOutputStream.close();
                        return "";
                    } catch (IOException unused2) {
                        return "";
                    }
                } catch (Throwable th2) {
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            objectOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m86388a(Context context, String str) {
        FileWriter fileWriter;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                File file = new File(C24567b.m86398a(context, false), new String(Base64.decode("Lm91a2R0ZnQ=", 0)));
                new File(file.getParent()).mkdirs();
                fileWriter = new FileWriter(file, false);
            } catch (Throwable unused) {
                fileWriter = null;
            }
            try {
                fileWriter.write(str);
                fileWriter.flush();
                fileWriter.close();
            } catch (Throwable unused2) {
                if (fileWriter != null) {
                    fileWriter.close();
                }
            }
        } catch (IOException unused3) {
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized Pair m86389a() {
        byte[] bArrDecode;
        try {
            if (this.f78197b != null) {
                StringBuilder sb = new StringBuilder();
                if (!TextUtils.isEmpty((String) this.f78197b.get("cache_e"))) {
                    return Pair.create(Pair.create(Boolean.TRUE, sb.toString()), this.f78197b);
                }
            }
            this.f78197b.clear();
            String strM86396b = this.f78196a.m86396b();
            if (!TextUtils.isEmpty(strM86396b)) {
                try {
                    bArrDecode = Base64.decode(strM86396b, 0);
                } catch (Throwable unused) {
                    bArrDecode = null;
                }
                if (bArrDecode == null) {
                    try {
                        bArrDecode = Base64.decode(strM86396b, 8);
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(C24567b.m86400b(bArrDecode, "20212102sjcudiab".getBytes())));
                    this.f78197b.put("cache_e", jSONObject.optString("cache_e", ""));
                    this.f78197b.put("cache_m", jSONObject.optString("cache_m", ""));
                    this.f78197b.put("c_time", Long.toString(jSONObject.optLong("c_time", 0L)));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            ConcurrentHashMap concurrentHashMap = this.f78197b;
            if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
                StringBuilder sb2 = new StringBuilder();
                if (!TextUtils.isEmpty((String) this.f78197b.get("cache_e"))) {
                    return Pair.create(Pair.create(Boolean.TRUE, sb2.toString()), this.f78197b);
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return Pair.create(Pair.create(Boolean.TRUE, "8"), null);
    }

    /* JADX INFO: renamed from: a */
    public String m86390a(String str) {
        try {
            File file = new File(C24567b.m86398a(this.f78198c, false), new String(Base64.decode(str, 0)));
            if (!file.exists()) {
                return "";
            }
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return sb.toString().trim();
                }
                sb.append(line);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m86391a(String str, String str2) {
        byte[] bArrEncode;
        HashMap linkedHashMap = null;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f78197b.put("c_time", Long.toString(jCurrentTimeMillis));
            this.f78197b.put("cache_e", str);
            this.f78197b.put("cache_m", str2);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("c_time", jCurrentTimeMillis);
            jSONObject.put("cache_e", str);
            jSONObject.put("cache_m", str2);
            byte[] bArrM86401c = C24567b.m86401c(jSONObject.toString().getBytes(), "20212102sjcudiab".getBytes());
            try {
                bArrEncode = Base64.encode(bArrM86401c, 0);
            } catch (Throwable unused) {
                bArrEncode = null;
            }
            if (bArrEncode == null) {
                try {
                    bArrEncode = Base64.encode(bArrM86401c, 8);
                } catch (Throwable unused2) {
                }
            }
            if (bArrEncode != null) {
                this.f78196a.m86394a(new String(bArrEncode));
            }
        } catch (Throwable unused3) {
        }
        try {
            String strM86417a = C24573a.m86417a(this.f78198c, "k_w_o_d_out_dtt");
            if (TextUtils.isEmpty(strM86417a) && C24571f.m86412a(this.f78198c, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})) {
                strM86417a = m86390a("Lm91a2R0ZnQ=");
            }
            if (!TextUtils.isEmpty(strM86417a) && (linkedHashMap = m86392b(strM86417a)) != null) {
                C24563c c24563c = C24562b.f78189a;
                String strM86383a = c24563c.m86383a();
                if (!TextUtils.isEmpty(strM86383a)) {
                    if (linkedHashMap.containsKey(strM86383a)) {
                        linkedHashMap.remove(strM86383a);
                    }
                    linkedHashMap.put(c24563c.m86383a(), str);
                }
            }
            if (linkedHashMap == null || linkedHashMap.size() == 0) {
                linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(C24562b.f78189a.m86383a(), str);
            }
            String strM86387a = m86387a(linkedHashMap);
            if (!TextUtils.isEmpty(strM86387a)) {
                try {
                    Settings.System.putString(this.f78198c.getContentResolver(), "k_w_o_d_out_dtt", strM86387a);
                } catch (Throwable unused4) {
                }
                if (C24571f.m86412a(this.f78198c, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})) {
                    m86388a(this.f78198c, strM86387a);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public LinkedHashMap m86392b(String str) {
        Throwable th;
        ObjectInputStream objectInputStream = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                ObjectInputStream objectInputStream2 = new ObjectInputStream(new ByteArrayInputStream(C24567b.m86400b(Base64.decode(str.getBytes(), 0), "20212102sjcudiab".getBytes())));
                try {
                    LinkedHashMap linkedHashMap = (LinkedHashMap) objectInputStream2.readObject();
                    try {
                        objectInputStream2.close();
                    } catch (IOException unused) {
                    }
                    return linkedHashMap;
                } catch (Throwable th2) {
                    th = th2;
                    objectInputStream = objectInputStream2;
                    try {
                        th.printStackTrace();
                        if (objectInputStream != null) {
                            try {
                                objectInputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        return new LinkedHashMap();
                    } catch (Throwable th3) {
                        if (objectInputStream != null) {
                            try {
                                objectInputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th3;
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
        return new LinkedHashMap();
    }

    /* JADX INFO: renamed from: b */
    public boolean m86393b() {
        return this.f78199d >= 30;
    }
}
