package com.p1274qq.p1275e.comm.managers;

import com.p1274qq.p1275e.ads.dfa.GDTAppDialogClickListener;
import com.p1274qq.p1275e.comm.managers.devtool.DevTools;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface IGDTAdManager {
    String getBuyerId(Map<String, Object> map);

    DevTools getDevTools();

    String getSDKInfo(String str);

    int showOpenOrInstallAppDialog(GDTAppDialogClickListener gDTAppDialogClickListener);
}
