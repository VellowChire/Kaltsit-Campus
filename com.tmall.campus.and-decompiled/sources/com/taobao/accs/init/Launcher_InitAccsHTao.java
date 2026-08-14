package com.taobao.accs.init;

import android.app.Application;
import com.taobao.accs.client.AdapterGlobalClientInfo;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class Launcher_InitAccsHTao extends Launcher_InitAccs {
    @Override // com.taobao.accs.init.Launcher_InitAccs
    public void init(Application application, HashMap<String, Object> map) {
        Launcher_InitAccs.defaultAppkey = "";
        super.init(application, map);
        AdapterGlobalClientInfo.mAgooCustomServiceName = "com.taobao.taobao.TaobaoIntentService";
    }
}
