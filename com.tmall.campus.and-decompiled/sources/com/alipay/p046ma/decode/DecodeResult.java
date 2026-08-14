package com.alipay.p046ma.decode;

import com.alipay.p046ma.common.result.ResultMaType;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class DecodeResult implements Serializable {
    private static final long serialVersionUID = -1127433175886611037L;
    public int bitErrors;
    public byte[] bytes;
    public float codeProportion;
    public byte[] decodeBytes;
    public char ecLevel;
    public String encodeCharset;
    public float errPercent;
    public int height;
    public String hiddenData;
    public long qrSize;
    public ResultMaType resultMaType;
    public String strCode;
    public int strategy;
    public int subType;
    public int type;
    public int version;
    public int width;

    /* JADX INFO: renamed from: x */
    public int f4830x;
    public int[] xCorner;

    /* JADX INFO: renamed from: y */
    public int f4831y;
    public int[] yCorner;

    public DecodeResult(int i, int i2, byte[] bArr, int i3, int i4, int i5, int i6, byte[] bArr2, String str) {
        this.type = i;
        this.subType = i2;
        this.bytes = bArr;
        this.f4830x = i3;
        this.f4831y = i4;
        this.width = i5;
        this.height = i6;
        this.decodeBytes = bArr2;
        this.hiddenData = str;
        this.xCorner = new int[4];
        this.yCorner = new int[4];
    }

    public DecodeResult(int i, int i2, byte[] bArr) {
        this.type = i;
        this.subType = i2;
        this.bytes = bArr;
    }

    public String toString() {
        return "DecodeResult [type=" + this.type + ", subType=" + this.subType + ", strCode=" + this.strCode + ", bytes=" + Arrays.toString(this.bytes) + ", x=" + this.f4830x + ", y=" + this.f4831y + ", width=" + this.width + ", height=" + this.height + "hiddenData=" + this.hiddenData + "]";
    }
}
