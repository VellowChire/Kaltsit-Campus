package com.octopus.p1218ad.p1221c.p1225d;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.octopus.p1218ad.p1221c.p1225d.InterfaceC17109a;

/* JADX INFO: renamed from: com.octopus.ad.c.d.c */
/* JADX INFO: compiled from: OpenDeviceId.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17111c {

    /* JADX INFO: renamed from: b */
    private static String f62862b = "OpenDeviceId library";

    /* JADX INFO: renamed from: c */
    private static boolean f62863c = false;

    /* JADX INFO: renamed from: a */
    private InterfaceC17109a f62864a;

    /* JADX INFO: renamed from: d */
    private ServiceConnection f62865d;

    /* JADX INFO: renamed from: e */
    private Context f62866e = null;

    /* JADX INFO: renamed from: f */
    private a f62867f = null;

    /* JADX INFO: renamed from: com.octopus.ad.c.d.c$a */
    /* JADX INFO: compiled from: OpenDeviceId.java */
    public interface a<T> {
        /* JADX INFO: renamed from: a */
        void m74170a(T t, C17111c c17111c);
    }

    /* JADX INFO: renamed from: a */
    public int m74167a(Context context, a<String> aVar) {
        if (context == null) {
            throw new NullPointerException("Context can not be null.");
        }
        this.f62866e = context;
        this.f62867f = aVar;
        this.f62865d = new ServiceConnection() { // from class: com.octopus.ad.c.d.c.1
            @Override // android.content.ServiceConnection
            public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                C17111c.this.f62864a = InterfaceC17109a.a.m74164a(iBinder);
                if (C17111c.this.f62867f != null) {
                    C17111c.this.f62867f.m74170a("Deviceid Service Connected", C17111c.this);
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                C17111c.this.f62864a = null;
            }
        };
        Intent intent = new Intent();
        intent.setClassName("org.repackage.com.zui.deviceidservice", "org.repackage.com.zui.deviceidservice.DeviceidService");
        return this.f62866e.bindService(intent, this.f62865d, 1) ? 1 : -1;
    }

    /* JADX INFO: renamed from: a */
    public String m74168a() {
        if (this.f62866e == null) {
            throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
        }
        try {
            InterfaceC17109a interfaceC17109a = this.f62864a;
            if (interfaceC17109a != null) {
                return interfaceC17109a.mo74158a();
            }
            return null;
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m74169b() {
        try {
            InterfaceC17109a interfaceC17109a = this.f62864a;
            if (interfaceC17109a != null) {
                return interfaceC17109a.mo74162c();
            }
            return false;
        } catch (RemoteException unused) {
            return false;
        }
    }
}
