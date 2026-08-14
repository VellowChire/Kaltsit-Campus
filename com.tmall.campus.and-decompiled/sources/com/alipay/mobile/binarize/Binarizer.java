package com.alipay.mobile.binarize;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Binarizer {
    private boolean initialized;

    public abstract BinarizeResult getBinarizedData(byte[] bArr);

    public boolean isInitialized() {
        return this.initialized;
    }

    public void setInitialized(boolean z) {
        this.initialized = z;
    }

    public void destroy() {
        this.initialized = false;
    }

    public void initialize(int i, int i2) {
        this.initialized = true;
    }
}
