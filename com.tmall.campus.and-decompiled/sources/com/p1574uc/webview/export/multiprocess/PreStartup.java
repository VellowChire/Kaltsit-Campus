package com.p1574uc.webview.export.multiprocess;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import com.p1574uc.webview.export.multiprocess.InterfaceC23737b;
import com.p1574uc.webview.export.multiprocess.helper.C23738a;
import com.p1574uc.webview.export.multiprocess.helper.C23740c;
import com.p1574uc.webview.export.multiprocess.helper.C23742e;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.concurrent.Executor;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public class PreStartup implements InterfaceC23737b {
    private static final String TAG = "PreStartup";
    private static ServiceConnectionC23731a[] sChildSvcConnections;
    private static C23732b[] sLauncherThreads;
    private static C23733c sServiceConfig;
    private static boolean sU4CoreIsRunning;

    /* JADX INFO: renamed from: com.uc.webview.export.multiprocess.PreStartup$d */
    /* JADX INFO: compiled from: U4Source */
    public static class C23734d {

        /* JADX INFO: renamed from: a */
        int f74237a;

        /* JADX INFO: renamed from: b */
        String f74238b;

        public C23734d(int i, String str) {
            this.f74237a = i;
            this.f74238b = str;
        }

        public final String toString() {
            return "[" + InterfaceC23737b.a.m81740a(this.f74237a) + ", " + this.f74238b + "]";
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.export.multiprocess.PreStartup$c */
    /* JADX INFO: compiled from: U4Source */
    public static class C23733c {

        /* JADX INFO: renamed from: a */
        boolean f74236a = C23742e.m81770a("ALT");

        /* JADX WARN: Code restructure failed: missing block: B:44:0x00c4, code lost:
        
            com.p1574uc.webview.export.multiprocess.helper.C23740c.m81756c(com.p1574uc.webview.export.multiprocess.PreStartup.TAG, "No. %d svc cls name is empty", java.lang.Integer.valueOf(r7));
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00e6, code lost:
        
            com.p1574uc.webview.export.multiprocess.helper.C23740c.m81754b(com.p1574uc.webview.export.multiprocess.PreStartup.TAG, "No. %d proc id is empty", java.lang.Integer.valueOf(r7));
         */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final C23734d[] m81724a() {
            int i;
            try {
                if (!C23742e.m81770a("enable")) {
                    C23740c.m81748a(PreStartup.TAG, "PreStartup is disable");
                    return null;
                }
                C23740c.m81754b(PreStartup.TAG, "ALT: %b", Boolean.valueOf(this.f74236a));
                String strM81763a = C23742e.m81763a("proc_ids", "");
                if (!TextUtils.isEmpty(strM81763a)) {
                    C23740c.m81754b(PreStartup.TAG, "ProcIDs: %s", strM81763a);
                    String[] strArrSplit = strM81763a.split(SymbolExpUtil.SYMBOL_COMMA);
                    if (strArrSplit.length != 0) {
                        String strM81763a2 = C23742e.m81763a("svc_names", "");
                        if (!TextUtils.isEmpty(strM81763a2)) {
                            C23740c.m81754b(PreStartup.TAG, "SvcClsNames: %s", strM81763a2);
                            String[] strArrSplit2 = strM81763a2.split(SymbolExpUtil.SYMBOL_COMMA);
                            if (strArrSplit2.length != 0 && strArrSplit.length == strArrSplit2.length) {
                                C23734d[] c23734dArr = new C23734d[3];
                                int i2 = 0;
                                while (true) {
                                    if (i2 < strArrSplit.length) {
                                        String strTrim = strArrSplit[i2];
                                        if (strTrim != null) {
                                            strTrim = strTrim.trim();
                                        }
                                        if (strTrim != null && strTrim.length() != 0) {
                                            i = Integer.parseInt(strTrim);
                                            if (i >= 0 && i < 3) {
                                                if (c23734dArr[i] != null) {
                                                    C23740c.m81756c(PreStartup.TAG, "No. %d proc id(%d) is duplicate", Integer.valueOf(i2), Integer.valueOf(i));
                                                    break;
                                                }
                                                String strTrim2 = strArrSplit2[i2];
                                                if (strTrim2 != null) {
                                                    strTrim2 = strTrim2.trim();
                                                }
                                                if (strTrim2 == null || strTrim2.length() == 0) {
                                                    break;
                                                }
                                                C23734d c23734d = new C23734d(i, strTrim2);
                                                c23734dArr[i] = c23734d;
                                                C23740c.m81750a(PreStartup.TAG, "Found service setting: %s", c23734d);
                                                i2++;
                                            } else {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                                C23740c.m81756c(PreStartup.TAG, "No. %d proc id(%d) is invalid", Integer.valueOf(i2), Integer.valueOf(i));
                                if (i2 == strArrSplit.length) {
                                    return c23734dArr;
                                }
                            }
                        }
                    }
                }
                C23740c.m81752b(PreStartup.TAG, "PreStartup is disable or can't found service setting");
                return null;
            } catch (Throwable th) {
                C23740c.m81753b(PreStartup.TAG, "Parse service config from SharedPreferences exception", th);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.export.multiprocess.PreStartup$a */
    /* JADX INFO: compiled from: U4Source */
    public static class ServiceConnectionC23731a implements ServiceConnection {

        /* JADX INFO: renamed from: m */
        private static Handler f74212m;

        /* JADX INFO: renamed from: a */
        Context f74213a;

        /* JADX INFO: renamed from: b */
        C23734d f74214b;

        /* JADX INFO: renamed from: c */
        Handler f74215c;

        /* JADX INFO: renamed from: d */
        boolean f74216d;

        /* JADX INFO: renamed from: f */
        ComponentName f74218f;

        /* JADX INFO: renamed from: g */
        IBinder f74219g;

        /* JADX INFO: renamed from: h */
        ServiceConnection f74220h;

        /* JADX INFO: renamed from: i */
        long f74221i;

        /* JADX INFO: renamed from: j */
        long f74222j;

        /* JADX INFO: renamed from: k */
        final String f74223k;

        /* JADX INFO: renamed from: e */
        int f74217e = 0;

        /* JADX INFO: renamed from: l */
        final Executor f74224l = new Executor() { // from class: com.uc.webview.export.multiprocess.PreStartup.a.1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                ServiceConnectionC23731a.this.f74215c.post(runnable);
            }
        };

        /* JADX INFO: renamed from: a */
        private static String m81715a(int i) {
            if (i == 0) {
                return "IDLE";
            }
            if (i == 1) {
                return "BIND";
            }
            if (i == 2) {
                return "BINDING";
            }
            if (i == 3) {
                return "BIND_FAILED";
            }
            if (i == 4) {
                return "CONNECTED";
            }
            if (i == 5) {
                return "DIS_CONNECTED";
            }
            return "UnknownState_".concat(String.valueOf(i));
        }

        public ServiceConnectionC23731a(Context context, C23734d c23734d) {
            this.f74223k = "PreStartup." + InterfaceC23737b.a.m81740a(c23734d.f74237a);
            this.f74213a = context;
            this.f74214b = c23734d;
            this.f74215c = PreStartup.getLauncherHandlerImpl(c23734d.f74237a);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m81722a() {
            int i = this.f74217e;
            return (i == 3 || i == 5) ? false : true;
        }

        /* JADX INFO: renamed from: b */
        private void m81718b(int i) {
            C23740c.m81754b(this.f74223k, "state changed: %s -> %s", m81715a(this.f74217e), m81715a(i));
            this.f74217e = i;
        }

        /* JADX INFO: renamed from: b */
        public final void m81723b() {
            if (Looper.myLooper() != this.f74215c.getLooper()) {
                this.f74215c.post(new Runnable() { // from class: com.uc.webview.export.multiprocess.PreStartup.a.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        ServiceConnectionC23731a.this.m81720c();
                    }
                });
            } else {
                m81720c();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public void m81720c() {
            if (this.f74216d) {
                C23740c.m81754b(this.f74223k, "unbindService %s", this.f74218f);
                try {
                    this.f74213a.unbindService(this);
                } catch (Throwable unused) {
                }
                this.f74216d = false;
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            C23740c.m81748a(this.f74223k, "onServiceConnected");
            this.f74222j = System.currentTimeMillis();
            this.f74215c.post(new Runnable() { // from class: com.uc.webview.export.multiprocess.PreStartup.a.5
                @Override // java.lang.Runnable
                public final void run() {
                    ServiceConnectionC23731a.m81717a(ServiceConnectionC23731a.this, iBinder);
                }
            });
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            C23740c.m81748a(this.f74223k, "onServiceDisconnected");
            this.f74215c.post(new Runnable() { // from class: com.uc.webview.export.multiprocess.PreStartup.a.6
                @Override // java.lang.Runnable
                public final void run() {
                    ServiceConnectionC23731a.m81721c(ServiceConnectionC23731a.this);
                }
            });
        }

        public final String toString() {
            return "[" + this.f74214b + ", " + m81715a(this.f74217e) + ", " + m81722a() + "]";
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m81716a(ServiceConnectionC23731a serviceConnectionC23731a) {
            if (serviceConnectionC23731a.f74217e != 0) {
                C23740c.m81752b(serviceConnectionC23731a.f74223k, "startOnLauncherThread: call ChildServiceConnection.start() again!");
                return;
            }
            serviceConnectionC23731a.f74218f = new ComponentName(serviceConnectionC23731a.f74213a.getPackageName(), serviceConnectionC23731a.f74214b.f74238b);
            Intent intent = new Intent();
            intent.setComponent(serviceConnectionC23731a.f74218f);
            serviceConnectionC23731a.m81718b(1);
            C23740c.m81754b(serviceConnectionC23731a.f74223k, "startOnLauncherThread: %s...", serviceConnectionC23731a.f74218f);
            serviceConnectionC23731a.f74221i = System.currentTimeMillis();
            Context context = serviceConnectionC23731a.f74213a;
            if (f74212m == null) {
                HandlerThread handlerThread = new HandlerThread("U4SvcBindHandler");
                handlerThread.start();
                f74212m = new Handler(handlerThread.getLooper());
            }
            boolean zM81741a = C23738a.m81741a(context, intent, serviceConnectionC23731a, f74212m);
            serviceConnectionC23731a.f74216d = zM81741a;
            if (zM81741a) {
                serviceConnectionC23731a.m81718b(2);
            } else {
                serviceConnectionC23731a.m81718b(3);
            }
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m81717a(ServiceConnectionC23731a serviceConnectionC23731a, IBinder iBinder) {
            C23740c.m81748a(serviceConnectionC23731a.f74223k, "onServiceConnectedOnLauncherThread");
            serviceConnectionC23731a.f74219g = iBinder;
            serviceConnectionC23731a.m81718b(4);
            ServiceConnection serviceConnection = serviceConnectionC23731a.f74220h;
            if (serviceConnection != null) {
                serviceConnection.onServiceConnected(serviceConnectionC23731a.f74218f, serviceConnectionC23731a.f74219g);
            }
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m81721c(ServiceConnectionC23731a serviceConnectionC23731a) {
            C23740c.m81748a(serviceConnectionC23731a.f74223k, "onServiceDisconnectedOnLauncherThread");
            serviceConnectionC23731a.m81718b(5);
            ServiceConnection serviceConnection = serviceConnectionC23731a.f74220h;
            if (serviceConnection != null) {
                serviceConnection.onServiceDisconnected(serviceConnectionC23731a.f74218f);
            }
            serviceConnectionC23731a.m81723b();
        }
    }

    public static void setContext(Context context) {
        C23742e.m81767a(context);
    }

    public static void startup() {
        startup(C23742e.m81759a());
    }

    @Api
    public static void startup(Context context) {
        if (context == null) {
            return;
        }
        String strM81771b = C23742e.m81771b(context);
        if (TextUtils.isEmpty(strM81771b) || strM81771b.contains(SymbolExpUtil.SYMBOL_COLON)) {
            return;
        }
        synchronized (PreStartup.class) {
            startupSync(context);
        }
    }

    private static void startupSync(Context context) {
        if (sU4CoreIsRunning) {
            C23740c.m81752b(TAG, "U4 core is running, ignore startup");
            return;
        }
        if (sServiceConfig != null) {
            return;
        }
        C23742e.m81767a(context);
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
        } catch (Throwable unused) {
        }
        C23733c c23733c = new C23733c();
        sServiceConfig = c23733c;
        C23734d[] c23734dArrM81724a = c23733c.m81724a();
        if (c23734dArrM81724a == null) {
            return;
        }
        sLauncherThreads = new C23732b[3];
        sChildSvcConnections = new ServiceConnectionC23731a[3];
        int[] iArr = {1, 0, 2};
        for (int i = 0; i < 3; i++) {
            int i2 = iArr[i];
            int length = c23734dArrM81724a.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                C23734d c23734d = c23734dArrM81724a[i3];
                if (c23734d != null && c23734d.f74237a == i2) {
                    final ServiceConnectionC23731a serviceConnectionC23731a = new ServiceConnectionC23731a(context, c23734d);
                    sChildSvcConnections[c23734d.f74237a] = serviceConnectionC23731a;
                    C23740c.m81750a(serviceConnectionC23731a.f74223k, "start(launcher: %s)...", serviceConnectionC23731a.f74215c);
                    serviceConnectionC23731a.f74215c.post(new Runnable() { // from class: com.uc.webview.export.multiprocess.PreStartup.a.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            ServiceConnectionC23731a.m81716a(ServiceConnectionC23731a.this);
                        }
                    });
                    break;
                }
                i3++;
            }
        }
    }

    public static void setEnable(boolean z) {
        if (C23742e.m81759a() == null) {
            return;
        }
        C23740c.m81754b(TAG, "setEnable(%b)", Boolean.valueOf(z));
        C23742e.m81769a("enable", z);
    }

    private static void stopUnwantedService(int i, int[] iArr, String[] strArr) {
        if (C23742e.m81759a() == null) {
            return;
        }
        C23740c.m81748a(TAG, "stopUnwantedService");
        synchronized (PreStartup.class) {
            int i2 = 0;
            try {
                if (i <= 0) {
                    if (sChildSvcConnections != null) {
                        while (true) {
                            ServiceConnectionC23731a[] serviceConnectionC23731aArr = sChildSvcConnections;
                            if (i2 >= serviceConnectionC23731aArr.length) {
                                break;
                            }
                            ServiceConnectionC23731a serviceConnectionC23731a = serviceConnectionC23731aArr[i2];
                            if (serviceConnectionC23731a != null) {
                                serviceConnectionC23731a.m81723b();
                                sChildSvcConnections[i2] = null;
                            }
                            i2++;
                        }
                        sChildSvcConnections = null;
                    }
                } else if (sChildSvcConnections != null) {
                    int i3 = 0;
                    while (true) {
                        ServiceConnectionC23731a[] serviceConnectionC23731aArr2 = sChildSvcConnections;
                        if (i3 >= serviceConnectionC23731aArr2.length) {
                            break;
                        }
                        ServiceConnectionC23731a serviceConnectionC23731a2 = serviceConnectionC23731aArr2[i3];
                        if (serviceConnectionC23731a2 != null) {
                            int length = iArr.length;
                            int i4 = 0;
                            while (true) {
                                if (i4 >= length) {
                                    C23740c.m81754b(serviceConnectionC23731a2.f74223k, "no need anymore - %s", serviceConnectionC23731a2.f74214b);
                                    serviceConnectionC23731a2.m81723b();
                                    sChildSvcConnections[i3] = null;
                                    break;
                                } else if (iArr[i4] == serviceConnectionC23731a2.f74214b.f74237a) {
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                        }
                        i3++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void updateSetting(int i, int[] iArr, String[] strArr, boolean z) {
        if (C23742e.m81759a() == null) {
            return;
        }
        C23742e.m81769a("enable", i > 0);
        synchronized (PreStartup.class) {
            try {
                C23742e.m81769a("ALT", z);
                if (i <= 0) {
                    C23740c.m81752b(TAG, "updateSetting: disable");
                    C23742e.m81772b("proc_ids", "");
                    C23742e.m81772b("svc_names", "");
                } else {
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < i; i2++) {
                        sb.append(iArr[i2]);
                        sb.append(DinamicTokenizer.TokenCMA);
                    }
                    sb.setLength(sb.length() - 1);
                    String string = sb.toString();
                    C23742e.m81772b("proc_ids", string);
                    sb.setLength(0);
                    for (int i3 = 0; i3 < i; i3++) {
                        sb.append(strArr[i3]);
                        sb.append(DinamicTokenizer.TokenCMA);
                    }
                    sb.setLength(sb.length() - 1);
                    String string2 = sb.toString();
                    C23742e.m81772b("svc_names", string2);
                    C23740c.m81754b(TAG, "updateSetting: [%s] [%s]", string, string2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void updateSettingAndStopUnwantedService(int i, int[] iArr, String[] strArr, boolean z) {
        if (C23742e.m81759a() == null) {
            return;
        }
        updateSetting(i, iArr, strArr, z);
        stopUnwantedService(i, iArr, strArr);
    }

    public static boolean connectionValid(int i) {
        synchronized (PreStartup.class) {
            try {
                sU4CoreIsRunning = true;
                ServiceConnectionC23731a[] serviceConnectionC23731aArr = sChildSvcConnections;
                if (serviceConnectionC23731aArr != null && i >= 0 && i < serviceConnectionC23731aArr.length) {
                    ServiceConnectionC23731a serviceConnectionC23731a = serviceConnectionC23731aArr[i];
                    if (serviceConnectionC23731a == null) {
                        C23740c.m81754b(TAG, "Can't find connection for proc id %d", Integer.valueOf(i));
                    } else {
                        C23740c.m81754b(TAG, "check connection: %s", serviceConnectionC23731a);
                        return serviceConnectionC23731a.m81722a();
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int bind(int i, ServiceConnection serviceConnection) {
        final ServiceConnectionC23731a serviceConnectionC23731a;
        synchronized (PreStartup.class) {
            try {
                ServiceConnectionC23731a[] serviceConnectionC23731aArr = sChildSvcConnections;
                if (serviceConnectionC23731aArr == null || i < 0 || i >= serviceConnectionC23731aArr.length || (serviceConnectionC23731a = serviceConnectionC23731aArr[i]) == null || !serviceConnectionC23731a.m81722a()) {
                    return -1;
                }
                if (Looper.myLooper() != serviceConnectionC23731a.f74215c.getLooper()) {
                    throw new RuntimeException("bindService must be called in the launcher thread");
                }
                int i2 = 1;
                C23740c.m81754b(serviceConnectionC23731a.f74223k, "bindService %s...", serviceConnectionC23731a.f74218f);
                serviceConnectionC23731a.f74220h = serviceConnection;
                int i3 = serviceConnectionC23731a.f74217e;
                if (i3 == 3) {
                    i2 = 0;
                } else if (i3 == 4) {
                    serviceConnectionC23731a.f74215c.post(new Runnable() { // from class: com.uc.webview.export.multiprocess.PreStartup.a.4
                        @Override // java.lang.Runnable
                        public final void run() {
                            ServiceConnectionC23731a serviceConnectionC23731a2 = ServiceConnectionC23731a.this;
                            ServiceConnection serviceConnection2 = serviceConnectionC23731a2.f74220h;
                            if (serviceConnection2 != null) {
                                serviceConnection2.onServiceConnected(serviceConnectionC23731a2.f74218f, serviceConnectionC23731a2.f74219g);
                            }
                        }
                    });
                }
                return i2;
            } finally {
            }
        }
    }

    public static void unbind(int i) {
        ServiceConnectionC23731a serviceConnectionC23731a;
        synchronized (PreStartup.class) {
            try {
                ServiceConnectionC23731a[] serviceConnectionC23731aArr = sChildSvcConnections;
                if (serviceConnectionC23731aArr != null && i >= 0 && i < serviceConnectionC23731aArr.length && (serviceConnectionC23731a = serviceConnectionC23731aArr[i]) != null) {
                    serviceConnectionC23731a.m81723b();
                    sChildSvcConnections[i] = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static HandlerThread getLauncherHandlerThread(int i) {
        HandlerThread handlerThread;
        synchronized (PreStartup.class) {
            sU4CoreIsRunning = true;
            C23732b orCreateLauncherThreadImpl = getOrCreateLauncherThreadImpl(i);
            handlerThread = orCreateLauncherThreadImpl == null ? null : orCreateLauncherThreadImpl.f74233b;
        }
        return handlerThread;
    }

    /* JADX INFO: renamed from: com.uc.webview.export.multiprocess.PreStartup$b */
    /* JADX INFO: compiled from: U4Source */
    public static class C23732b {

        /* JADX INFO: renamed from: a */
        final Object f74232a;

        /* JADX INFO: renamed from: b */
        final HandlerThread f74233b;

        /* JADX INFO: renamed from: c */
        final Handler f74234c;

        public C23732b(String str) {
            Object obj = new Object();
            this.f74232a = obj;
            HandlerThread handlerThread = new HandlerThread(str) { // from class: com.uc.webview.export.multiprocess.PreStartup.b.1
                @Override // android.os.HandlerThread
                public final void onLooperPrepared() {
                    synchronized (C23732b.this.f74232a) {
                        C23732b.this.f74232a.notify();
                    }
                }
            };
            this.f74233b = handlerThread;
            handlerThread.start();
            if (handlerThread.getLooper() == null) {
                try {
                    synchronized (obj) {
                        try {
                            if (handlerThread.getLooper() == null) {
                                obj.wait(10000L);
                            }
                        } finally {
                        }
                    }
                } catch (Throwable th) {
                    C23740c.m81753b(PreStartup.TAG, "mThread.getLooper() failed", th);
                }
            }
            this.f74234c = new Handler(this.f74233b.getLooper());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Handler getLauncherHandlerImpl(int i) {
        C23732b orCreateLauncherThreadImpl = getOrCreateLauncherThreadImpl(i);
        if (orCreateLauncherThreadImpl == null) {
            return null;
        }
        return orCreateLauncherThreadImpl.f74234c;
    }

    private static C23732b getOrCreateLauncherThreadImpl(int i) {
        String str;
        C23732b[] c23732bArr = sLauncherThreads;
        if (c23732bArr == null) {
            return null;
        }
        boolean z = sServiceConfig.f74236a;
        if (!z) {
            i = 0;
        }
        if (c23732bArr[i] == null) {
            if (!z) {
                str = "U4_ProLauncherThread";
            } else if (i == 0) {
                str = "U4_NRProcLauncherThread";
            } else if (i == 1) {
                str = "U4_IRProcLauncherThread";
            } else {
                str = "U4_GProcLauncherThread";
            }
            c23732bArr[i] = new C23732b(str);
        }
        return sLauncherThreads[i];
    }

    public static long getBindTime(int i) {
        ServiceConnectionC23731a serviceConnectionC23731a;
        synchronized (PreStartup.class) {
            try {
                ServiceConnectionC23731a[] serviceConnectionC23731aArr = sChildSvcConnections;
                if (serviceConnectionC23731aArr == null || i < 0 || i >= serviceConnectionC23731aArr.length || (serviceConnectionC23731a = serviceConnectionC23731aArr[i]) == null) {
                    return 0L;
                }
                return serviceConnectionC23731a.f74222j - serviceConnectionC23731a.f74221i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
