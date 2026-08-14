package com.alipay.mobile.bqcscanservice.impl;

import android.hardware.Camera;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BQCScanTask<T> implements Runnable {
    protected Camera mCamera;
    protected byte[] mData;
    protected int mPreviewFormat;
    protected Camera.Size mPreviewSize;

    public void onPreExecute() {
    }

    public void setData(byte[] bArr, Camera camera, Camera.Size size, int i) {
        this.mData = bArr;
        this.mCamera = camera;
        this.mPreviewSize = size;
        this.mPreviewFormat = i;
    }

    public void onPostExecute(T t) {
        this.mData = null;
        this.mCamera = null;
    }
}
