package com.fluid.afm.styles;

/* JADX INFO: loaded from: classes4.dex */
public class Shape {
    public static final int SHAPE_CIRCLE = 0;
    public static final int SHAPE_ICON = 2;
    public static final int SHAPE_RECT = 1;
    public static final int SHAPE_RECT_OUTLINE = 4;
    public static final int SHAPE_RING = 3;
    private int color;
    private String icon;
    private int radius;
    private int type = -1;
    private int size = 15;
    private int lineWidth = 2;

    public static Shape create(int i, int i2, int i3) {
        Shape shape = new Shape();
        shape.type = i;
        shape.size = i2;
        shape.color = i3;
        return shape;
    }

    public static Shape create(int i, int i2, String str) {
        Shape shape = new Shape();
        shape.type = i;
        shape.size = i2;
        shape.icon = str;
        return shape;
    }

    public Shape setType(int i) {
        this.type = i;
        return this;
    }

    public Shape setSize(int i) {
        if (i >= 0) {
            this.size = i;
        }
        return this;
    }

    public Shape setColor(int i) {
        this.color = i;
        return this;
    }

    public Shape setIcon(String str) {
        this.icon = str;
        return this;
    }

    public Shape setBorderRadius(int i) {
        this.radius = i;
        return this;
    }

    public Shape setLineWidth(int i) {
        this.lineWidth = i;
        return this;
    }

    public int type() {
        return this.type;
    }

    public int size() {
        return this.size;
    }

    public int color() {
        return this.color;
    }

    public String icon() {
        return this.icon;
    }

    public int radius() {
        return this.radius;
    }

    public int lineWidth() {
        return this.lineWidth;
    }
}
