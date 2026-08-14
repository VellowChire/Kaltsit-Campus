package com.kwad.sdk.utils;

/* JADX INFO: renamed from: com.kwad.sdk.utils.bo */
/* JADX INFO: loaded from: classes5.dex */
public class C15589bo {
    protected final int mHeight;
    protected final int mWidth;

    public C15589bo(int i, int i2) {
        this.mWidth = i;
        this.mHeight = i2;
    }

    public final int getWidth() {
        return this.mWidth;
    }

    public final int getHeight() {
        return this.mHeight;
    }

    /* JADX INFO: renamed from: Ww */
    public final float m71186Ww() {
        return this.mWidth;
    }

    /* JADX INFO: renamed from: Wx */
    public final float m71187Wx() {
        return this.mHeight;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof C15589bo) {
            C15589bo c15589bo = (C15589bo) obj;
            if (this.mWidth == c15589bo.mWidth && this.mHeight == c15589bo.mHeight) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return this.mWidth + "x" + this.mHeight;
    }

    public int hashCode() {
        int i = this.mHeight;
        int i2 = this.mWidth;
        return i ^ ((i2 >>> 16) | (i2 << 16));
    }
}
