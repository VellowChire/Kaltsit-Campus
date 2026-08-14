package com.taobao.android.weex_framework.p1469ui;

/* JADX INFO: loaded from: classes6.dex */
public final class CGSize {
    private final int mHeight;
    private final int mWidth;

    public CGSize(int i, int i2) {
        this.mWidth = i;
        this.mHeight = i2;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CGSize)) {
            return false;
        }
        CGSize cGSize = (CGSize) obj;
        return this.mWidth == cGSize.mWidth && this.mHeight == cGSize.mHeight;
    }

    public String toString() {
        return this.mWidth + "x" + this.mHeight;
    }
}
