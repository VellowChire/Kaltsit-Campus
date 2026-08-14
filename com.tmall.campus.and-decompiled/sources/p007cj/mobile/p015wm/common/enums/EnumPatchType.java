package p007cj.mobile.p015wm.common.enums;

import p007cj.mobile.p015wm.dexc;

/* JADX INFO: loaded from: classes.dex */
public enum EnumPatchType {
    NORMAL(dexc.dexa("opsnbm")),
    VIDEO(dexc.dexa("wjefp"));

    public String str;

    EnumPatchType(String str) {
        this.str = str;
    }

    public static EnumPatchType getTypeEnum(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1039745817) {
            str.equals(dexc.dexa("opsnbm"));
        } else if (iHashCode == 112202875 && str.equals(dexc.dexa("wjefp"))) {
            return VIDEO;
        }
        return NORMAL;
    }
}
