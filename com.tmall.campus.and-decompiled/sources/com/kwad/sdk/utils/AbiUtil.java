package com.kwad.sdk.utils;

import android.content.Context;
import android.os.Process;

/* JADX INFO: loaded from: classes5.dex */
public final class AbiUtil {
    private static Abi boc;

    public enum Abi {
        UNKNOWN,
        ARMEABI_V7A,
        ARM64_V8A
    }

    /* JADX INFO: renamed from: cK */
    public static String m70668cK(Context context) {
        return isArm64(context) ? "arm64-v8a" : "armeabi-v7a";
    }

    public static boolean isArm64(Context context) {
        return m70669cL(context) == Abi.ARM64_V8A;
    }

    /* JADX INFO: renamed from: cL */
    private static Abi m70669cL(Context context) {
        Abi abi = boc;
        if (abi != null) {
            return abi;
        }
        Abi abi2 = Process.is64Bit() ? Abi.ARM64_V8A : Abi.ARMEABI_V7A;
        boc = abi2;
        return abi2;
    }
}
