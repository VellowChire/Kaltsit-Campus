package com.fluid.afm.styles;

/* JADX INFO: loaded from: classes4.dex */
public class BulletStyle {
    private int leading;
    private int leadingSpacing = -1;
    private Shape shape;

    public static BulletStyle create() {
        return new BulletStyle();
    }

    public BulletStyle setShape(Shape shape) {
        this.shape = shape;
        return this;
    }

    public BulletStyle leadingSpacing(int i) {
        this.leadingSpacing = Math.max(0, i);
        return this;
    }

    public BulletStyle leading(int i) {
        this.leading = Math.max(0, i);
        return this;
    }

    public Shape shape() {
        return this.shape;
    }

    public int leadingSpacing() {
        return this.leadingSpacing;
    }

    public int leading() {
        return this.leading;
    }
}
