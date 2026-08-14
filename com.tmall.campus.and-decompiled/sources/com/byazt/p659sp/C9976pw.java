package com.byazt.p659sp;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.byazt.p600qa.C9549fo;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: com.byazt.sp.pw */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, 34})
public final class C9976pw<SERVICE, RESULT> {

    /* JADX INFO: renamed from: a */
    public final Intent f44865a;

    /* JADX INFO: renamed from: dt */
    public final Context f44866dt;

    /* JADX INFO: renamed from: t */
    public final a<SERVICE, RESULT> f44867t;

    /* JADX INFO: renamed from: vf */
    public final CountDownLatch f44868vf = new CountDownLatch(1);

    /* JADX INFO: renamed from: com.byazt.sp.pw$a */
    public interface a<T, RESULT> {
        /* JADX INFO: renamed from: a */
        T mo48103a(IBinder iBinder);

        /* JADX INFO: renamed from: vf */
        RESULT mo48105vf(T t) throws Exception;
    }

    public C9976pw(Context context, Intent intent, a<SERVICE, RESULT> aVar) {
        this.f44866dt = context;
        this.f44865a = intent;
        this.f44867t = aVar;
    }

    /* JADX INFO: renamed from: vf */
    public RESULT m48140vf() {
        C9976pw<SERVICE, RESULT>.vf vfVar;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            C9549fo.m45785t("Don't do this in ui thread.", null);
            return null;
        }
        try {
            vfVar = new vf(this.f44868vf, this.f44867t);
            this.f44866dt.bindService(this.f44865a, vfVar, 1);
            this.f44868vf.await();
            try {
                return this.f44867t.mo48105vf(vfVar.f44872vf);
            } catch (Throwable th) {
                th = th;
                try {
                    C9549fo.m45788vf(th);
                    return null;
                } finally {
                    m48139vf(vfVar);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            vfVar = null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m48139vf(C9976pw<SERVICE, RESULT>.vf vfVar) {
        if (vfVar != null) {
            try {
                this.f44866dt.unbindService(vfVar);
            } catch (Throwable th) {
                C9549fo.m45788vf(th);
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.sp.pw$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 4, 72})
    public class vf implements ServiceConnection {

        /* JADX INFO: renamed from: dt */
        public final a<SERVICE, RESULT> f44870dt;

        /* JADX INFO: renamed from: t */
        public final CountDownLatch f44871t;

        /* JADX INFO: renamed from: vf */
        @Nullable
        public SERVICE f44872vf;

        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName componentName) {
        }

        public vf(CountDownLatch countDownLatch, a<SERVICE, RESULT> aVar) {
            this.f44871t = countDownLatch;
            this.f44870dt = aVar;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C9549fo.m45786vf("ServiceBlockBinder#onServiceConnected ".concat(String.valueOf(componentName)));
            try {
                this.f44872vf = this.f44870dt.mo48103a(iBinder);
            } catch (Throwable th) {
                try {
                    C9549fo.m45785t("ServiceBlockBinder#onServiceConnected", th);
                    try {
                        this.f44871t.countDown();
                    } catch (Exception e) {
                        C9549fo.m45788vf(e);
                    }
                } finally {
                    try {
                        this.f44871t.countDown();
                    } catch (Exception e2) {
                        C9549fo.m45788vf(e2);
                    }
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C9549fo.m45786vf("ServiceBlockBinder#onServiceDisconnected".concat(String.valueOf(componentName)));
            try {
                this.f44871t.countDown();
            } catch (Exception e) {
                C9549fo.m45788vf(e);
            }
        }
    }
}
