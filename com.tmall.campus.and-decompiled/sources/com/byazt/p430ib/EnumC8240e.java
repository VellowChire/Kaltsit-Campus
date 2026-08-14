package com.byazt.p430ib;

import com.taobao.android.weex_framework.util.AtomString;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ib.e */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC8240e {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2(AtomString.ATOM_EXT_h2);


    /* JADX INFO: renamed from: i */
    public final String f36027i;

    EnumC8240e(String str) {
        this.f36027i = str;
    }

    /* JADX INFO: renamed from: vf */
    public static EnumC8240e m37417vf(String str) throws IOException {
        EnumC8240e enumC8240e = HTTP_1_0;
        if (str.equals(enumC8240e.f36027i)) {
            return enumC8240e;
        }
        EnumC8240e enumC8240e2 = HTTP_1_1;
        if (str.equals(enumC8240e2.f36027i)) {
            return enumC8240e2;
        }
        EnumC8240e enumC8240e3 = HTTP_2;
        if (str.equals(enumC8240e3.f36027i)) {
            return enumC8240e3;
        }
        EnumC8240e enumC8240e4 = SPDY_3;
        if (str.equals(enumC8240e4.f36027i)) {
            return enumC8240e4;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f36027i;
    }
}
