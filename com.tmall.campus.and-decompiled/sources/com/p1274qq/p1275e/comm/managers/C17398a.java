package com.p1274qq.p1275e.comm.managers;

import android.content.Context;
import android.text.TextUtils;
import com.p1274qq.p1275e.ads.dfa.GDTAppDialogClickListener;
import com.p1274qq.p1275e.comm.managers.GDTAdSdk;
import com.p1274qq.p1275e.comm.managers.devtool.DevTools;
import com.p1274qq.p1275e.comm.managers.plugin.C17399PM;
import com.p1274qq.p1275e.comm.managers.plugin.C17404e;
import com.p1274qq.p1275e.comm.p1276pi.POFactory;
import com.p1274qq.p1275e.comm.util.GDTLogger;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.qq.e.comm.managers.a */
/* JADX INFO: loaded from: classes6.dex */
public class C17398a implements IGDTAdManager {

    /* JADX INFO: renamed from: g */
    public static final ExecutorService f64798g = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: a */
    public volatile boolean f64799a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f64800b;

    /* JADX INFO: renamed from: c */
    public volatile Context f64801c;

    /* JADX INFO: renamed from: d */
    public volatile C17399PM f64802d;

    /* JADX INFO: renamed from: e */
    public volatile DevTools f64803e;

    /* JADX INFO: renamed from: f */
    public volatile String f64804f;

    /* JADX INFO: renamed from: com.qq.e.comm.managers.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ GDTAdSdk.OnStartListener f64805a;

        public a(GDTAdSdk.OnStartListener onStartListener) {
            this.f64805a = onStartListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                POFactory pOFactory = C17398a.this.f64802d.getPOFactory(false, false);
                if (pOFactory != null) {
                    pOFactory.start(C17398a.this.f64802d.getStartCaller(1));
                    GDTAdSdk.OnStartListener onStartListener = this.f64805a;
                    if (onStartListener != null) {
                        onStartListener.onStartSuccess();
                    }
                } else {
                    GDTAdSdk.OnStartListener onStartListener2 = this.f64805a;
                    if (onStartListener2 != null) {
                        onStartListener2.onStartFailed(new Exception("GDTAdSdk start异常"));
                    }
                }
            } catch (C17404e e) {
                GDTLogger.m76283e(e.getMessage(), e);
                GDTAdSdk.OnStartListener onStartListener3 = this.f64805a;
                if (onStartListener3 != null) {
                    onStartListener3.onStartFailed(e);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.qq.e.comm.managers.a$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f64807a;

        public b(boolean z) {
            this.f64807a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C17398a.this.f64802d.getPOFactory(this.f64807a, true);
                C17398a.this.f64800b = true;
            } catch (C17404e e) {
                GDTLogger.m76283e(e.getMessage(), e);
            }
        }
    }

    /* JADX INFO: renamed from: com.qq.e.comm.managers.a$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public static C17398a f64809a = new C17398a(null);
    }

    public C17398a() {
        this.f64799a = false;
        this.f64800b = false;
    }

    /* JADX INFO: renamed from: b */
    public static C17398a m76213b() {
        return c.f64809a;
    }

    /* JADX INFO: renamed from: c */
    public C17399PM m76218c() {
        return this.f64802d;
    }

    /* JADX INFO: renamed from: d */
    public boolean m76219d() {
        if (this.f64799a) {
            return true;
        }
        GDTLogger.m76282e("SDK 尚未初始化，请在 Application 中调用 GDTAdSdk.initWithoutStart() 初始化");
        return false;
    }

    @Override // com.p1274qq.p1275e.comm.managers.IGDTAdManager
    public String getBuyerId(Map<String, Object> map) {
        if (!m76219d()) {
            return "";
        }
        try {
            return this.f64802d.getPOFactory().getBuyerId(map);
        } catch (Exception e) {
            GDTLogger.m76283e("SDK 初始化异常", e);
            return "";
        }
    }

    @Override // com.p1274qq.p1275e.comm.managers.IGDTAdManager
    public DevTools getDevTools() {
        if (this.f64803e == null) {
            this.f64803e = new DevTools();
        }
        return this.f64803e;
    }

    @Override // com.p1274qq.p1275e.comm.managers.IGDTAdManager
    public String getSDKInfo(String str) {
        if (!m76219d()) {
            return "";
        }
        try {
            return this.f64802d.getPOFactory().getSDKInfo(str);
        } catch (Exception e) {
            GDTLogger.m76283e("SDK 初始化异常", e);
            return "";
        }
    }

    @Override // com.p1274qq.p1275e.comm.managers.IGDTAdManager
    public int showOpenOrInstallAppDialog(GDTAppDialogClickListener gDTAppDialogClickListener) {
        if (!this.f64800b) {
            return 0;
        }
        try {
            return this.f64802d.getPOFactory().showOpenOrInstallAppDialog(gDTAppDialogClickListener);
        } catch (Exception e) {
            GDTLogger.m76283e("SDK 初始化异常", e);
            return 0;
        }
    }

    public /* synthetic */ C17398a(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: b */
    public synchronized boolean m76217b(Context context, String str, boolean z) {
        if (this.f64799a) {
            return true;
        }
        if (context == null || TextUtils.isEmpty(str)) {
            GDTLogger.m76282e("GDTADManager初始化错误，context和appId不能为空");
            return false;
        }
        try {
            m76215a(context, str, z);
            this.f64799a = true;
            return true;
        } catch (Throwable th) {
            GDTLogger.m76283e("GDTADManager初始化错误", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76215a(Context context, String str, boolean z) {
        this.f64804f = str;
        this.f64801c = context.getApplicationContext();
        this.f64802d = new C17399PM(this.f64801c, null);
        f64798g.submit(new b(z));
    }

    /* JADX INFO: renamed from: a */
    public String m76214a() {
        return this.f64804f;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m76216a(GDTAdSdk.OnStartListener onStartListener) {
        if (this.f64799a) {
            f64798g.submit(new a(onStartListener));
            return;
        }
        GDTLogger.m76282e("在调用start方法前请先调用initWithoutStart方法");
        if (onStartListener != null) {
            onStartListener.onStartFailed(new Exception("在调用start方法前请先调用initWithoutStart方法"));
        }
    }
}
