package com.vivo.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.vivo.push.util.C24077o;
import com.vivo.push.util.C24081s;
import com.vivo.push.util.C24088z;
import com.vivo.vms.IPCInvoke;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.vivo.push.b */
/* JADX INFO: compiled from: IPCManager.java */
/* JADX INFO: loaded from: classes8.dex */
public final class ServiceConnectionC23976b implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    private static final Object f75613a = new Object();

    /* JADX INFO: renamed from: b */
    private static Map<String, ServiceConnectionC23976b> f75614b = new HashMap();

    /* JADX INFO: renamed from: c */
    private boolean f75615c;

    /* JADX INFO: renamed from: d */
    private String f75616d;

    /* JADX INFO: renamed from: e */
    private Context f75617e;

    /* JADX INFO: renamed from: g */
    private volatile IPCInvoke f75619g;

    /* JADX INFO: renamed from: i */
    private String f75621i;

    /* JADX INFO: renamed from: j */
    private Handler f75622j;

    /* JADX INFO: renamed from: h */
    private Object f75620h = new Object();

    /* JADX INFO: renamed from: f */
    private AtomicInteger f75618f = new AtomicInteger(1);

    private ServiceConnectionC23976b(Context context, String str) {
        this.f75616d = null;
        this.f75622j = null;
        this.f75617e = context;
        this.f75621i = str;
        this.f75622j = new Handler(Looper.getMainLooper(), new C24003c(this));
        String strM83657b = C24081s.m83657b(context);
        this.f75616d = strM83657b;
        if (TextUtils.isEmpty(strM83657b) || TextUtils.isEmpty(this.f75621i)) {
            C24077o.m83644c(this.f75617e, "init error : push pkgname is " + this.f75616d + " ; action is " + this.f75621i);
            this.f75615c = false;
            return;
        }
        this.f75615c = C24088z.m83677a(context, this.f75616d) >= 1260;
        m83388b();
    }

    /* JADX INFO: renamed from: a */
    public static ServiceConnectionC23976b m83385a(Context context, String str) {
        ServiceConnectionC23976b serviceConnectionC23976b = f75614b.get(str);
        if (serviceConnectionC23976b == null) {
            synchronized (f75613a) {
                try {
                    serviceConnectionC23976b = f75614b.get(str);
                    if (serviceConnectionC23976b == null) {
                        serviceConnectionC23976b = new ServiceConnectionC23976b(context, str);
                        f75614b.put(str, serviceConnectionC23976b);
                    }
                } finally {
                }
            }
        }
        return serviceConnectionC23976b;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m83395a() {
        String strM83657b = C24081s.m83657b(this.f75617e);
        this.f75616d = strM83657b;
        if (TextUtils.isEmpty(strM83657b)) {
            C24077o.m83644c(this.f75617e, "push pkgname is null");
            return false;
        }
        boolean z = C24088z.m83677a(this.f75617e, this.f75616d) >= 1260;
        this.f75615c = z;
        return z;
    }

    /* JADX INFO: renamed from: b */
    private void m83388b() {
        int i = this.f75618f.get();
        C24077o.m83645d("AidlManager", "Enter connect, Connection Status: ".concat(String.valueOf(i)));
        if (i == 4 || i == 2 || i == 3 || i == 5 || !this.f75615c) {
            return;
        }
        m83387a(2);
        if (!m83391c()) {
            m83387a(1);
            C24077o.m83632a("AidlManager", "bind core service fail");
        } else {
            m83392d();
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m83391c() {
        Intent intent = new Intent(this.f75621i);
        intent.setPackage(this.f75616d);
        try {
            return this.f75617e.bindService(intent, this, 1);
        } catch (Exception e) {
            C24077o.m83633a("AidlManager", "bind core error", e);
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    private void m83392d() {
        this.f75622j.removeMessages(1);
        this.f75622j.sendEmptyMessageDelayed(1, C3774b.f5560a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m83387a(int i) {
        this.f75618f.set(i);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        m83393e();
        this.f75619g = IPCInvoke.Stub.asInterface(iBinder);
        if (this.f75619g == null) {
            C24077o.m83645d("AidlManager", "onServiceConnected error : aidl must not be null.");
            m83394f();
            this.f75618f.set(1);
            return;
        }
        if (this.f75618f.get() == 2) {
            m83387a(4);
        } else if (this.f75618f.get() != 4) {
            m83394f();
        }
        synchronized (this.f75620h) {
            this.f75620h.notifyAll();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m83393e() {
        this.f75622j.removeMessages(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m83394f() {
        try {
            this.f75617e.unbindService(this);
        } catch (Exception e) {
            C24077o.m83632a("AidlManager", "On unBindServiceException:" + e.getMessage());
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f75619g = null;
        m83387a(1);
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        C24077o.m83639b("AidlManager", "onBindingDied : ".concat(String.valueOf(componentName)));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m83396a(Bundle bundle) {
        m83388b();
        if (this.f75618f.get() == 2) {
            synchronized (this.f75620h) {
                try {
                    this.f75620h.wait(2000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        try {
            int i = this.f75618f.get();
            if (i != 4) {
                C24077o.m83645d("AidlManager", "invoke error : connect status = ".concat(String.valueOf(i)));
                return false;
            }
            this.f75622j.removeMessages(2);
            this.f75622j.sendEmptyMessageDelayed(2, 30000L);
            this.f75619g.asyncCall(bundle, null);
            return true;
        } catch (Exception e2) {
            C24077o.m83633a("AidlManager", "invoke error ", e2);
            int i2 = this.f75618f.get();
            C24077o.m83645d("AidlManager", "Enter disconnect, Connection Status: ".concat(String.valueOf(i2)));
            if (i2 == 2) {
                m83393e();
                m83387a(1);
                return false;
            }
            if (i2 == 3) {
                m83387a(1);
                return false;
            }
            if (i2 != 4) {
                return false;
            }
            m83387a(1);
            m83394f();
            return false;
        }
    }
}
