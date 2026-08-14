package com.alipay.mobile.mascanengine;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MaPictureEngineService {
    public abstract void destroy();

    public abstract MaScanResult process(Bitmap bitmap);

    public abstract MaScanResult process(String str);

    public abstract MaScanResult processARCode(byte[] bArr, int i, int i2, int i3);
}
