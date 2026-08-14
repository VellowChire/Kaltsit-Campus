package com.anythink.core.common.p164n.p166b;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.ai */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC5007ai {
    TLS_1_3("TLSv1.3"),
    TLS_1_2("TLSv1.2"),
    TLS_1_1("TLSv1.1"),
    TLS_1_0("TLSv1"),
    SSL_3_0("SSLv3");


    /* JADX INFO: renamed from: f */
    final String f16189f;

    /* JADX INFO: renamed from: b */
    private static /* synthetic */ EnumC5007ai[] m12613b() {
        return new EnumC5007ai[]{TLS_1_3, TLS_1_2, TLS_1_1, TLS_1_0, SSL_3_0};
    }

    EnumC5007ai(String str) {
        this.f16189f = str;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC5007ai m12610a(String str) {
        str.hashCode();
        switch (str) {
            case "TLSv1.1":
                return TLS_1_1;
            case "TLSv1.2":
                return TLS_1_2;
            case "TLSv1.3":
                return TLS_1_3;
            case "SSLv3":
                return SSL_3_0;
            case "TLSv1":
                return TLS_1_0;
            default:
                throw new IllegalArgumentException("Unexpected TLS version: ".concat(str));
        }
    }

    /* JADX INFO: renamed from: a */
    public static List<EnumC5007ai> m12612a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(m12610a(str));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: a */
    private String m12611a() {
        return this.f16189f;
    }
}
