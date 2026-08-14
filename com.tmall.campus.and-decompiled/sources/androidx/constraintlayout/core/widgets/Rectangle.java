package androidx.constraintlayout.core.widgets;

/* JADX INFO: loaded from: classes.dex */
public class Rectangle {
    public int height;
    public int width;

    /* JADX INFO: renamed from: x */
    public int f61x;

    /* JADX INFO: renamed from: y */
    public int f62y;

    public void setBounds(int i, int i2, int i3, int i4) {
        this.f61x = i;
        this.f62y = i2;
        this.width = i3;
        this.height = i4;
    }

    public void grow(int i, int i2) {
        this.f61x -= i;
        this.f62y -= i2;
        this.width += i * 2;
        this.height += i2 * 2;
    }

    public boolean intersects(Rectangle rectangle) {
        int i;
        int i2;
        int i3 = this.f61x;
        int i4 = rectangle.f61x;
        return i3 >= i4 && i3 < i4 + rectangle.width && (i = this.f62y) >= (i2 = rectangle.f62y) && i < i2 + rectangle.height;
    }

    public boolean contains(int i, int i2) {
        int i3;
        int i4 = this.f61x;
        return i >= i4 && i < i4 + this.width && i2 >= (i3 = this.f62y) && i2 < i3 + this.height;
    }

    public int getCenterX() {
        return (this.f61x + this.width) / 2;
    }

    public int getCenterY() {
        return (this.f62y + this.height) / 2;
    }
}
