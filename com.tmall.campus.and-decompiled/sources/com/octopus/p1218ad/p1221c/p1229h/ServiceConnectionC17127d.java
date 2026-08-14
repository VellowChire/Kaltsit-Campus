package com.octopus.p1218ad.p1221c.p1229h;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.octopus.p1218ad.p1221c.p1229h.InterfaceC17126c;

/* JADX INFO: renamed from: com.octopus.ad.c.h.d */
/* JADX INFO: compiled from: OpenIDHelper.java */
/* JADX INFO: loaded from: classes6.dex */
public class ServiceConnectionC17127d implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final C17124a f62907a;

    public ServiceConnectionC17127d(C17124a c17124a) {
        this.f62907a = c17124a;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f62907a.f62896a = InterfaceC17126c.a.m74204a(iBinder);
        synchronized (this.f62907a.f62899d) {
            this.f62907a.f62899d.notify();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f62907a.f62896a = null;
    }
}
