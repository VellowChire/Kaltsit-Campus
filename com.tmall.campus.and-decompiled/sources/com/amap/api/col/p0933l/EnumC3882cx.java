package com.amap.api.col.p0933l;

/* JADX INFO: renamed from: com.amap.api.col.3l.cx */
/* JADX INFO: compiled from: StyleElementType.java */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC3882cx {
    STYLE_ELEMENT_LABELFILL_OLD("labels.text.fill", 0),
    STYLE_ELEMENT_LABELSTROKE_OLD("labels.text.stroke", 1),
    STYLE_ELEMENT_GEOMETRYSTROKE_OLD("geometry.stroke", 2),
    STYLE_ELEMENT_GEOMETRYFILL_OLD("geometry.fill", 3),
    STYLE_ELEMENT_LABELFILL("textFillColor", 0),
    STYLE_ELEMENT_LABELSTROKE("textStrokeColor", 1),
    STYLE_ELEMENT_GEOMETRYSTROKE("strokeColor", 2),
    STYLE_ELEMENT_GEOMETRYFILL("fillColor", 3),
    STYLE_ELEMENT_GEOMETRYFILL1("color", 3),
    STYLE_ELEMENT_GEOMETRYFILL2("textureName", 3),
    STYLE_ELEMENT_BACKGROUNDFILL("backgroundColor", 4),
    STYLE_ELEMENT_VISIBLE("visible", 5);


    /* JADX INFO: renamed from: m */
    private String f6198m;

    /* JADX INFO: renamed from: n */
    private int f6199n;

    EnumC3882cx(String str, int i) {
        this.f6198m = str;
        this.f6199n = i;
    }

    /* JADX INFO: renamed from: a */
    private String m3717a() {
        return this.f6198m;
    }

    /* JADX INFO: renamed from: a */
    public static int m3716a(String str) {
        for (EnumC3882cx enumC3882cx : values()) {
            if (enumC3882cx.m3717a().equals(str)) {
                return enumC3882cx.f6199n;
            }
        }
        return -1;
    }
}
