package com.byazt.p532mx;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.byazt.p495l.C8763vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 69, 914})
public class CSJDownloadService extends Service {

    /* JADX INFO: renamed from: a */
    public static final String f40006a = "CSJDownloadService";

    /* JADX INFO: renamed from: vf */
    public InterfaceC9014lg f40007vf;

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C9018t.m42271vf(this);
        InterfaceC9014lg interfaceC9014lgM42298ww = C9018t.m42298ww();
        this.f40007vf = interfaceC9014lgM42298ww;
        interfaceC9014lgM42298ww.mo42199vf(new WeakReference(this));
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        String str = f40006a;
        StringBuilder sb = new StringBuilder("onBind downloadServiceHandler != null:");
        sb.append(this.f40007vf != null);
        C8763vf.m40734a(str, sb.toString());
        InterfaceC9014lg interfaceC9014lg = this.f40007vf;
        if (interfaceC9014lg != null) {
            return interfaceC9014lg.mo32731vf(intent);
        }
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(final Intent intent, final int i, final int i2) {
        if (C8763vf.m40744vf()) {
            C8763vf.m40734a(f40006a, "DownloadService onStartCommand");
        }
        this.f40007vf.mo32951t();
        ExecutorService executorServiceM42239l = C9018t.m42239l();
        if (executorServiceM42239l != null) {
            executorServiceM42239l.execute(new Runnable() { // from class: com.byazt.mx.CSJDownloadService.1
                @Override // java.lang.Runnable
                public void run() {
                    InterfaceC9014lg interfaceC9014lg = CSJDownloadService.this.f40007vf;
                    if (interfaceC9014lg != null) {
                        interfaceC9014lg.mo32952vf(intent, i, i2);
                    }
                }
            });
        }
        return C9018t.m42228fo() ? 2 : 3;
    }

    @Override // android.app.Service
    public void onDestroy() {
        if (C8763vf.m40744vf()) {
            C8763vf.m40734a(f40006a, "Service onDestroy");
        }
        InterfaceC9014lg interfaceC9014lg = this.f40007vf;
        if (interfaceC9014lg != null) {
            interfaceC9014lg.mo42197dt();
            this.f40007vf = null;
        }
        super.onDestroy();
    }
}
