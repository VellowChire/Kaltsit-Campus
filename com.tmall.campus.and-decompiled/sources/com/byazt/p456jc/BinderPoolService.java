package com.byazt.p456jc;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import com.byazt.p456jc.C8500vf;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1705, 2232})
public class BinderPoolService extends Service {

    /* JADX INFO: renamed from: vf */
    public Binder f37445vf = new C8500vf.vf();

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f37445vf;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }
}
