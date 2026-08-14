package com.alibaba.dingpaas.base;

/* JADX INFO: loaded from: classes2.dex */
public interface DPSAuthListener {
    void onConnectionStatusChanged(DPSConnectionStatus dPSConnectionStatus);

    void onDeviceStatus(int i, int i2, int i3, long j);

    void onGetAuthCodeFailed(int i, String str);

    void onKickout(String str);

    void onLocalLogin();

    void onMainServerCookieRefresh(String str);
}
