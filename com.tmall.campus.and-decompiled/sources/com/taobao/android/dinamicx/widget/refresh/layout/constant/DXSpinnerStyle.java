package com.taobao.android.dinamicx.widget.refresh.layout.constant;

/* JADX INFO: loaded from: classes6.dex */
public class DXSpinnerStyle {
    public final boolean front;
    public final int ordinal;
    public final boolean scale;
    public static final DXSpinnerStyle Translate = new DXSpinnerStyle(0, true, false);
    public static final DXSpinnerStyle FixedBehind = new DXSpinnerStyle(2, false, false);
    public static final DXSpinnerStyle FixedFront = new DXSpinnerStyle(3, true, false);
    public static final DXSpinnerStyle MatchLayout = new DXSpinnerStyle(4, true, false);

    public DXSpinnerStyle(int i, boolean z, boolean z2) {
        this.ordinal = i;
        this.front = z;
        this.scale = z2;
    }
}
