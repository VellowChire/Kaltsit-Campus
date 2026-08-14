package com.kwad.sdk.core.videocache.p1132d;

import com.kwad.sdk.core.videocache.C15205n;
import java.util.HashMap;

/* JADX INFO: renamed from: com.kwad.sdk.core.videocache.d.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15193b implements InterfaceC15194c {
    private HashMap<String, C15205n> baI = new HashMap<>();

    @Override // com.kwad.sdk.core.videocache.p1132d.InterfaceC15194c
    /* JADX INFO: renamed from: fG */
    public final C15205n mo69358fG(String str) {
        if (this.baI.containsKey(str)) {
            return this.baI.get(str);
        }
        return null;
    }

    @Override // com.kwad.sdk.core.videocache.p1132d.InterfaceC15194c
    /* JADX INFO: renamed from: a */
    public final void mo69357a(String str, C15205n c15205n) {
        this.baI.put(str, c15205n);
    }
}
