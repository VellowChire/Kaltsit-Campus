package com.baidu.mobads.sdk.internal;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.mobads.sdk.api.IXAdContainerFactory;
import java.io.File;
import java.io.FileInputStream;
import java.lang.Thread;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.jar.JarFile;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.cb */
/* JADX INFO: loaded from: classes2.dex */
public class C5750cb {

    /* JADX INFO: renamed from: a */
    public static final String f21380a = "ApkLoader";

    /* JADX INFO: renamed from: b */
    protected static Thread.UncaughtExceptionHandler f21381b = null;

    /* JADX INFO: renamed from: c */
    public static final String f21382c = "__badApkVersion__9.450";

    /* JADX INFO: renamed from: d */
    public static final String f21383d = "previousProxyVersion";

    /* JADX INFO: renamed from: e */
    protected static final String f21384e = "__xadsdk__remote__final__";

    /* JADX INFO: renamed from: f */
    protected static final String f21385f = "bdxadsdk.jar";

    /* JADX INFO: renamed from: g */
    protected static final String f21386g = "__xadsdk__remote__final__builtin__.jar";

    /* JADX INFO: renamed from: h */
    protected static final String f21387h = "__xadsdk__remote__final__builtinversion__.jar";

    /* JADX INFO: renamed from: i */
    protected static final String f21388i = "__xadsdk__remote__final__downloaded__.jar";

    /* JADX INFO: renamed from: j */
    protected static final String f21389j = "__xadsdk__remote__final__running__.jar";

    /* JADX INFO: renamed from: k */
    public static final String f21390k = "OK";

    /* JADX INFO: renamed from: l */
    public static final String f21391l = "ERROR";

    /* JADX INFO: renamed from: m */
    public static final String f21392m = "APK_INFO";

    /* JADX INFO: renamed from: n */
    public static final String f21393n = "CODE";

    /* JADX INFO: renamed from: o */
    public static final String f21394o = "success";

    /* JADX INFO: renamed from: p */
    protected static volatile C5737bp f21395p = null;

    /* JADX INFO: renamed from: q */
    protected static volatile C5737bp f21396q = null;

    /* JADX INFO: renamed from: r */
    protected static volatile Class f21397r = null;

    /* JADX INFO: renamed from: s */
    protected static String f21398s = null;

    /* JADX INFO: renamed from: t */
    protected static final Handler f21399t = new HandlerC5751cc(Looper.getMainLooper());

    /* JADX INFO: renamed from: x */
    private static final String f21400x = "baidu_sdk_remote";

    /* JADX INFO: renamed from: A */
    private boolean f21401A;

    /* JADX INFO: renamed from: B */
    private CopyOnWriteArrayList<c> f21402B;

    /* JADX INFO: renamed from: C */
    private c f21403C;

    /* JADX INFO: renamed from: u */
    protected Handler f21404u;

    /* JADX INFO: renamed from: v */
    @SuppressLint({"HandlerLeak"})
    protected final Handler f21405v;

    /* JADX INFO: renamed from: w */
    private C5747bz f21406w;

    /* JADX INFO: renamed from: y */
    private final Context f21407y;

    /* JADX INFO: renamed from: z */
    private C5743bv f21408z;

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.cb$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo17907a(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m18367l() {
        try {
            File[] fileArrListFiles = this.f21407y.getFilesDir().listFiles();
            int i = 0;
            while (fileArrListFiles != null) {
                if (i >= fileArrListFiles.length) {
                    return;
                }
                if (fileArrListFiles[i].getAbsolutePath().contains(f21384e) && fileArrListFiles[i].getAbsolutePath().endsWith("dex")) {
                    fileArrListFiles[i].delete();
                }
                i++;
            }
        } catch (Exception e) {
            C5743bv.m18291a().m18307c(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m18372a() {
        return "9.450";
    }

    public C5750cb(Activity activity) {
        this(activity.getApplicationContext());
    }

    public C5750cb(Context context) {
        this.f21408z = C5743bv.m18291a();
        this.f21401A = false;
        this.f21404u = f21399t;
        this.f21402B = new CopyOnWriteArrayList<>();
        this.f21405v = new HandlerC5752cd(this, Looper.getMainLooper());
        this.f21407y = context;
        m18354c(context);
        if (f21381b == null) {
            f21381b = C5770cp.m18404a(context);
            C5770cp.m18404a(context).m18415a(new C5753ce(this));
        }
        if (Thread.getDefaultUncaughtExceptionHandler() instanceof C5770cp) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(f21381b);
    }

    /* JADX INFO: renamed from: c */
    private static void m18354c(Context context) {
        if (TextUtils.isEmpty(f21398s)) {
            f21398s = context.getDir(f21400x, 0).getAbsolutePath() + "/";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public SharedPreferences m18368m() {
        return this.f21407y.getSharedPreferences(C5823z.f21853aN, 0);
    }

    /* JADX INFO: renamed from: b */
    public void m18376b() {
        new File(m18365f()).delete();
    }

    @TargetApi(9)
    /* JADX INFO: renamed from: a */
    public void m18375a(String str) {
        if (f21395p != null) {
            SharedPreferences.Editor editorEdit = m18368m().edit();
            editorEdit.putFloat(f21382c, (float) f21395p.f21314b);
            editorEdit.apply();
        }
    }

    /* JADX INFO: renamed from: n */
    private boolean m18369n() {
        String string = m18368m().getString(f21383d, null);
        return string == null || !string.equals(m18372a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m18342a(boolean z) {
        Message messageObtainMessage = this.f21404u.obtainMessage();
        Bundle bundle = new Bundle();
        bundle.putBoolean("success", z);
        messageObtainMessage.setData(bundle);
        messageObtainMessage.what = 0;
        this.f21404u.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: renamed from: c */
    public static String m18353c() {
        if (TextUtils.isEmpty(f21398s)) {
            return "";
        }
        return f21398s + f21386g;
    }

    /* JADX INFO: renamed from: d */
    public static String m18359d() {
        if (TextUtils.isEmpty(f21398s)) {
            return "";
        }
        return f21398s + f21387h;
    }

    /* JADX INFO: renamed from: e */
    public void m18377e() throws a, b {
        this.f21408z.m18294a(f21380a, "start load assets file");
        m18360d(this.f21407y);
        String strM18353c = m18353c();
        C5742bu c5742bu = new C5742bu(strM18353c, this.f21407y);
        if (C5741bt.m18278a(c5742bu)) {
            this.f21408z.m18294a(f21380a, "assets file can read ,will use it ");
            if (m18357c(c5742bu)) {
                m18352b(true);
                return;
            }
            return;
        }
        throw new b("loadBuiltInApk failed: " + strM18353c);
    }

    /* JADX INFO: renamed from: d */
    private static synchronized void m18360d(Context context) throws b {
        try {
            try {
                String strM18353c = m18353c();
                double dM18346b = m18346b(strM18353c);
                C5743bv.m18291a().m18294a(f21380a, "copy assets,compare version=" + Double.valueOf("9.450") + "remote=" + dM18346b);
                if (Double.valueOf("9.450").doubleValue() != dM18346b) {
                    C5742bu c5742bu = new C5742bu(strM18353c, context);
                    if (c5742bu.exists()) {
                        c5742bu.delete();
                    }
                    C5741bt.m18276a(context, f21385f, strM18353c);
                }
            } catch (Exception e) {
                throw new b("loadBuiltInApk failed: " + e.toString());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m18337a(C5742bu c5742bu) throws a {
        Class<?> clsM18289b = c5742bu.m18289b();
        synchronized (this) {
            f21396q = new C5737bp(clsM18289b, this.f21407y);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m18347b(C5742bu c5742bu) throws Throwable {
        this.f21408z.m18294a(f21380a, "len=" + c5742bu.length() + ", path=" + c5742bu.getAbsolutePath());
        if (f21395p == null) {
            String strM18336a = m18336a(this.f21407y);
            C5742bu c5742bu2 = new C5742bu(strM18336a, this.f21407y);
            if (c5742bu2.exists()) {
                c5742bu2.delete();
            }
            try {
                C5741bt.m18277a(new FileInputStream(c5742bu), strM18336a);
            } catch (Exception e) {
                this.f21408z.m18307c(e);
            }
            f21395p = new C5737bp(c5742bu2.m18289b(), this.f21407y);
            try {
                IXAdContainerFactory iXAdContainerFactoryM18254a = f21395p.m18254a();
                this.f21408z.m18294a(f21380a, "preloaded apk.version=" + iXAdContainerFactoryM18254a.getRemoteVersion());
                return;
            } catch (a e2) {
                this.f21408z.m18294a(f21380a, "preload local apk " + c5742bu.getAbsolutePath() + " failed, msg:" + e2.getMessage() + ", v=" + f21395p.f21314b);
                m18375a(e2.getMessage());
                throw e2;
            }
        }
        this.f21408z.m18294a(f21380a, "mApkBuilder already initialized, version: " + f21395p.f21314b);
    }

    /* JADX INFO: renamed from: c */
    private boolean m18357c(C5742bu c5742bu) throws a {
        synchronized (this) {
            m18347b(c5742bu);
            this.f21408z.m18294a(f21380a, "loaded: " + c5742bu.getPath());
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    private boolean m18370o() {
        try {
            if (!C5741bt.m18279a(m18353c())) {
                if (!C5741bt.m18279a(m18365f())) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            this.f21408z.m18296a(e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m18352b(boolean z) {
        if (!z && !m18370o()) {
            this.f21401A = true;
        } else {
            m18343a(z, z ? "apk Successfully Loaded" : "apk Load Failed");
        }
        if (this.f21401A) {
            C5726be.m18169a().m18171a((AbstractRunnableC5799j) new C5754cf(this, z));
        } else {
            C5726be.m18169a().m18173a(new C5755cg(this, z), 5L, TimeUnit.SECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m18356c(boolean z) {
        double d;
        if (z) {
            try {
                d = f21395p.f21314b;
            } catch (Exception unused) {
                return;
            }
        } else {
            d = 0.0d;
        }
        C5708ao.m18000a(d, new C5756ch(this, d), new C5757ci(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m18343a(boolean z, String str) {
        try {
            C5770cp.m18404a(this.f21407y).m18418c();
            CopyOnWriteArrayList<c> copyOnWriteArrayList = this.f21402B;
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                for (int i = 0; i < this.f21402B.size(); i++) {
                    c cVar = this.f21402B.get(i);
                    if (cVar != null) {
                        cVar.mo17907a(z);
                    }
                }
            }
            CopyOnWriteArrayList<c> copyOnWriteArrayList2 = this.f21402B;
            if (copyOnWriteArrayList2 != null) {
                copyOnWriteArrayList2.clear();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18336a(Context context) {
        if (TextUtils.isEmpty(f21398s)) {
            f21398s = context.getDir(f21400x, 0).getAbsolutePath() + "/";
        }
        if (TextUtils.isEmpty(f21398s)) {
            return "";
        }
        return f21398s + f21389j;
    }

    /* JADX INFO: renamed from: f */
    public static String m18365f() {
        if (TextUtils.isEmpty(f21398s)) {
            return "";
        }
        return f21398s + f21388i;
    }

    /* JADX INFO: renamed from: g */
    public void m18378g() throws a {
        if (m18379h() != 2 && m18371p()) {
            this.f21408z.m18294a(f21380a, "load downloaded file success,use it");
            m18352b(true);
            return;
        }
        this.f21408z.m18294a(f21380a, "no downloaded file yet, use built-in apk file");
        try {
            m18377e();
        } catch (b e) {
            this.f21408z.m18294a(f21380a, "loadBuiltInApk failed: " + e.toString());
            throw new a("load built-in apk failed" + e.toString());
        }
    }

    /* JADX INFO: renamed from: h */
    public int m18379h() {
        return this.f21407y.getApplicationContext().getSharedPreferences("baidu_cloudControlConfig", 0).getInt("baidu_cloudConfig_pktype", 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public boolean m18371p() {
        C5742bu c5742bu = new C5742bu(m18365f(), this.f21407y);
        if (!C5741bt.m18278a(c5742bu)) {
            return false;
        }
        try {
            if (m18369n()) {
                throw new a("XAdApkLoader upgraded, drop stale downloaded file, use built-in instead");
            }
            synchronized (this) {
                try {
                    this.f21408z.m18294a(f21380a, "loadDownloadedOrBuiltInApk len=" + c5742bu.length() + ", path=" + c5742bu.getAbsolutePath());
                    m18347b(c5742bu);
                    double d = (double) m18368m().getFloat(f21382c, -1.0f);
                    this.f21408z.m18294a(f21380a, "downloadedApkFile.getApkVersion(): " + c5742bu.m18290c() + ", badApkVersion: " + d);
                    if (c5742bu.m18290c() == d) {
                        throw new a("downloaded file marked bad, drop it and use built-in");
                    }
                    this.f21408z.m18294a(f21380a, "loaded: " + c5742bu.getPath());
                } finally {
                }
            }
            return true;
        } catch (a e) {
            this.f21408z.m18294a(f21380a, "load downloaded apk failed: " + e.toString() + ", fallback to built-in");
            if (c5742bu.exists()) {
                c5742bu.delete();
            }
            m18382k();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m18338a(C5747bz c5747bz) {
        if (c5747bz.m18323a().booleanValue()) {
            C5745bx c5745bxM18314a = C5745bx.m18314a(this.f21407y, c5747bz, f21398s, this.f21405v);
            if (!c5745bxM18314a.isAlive()) {
                this.f21408z.m18294a(f21380a, "XApkDownloadThread starting ...");
                c5745bxM18314a.start();
            } else {
                this.f21408z.m18294a(f21380a, "XApkDownloadThread already started");
                c5745bxM18314a.m18320a(c5747bz.m18325c());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m18348b(c cVar, Handler handler) throws a, b {
        CopyOnWriteArrayList<c> copyOnWriteArrayList = this.f21402B;
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.contains(cVar)) {
            this.f21402B.add(cVar);
        }
        this.f21404u = handler;
        if (f21395p == null) {
            m18378g();
        } else {
            m18352b(true);
        }
    }

    @TargetApi(9)
    /* JADX INFO: renamed from: a */
    public void m18374a(c cVar, Handler handler) {
        C5726be.m18169a().m18171a((AbstractRunnableC5799j) new C5758cj(this, cVar, handler));
    }

    /* JADX INFO: renamed from: a */
    public void m18373a(c cVar) {
        m18374a(cVar, f21399t);
    }

    /* JADX INFO: renamed from: i */
    public IXAdContainerFactory m18380i() {
        return m18334a(f21395p);
    }

    /* JADX INFO: renamed from: j */
    public IXAdContainerFactory m18381j() {
        return m18334a(f21396q);
    }

    /* JADX INFO: renamed from: a */
    private IXAdContainerFactory m18334a(C5737bp c5737bp) {
        if (c5737bp == null) {
            return null;
        }
        try {
            return c5737bp.m18254a();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public void m18382k() {
        if (f21395p != null) {
            f21395p.m18255b();
            f21395p = null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.cb$a */
    public static final class a extends Exception {

        /* JADX INFO: renamed from: a */
        private static final long f21409a = 2978543166232984104L;

        public a(String str) {
            C5743bv.m18291a().m18305c(str);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.cb$b */
    public static final class b extends Exception {

        /* JADX INFO: renamed from: a */
        private static final long f21410a = -7838296421993681751L;

        public b(String str) {
            C5743bv.m18291a().m18305c(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static double m18345b(Context context) throws Throwable {
        try {
            m18354c(context);
            double dM18346b = m18346b(m18365f());
            String strM18359d = m18359d();
            if (Double.valueOf("9.450").doubleValue() > m18346b(strM18359d)) {
                C5742bu c5742bu = new C5742bu(strM18359d, context);
                if (c5742bu.exists()) {
                    c5742bu.delete();
                }
                C5741bt.m18276a(context, f21385f, strM18359d);
            }
            return Math.max(dM18346b, m18346b(m18359d()));
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    /* JADX INFO: renamed from: b */
    public static double m18346b(String str) throws Throwable {
        JarFile jarFile = null;
        try {
            try {
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
        }
        if (!C5763co.f21455d.booleanValue()) {
            return Double.valueOf("9.450").doubleValue();
        }
        File file = new File(str);
        if (C5741bt.m18278a(file)) {
            JarFile jarFile2 = new JarFile(file);
            try {
                double d = Double.parseDouble(jarFile2.getManifest().getMainAttributes().getValue("Implementation-Version"));
                if (d > 0.0d) {
                    try {
                        jarFile2.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    return d;
                }
                jarFile = jarFile2;
            } catch (Exception unused2) {
                jarFile = jarFile2;
                if (jarFile != null) {
                    jarFile.close();
                }
                return 0.0d;
            } catch (Throwable th2) {
                th = th2;
                jarFile = jarFile2;
                if (jarFile != null) {
                    try {
                        jarFile.close();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
                throw th;
            }
        }
        if (jarFile != null) {
            jarFile.close();
        }
        return 0.0d;
    }
}
