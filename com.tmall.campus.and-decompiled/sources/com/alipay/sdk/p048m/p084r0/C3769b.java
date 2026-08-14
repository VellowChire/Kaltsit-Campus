package com.alipay.sdk.p048m.p084r0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.alipay.sdk.p048m.p082q0.InterfaceC3765a;

/* JADX INFO: renamed from: com.alipay.sdk.m.r0.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3769b {

    /* JADX INFO: renamed from: e */
    public static String f5501e = "OpenDeviceId library";

    /* JADX INFO: renamed from: f */
    public static boolean f5502f = false;

    /* JADX INFO: renamed from: b */
    public InterfaceC3765a f5504b;

    /* JADX INFO: renamed from: c */
    public ServiceConnection f5505c;

    /* JADX INFO: renamed from: a */
    public Context f5503a = null;

    /* JADX INFO: renamed from: d */
    public b f5506d = null;

    /* JADX INFO: renamed from: com.alipay.sdk.m.r0.b$a */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                C3769b.this.f5504b = InterfaceC3765a.a.m2851a(iBinder);
                if (C3769b.this.f5506d != null) {
                    C3769b.this.f5506d.m2874a("Deviceid Service Connected", C3769b.this);
                }
                C3769b.this.m2865b("Service onServiceConnected");
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C3769b.this.f5504b = null;
            C3769b.this.m2865b("Service onServiceDisconnected");
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.r0.b$b */
    public interface b<T> {
        /* JADX INFO: renamed from: a */
        void m2874a(T t, C3769b c3769b);
    }

    /* JADX INFO: renamed from: b */
    public String m2869b() {
        if (this.f5503a == null) {
            m2864a("Context is null.");
            throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
        }
        try {
            InterfaceC3765a interfaceC3765a = this.f5504b;
            if (interfaceC3765a != null) {
                return interfaceC3765a.mo2845a();
            }
            return null;
        } catch (RemoteException e) {
            m2864a("getOAID error, RemoteException!");
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public String m2870c() {
        if (this.f5503a == null) {
            m2864a("Context is null.");
            throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
        }
        try {
            InterfaceC3765a interfaceC3765a = this.f5504b;
            if (interfaceC3765a != null) {
                return interfaceC3765a.mo2847b();
            }
            return null;
        } catch (RemoteException e) {
            m2864a("getUDID error, RemoteException!");
            e.printStackTrace();
            return null;
        } catch (Exception e2) {
            m2864a("getUDID error, Exception!");
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public String m2871d() {
        Context context = this.f5503a;
        if (context == null) {
            m2865b("Context is null.");
            throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
        }
        String packageName = context.getPackageName();
        m2865b("liufeng, getVAID package：" + packageName);
        if (packageName == null || packageName.equals("")) {
            m2865b("input package is null!");
            return null;
        }
        try {
            InterfaceC3765a interfaceC3765a = this.f5504b;
            if (interfaceC3765a != null) {
                return interfaceC3765a.mo2848b(packageName);
            }
            return null;
        } catch (RemoteException e) {
            m2864a("getVAID error, RemoteException!");
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m2872e() {
        try {
            if (this.f5504b == null) {
                return false;
            }
            m2865b("Device support opendeviceid");
            return this.f5504b.mo2849c();
        } catch (RemoteException unused) {
            m2864a("isSupport error, RemoteException!");
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m2873f() {
        try {
            this.f5503a.unbindService(this.f5505c);
            m2865b("unBind Service successful");
        } catch (IllegalArgumentException unused) {
            m2864a("unBind Service exception");
        }
        this.f5504b = null;
    }

    /* JADX INFO: renamed from: a */
    public int m2866a(Context context, b<String> bVar) {
        if (context != null) {
            this.f5503a = context;
            this.f5506d = bVar;
            this.f5505c = new a();
            Intent intent = new Intent();
            intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
            if (this.f5503a.bindService(intent, this.f5505c, 1)) {
                m2865b("bindService Successful!");
                return 1;
            }
            m2865b("bindService Failed!");
            return -1;
        }
        throw new NullPointerException("Context can not be null.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m2865b(String str) {
        if (f5502f) {
            Log.i(f5501e, str);
        }
    }

    /* JADX INFO: renamed from: a */
    public String m2867a() {
        Context context = this.f5503a;
        if (context != null) {
            String packageName = context.getPackageName();
            m2865b("liufeng, getAAID package：" + packageName);
            if (packageName != null && !packageName.equals("")) {
                try {
                    InterfaceC3765a interfaceC3765a = this.f5504b;
                    if (interfaceC3765a == null) {
                        return null;
                    }
                    String strMo2846a = interfaceC3765a.mo2846a(packageName);
                    return ((strMo2846a == null || "".equals(strMo2846a)) && this.f5504b.mo2850c(packageName)) ? this.f5504b.mo2846a(packageName) : strMo2846a;
                } catch (RemoteException unused) {
                    m2864a("getAAID error, RemoteException!");
                    return null;
                }
            }
            m2865b("input package is null!");
            return null;
        }
        m2865b("Context is null.");
        throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
    }

    /* JADX INFO: renamed from: a */
    public void m2868a(boolean z) {
        f5502f = z;
    }

    /* JADX INFO: renamed from: a */
    private void m2864a(String str) {
        if (f5502f) {
            Log.e(f5501e, str);
        }
    }
}
