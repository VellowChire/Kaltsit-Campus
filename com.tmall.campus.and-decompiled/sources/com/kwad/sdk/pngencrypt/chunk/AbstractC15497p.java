package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.C15512k;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.chunk.p */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15497p extends PngChunk {
    public AbstractC15497p(String str, C15512k c15512k) {
        super(str, c15512k);
    }

    public int hashCode() {
        String str = this.f59701id;
        return (str == null ? 0 : str.hashCode()) + 31;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC15497p abstractC15497p = (AbstractC15497p) obj;
        String str = this.f59701id;
        if (str == null) {
            if (abstractC15497p.f59701id != null) {
                return false;
            }
        } else if (!str.equals(abstractC15497p.f59701id)) {
            return false;
        }
        return true;
    }
}
