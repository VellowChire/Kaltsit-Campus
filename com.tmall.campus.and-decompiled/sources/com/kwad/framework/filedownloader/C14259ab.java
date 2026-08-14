package com.kwad.framework.filedownloader;

import android.os.Handler;
import android.util.SparseArray;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.ab */
/* JADX INFO: loaded from: classes5.dex */
final class C14259ab implements InterfaceC14331w {
    private final SparseArray<Handler> aAp = new SparseArray<>();

    @Override // com.kwad.framework.filedownloader.InterfaceC14331w
    /* JADX INFO: renamed from: BM */
    public final void mo65618BM() {
        for (int i = 0; i < this.aAp.size(); i++) {
            m65616b(this.aAp.get(this.aAp.keyAt(i)));
        }
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14331w
    /* JADX INFO: renamed from: w */
    public final void mo65621w(List<Integer> list) {
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            m65617c(this.aAp.get(it.next().intValue()));
        }
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14331w
    /* JADX INFO: renamed from: BN */
    public final int mo65619BN() {
        return this.aAp.size();
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14331w
    /* JADX INFO: renamed from: cz */
    public final boolean mo65620cz(int i) {
        return this.aAp.get(i) != null;
    }

    /* JADX INFO: renamed from: b */
    private static void m65616b(Handler handler) {
        handler.sendEmptyMessage(2);
    }

    /* JADX INFO: renamed from: c */
    private static void m65617c(Handler handler) {
        handler.sendEmptyMessage(3);
    }
}
