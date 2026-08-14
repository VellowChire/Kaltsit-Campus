package com.ubixnow.adtype.interstital.api;

import com.ubixnow.core.api.UMNError;
import com.ubixnow.core.bean.UMNAdInfo;

/* JADX INFO: loaded from: classes7.dex */
public interface UMNInterstitalListener {
    void onAdClicked();

    void onAdDismiss();

    void onAdExposure();

    void onAdLoadSuccess(UMNAdInfo uMNAdInfo);

    void onError(UMNError uMNError);

    void showError(UMNError uMNError);
}
