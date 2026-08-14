package com.mxchip.sdk.nordicmesh.utils;

/* JADX INFO: loaded from: classes6.dex */
public enum AuthenticationOOBMethods {
    NO_OOB_AUTHENTICATION(0),
    STATIC_OOB_AUTHENTICATION(1),
    OUTPUT_OOB_AUTHENTICATION(2),
    INPUT_OOB_AUTHENTICATION(3);

    private short authenticationMethod;

    AuthenticationOOBMethods(short s) {
        this.authenticationMethod = s;
    }

    public short getAuthenticationMethod() {
        return this.authenticationMethod;
    }

    public static AuthenticationOOBMethods fromValue(int i) {
        if (i == 0) {
            return NO_OOB_AUTHENTICATION;
        }
        if (i == 1) {
            return STATIC_OOB_AUTHENTICATION;
        }
        if (i == 2) {
            return OUTPUT_OOB_AUTHENTICATION;
        }
        if (i != 3) {
            return null;
        }
        return INPUT_OOB_AUTHENTICATION;
    }

    /* JADX INFO: renamed from: com.mxchip.sdk.nordicmesh.utils.AuthenticationOOBMethods$1 */
    public static /* synthetic */ class C170141 {

        /* JADX INFO: renamed from: $SwitchMap$com$mxchip$sdk$nordicmesh$utils$AuthenticationOOBMethods */
        public static final /* synthetic */ int[] f62204x4ffc8f51;

        static {
            int[] iArr = new int[AuthenticationOOBMethods.values().length];
            f62204x4ffc8f51 = iArr;
            try {
                iArr[AuthenticationOOBMethods.NO_OOB_AUTHENTICATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62204x4ffc8f51[AuthenticationOOBMethods.STATIC_OOB_AUTHENTICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62204x4ffc8f51[AuthenticationOOBMethods.OUTPUT_OOB_AUTHENTICATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62204x4ffc8f51[AuthenticationOOBMethods.INPUT_OOB_AUTHENTICATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static String getAuthenticationMethodName(AuthenticationOOBMethods authenticationOOBMethods) {
        int i = C170141.f62204x4ffc8f51[authenticationOOBMethods.ordinal()];
        if (i == 1) {
            return "No OOB";
        }
        if (i == 2) {
            return "Static OOB";
        }
        if (i == 3) {
            return "Output OOB";
        }
        if (i == 4) {
            return "Input OOB";
        }
        return "Prohibited";
    }
}
