package org.scilab.forge.jlatexmath;

/* JADX INFO: loaded from: classes8.dex */
public class Metrics {

    /* JADX INFO: renamed from: d */
    private final float f78638d;

    /* JADX INFO: renamed from: h */
    private final float f78639h;

    /* JADX INFO: renamed from: i */
    private final float f78640i;

    /* JADX INFO: renamed from: s */
    private final float f78641s;

    /* JADX INFO: renamed from: w */
    private final float f78642w;

    public Metrics(float f, float f2, float f3, float f4, float f5, float f6) {
        this.f78642w = f * f5;
        this.f78639h = f2 * f5;
        this.f78638d = f3 * f5;
        this.f78640i = f4 * f5;
        this.f78641s = f6;
    }

    public float getWidth() {
        return this.f78642w;
    }

    public float getHeight() {
        return this.f78639h;
    }

    public float getDepth() {
        return this.f78638d;
    }

    public float getItalic() {
        return this.f78640i;
    }

    public float getSize() {
        return this.f78641s;
    }
}
