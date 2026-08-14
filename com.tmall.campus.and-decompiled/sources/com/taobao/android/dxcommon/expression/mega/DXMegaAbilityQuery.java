package com.taobao.android.dxcommon.expression.mega;

/* JADX INFO: loaded from: classes6.dex */
public class DXMegaAbilityQuery {
    public static byte TYPE_AK_MEGA = 3;
    public static byte TYPE_GLOBAL_MEGA = 2;
    public static byte TYPE_INNER_MEGA = 1;
    Object mega;
    private byte type;

    public boolean isInnerMega() {
        return TYPE_INNER_MEGA == this.type;
    }

    public boolean isGlobalMega() {
        return TYPE_GLOBAL_MEGA == this.type;
    }

    public Object getMega() {
        return this.mega;
    }

    public DXMegaAbilityQuery buildAKMega(Object obj) {
        this.mega = obj;
        this.type = TYPE_AK_MEGA;
        return this;
    }

    public DXMegaAbilityQuery buildInnerMega(Object obj) {
        this.mega = obj;
        this.type = TYPE_INNER_MEGA;
        return this;
    }

    public DXMegaAbilityQuery buildGlobalMega(Object obj) {
        this.mega = obj;
        this.type = TYPE_GLOBAL_MEGA;
        return this;
    }
}
