package com.bytedance.android.openliveplugin.process.server;

import android.app.Application;
import android.content.Context;
import com.byazt.p335du.C7565w;
import com.bytedance.android.openliveplugin.stub.logger.TTLogger;
import com.bytedance.android.p829dy.sdk.pangle.ZeusPlatformServerManager;
import com.bytedance.android.p829dy.sdk.pangle.ZeusPlatformUtils;

/* JADX INFO: loaded from: classes4.dex */
public class LiveServerManager extends ZeusPlatformServerManager {
    @Override // com.byazt.p631rm.AbsServerManager, android.content.ContentProvider
    public boolean onCreate() {
        TTLogger.m55301d("LiveServerManager onCreate");
        if (getContext() != null) {
            Context applicationContext = getContext().getApplicationContext();
            if (applicationContext instanceof Application) {
                try {
                    TTLogger.m55301d("LiveServerManager initZeus");
                    ZeusPlatformUtils.initZeus((Application) applicationContext, true, "com.byted.live.lite");
                } catch (Throwable th) {
                    C7565w.m32366vf(th);
                }
            }
        }
        return super.onCreate();
    }
}
