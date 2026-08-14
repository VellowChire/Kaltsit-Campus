package com.anythink.core.common.p164n.p166b;

import com.anythink.core.common.p164n.p179c.C5040f;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C5023o {
    private C5023o() {
    }

    /* JADX INFO: renamed from: a */
    private static String m12746a(String str, String str2) {
        return "Basic ".concat(String.valueOf(C5040f.m13156a(str + SymbolExpUtil.SYMBOL_COLON + str2, StandardCharsets.ISO_8859_1).mo13190b()));
    }

    /* JADX INFO: renamed from: a */
    private static String m12747a(String str, String str2, Charset charset) {
        return "Basic ".concat(String.valueOf(C5040f.m13156a(str + SymbolExpUtil.SYMBOL_COLON + str2, charset).mo13190b()));
    }
}
