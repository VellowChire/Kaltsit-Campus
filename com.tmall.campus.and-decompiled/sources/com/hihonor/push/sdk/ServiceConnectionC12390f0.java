package com.hihonor.push.sdk;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import com.hihonor.push.framework.aidl.IPushInvoke;
import com.hihonor.push.sdk.C12432z;
import com.hihonor.push.sdk.InterfaceC12377b0;
import com.hihonor.push.sdk.bean.RemoteServiceBean;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;

/* JADX INFO: renamed from: com.hihonor.push.sdk.f0 */
/* JADX INFO: loaded from: classes4.dex */
public class ServiceConnectionC12390f0 implements ServiceConnection {

    /* JADX INFO: renamed from: e */
    public static final Object f52668e = new Object();

    /* JADX INFO: renamed from: a */
    public final RemoteServiceBean f52669a;

    /* JADX INFO: renamed from: b */
    public a f52670b;

    /* JADX INFO: renamed from: c */
    public Handler f52671c = null;

    /* JADX INFO: renamed from: d */
    public boolean f52672d = false;

    /* JADX INFO: renamed from: com.hihonor.push.sdk.f0$a */
    public interface a {
    }

    public ServiceConnectionC12390f0(RemoteServiceBean remoteServiceBean) {
        this.f52669a = remoteServiceBean;
    }

    /* JADX INFO: renamed from: a */
    public final void m56055a(int i) {
        a aVar = this.f52670b;
        if (aVar != null) {
            C12380c0 c12380c0 = (C12380c0) aVar;
            c12380c0.f52655a.f52658a.set(i == HonorPushErrorEnum.ERROR_SERVICE_TIME_OUT.statusCode ? 2 : 1);
            c12380c0.f52655a.m56052a(i);
            c12380c0.f52655a.f52659b = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m56056b() {
        try {
            Log.i("AIDLSrvConnection", "trying to unbind service from " + this);
            C12404l.f52696e.m56063a().unbindService(this);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        Log.i("AIDLSrvConnection", "enter onNullBinding, than unBind.");
        if (this.f52672d) {
            this.f52672d = false;
            return;
        }
        m56056b();
        m56054a();
        a aVar = this.f52670b;
        if (aVar != null) {
            C12380c0 c12380c0 = (C12380c0) aVar;
            c12380c0.f52655a.f52658a.set(1);
            c12380c0.f52655a.m56052a(8002005);
            c12380c0.f52655a.f52659b = null;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Log.i("AIDLSrvConnection", "enter onServiceConnected.");
        m56054a();
        a aVar = this.f52670b;
        if (aVar != null) {
            C12380c0 c12380c0 = (C12380c0) aVar;
            c12380c0.f52655a.f52659b = IPushInvoke.Stub.asInterface(iBinder);
            if (c12380c0.f52655a.f52659b == null) {
                c12380c0.f52655a.f52661d.m56056b();
                c12380c0.f52655a.f52658a.set(1);
                c12380c0.f52655a.m56052a(8002001);
                return;
            }
            c12380c0.f52655a.f52658a.set(3);
            InterfaceC12377b0.a aVar2 = c12380c0.f52655a.f52660c;
            if (aVar2 != null) {
                C12432z.a aVar3 = (C12432z.a) aVar2;
                if (Looper.myLooper() == C12432z.this.f52755a.getLooper()) {
                    aVar3.m56077b();
                } else {
                    C12432z.this.f52755a.post(new RunnableC12428x(aVar3));
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        Log.i("AIDLSrvConnection", "enter onServiceDisconnected.");
        a aVar = this.f52670b;
        if (aVar != null) {
            C12380c0 c12380c0 = (C12380c0) aVar;
            c12380c0.f52655a.f52658a.set(1);
            c12380c0.f52655a.m56052a(8002002);
            c12380c0.f52655a.f52659b = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m56054a() {
        synchronized (f52668e) {
            try {
                Handler handler = this.f52671c;
                if (handler != null) {
                    handler.removeMessages(1001);
                    this.f52671c = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
