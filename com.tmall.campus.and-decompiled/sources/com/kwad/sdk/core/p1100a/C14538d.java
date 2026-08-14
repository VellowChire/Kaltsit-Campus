package com.kwad.sdk.core.p1100a;

import androidx.annotation.NonNull;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.components.InterfaceC14517h;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.sdk.core.a.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C14538d {
    private static InterfaceC14542h aSF;

    /* JADX INFO: renamed from: h */
    public static void m67045h(@NonNull Map<String, String> map) {
        m67046qR().mo67036h(map);
    }

    /* JADX INFO: renamed from: ax */
    public static String m67044ax(String str) {
        return m67046qR().mo67035ax(str);
    }

    public static String getResponseData(String str) {
        C14513d.m67002f(DevelopMangerComponents.class);
        return m67046qR().getResponseData(str);
    }

    /* JADX INFO: renamed from: a */
    public static void m67043a(String str, Map<String, String> map, String str2) {
        m67046qR().mo67034a(str, map, str2);
    }

    /* JADX INFO: renamed from: qR */
    private static InterfaceC14542h m67046qR() {
        InterfaceC14542h interfaceC14542h = aSF;
        if (interfaceC14542h != null) {
            return interfaceC14542h;
        }
        InterfaceC14517h interfaceC14517h = (InterfaceC14517h) C14513d.m67002f(InterfaceC14517h.class);
        if (interfaceC14517h != null) {
            interfaceC14517h.mo63380qR();
            aSF = interfaceC14517h.mo63380qR();
        } else {
            aSF = new C14535a();
        }
        return aSF;
    }
}
