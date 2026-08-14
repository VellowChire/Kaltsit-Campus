package p1609qm.p1610qm.qma;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.qumeng.advlib.common.C17416c;
import com.qumeng.advlib.common.C17418e;
import com.qumeng.advlib.common.C17419f;
import com.qumeng.advlib.core.InterfaceC17424b;
import com.qumeng.advlib.core.QMConfig;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;
import p007cj.mobile.utils.Common;
import p1609qm.p1610qm.p1611qm.p1612qm.C25843a;
import p1609qm.p1610qm.p1611qm.qma.C25844a;

/* JADX INFO: renamed from: qm.qm.qma.h */
/* JADX INFO: loaded from: classes9.dex */
public class C25852h {

    /* JADX INFO: renamed from: a */
    public static String f79024a = "";

    /* JADX INFO: renamed from: b */
    public static final String f79025b;

    /* JADX INFO: renamed from: c */
    public static final String f79026c;

    /* JADX INFO: renamed from: d */
    public static final String f79027d = "qumeng_loadremote_config";

    /* JADX INFO: renamed from: e */
    public static String f79028e = null;

    /* JADX INFO: renamed from: f */
    private static final String f79029f = "/qm/nsdk/cgi/";

    /* JADX INFO: renamed from: g */
    private static String f79030g;

    /* JADX INFO: renamed from: h */
    public static String f79031h;

    /* JADX INFO: renamed from: i */
    private static volatile C25845a f79032i;

    /* JADX INFO: renamed from: j */
    private static AtomicInteger f79033j;

    /* JADX INFO: renamed from: k */
    private static Context f79034k;

    /* JADX INFO: renamed from: l */
    public static String f79035l;

    /* JADX INFO: renamed from: m */
    public static String f79036m;

    /* JADX INFO: renamed from: n */
    public static String f79037n;

    /* JADX INFO: renamed from: o */
    private static int f79038o;

    /* JADX INFO: renamed from: p */
    private static boolean f79039p;

    /* JADX INFO: renamed from: q */
    private static InterfaceC25846b f79040q;

    /* JADX INFO: renamed from: r */
    private static String f79041r;

    /* JADX INFO: renamed from: s */
    private static int f79042s;

    /* JADX INFO: renamed from: qm.qm.qma.h$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ JSONObject f79043a;

        public a(JSONObject jSONObject) {
            this.f79043a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            C25852h.m86854a(this.f79043a);
        }
    }

    /* JADX INFO: renamed from: qm.qm.qma.h$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ QMConfig f79044a;

        public b(QMConfig qMConfig) {
            this.f79044a = qMConfig;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C25852h.m86868d(C25852h.f79034k)) {
                C25850f.m86837a().m86844b(this.f79044a);
            }
        }
    }

    /* JADX INFO: renamed from: qm.qm.qma.h$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f79045a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Throwable f79046b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f79047c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ boolean f79048d;

        public c(String str, Throwable th, boolean z, boolean z2) {
            this.f79045a = str;
            this.f79046b = th;
            this.f79047c = z;
            this.f79048d = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Map<String, String> mapM86866d = C25852h.m86866d();
                mapM86866d.put("opt_dex_version", this.f79045a);
                C17418e.m76350a(C25852h.f79034k, this.f79046b.getMessage(), C25852h.m86859b(this.f79046b), mapM86866d, this.f79047c, this.f79048d);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: qm.qm.qma.h$d */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Throwable f79049a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f79050b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f79051c;

        public d(Throwable th, String str, String str2) {
            this.f79049a = th;
            this.f79050b = str;
            this.f79051c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Map<String, String> mapM86866d = C25852h.m86866d();
                Throwable th = this.f79049a;
                if (th != null) {
                    mapM86866d.put("opt_error_msg", th.getMessage());
                    mapM86866d.put("opt_error_stack", C25852h.m86859b(this.f79049a));
                }
                mapM86866d.put("opt_dex_version", this.f79050b);
                C17418e.m76357c(C25852h.f79034k, this.f79051c, mapM86866d);
            } catch (Throwable unused) {
            }
        }
    }

    static {
        String str = Build.VERSION.RELEASE;
        f79025b = str.contains(AgooConstants.ACK_PACK_NULL) ? "_qumeng_localjar" : "_qumeng_local.jar";
        f79026c = str.contains(AgooConstants.ACK_PACK_NULL) ? "_qumeng_remotejar" : "_qumeng_remote.jar";
        f79028e = "https://update0.yunxish.com";
        f79030g = null;
        f79031h = null;
        f79032i = null;
        f79033j = new AtomicInteger(0);
        f79042s = 0;
    }

    /* JADX INFO: renamed from: b */
    private static void m86860b() {
        m86863c();
        f79032i.m86813a(f79040q.mo86791e());
    }

    /* JADX INFO: renamed from: c */
    private static void m86864c(QMConfig qMConfig) {
        for (int i = 0; i <= 1; i++) {
            boolean[] zArr = {false, false};
            m86847a(i, zArr);
            if (!zArr[0]) {
                if (!zArr[1]) {
                    return;
                }
                try {
                    m86851a(f79025b);
                } catch (Throwable th) {
                    if (i == 1) {
                        f79038o = 1;
                        m86853a(th, true, false);
                    }
                }
                if (f79032i != null) {
                    try {
                        m86860b();
                        f79037n = C25843a.f78986b;
                        f79039p = false;
                        f79038o = i;
                        m86848a(f79034k, C25843a.f78986b);
                        return;
                    } catch (Throwable th2) {
                        m86850a(new File(f79031h + "/" + f79025b), 3);
                        if (i == 1) {
                            f79038o = 1;
                            m86853a(th2, true, false);
                        }
                    }
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m86867d(QMConfig qMConfig) {
        if (m86870e(f79034k)) {
            int[] iArrM86865c = m86865c(f79034k);
            if (iArrM86865c[1] == 1 && m86873f(qMConfig)) {
                return;
            }
            if (iArrM86865c[0] == 1 && m86871e(qMConfig)) {
                return;
            }
            m86864c(qMConfig);
        }
    }

    /* JADX INFO: renamed from: e */
    private static boolean m86871e(QMConfig qMConfig) {
        StringBuilder sb = new StringBuilder();
        sb.append(f79031h);
        sb.append("/");
        String str = f79025b;
        sb.append(str);
        File file = new File(sb.toString());
        if (file.length() <= 0) {
            m86850a(file, 2);
            m86852a("_bootstrap:local dex length is 0", (Throwable) null);
            return false;
        }
        try {
            m86851a(str);
        } catch (Throwable th) {
            m86852a("_bootstrap: loadLocalDex failed", th);
        }
        try {
            if (f79032i == null) {
                return false;
            }
            m86860b();
            f79039p = false;
            f79037n = f79035l;
            f79038o = 0;
            return true;
        } catch (Throwable th2) {
            m86850a(file, 2);
            m86852a("_bootstrap:assertAndLoadCls local failed", th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    private static boolean m86873f(QMConfig qMConfig) {
        StringBuilder sb = new StringBuilder();
        sb.append(f79031h);
        sb.append("/");
        String str = f79026c;
        sb.append(str);
        File file = new File(sb.toString());
        boolean z = false;
        if (file.length() > 0) {
            try {
                m86851a(str);
            } catch (Throwable th) {
                m86852a("_bootstrap: loadRemoteDex remote failed", th);
            }
            try {
                if (f79032i != null) {
                    m86860b();
                    f79039p = true;
                    String str2 = f79036m;
                    f79037n = str2;
                    f79038o = 0;
                    try {
                        if (TextUtils.equals(str2, f79041r)) {
                            return true;
                        }
                        m86861b(f79034k, f79041r);
                        return true;
                    } catch (Throwable th2) {
                        th = th2;
                        z = true;
                        m86850a(file, 1);
                        m86852a("_bootstrap: assertAndLoadCls remote failed", th);
                        return z;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            m86850a(file, 1);
            m86852a("_bootstrap:remote dex length is 0", (Throwable) null);
        }
        return z;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m86874g() {
        return f79032i != null && f79032i.m86814a();
    }

    /* JADX INFO: renamed from: h */
    private static void m86875h() {
        if (m86874g()) {
            return;
        }
        f79033j.decrementAndGet();
    }

    /* JADX INFO: renamed from: b */
    public static void m86861b(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            context.getSharedPreferences(f79027d, 0).edit().putString("aisdk_lib_version", str).apply();
        } else {
            m86852a("empty remote version", (Throwable) null);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86856a(QMConfig qMConfig, @NonNull InterfaceC25846b interfaceC25846b) {
        f79040q = interfaceC25846b;
        if (f79033j.getAndIncrement() > 0) {
            return false;
        }
        f79034k = qMConfig.getContext();
        m86849a(qMConfig);
        return false;
    }

    /* JADX INFO: renamed from: b */
    private static void m86862b(QMConfig qMConfig) {
        new Handler(Looper.getMainLooper()).postDelayed(new b(qMConfig), 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static String m86859b(Throwable th) {
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            return URLEncoder.encode(stringWriter.toString(), "UTF-8");
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m86849a(QMConfig qMConfig) {
        try {
            m86867d(qMConfig);
        } catch (Throwable th) {
            m86852a("loadDex:error", th);
        }
        m86875h();
        m86862b(qMConfig);
    }

    /* JADX INFO: renamed from: d */
    public static Map<String, String> m86866d() {
        HashMap map = new HashMap();
        try {
            map.put("opt_isRemote", (f79039p ? 1 : 0) + "");
            map.put("opt_local_version", f79035l);
            map.put("opt_remote_version", f79036m);
            map.put("opt_is_update", "1");
            map.put("opt_channel", "qumeng");
            map.put("opt_init_success", m86874g() ? "1" : "0");
            map.put("opt_is_androidx", String.valueOf(C17419f.m76366a()));
            map.put("opt_new_inside_version", C25843a.f78985a);
            map.put("opt_load_version", f79037n);
            map.put("opt_time", System.currentTimeMillis() + "");
            map.put("opt_location", String.valueOf(f79038o));
            map.put("opt_lib_pkgname", C25847c.m86815a());
            if (m86874g()) {
                map.put("opt_dex_version", f79041r);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return map;
    }

    /* JADX INFO: renamed from: b */
    public static String m86858b(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(f79027d, 0);
            String string = sharedPreferences.getString("ruid", "");
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            String string2 = UUID.randomUUID().toString();
            sharedPreferences.edit().putString("ruid", string2).apply();
            return string2;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m86851a(String str) throws ClassNotFoundException {
        f79032i = null;
        C25844a.m86792a().m86800a(C25844a.d.f79001b);
        f79032i = new C25845a(f79031h + "/" + str, f79030g, null, C25852h.class.getClassLoader());
        C25844a.m86792a().m86802b(C25844a.d.f79001b);
    }

    /* JADX INFO: renamed from: a */
    public static void m86854a(JSONObject jSONObject) {
        if (f79042s > 2) {
            return;
        }
        try {
            if ((f79031h == null || f79030g == null) && !m86870e(f79034k)) {
                return;
            }
            new C25845a(f79031h + "/" + f79026c, f79030g, null, C25852h.class.getClassLoader());
            f79042s = 0;
        } catch (Throwable unused) {
            f79042s++;
            C17418e.m76352a(new a(jSONObject), 5000L);
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m86870e(Context context) {
        try {
            if (f79031h != null) {
                return true;
            }
            f79031h = context.getDir(Common.qumengStr, 0).getAbsolutePath();
            f79030g = context.getCodeCacheDir().getAbsolutePath();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            m86852a("prepareDir failed: ", e);
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m86872f() {
        Context context = f79034k;
        if (context == null) {
            return f79028e + f79029f;
        }
        f79028e = C17416c.m76305a(context, f79028e, "update_api");
        return f79028e + f79029f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static boolean m86868d(Context context) {
        if (context != null && context.getApplicationContext() != null) {
            try {
                return context.getApplicationContext().getPackageName().equals(C17419f.m76369c(context));
            } catch (Throwable unused) {
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static DexClassLoader m86869e() {
        return f79032i;
    }

    /* JADX INFO: renamed from: c */
    private static void m86863c() {
        String str;
        String str2;
        if (f79032i == null) {
            return;
        }
        try {
            Class<?> clsLoadClass = f79032i.loadClass(f79040q.mo86791e().get(InterfaceC17424b.class));
            Field declaredField = clsLoadClass.getDeclaredField("aisdk_lib_version");
            declaredField.setAccessible(true);
            str = (String) declaredField.get(null);
            try {
                f79041r = str;
                Field declaredField2 = clsLoadClass.getDeclaredField("compat_version");
                declaredField2.setAccessible(true);
                str2 = (String) declaredField2.get(null);
            } catch (Throwable th) {
                th = th;
                m86852a("checkLoadedVersion: get version failed: ", th);
                str2 = null;
            }
        } catch (Throwable th2) {
            th = th2;
            str = null;
        }
        if (TextUtils.isEmpty(str) || !m86857a(str, C25843a.f78986b) || TextUtils.isEmpty(str2)) {
            f79032i = null;
            throw new RuntimeException("DEX version check failed: loaded=" + str + " builtin=" + C25843a.f78986b + " compat=" + str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m86848a(Context context, String str) {
        context.getSharedPreferences(f79027d, 0).edit().putString("aisdk_lib_local", str).apply();
    }

    /* JADX INFO: renamed from: a */
    private static void m86850a(File file, int i) {
        try {
            if (!file.delete()) {
                m86852a("_bootstrap: delete file failed; pos = " + i, (Throwable) null);
            }
            if (i == 1) {
                m86861b(f79034k, "1.0");
            } else {
                m86848a(f79034k, "1.0");
            }
        } catch (Throwable th) {
            m86852a("_bootstrap: delete file error; pos = " + i, th);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m86853a(Throwable th, boolean z, boolean z2) {
        C17418e.m76352a(new c(f79041r, th, z, z2), 100L);
    }

    /* JADX INFO: renamed from: a */
    private static void m86852a(String str, Throwable th) {
        C17418e.m76352a(new d(th, f79041r, str), 100L);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0122 A[Catch: all -> 0x0125, DONT_GENERATE, TRY_LEAVE, TryCatch #1 {all -> 0x0125, blocks: (B:47:0x011d, B:49:0x0122), top: B:65:0x011d }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m86847a(int i, boolean[] zArr) {
        Throwable th;
        InputStream inputStreamOpen;
        FileOutputStream fileOutputStream;
        C17419f.a aVar;
        byte[] bArr;
        int[] iArr;
        C25844a.m86792a().m86800a("unzip");
        InputStream inputStream = null;
        if (TextUtils.isEmpty(C25851g.f79022b)) {
            m86852a("releaseAssets: _LOCAL_MD5 not set", (Throwable) null);
            zArr[0] = true;
            zArr[1] = false;
            return;
        }
        File file = new File(f79031h + "/" + f79025b);
        try {
            if (file.exists() && !file.delete()) {
                m86852a("releaseAssets: delete failed. retryTimes=" + i, (Throwable) null);
                zArr[0] = true;
                zArr[1] = false;
                return;
            }
            try {
                inputStreamOpen = f79034k.getAssets().open(f79040q.mo86789c());
                try {
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        aVar = new C17419f.a();
                        bArr = new byte[8192];
                        iArr = new int[]{0};
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = inputStreamOpen;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = null;
                    inputStream = inputStreamOpen;
                    try {
                        m86852a("releaseAssets: unzip failed. retryTimes=" + i, th);
                        zArr[0] = true;
                        zArr[1] = false;
                        return;
                    } finally {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable unused) {
                                C25844a.m86792a().m86802b("unzip");
                            }
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        C25844a.m86792a().m86802b("unzip");
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                inputStreamOpen = null;
            }
            while (true) {
                int i2 = inputStreamOpen.read(bArr);
                if (i2 == -1) {
                    break;
                }
                aVar.m76371a(bArr, i2);
                C17419f.m76365a(bArr, i2, iArr);
                fileOutputStream.write(bArr, 0, i2);
                m86852a("releaseAssets: unzip failed. retryTimes=" + i, th);
                zArr[0] = true;
                zArr[1] = false;
                return;
            }
            inputStreamOpen.close();
            fileOutputStream.close();
            try {
                String strM76370a = aVar.m76370a();
                if (!C25851g.f79022b.equals(strM76370a)) {
                    m86852a("releaseAssets: assets MD5 mismatch expected=a06d70630c18beeea9e5262088de2d69 actual=" + strM76370a + " deleted=" + file.delete() + " retryTimes=" + i, (Throwable) null);
                    zArr[0] = false;
                    zArr[1] = false;
                    C25844a.m86792a().m86802b("unzip");
                    return;
                }
                if (Build.VERSION.SDK_INT >= 34 && !file.setReadOnly()) {
                    m86852a("releaseAssets: setReadOnly() failed", (Throwable) null);
                }
                zArr[0] = false;
                zArr[1] = true;
                C25844a.m86792a().m86802b("unzip");
            } catch (Throwable th5) {
                th = th5;
                fileOutputStream = null;
            }
        } catch (Throwable th6) {
            m86852a("releaseAssets: delete failed. retryTimes=" + i, th6);
            zArr[0] = true;
            zArr[1] = false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int[] m86865c(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(f79027d, 0);
            f79035l = sharedPreferences.getString("aisdk_lib_local", "1.0");
            f79036m = sharedPreferences.getString("aisdk_lib_version", "1.0");
            return new int[]{m86857a(f79035l, C25843a.f78986b) ? 1 : 0, m86857a(f79036m, C25843a.f78986b) ? 1 : 0};
        } catch (Throwable th) {
            m86852a("getSdkVersion error", th);
            return new int[]{0, 0};
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m86857a(String str, String str2) {
        try {
            String strSubstring = str.contains("-") ? str.substring(0, str.indexOf(45)) : str;
            String strSubstring2 = str2.contains("-") ? str2.substring(0, str2.indexOf(45)) : str2;
            String[] strArrSplit = strSubstring.split("\\.");
            String[] strArrSplit2 = strSubstring2.split("\\.");
            int iMax = Math.max(strArrSplit.length, strArrSplit2.length);
            int i = 0;
            while (i < iMax) {
                int i2 = i < strArrSplit.length ? Integer.parseInt(strArrSplit[i].trim()) : 0;
                int i3 = i < strArrSplit2.length ? Integer.parseInt(strArrSplit2[i].trim()) : 0;
                if (i2 != i3) {
                    return i2 > i3;
                }
                i++;
            }
            return true;
        } catch (Throwable th) {
            m86852a("compareVersion:v1 = " + str + " ; v2 = " + str2, th);
            return false;
        }
    }
}
