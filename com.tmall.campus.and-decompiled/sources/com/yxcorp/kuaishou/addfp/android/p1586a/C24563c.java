package com.yxcorp.kuaishou.addfp.android.p1586a;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.kuaishou.weapon.p887p0.C13009t;
import com.yxcorp.kuaishou.addfp.KWEGIDDFP;
import com.yxcorp.kuaishou.addfp.ResponseDfpCallback;
import com.yxcorp.kuaishou.addfp.android.Orange;
import com.yxcorp.kuaishou.addfp.android.p1587b.C24569d;
import com.yxcorp.kuaishou.addfp.android.p1587b.C24571f;
import com.yxcorp.kuaishou.addfp.p1588c.p1589a.C24573a;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.CRC32;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: renamed from: com.yxcorp.kuaishou.addfp.android.a.c */
/* JADX INFO: loaded from: classes8.dex */
public class C24563c {

    /* JADX INFO: renamed from: d */
    private static boolean f78190d = true;

    /* JADX INFO: renamed from: e */
    private static int f78191e;

    /* JADX INFO: renamed from: a */
    private String f78192a;

    /* JADX INFO: renamed from: b */
    private String f78193b;

    /* JADX INFO: renamed from: c */
    private ReentrantLock f78194c;

    private C24563c() {
        this.f78193b = "";
        this.f78194c = new ReentrantLock();
    }

    /* JADX INFO: renamed from: a */
    private static String m86379a(String str) {
        return TextUtils.isEmpty(str) ? "KWE_N" : str.replace("=", "").replace("&", "");
    }

    /* JADX INFO: renamed from: a */
    public static void m86380a(JSONObject jSONObject) {
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if ("64".equals(next) && jSONObject.optInt(next, 1) == 0) {
                    f78190d = false;
                }
                if ("64_level".equals(next)) {
                    f78191e = jSONObject.optInt(next, 0);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0049 A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:2:0x0000, B:7:0x0009, B:9:0x000d, B:13:0x0017, B:15:0x001f, B:17:0x002b, B:23:0x003c, B:27:0x0049, B:29:0x0057, B:32:0x0060), top: B:38:0x0000 }] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m86381b() {
        int i;
        try {
            if (!f78190d) {
                return "KWE_NPN";
            }
            if (f78191e == 0 && (i = Build.VERSION.SDK_INT) < 33) {
                if (i >= 29) {
                    String str = Build.MODEL;
                    boolean z = !TextUtils.isEmpty(str) && str.toLowerCase().contains("redmi") && str.toLowerCase().contains("note 7");
                    if (!Build.BRAND.equalsIgnoreCase(RomHelper.MANUFACTURER_HONOR) && !z) {
                        String strGSer = Orange.getInstance().gSer();
                        if (!TextUtils.isEmpty(strGSer) && !strGSer.startsWith("KWE")) {
                            return strGSer;
                        }
                    }
                }
            }
            return !TextUtils.isEmpty("") ? "" : "KWE_N";
        } catch (Throwable th) {
            th.printStackTrace();
            return "KWE_N";
        }
    }

    /* JADX INFO: renamed from: c */
    public static C24563c m86382c() {
        return C24562b.f78189a;
    }

    /* JADX INFO: renamed from: a */
    public String m86383a() {
        try {
            return !TextUtils.isEmpty(this.f78192a) ? this.f78192a : "KWE_N";
        } catch (Throwable th) {
            th.printStackTrace();
            return "KWE_N";
        }
    }

    /* JADX INFO: renamed from: a */
    public String m86384a(Context context, ResponseDfpCallback responseDfpCallback, boolean z) {
        long jCurrentTimeMillis;
        String eGidLocal;
        String strReplace;
        long blockCount;
        BufferedReader bufferedReader;
        long j;
        String strReplace2;
        int i;
        System.currentTimeMillis();
        try {
            this.f78194c.lock();
            if (!TextUtils.isEmpty(this.f78193b)) {
                return this.f78193b;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("k23", C24571f.m86409a(m86379a(Build.MANUFACTURER)));
            jSONObject.put("k61", C24571f.m86409a(m86379a(Build.BRAND)));
            jSONObject.put("k27", C24571f.m86409a(m86379a(Build.MODEL)));
            jSONObject.put("k64", C24571f.m86409a(m86381b()));
            jSONObject.put("k31", C24571f.m86409a(C24569d.m86405c(false)));
            jSONObject.put("k117", C24571f.m86409a(C24569d.m86405c(true)));
            jSONObject.put("k66", C24571f.m86409a(C24569d.m86403a(false)));
            jSONObject.put("k116", C24571f.m86409a(C24569d.m86403a(true)));
            try {
                jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
            } catch (Throwable th) {
                th.printStackTrace();
                jCurrentTimeMillis = 0;
            }
            jSONObject.put("k39", C24571f.m86409a(Long.toString(jCurrentTimeMillis)));
            jSONObject.put("k101", Orange.getInstance().getResSoc("0"));
            jSONObject.put("k102", C24571f.m86409a("KWE_NPN"));
            jSONObject.put("k57", C24571f.m86409a(C24569d.m86404b(false)));
            jSONObject.put("k118", C24571f.m86409a(C24569d.m86404b(true)));
            jSONObject.put("k68", C24571f.m86409a(C24569d.m86407e(false)));
            jSONObject.put("k120", C24571f.m86409a(C24569d.m86407e(true)));
            jSONObject.put("k105", C24571f.m86409a(Orange.getInstance().gRdi()));
            try {
                eGidLocal = KWEGIDDFP.instance().getEGidLocal(context, m86382c().m86383a(), false);
                if (TextUtils.isEmpty(eGidLocal)) {
                    eGidLocal = "KWE_N";
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                eGidLocal = "KWE_PE";
            }
            jSONObject.put("k83", C24571f.m86409a(eGidLocal));
            jSONObject.put("k86", C24571f.m86409a(C24573a.m86416a(context)));
            try {
                strReplace = context.getPackageName().replace("=", "").replace("&", "");
            } catch (Throwable th3) {
                th3.printStackTrace();
                strReplace = "KWE_PE";
            }
            jSONObject.put("k3", C24571f.m86409a(strReplace));
            jSONObject.put("k109", C24571f.m86409a(Orange.getInstance().gProps()));
            jSONObject.put("k36", C24571f.m86409a("1.4.6.83.10f752d7"));
            jSONObject.put("k14", C24571f.m86409a("AD_AND"));
            try {
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
            } catch (Throwable unused) {
                blockCount = 0;
            }
            jSONObject.put("k5", C24571f.m86409a(Long.toString(blockCount)));
            try {
                bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
                try {
                    j = Long.parseLong(bufferedReader.readLine().split("\\s+")[1]) * 1024;
                    try {
                        bufferedReader.close();
                    } catch (IOException unused2) {
                    }
                } catch (Throwable th4) {
                    th = th4;
                    try {
                        th.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused3) {
                            }
                        }
                        j = 0;
                    } finally {
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                bufferedReader = null;
            }
            jSONObject.put("k46", C24571f.m86409a(Long.toString(j)));
            try {
                strReplace2 = Build.VERSION.RELEASE.replace("=", "").replace("&", "");
            } catch (Throwable unused4) {
                strReplace2 = "KWE_PE";
            }
            jSONObject.put("k35", C24571f.m86409a(strReplace2));
            jSONObject.put("k110", C24571f.m86409a(Orange.getInstance().gKpsd()));
            jSONObject.put("k111", C24571f.m86409a("KWE_NPN"));
            jSONObject.put("k112", C24571f.m86409a(Orange.getInstance().sted(context, null, false)));
            jSONObject.put("k113", C24571f.m86409a(Orange.getInstance().gManu(context, C24573a.m86414a())));
            jSONObject.put("k115", C24571f.m86409a(C24569d.m86406d(true)));
            String strM86406d = C24569d.m86406d(false);
            if (z && !strM86406d.equals("KWE_NPN") && strM86406d.startsWith("KWE")) {
                if (Build.VERSION.SDK_INT >= 29) {
                    i = 1;
                    try {
                        new CountDownLatch(1).await(1000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                } else {
                    i = 1;
                }
                strM86406d = C24569d.m86406d(false);
            } else {
                i = 1;
            }
            jSONObject.put("k97", C24571f.m86409a(strM86406d));
            try {
                CRC32 crc32 = new CRC32();
                for (int i2 = i; i2 <= 120; i2++) {
                    String str = C13009t.f54740a + i2;
                    if (jSONObject.has(str)) {
                        crc32.update(jSONObject.optString(str).getBytes());
                    }
                }
                jSONObject.put("k14", C24571f.m86409a("AD_AND" + SymbolExpUtil.SYMBOL_COLON + String.valueOf(crc32.getValue())));
            } catch (Throwable th6) {
                th6.printStackTrace();
            }
            jSONObject.toString();
            int length = jSONObject.toString().getBytes().length;
            System.currentTimeMillis();
            byte[] magicWrapper = Orange.getInstance().getMagicWrapper(context, jSONObject.toString().getBytes(), 0);
            int length2 = magicWrapper.length;
            this.f78193b = URLEncoder.encode(Base64.encodeToString(magicWrapper, 0), SymbolExpUtil.CHARSET_UTF8);
        } finally {
            try {
            } finally {
            }
        }
        this.f78194c.unlock();
        if (TextUtils.isEmpty(this.f78193b)) {
            this.f78193b = "KWE_N";
        }
        return this.f78193b;
    }

    /* JADX INFO: renamed from: b */
    public void m86385b(String str) {
        this.f78192a = str;
    }
}
