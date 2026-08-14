package com.byazt.p761xb;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 162, 2470})
public class ApiDownloadHandlerService extends Service {
    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C10645t c10645t = C10645t.getInstance();
        if (c10645t != null) {
            HashMap map = new HashMap();
            map.put("s", this);
            c10645t.m51921vf(map, 157);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        C10645t c10645t = C10645t.getInstance();
        if (c10645t != null) {
            HashMap map = new HashMap();
            map.put("i", intent);
            map.put("c", this);
            c10645t.m51921vf(map, 158);
        }
        stopSelf();
        return 2;
    }
}
