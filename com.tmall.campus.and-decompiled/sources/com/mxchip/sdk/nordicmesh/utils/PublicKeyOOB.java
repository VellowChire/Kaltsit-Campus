package com.mxchip.sdk.nordicmesh.utils;

/* JADX INFO: loaded from: classes6.dex */
public enum PublicKeyOOB {
    PUBLIC_KEY_INFORMATION_AVAILABLE(1);

    private static final String TAG = "PublicKeyOOB";
    private short algorithmType;

    PublicKeyOOB(short s) {
        this.algorithmType = s;
    }

    public short getAlgorithmType() {
        return this.algorithmType;
    }

    public static PublicKeyOOB getPublicKeyOOBFromBitMask(byte b) {
        PublicKeyOOB publicKeyOOB = new PublicKeyOOB[]{PUBLIC_KEY_INFORMATION_AVAILABLE}[0];
        if ((b & publicKeyOOB.ordinal()) == publicKeyOOB.ordinal()) {
            return publicKeyOOB;
        }
        return null;
    }

    /* JADX INFO: renamed from: com.mxchip.sdk.nordicmesh.utils.PublicKeyOOB$1 */
    public static /* synthetic */ class C170221 {
        public static final /* synthetic */ int[] $SwitchMap$com$mxchip$sdk$nordicmesh$utils$PublicKeyOOB;

        static {
            int[] iArr = new int[PublicKeyOOB.values().length];
            $SwitchMap$com$mxchip$sdk$nordicmesh$utils$PublicKeyOOB = iArr;
            try {
                iArr[PublicKeyOOB.PUBLIC_KEY_INFORMATION_AVAILABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public static String getPublicKeyInformationDescription(PublicKeyOOB publicKeyOOB) {
        if (C170221.$SwitchMap$com$mxchip$sdk$nordicmesh$utils$PublicKeyOOB[publicKeyOOB.ordinal()] == 1) {
            return "FIPS P-256 Elliptic Curve";
        }
        return "Prohibited";
    }
}
