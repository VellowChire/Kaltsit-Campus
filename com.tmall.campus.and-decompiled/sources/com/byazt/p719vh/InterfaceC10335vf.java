package com.byazt.p719vh;

import android.content.Intent;
import android.os.IBinder;
import com.bytedance.pangle.plugin.Plugin;

/* JADX INFO: renamed from: com.byazt.vh.vf */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC10335vf {
    void attach(Plugin plugin);

    IBinder onBind(Intent intent);

    void onCreate();

    void onDestroy();

    int onStartCommand(Intent intent, int i, int i2);

    boolean onUnbind(Intent intent);
}
