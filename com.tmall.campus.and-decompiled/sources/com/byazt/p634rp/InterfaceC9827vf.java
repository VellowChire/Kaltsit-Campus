package com.byazt.p634rp;

import android.util.SparseArray;
import com.byazt.p765xf.InterfaceC10702vf;
import com.byazt.p765xf.InterfaceC10703w;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.rp.vf */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9827vf<T> {
    int getAgeGroup();

    String getAppChannel();

    String getAppId();

    String getAppName();

    String getAppVersion();

    InterfaceC10702vf getCustomController();

    String getData();

    int[] getDirectDownloadNetworkType();

    Object getExtra(String str);

    Map<String, Object> getInitExtra();

    String getKeywords();

    InterfaceC10703w getMediationConfig();

    String getPackageName();

    int getPluginUpdateConfig();

    String getSdkApiVersion();

    int getThemeStatus();

    int getTitleBarTheme();

    String getVersionCode();

    boolean isAllowShowNotify();

    boolean isDebug();

    boolean isPaid();

    boolean isPlugin();

    boolean isSupportMultiProcess();

    boolean isUseMediation();

    void updateInitParams(SparseArray sparseArray);
}
