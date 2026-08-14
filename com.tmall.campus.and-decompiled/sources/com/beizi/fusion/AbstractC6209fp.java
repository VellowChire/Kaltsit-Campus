package com.beizi.fusion;

import java.io.IOException;

/* JADX INFO: renamed from: com.beizi.fusion.fp */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6209fp {

    /* JADX INFO: renamed from: com.beizi.fusion.fp$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a extends AbstractC6209fp {
        public a() {
        }

        @Override // com.beizi.fusion.AbstractC6209fp
        /* JADX INFO: renamed from: a */
        public void mo21250a(C6550rg c6550rg, Object obj) throws IOException {
            if (obj == null) {
                c6550rg.m24173k();
            } else {
                AbstractC6209fp.this.mo21250a(c6550rg, obj);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC6209fp m21249a() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo21250a(C6550rg c6550rg, Object obj);
}
