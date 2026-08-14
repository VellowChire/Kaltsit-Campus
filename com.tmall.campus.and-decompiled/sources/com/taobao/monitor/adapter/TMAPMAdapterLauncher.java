package com.taobao.monitor.adapter;

import android.app.Application;
import com.taobao.monitor.common.ThreadUtils;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class TMAPMAdapterLauncher implements Serializable {
    public void init(final Application application, final HashMap<String, Object> map) {
        new TMAPMInitiator().init(application, map);
        ThreadUtils.start(new Runnable() { // from class: com.taobao.monitor.adapter.TMAPMAdapterLauncher.1
            @Override // java.lang.Runnable
            public void run() {
                new TBAPMAdapterLauncherPart2().init(application, map);
            }
        });
    }
}
