package com.kwad.sdk.components;

import com.kwad.sdk.components.DevelopMangerComponents;

/* JADX INFO: renamed from: com.kwad.sdk.components.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C14516g {
    public static boolean encryptDisable() {
        return m67004dP("KEY_HOST_ENCRYPT_DISABLE");
    }

    /* JADX INFO: renamed from: dP */
    public static boolean m67004dP(String str) {
        DevelopMangerComponents.DevelopValue developValueM67001dO = C14513d.m67001dO(str);
        return developValueM67001dO != null && ((Boolean) developValueM67001dO.getValue()).booleanValue();
    }
}
