package com.alipay.mobile.mascanengine;

/* JADX INFO: loaded from: classes2.dex */
public interface IOnMaSDKDecodeInfo {
    void onGetAvgGray(int i);

    void onGetMaProportion(float f);

    void onGetMaProportionAndSource(float f, int i);

    void onGetRecognizeStage(int i);

    void onGetWhetherFrameBlur(float f, float f2, boolean z);
}
