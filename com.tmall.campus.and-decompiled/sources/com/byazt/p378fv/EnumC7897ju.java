package com.byazt.p378fv;

import com.taobao.android.weex_framework.util.AtomString;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.fv.ju */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC7897ju {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2(AtomString.ATOM_EXT_h2);


    /* JADX INFO: renamed from: i */
    public final String f33811i;

    EnumC7897ju(String str) {
        this.f33811i = str;
    }

    /* JADX INFO: renamed from: vf */
    public static EnumC7897ju m34932vf(String str) throws IOException {
        EnumC7897ju enumC7897ju = HTTP_1_0;
        if (str.equals(enumC7897ju.f33811i)) {
            return enumC7897ju;
        }
        EnumC7897ju enumC7897ju2 = HTTP_1_1;
        if (str.equals(enumC7897ju2.f33811i)) {
            return enumC7897ju2;
        }
        EnumC7897ju enumC7897ju3 = HTTP_2;
        if (str.equals(enumC7897ju3.f33811i)) {
            return enumC7897ju3;
        }
        EnumC7897ju enumC7897ju4 = SPDY_3;
        if (str.equals(enumC7897ju4.f33811i)) {
            return enumC7897ju4;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f33811i;
    }
}
