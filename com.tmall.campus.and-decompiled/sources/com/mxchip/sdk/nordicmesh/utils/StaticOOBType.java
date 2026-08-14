package com.mxchip.sdk.nordicmesh.utils;

/* JADX INFO: loaded from: classes6.dex */
public enum StaticOOBType {
    STATIC_OOB_AVAILABLE(1);

    private static final String TAG = "StaticOOBType";
    private short staticOobType;

    StaticOOBType(short s) {
        this.staticOobType = s;
    }

    /* JADX INFO: renamed from: com.mxchip.sdk.nordicmesh.utils.StaticOOBType$1 */
    public static /* synthetic */ class C170261 {
        public static final /* synthetic */ int[] $SwitchMap$com$mxchip$sdk$nordicmesh$utils$StaticOOBType;

        static {
            int[] iArr = new int[StaticOOBType.values().length];
            $SwitchMap$com$mxchip$sdk$nordicmesh$utils$StaticOOBType = iArr;
            try {
                iArr[StaticOOBType.STATIC_OOB_AVAILABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public static String parseStaticOOBActionInformation(StaticOOBType staticOOBType) {
        if (C170261.$SwitchMap$com$mxchip$sdk$nordicmesh$utils$StaticOOBType[staticOOBType.ordinal()] == 1) {
            return "Static OOB Actions available";
        }
        return "Static OOB Actions unavailable";
    }

    public short getStaticOobType() {
        return this.staticOobType;
    }
}
