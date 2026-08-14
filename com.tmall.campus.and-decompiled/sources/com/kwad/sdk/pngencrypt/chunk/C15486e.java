package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.C15512k;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.chunk.e */
/* JADX INFO: loaded from: classes5.dex */
public class C15486e {
    final C15512k bjM;
    List<PngChunk> blF = new ArrayList();
    boolean blG = false;

    public C15486e(C15512k c15512k) {
        this.bjM = c15512k;
    }

    /* JADX INFO: renamed from: Tq */
    public final List<PngChunk> m70538Tq() {
        return this.blF;
    }

    /* JADX INFO: renamed from: a */
    private static List<PngChunk> m70537a(List<PngChunk> list, final String str, final String str2) {
        if (str2 == null) {
            return C15483b.m70518a(list, new InterfaceC15484c() { // from class: com.kwad.sdk.pngencrypt.chunk.e.1
                @Override // com.kwad.sdk.pngencrypt.chunk.InterfaceC15484c
                /* JADX INFO: renamed from: a */
                public final boolean mo70530a(PngChunk pngChunk) {
                    return pngChunk.f59701id.equals(str);
                }
            });
        }
        return C15483b.m70518a(list, new InterfaceC15484c() { // from class: com.kwad.sdk.pngencrypt.chunk.e.2
            @Override // com.kwad.sdk.pngencrypt.chunk.InterfaceC15484c
            /* JADX INFO: renamed from: a */
            public final boolean mo70530a(PngChunk pngChunk) {
                if (!pngChunk.f59701id.equals(str)) {
                    return false;
                }
                if (!(pngChunk instanceof AbstractC15501t) || ((AbstractC15501t) pngChunk).getKey().equals(str2)) {
                    return !(pngChunk instanceof C15495n) || ((C15495n) pngChunk).m70559Tz().equals(str2);
                }
                return false;
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m70539a(PngChunk pngChunk, int i) {
        pngChunk.m70513fu(i);
        this.blF.add(pngChunk);
        if (pngChunk.f59701id.equals("PLTE")) {
            this.blG = true;
        }
    }

    /* JADX INFO: renamed from: ap */
    public final List<? extends PngChunk> m70540ap(String str, String str2) {
        return m70537a(this.blF, str, str2);
    }

    public String toString() {
        return "ChunkList: read: " + this.blF.size();
    }
}
