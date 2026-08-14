package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class Rect {
    public int bottom;
    public int left;
    public int right;

    /* JADX INFO: renamed from: top, reason: collision with root package name */
    public int f79072top;

    public int width() {
        return this.right - this.left;
    }

    public int height() {
        return this.bottom - this.f79072top;
    }
}
