package com.byazt.p532mx;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import com.byazt.p340e.C7596dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 69, 1796})
public class SqlDownloadCacheService extends Service {

    /* JADX INFO: renamed from: vf */
    public static final String f40019vf = "SqlDownloadCacheService";

    /* JADX INFO: renamed from: vf */
    public static void m42119vf(Context context, ServiceConnection serviceConnection) {
        if (context != null) {
            try {
                Intent intent = new Intent(context, (Class<?>) SqlDownloadCacheService.class);
                if (serviceConnection != null) {
                    context.bindService(intent, serviceConnection, 1);
                }
                context.startService(intent);
            } catch (Throwable th) {
                C8826qa.m41122a(f40019vf, "startServiceAndBind fail", th);
            }
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C9018t.m42271vf(getApplicationContext());
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        InterfaceC9003c interfaceC9003cM32720w;
        InterfaceC9007fo interfaceC9007foM42251pw = C9018t.m42251pw();
        if (interfaceC9007foM42251pw instanceof C7596dt) {
            interfaceC9003cM32720w = ((C7596dt) interfaceC9007foM42251pw).m32720w();
        } else {
            interfaceC9003cM32720w = interfaceC9007foM42251pw instanceof InterfaceC9003c ? (InterfaceC9003c) interfaceC9007foM42251pw : null;
        }
        if (interfaceC9003cM32720w instanceof IBinder) {
            return (IBinder) interfaceC9003cM32720w;
        }
        return new Binder();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (C9018t.m42228fo()) {
            return 2;
        }
        return iOnStartCommand;
    }
}
