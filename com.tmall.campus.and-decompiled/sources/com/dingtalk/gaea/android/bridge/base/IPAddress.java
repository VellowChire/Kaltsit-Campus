package com.dingtalk.gaea.android.bridge.base;

/* JADX INFO: loaded from: classes4.dex */
public class IPAddress {
    public final byte[] address;

    public IPAddress(byte[] bArr) {
        this.address = bArr;
    }

    private byte[] getAddress() {
        return this.address;
    }
}
