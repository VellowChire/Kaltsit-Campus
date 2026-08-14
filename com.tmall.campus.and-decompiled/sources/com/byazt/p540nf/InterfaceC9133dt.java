package com.byazt.p540nf;

import android.content.Context;
import android.util.SparseArray;
import com.byazt.p688tw.C10163h;
import com.byazt.p688tw.InterfaceC10170t;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.nf.dt */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9133dt extends InterfaceC9132a {
    void checkVersion();

    void clearInitStatus();

    String getAdapterVersion();

    String getBiddingToken(Context context, Map<String, Object> map);

    Map<String, Object> getBiddingTokenMap(Context context, Map<String, Object> map);

    String getNetworkSdkPluginVersion();

    String getNetworkSdkVersion();

    long initDuration();

    int initStatus();

    void setPrivacyConfig(C10163h c10163h, SparseArray<Object> sparseArray);

    void setThemeStatus(Map<String, Object> map);

    int showOpenOrInstallAppDialog(InterfaceC10170t interfaceC10170t);
}
