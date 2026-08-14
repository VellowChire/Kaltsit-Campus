package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.C15512k;
import com.kwad.sdk.pngencrypt.InterfaceC15508g;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.chunk.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15482a implements InterfaceC15508g {
    boolean blu;

    public C15482a() {
        this(true);
    }

    private C15482a(boolean z) {
        this.blu = true;
    }

    @Override // com.kwad.sdk.pngencrypt.InterfaceC15508g
    /* JADX INFO: renamed from: a */
    public final PngChunk mo70517a(C15485d c15485d, C15512k c15512k) {
        PngChunk pngChunkM70514a = m70514a(c15485d.f59703id, c15512k);
        if (pngChunkM70514a == null) {
            pngChunkM70514a = m70516c(c15485d.f59703id, c15512k);
        }
        if (pngChunkM70514a == null) {
            pngChunkM70514a = m70515b(c15485d.f59703id, c15512k);
        }
        pngChunkM70514a.m70512b(c15485d);
        if (this.blu && c15485d.data != null) {
            pngChunkM70514a.mo70511a(c15485d);
        }
        return pngChunkM70514a;
    }

    /* JADX INFO: renamed from: a */
    private static PngChunk m70514a(String str, C15512k c15512k) {
        if (str.equals("IDAT")) {
            return new C15488g(c15512k);
        }
        if (str.equals("IHDR")) {
            return new C15490i(c15512k);
        }
        if (str.equals("PLTE")) {
            return new C15494m(c15512k);
        }
        if (str.equals("IEND")) {
            return new C15489h(c15512k);
        }
        if (str.equals("tEXt")) {
            return new C15498q(c15512k);
        }
        if (str.equals("iTXt")) {
            return new C15491j(c15512k);
        }
        if (str.equals("zTXt")) {
            return new C15503v(c15512k);
        }
        if (str.equals("tIME")) {
            return new C15499r(c15512k);
        }
        if (str.equals("tRNS")) {
            return new C15500s(c15512k);
        }
        if (str.equals("sPLT")) {
            return new C15495n(c15512k);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static PngChunk m70515b(String str, C15512k c15512k) {
        return new C15502u(str, c15512k);
    }

    /* JADX INFO: renamed from: c */
    private static PngChunk m70516c(String str, C15512k c15512k) {
        if (str.equals("oFFs")) {
            return new C15493l(c15512k);
        }
        if (str.equals("sTER")) {
            return new C15496o(c15512k);
        }
        return null;
    }
}
