package com.anythink.core.common.p164n.p166b;

import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.IOException;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.ab */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC5000ab {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2(AtomString.ATOM_EXT_h2),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC(LiveConfigKey.QUIC);


    /* JADX INFO: renamed from: g */
    private final String f16116g;

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ EnumC5000ab[] m12495a() {
        return new EnumC5000ab[]{HTTP_1_0, HTTP_1_1, SPDY_3, HTTP_2, H2_PRIOR_KNOWLEDGE, QUIC};
    }

    EnumC5000ab(String str) {
        this.f16116g = str;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC5000ab m12494a(String str) throws IOException {
        EnumC5000ab enumC5000ab = HTTP_1_0;
        if (str.equals(enumC5000ab.f16116g)) {
            return enumC5000ab;
        }
        EnumC5000ab enumC5000ab2 = HTTP_1_1;
        if (str.equals(enumC5000ab2.f16116g)) {
            return enumC5000ab2;
        }
        EnumC5000ab enumC5000ab3 = H2_PRIOR_KNOWLEDGE;
        if (str.equals(enumC5000ab3.f16116g)) {
            return enumC5000ab3;
        }
        EnumC5000ab enumC5000ab4 = HTTP_2;
        if (str.equals(enumC5000ab4.f16116g)) {
            return enumC5000ab4;
        }
        EnumC5000ab enumC5000ab5 = SPDY_3;
        if (str.equals(enumC5000ab5.f16116g)) {
            return enumC5000ab5;
        }
        EnumC5000ab enumC5000ab6 = QUIC;
        if (str.equals(enumC5000ab6.f16116g)) {
            return enumC5000ab6;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f16116g;
    }
}
