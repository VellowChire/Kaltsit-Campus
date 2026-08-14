package com.taobao.p1477uc.service;

import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import com.p1574uc.webview.export.multiprocess.SandboxedProcessService;

/* JADX INFO: loaded from: classes7.dex */
public class SandboxedProcessService0 extends SandboxedProcessService {
    @Override // com.p1574uc.webview.export.multiprocess.SandboxedProcessService, android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.i("sandbox", "use sandboxed process");
    }

    @Override // com.p1574uc.webview.export.multiprocess.SandboxedProcessService, android.app.Service
    public IBinder onBind(Intent intent) {
        Log.i("sandbox", intent.toString());
        return super.onBind(intent);
    }

    @Override // com.p1574uc.webview.export.multiprocess.SandboxedProcessService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }
}
