package com.taobao.monitor.adapter;

import android.app.Application;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class TBAPMAdapterLauncher implements Serializable {
    public void init(Application application, HashMap<String, Object> map) {
        new TBAPMInitiator().init(application, map);
    }
}
