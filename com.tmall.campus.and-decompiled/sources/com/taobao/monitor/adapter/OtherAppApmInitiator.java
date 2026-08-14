package com.taobao.monitor.adapter;

import android.app.Application;
import com.taobao.android.tlog.protocol.Constants;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class OtherAppApmInitiator extends AbsAPMInitiator {
    @Override // com.taobao.monitor.adapter.AbsAPMInitiator
    public void initPage(Application application) {
    }

    @Override // com.taobao.monitor.adapter.AbsAPMInitiator
    public /* bridge */ /* synthetic */ void init(Application application, HashMap map) {
        super.init(application, map);
    }

    public void yourFuncation(Application application) {
        HashMap map = new HashMap();
        map.put("deviceId", "xxxxx");
        map.put("onlineAppKey", "xxxxx");
        map.put("appVersion", "x.x.x");
        map.put(Constants.KEY_APP_BUILD, "x.x.x");
        map.put("process", "com.xxx.xxx");
        map.put("ttid", "xxxxx");
        map.put("channel", "xxxxx");
        map.put("appPatch", "xxxxx");
        new OtherAppApmInitiator().init(application, map);
    }
}
