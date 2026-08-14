package com.kwad.sdk.api.loader;

import com.kwad.sdk.liteapi.KsLiteApiImpl;

/* JADX INFO: renamed from: com.kwad.sdk.api.loader.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C14428r {
    /* JADX INFO: renamed from: HH */
    public static InterfaceC14427q m66523HH() {
        try {
            return (InterfaceC14427q) KsLiteApiImpl.class.newInstance();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return null;
        } catch (InstantiationException e3) {
            e3.printStackTrace();
            return null;
        }
    }
}
