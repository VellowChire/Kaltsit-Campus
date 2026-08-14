package com.huawei.updatesdk.service.otaupdate;

import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
public interface CheckUpdateCallBack {
    void onMarketInstallInfo(Intent intent);

    void onMarketStoreError(int i);

    void onUpdateInfo(Intent intent);

    void onUpdateStoreError(int i);
}
