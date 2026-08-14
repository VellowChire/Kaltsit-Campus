package com.p1274qq.p1275e.comm.managers.plugin;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.p1274qq.p1275e.comm.constants.Sig;
import com.p1274qq.p1275e.comm.managers.C17398a;
import com.p1274qq.p1275e.comm.managers.status.SDKStatus;
import com.p1274qq.p1275e.comm.p1276pi.POFactory;
import com.p1274qq.p1275e.comm.util.C17410b;
import com.p1274qq.p1275e.comm.util.GDTLogger;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import mtopsdk.xstate.util.XStateConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.utils.Common;

/* JADX INFO: renamed from: com.qq.e.comm.managers.plugin.PM */
/* JADX INFO: loaded from: classes6.dex */
public class C17399PM {
    public static final int CALL_START_BY_DEV = 1;

    /* JADX INFO: renamed from: t */
    public static final Map<Class<?>, String> f64811t = new b();

    /* JADX INFO: renamed from: b */
    public final Context f64813b;

    /* JADX INFO: renamed from: c */
    public String f64814c;

    /* JADX INFO: renamed from: d */
    public File f64815d;

    /* JADX INFO: renamed from: e */
    public volatile int f64816e;

    /* JADX INFO: renamed from: f */
    public DexClassLoader f64817f;

    /* JADX INFO: renamed from: g */
    public RandomAccessFile f64818g;

    /* JADX INFO: renamed from: h */
    public FileLock f64819h;

    /* JADX INFO: renamed from: i */
    public boolean f64820i;

    /* JADX INFO: renamed from: j */
    public volatile POFactory f64821j;

    /* JADX INFO: renamed from: k */
    public int f64822k;

    /* JADX INFO: renamed from: l */
    public int f64823l;

    /* JADX INFO: renamed from: m */
    public Future<Boolean> f64824m;

    /* JADX INFO: renamed from: o */
    public boolean f64826o;

    /* JADX INFO: renamed from: p */
    public String f64827p;

    /* JADX INFO: renamed from: q */
    public JSONObject f64828q;

    /* JADX INFO: renamed from: s */
    public int f64830s;

    /* JADX INFO: renamed from: a */
    public final ExecutorService f64812a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: n */
    public boolean f64825n = false;

    /* JADX INFO: renamed from: r */
    public final C17410b f64829r = new C17410b();

    /* JADX INFO: renamed from: com.qq.e.comm.managers.plugin.PM$a */
    public class a implements Callable<Boolean> {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C17399PM.this.f64829r.m76293c();
            C17407h.m76271b(C17399PM.this.f64813b);
            C17399PM.this.f64829r.m76292b();
            C17399PM.this.m76238i();
            C17399PM.this.f64829r.m76292b();
            if (!C17399PM.this.f64820i) {
                C17399PM c17399pm = C17399PM.this;
                c17399pm.f64820i = c17399pm.tryLockUpdate();
            }
            C17399PM.this.f64829r.m76292b();
            if (C17399PM.this.m76237h()) {
                C17399PM.this.f64823l = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                C17399PM.this.m76234e();
            }
            C17399PM.this.f64829r.m76291a();
            C17399PM.this.f64822k = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.qq.e.comm.managers.plugin.PM$b */
    public class b extends HashMap<Class<?>, String> {
        public b() {
            put(POFactory.class, "com.qq.e.comm.plugin.POFactoryImpl");
        }
    }

    public C17399PM(Context context, InterfaceC17405f interfaceC17405f) {
        this.f64813b = context.getApplicationContext();
        C17408i.m76279a(context);
        m76236g();
    }

    /* JADX INFO: renamed from: b */
    public final void m76231b() {
    }

    /* JADX INFO: renamed from: g */
    public final void m76236g() {
        this.f64825n = false;
        this.f64824m = this.f64812a.submit(new a());
    }

    public <T> T getFactory(Class<T> cls) throws C17404e {
        m76240k();
        Objects.toString(cls);
        ClassLoader classLoaderM76232c = m76232c();
        getClass().getClassLoader();
        if (classLoaderM76232c == null) {
            throw new C17404e("Fail to init GDTADPLugin,PluginClassLoader == null;while loading factory impl for:" + cls);
        }
        try {
            String str = f64811t.get(cls);
            if (TextUtils.isEmpty(str)) {
                throw new C17404e("factory  implemention name is not specified for interface:" + cls.getName());
            }
            Class<?> clsLoadClass = classLoaderM76232c.loadClass(str);
            T tCast = cls.cast(clsLoadClass.getDeclaredMethod("getInstance", Context.class, JSONObject.class).invoke(clsLoadClass, this.f64813b, m76230a()));
            Objects.toString(tCast);
            return tCast;
        } catch (Throwable th) {
            throw new C17404e("Fail to getfactory implement instance for interface:" + cls.getName(), th);
        }
    }

    public POFactory getPOFactory() throws C17404e {
        return getPOFactory(true, false);
    }

    public int getPluginVersion() {
        m76240k();
        return this.f64816e;
    }

    public JSONObject getStartCaller(int i) {
        if (this.f64828q == null) {
            this.f64828q = new JSONObject();
        }
        try {
            this.f64828q.put("scr", i);
        } catch (JSONException unused) {
        }
        return this.f64828q;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m76237h() {
        try {
            System.currentTimeMillis();
            boolean zM76235f = m76235f();
            this.f64829r.m76292b();
            if (zM76235f) {
                this.f64829r.m76292b();
                System.currentTimeMillis();
                return true;
            }
            boolean zM76233d = m76233d();
            this.f64829r.m76292b();
            return zM76233d;
        } catch (Throwable th) {
            try {
                GDTLogger.m76283e("插件加载出现异常", th);
                C17400a.m76243a(th, th.getMessage());
                System.currentTimeMillis();
                return false;
            } finally {
                System.currentTimeMillis();
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m76238i() {
        SharedPreferences sharedPreferences = this.f64813b.getSharedPreferences("start_crash", 0);
        if (sharedPreferences.getInt("crash_count", 0) >= 2) {
            this.f64826o = true;
            sharedPreferences.edit().remove("crash_count").commit();
            GDTLogger.m76282e("加载本地插件");
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m76239j() {
    }

    /* JADX INFO: renamed from: k */
    public final void m76240k() {
        Future<Boolean> future = this.f64824m;
        if (future != null) {
            try {
                future.get();
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    public boolean tryLockUpdate() {
        try {
            File fileM76273d = C17407h.m76273d(this.f64813b);
            if (!fileM76273d.exists()) {
                fileM76273d.createNewFile();
                C17407h.m76266a("lock", fileM76273d);
            }
            if (!fileM76273d.exists()) {
                return false;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(fileM76273d, "rw");
            this.f64818g = randomAccessFile;
            FileLock fileLockTryLock = randomAccessFile.getChannel().tryLock();
            this.f64819h = fileLockTryLock;
            if (fileLockTryLock == null) {
                return false;
            }
            this.f64818g.writeByte(37);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final ClassLoader m76232c() {
        return Sig.ASSET_PLUGIN_SIG == null ? getClass().getClassLoader() : this.f64817f;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m76233d() {
        if (!this.f64820i) {
            return false;
        }
        try {
            this.f64830s = 1;
            Context context = this.f64813b;
            C17401b.m76244a(context, C17407h.m76277h(context), C17407h.m76278i(this.f64813b));
            this.f64814c = Sig.ASSET_PLUGIN_SIG;
            this.f64815d = C17407h.m76277h(this.f64813b);
            this.f64816e = SDKStatus.getBuildInPluginVersion();
            return true;
        } catch (Throwable th) {
            GDTLogger.m76282e("插件初始化失败 ");
            C17400a.m76243a(th, th.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m76234e() {
        File file = this.f64815d;
        if (file != null) {
            file.getAbsolutePath();
        }
        if (this.f64814c == null || this.f64815d == null) {
            this.f64817f = null;
            return;
        }
        try {
            this.f64817f = new DexClassLoader(this.f64815d.getAbsolutePath(), C17407h.m76272c(this.f64813b).getAbsolutePath(), null, getClass().getClassLoader());
            m76239j();
        } catch (Throwable th) {
            GDTLogger.m76283e("插件ClassLoader构造发生异常", th);
            m76231b();
            C17400a.m76243a(th, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m76235f() {
        if (this.f64826o) {
            return false;
        }
        if (this.f64820i) {
            C17406g c17406g = new C17406g(C17407h.m76274e(this.f64813b), C17407h.m76275f(this.f64813b));
            if (c17406g.m76257a(this.f64813b, false)) {
                this.f64830s = 3;
                C17407h.m76263a(this.f64813b);
                c17406g.m76258a(C17407h.m76277h(this.f64813b), C17407h.m76278i(this.f64813b), this.f64813b);
            }
        }
        C17406g c17406g2 = new C17406g(C17407h.m76277h(this.f64813b), C17407h.m76278i(this.f64813b));
        if (!c17406g2.m76257a(this.f64813b, true)) {
            return false;
        }
        if (c17406g2.m76259b() < SDKStatus.getBuildInPluginVersion()) {
            SDKStatus.getBuildInPluginVersion();
            return false;
        }
        if (this.f64830s == 0) {
            this.f64830s = 2;
        }
        this.f64814c = c17406g2.m76256a();
        this.f64816e = c17406g2.m76259b();
        this.f64815d = C17407h.m76277h(this.f64813b);
        this.f64827p = c17406g2.m76260c();
        this.f64825n = true;
        return true;
    }

    public POFactory getPOFactory(boolean z, boolean z2) throws C17404e {
        if (this.f64821j == null) {
            synchronized (this) {
                if (this.f64821j == null) {
                    try {
                        this.f64821j = (POFactory) getFactory(POFactory.class);
                    } catch (C17404e e) {
                        if (!this.f64825n) {
                            throw e;
                        }
                        GDTLogger.m76282e("插件加载错误，回退到内置版本");
                        this.f64826o = true;
                        m76236g();
                        this.f64821j = (POFactory) getFactory(POFactory.class);
                    }
                }
            }
        }
        if (z && this.f64821j != null) {
            this.f64821j.start(getStartCaller(z2 ? 0 : 2));
        }
        return this.f64821j;
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m76230a() {
        JSONObject jSONObject = new JSONObject();
        try {
            int pluginVersion = getPluginVersion();
            if (pluginVersion > 10000) {
                jSONObject.put("vas", this.f64827p);
            }
            jSONObject.put(XStateConstants.KEY_PV, pluginVersion);
            jSONObject.put(Common.sigStr, this.f64814c);
            jSONObject.put("appId", C17398a.m76213b().m76214a());
            jSONObject.put("pn", C17408i.m76279a(this.f64813b));
            jSONObject.put("ict", this.f64822k);
            jSONObject.put("mup", this.f64820i);
            jSONObject.put("ifg", this.f64830s);
            jSONObject.put("pct", this.f64823l);
            jSONObject.put("tcr", this.f64829r.toString());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
