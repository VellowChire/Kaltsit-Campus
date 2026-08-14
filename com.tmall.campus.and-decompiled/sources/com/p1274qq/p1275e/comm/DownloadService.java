package com.p1274qq.p1275e.comm;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import com.p1274qq.p1275e.comm.managers.C17398a;
import com.p1274qq.p1275e.comm.p1276pi.SVSD;
import com.p1274qq.p1275e.comm.util.GDTLogger;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes6.dex */
public class DownloadService extends Service {

    /* JADX INFO: renamed from: a */
    public SVSD f64764a;

    /* JADX INFO: renamed from: b */
    public boolean f64765b = false;

    /* JADX INFO: renamed from: c */
    public LinkedList<C17394b> f64766c = new LinkedList<>();

    /* JADX INFO: renamed from: com.qq.e.comm.DownloadService$a */
    public class RunnableC17393a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C17398a f64767a;

        /* JADX INFO: renamed from: com.qq.e.comm.DownloadService$a$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ SVSD f64769a;

            public a(SVSD svsd) {
                this.f64769a = svsd;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f64769a.onCreate();
                    while (true) {
                        C17394b c17394b = (C17394b) DownloadService.this.f64766c.poll();
                        if (c17394b == null) {
                            DownloadService.this.f64764a = this.f64769a;
                            return;
                        }
                        this.f64769a.onStartCommand(c17394b.f64771a, c17394b.f64772b, c17394b.f64773c);
                    }
                } catch (Throwable th) {
                    GDTLogger.m76286w("DownloadService初始化异常", th);
                }
            }
        }

        public RunnableC17393a(C17398a c17398a) {
            this.f64767a = c17398a;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                SVSD aPKDownloadServiceDelegate = this.f64767a.m76218c().getPOFactory().getAPKDownloadServiceDelegate(DownloadService.this);
                if (aPKDownloadServiceDelegate == null) {
                    GDTLogger.m76285w("DownloadService初始化异常");
                } else {
                    new Handler(Looper.getMainLooper()).post(new a(aPKDownloadServiceDelegate));
                }
            } catch (Throwable th) {
                GDTLogger.m76286w("DownloadService初始化异常", th);
            }
        }
    }

    /* JADX INFO: renamed from: com.qq.e.comm.DownloadService$b */
    public static class C17394b {

        /* JADX INFO: renamed from: a */
        public final Intent f64771a;

        /* JADX INFO: renamed from: b */
        public final int f64772b;

        /* JADX INFO: renamed from: c */
        public final int f64773c;

        public C17394b(Intent intent, int i, int i2) {
            this.f64771a = intent;
            this.f64772b = i;
            this.f64773c = i2;
        }

        public /* synthetic */ C17394b(Intent intent, int i, int i2, RunnableC17393a runnableC17393a) {
            this(intent, i, i2);
        }
    }

    public static void enterAPPDownloadListPage(Context context) {
        if (context == null) {
            GDTLogger.m76282e("enterAPPDownloadListPage 调用异常，context为空");
            return;
        }
        Intent intent = new Intent(context, (Class<?>) DownloadService.class);
        intent.putExtra("GDT_APPID", C17398a.m76213b().m76214a());
        intent.setAction("com.qq.e.comm.ACTION_DOWNLOAD_LIST");
        context.startService(intent);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        SVSD svsd = this.f64764a;
        if (svsd != null) {
            return svsd.onBind(intent);
        }
        if (TextUtils.isEmpty(intent.getStringExtra("GDT_APPID")) || !m76191a(true)) {
            return null;
        }
        return this.f64764a.onBind(intent);
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        SVSD svsd = this.f64764a;
        if (svsd != null) {
            svsd.onConfigurationChanged(configuration);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        SVSD svsd = this.f64764a;
        if (svsd != null) {
            svsd.onDestroy();
        }
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onLowMemory() {
        SVSD svsd = this.f64764a;
        if (svsd != null) {
            svsd.onLowMemory();
        }
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        SVSD svsd = this.f64764a;
        if (svsd != null) {
            svsd.onRebind(intent);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (intent == null) {
            stopSelf(i2);
            return 2;
        }
        if (TextUtils.isEmpty(intent.getStringExtra("GDT_APPID"))) {
            GDTLogger.m76285w("Service onStartCommand 出现异常");
            return 2;
        }
        if (m76191a(false)) {
            return this.f64764a.onStartCommand(intent, i, i2);
        }
        this.f64766c.add(new C17394b(intent, i, i2, null));
        return 2;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        SVSD svsd = this.f64764a;
        if (svsd != null) {
            svsd.onTaskRemoved(intent);
        }
    }

    @Override // android.app.Service, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        SVSD svsd = this.f64764a;
        if (svsd != null) {
            svsd.onTrimMemory(i);
        }
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        SVSD svsd = this.f64764a;
        return svsd != null ? svsd.onUnbind(intent) : super.onUnbind(intent);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m76191a(boolean z) {
        if (this.f64764a != null) {
            return true;
        }
        C17398a c17398aM76213b = C17398a.m76213b();
        if (!c17398aM76213b.m76219d()) {
            return false;
        }
        if (!z) {
            if (this.f64765b) {
                return false;
            }
            this.f64765b = true;
            C17398a.f64798g.submit(new RunnableC17393a(c17398aM76213b));
            return false;
        }
        try {
            SVSD aPKDownloadServiceDelegate = c17398aM76213b.m76218c().getPOFactory().getAPKDownloadServiceDelegate(this);
            this.f64764a = aPKDownloadServiceDelegate;
            aPKDownloadServiceDelegate.onCreate();
            return true;
        } catch (Throwable th) {
            GDTLogger.m76286w("DownloadService初始化异常", th);
            return false;
        }
    }
}
