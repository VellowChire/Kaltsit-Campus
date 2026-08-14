package com.ubix.ssp.p1504ad.core.util.myoaid.impl.huawei;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.ubix.ssp.ad.core.util.myoaid.impl.huawei.b */
/* JADX INFO: loaded from: classes7.dex */
public final class ServiceConnectionC23152b implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public static final ThreadPoolExecutor f71733a = new ThreadPoolExecutor(0, 3, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(2048), new ThreadPoolExecutor.DiscardPolicy());

    /* JADX INFO: renamed from: b */
    boolean f71734b = false;

    /* JADX INFO: renamed from: c */
    private final LinkedBlockingQueue<IBinder> f71735c = new LinkedBlockingQueue<>(1);

    /* JADX INFO: renamed from: com.ubix.ssp.ad.core.util.myoaid.impl.huawei.b$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IBinder f71736a;

        public a(IBinder iBinder) {
            this.f71736a = iBinder;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d("PPSSerivceConnection", "onServiceConnected " + System.currentTimeMillis());
                ServiceConnectionC23152b.this.f71735c.offer(this.f71736a);
            } catch (Throwable th) {
                Log.w("PPSSerivceConnection", "onServiceConnected  " + th.getClass().getSimpleName());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public IBinder m78902a() {
        if (this.f71734b) {
            throw new IllegalStateException();
        }
        this.f71734b = true;
        return this.f71735c.take();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Log.d("PPSSerivceConnection", "onServiceConnected");
        f71733a.execute(new a(iBinder));
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        Log.d("PPSSerivceConnection", "onServiceDisconnected " + System.currentTimeMillis());
    }
}
