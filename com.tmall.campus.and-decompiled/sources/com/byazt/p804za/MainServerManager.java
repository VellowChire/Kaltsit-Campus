package com.byazt.p804za;

import android.app.Application;
import android.content.Context;
import com.byazt.p335du.C7562i;
import com.byazt.p555nx.C9256dt;
import com.byazt.p631rm.AbsServerManager;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2002, 213})
public class MainServerManager extends AbsServerManager {
    @Override // com.byazt.p631rm.AbsServerManager, android.content.ContentProvider
    public boolean onCreate() {
        Context applicationContext = getContext().getApplicationContext();
        TTAppContextHolder.setContext(applicationContext);
        if (!C7562i.m32307vf() && (applicationContext instanceof Application)) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(C9256dt.instance().getActivityLifecycleCallback());
        }
        return super.onCreate();
    }
}
