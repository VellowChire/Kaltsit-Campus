package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMImageDimensions {
    public int height;
    public int width;

    public AIMImageDimensions(int i, int i2) {
        this.width = i;
        this.height = i2;
    }

    public AIMImageDimensions() {
        this.width = 0;
        this.height = 0;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public String toString() {
        return "AIMImageDimensions{width=" + this.width + SymbolExpUtil.SYMBOL_COMMA + "height=" + this.height + C3781i.f5608d;
    }
}
