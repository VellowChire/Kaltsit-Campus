package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class FloatRect {
    public float bottom;
    public float left;
    public float right;

    /* JADX INFO: renamed from: top, reason: collision with root package name */
    public float f79071top;

    public final float centerX() {
        return (this.left + this.right) * 0.5f;
    }

    public final float centerY() {
        return (this.f79071top + this.bottom) * 0.5f;
    }
}
