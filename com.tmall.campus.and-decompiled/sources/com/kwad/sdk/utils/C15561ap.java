package com.kwad.sdk.utils;

import com.kwad.sdk.core.webview.InterfaceC15225a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.sdk.utils.ap */
/* JADX INFO: loaded from: classes5.dex */
public final class C15561ap {
    private Map<String, InterfaceC15225a> bpG;
    private Map<String, InterfaceC15242c> bpH;

    /* JADX INFO: renamed from: a */
    public final void m70988a(String str, InterfaceC15225a interfaceC15225a) {
        this.bpG.put(str, interfaceC15225a);
    }

    /* JADX INFO: renamed from: hQ */
    public final InterfaceC15225a m70990hQ(String str) {
        return this.bpG.get(str);
    }

    /* JADX INFO: renamed from: b */
    public final void m70989b(String str, InterfaceC15242c interfaceC15242c) {
        this.bpH.put(str, interfaceC15242c);
    }

    /* JADX INFO: renamed from: hR */
    public final InterfaceC15242c m70991hR(String str) {
        return this.bpH.get(str);
    }

    public final void release() {
        Iterator<InterfaceC15225a> it = this.bpG.values().iterator();
        while (it.hasNext()) {
            it.next().mo63311qC();
        }
        this.bpG.clear();
        this.bpH.clear();
    }
}
