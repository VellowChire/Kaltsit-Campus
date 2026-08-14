package com.mxchip.sdk.nordicmesh.utils;

import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class CompositionDataParser {
    public static String formatModelIdentifier(int i, boolean z) {
        if (MeshParserUtils.isVendorModel(i)) {
            if (z) {
                return "0x" + String.format(Locale.US, "%08X", Integer.valueOf(i));
            }
            return String.format(Locale.US, "%08X", Integer.valueOf(i));
        }
        if (z) {
            return "0x" + String.format(Locale.US, "%04X", Integer.valueOf(i));
        }
        return String.format(Locale.US, "%04X", Integer.valueOf(i));
    }
}
