package com.taobao.android.service;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import java.util.concurrent.TimeoutException;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: compiled from: Services.java */
/* JADX INFO: loaded from: classes6.dex */
class ManagedServiceConnection implements ServiceConnection {
    private static final String TAG = "MgdSvcConn";
    private volatile IBinder mBinder;
    private ComponentName mComponentName;
    private String mInterfaceDescriptor;
    private final Object mLock = new Object();

    public IBinder waitUntilConnected(long j) throws InterruptedException, TimeoutException {
        IBinder iBinder;
        try {
            IBinder iBinder2 = this.mBinder;
            if (iBinder2 != null) {
                return iBinder2;
            }
            synchronized (this.mLock) {
                try {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    while (this.mBinder == null) {
                        this.mLock.wait(j);
                        if (SystemClock.uptimeMillis() - jUptimeMillis > j) {
                            throw new TimeoutException();
                        }
                    }
                    iBinder = this.mBinder;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return iBinder;
        } finally {
            this.mBinder = null;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Log.d(TAG, "onServiceConnected: " + componentName);
        synchronized (this.mLock) {
            this.mComponentName = componentName;
            this.mBinder = iBinder;
            this.mLock.notifyAll();
        }
        try {
            this.mInterfaceDescriptor = iBinder.getInterfaceDescriptor();
        } catch (RemoteException unused) {
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        Log.d(TAG, "onServiceDisconnected: " + componentName);
        synchronized (this.mLock) {
            this.mBinder = null;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ManagedServiceConnection[");
        sb.append(this.mInterfaceDescriptor);
        sb.append(SymbolExpUtil.SYMBOL_COLON);
        ComponentName componentName = this.mComponentName;
        sb.append(componentName == null ? "not connected" : componentName.flattenToShortString());
        sb.append("]");
        return sb.toString();
    }
}
