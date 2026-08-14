package com.byazt.p456jc;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.InterfaceC9395fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.urw.BinderC10264a;
import com.byazt.urw.BinderC10265dt;
import com.byazt.urw.BinderC10266i;
import com.byazt.urw.BinderC10267mj;
import com.byazt.urw.BinderC10268t;
import com.byazt.urw.BinderC10270w;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: com.byazt.jc.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1705, 16})
public class C8500vf {

    /* JADX INFO: renamed from: t */
    public static volatile C8500vf f37446t;

    /* JADX INFO: renamed from: a */
    public InterfaceC9395fo f37447a;

    /* JADX INFO: renamed from: dt */
    public CountDownLatch f37448dt;

    /* JADX INFO: renamed from: vf */
    public Context f37451vf;

    /* JADX INFO: renamed from: i */
    public final Object f37449i = new Object();

    /* JADX INFO: renamed from: w */
    public long f37452w = 0;

    /* JADX INFO: renamed from: mj */
    public ServiceConnection f37450mj = new ServiceConnection() { // from class: com.byazt.jc.vf.1
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C8826qa.m41136vf("MultiProcess", "BinderPool......onServiceDisconnected");
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C8500vf.this.f37447a = InterfaceC9395fo.vf.m44474vf(iBinder);
            try {
                C8500vf.this.f37447a.asBinder().linkToDeath(C8500vf.this.f37453y, 0);
            } catch (RemoteException e) {
                C8826qa.m41128t("MultiProcess", "onServiceConnected throws :", e);
            }
            C8500vf.this.f37448dt.countDown();
            System.currentTimeMillis();
            long unused = C8500vf.this.f37452w;
        }
    };

    /* JADX INFO: renamed from: y */
    public IBinder.DeathRecipient f37453y = new IBinder.DeathRecipient() { // from class: com.byazt.jc.vf.2
        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            C8826qa.m41121a("MultiProcess", "binder died.");
            C8500vf.this.f37447a.asBinder().unlinkToDeath(C8500vf.this.f37453y, 0);
            C8500vf.this.f37447a = null;
            C8500vf.this.m38933vf();
        }
    };

    private C8500vf(Context context) {
        this.f37451vf = context.getApplicationContext();
        m38933vf();
    }

    /* JADX INFO: renamed from: vf */
    public static C8500vf m38931vf(Context context) {
        if (f37446t == null) {
            synchronized (C8500vf.class) {
                try {
                    if (f37446t == null) {
                        f37446t = new C8500vf(context);
                    }
                } finally {
                }
            }
        }
        return f37446t;
    }

    /* JADX INFO: renamed from: vf */
    public IBinder m38934vf(int i) {
        try {
            InterfaceC9395fo interfaceC9395fo = this.f37447a;
            if (interfaceC9395fo != null) {
                return interfaceC9395fo.mo38935vf(i);
            }
            return null;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public synchronized void m38933vf() {
        C8826qa.m41136vf("MultiProcess", "BinderPool......connectBinderPoolService");
        this.f37448dt = new CountDownLatch(1);
        try {
            this.f37451vf.bindService(new Intent(this.f37451vf, (Class<?>) BinderPoolService.class), this.f37450mj, 1);
            this.f37452w = System.currentTimeMillis();
            this.f37448dt.await();
        } catch (Exception e) {
            C8826qa.m41128t("MultiProcess", "connectBinderPoolService throws: ", e);
        }
    }

    /* JADX INFO: renamed from: com.byazt.jc.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1705, 303})
    public static class vf extends InterfaceC9395fo.vf {
        @Override // com.byazt.p575oy.InterfaceC9395fo
        /* JADX INFO: renamed from: vf */
        public IBinder mo38935vf(int i) throws RemoteException {
            if (i == 0) {
                return BinderC10267mj.m50263a();
            }
            if (i == 1) {
                return BinderC10266i.m50261a();
            }
            if (i == 2) {
                return BinderC10268t.m50267a();
            }
            if (i == 3) {
                return BinderC10264a.m50257a();
            }
            if (i == 4) {
                return BinderC10265dt.m50260a();
            }
            if (i != 5) {
                return null;
            }
            return BinderC10270w.m50268a();
        }
    }
}
