package com.kwad.sdk.core.report;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.report.AbstractC15107e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.sdk.core.report.m */
/* JADX INFO: loaded from: classes5.dex */
public final class C15115m<T extends AbstractC15107e> implements InterfaceC15114l<T> {
    private final Map<String, T> aVr = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.report.InterfaceC15114l
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public synchronized void mo68713o(@NonNull T t) {
        this.aVr.put(t.actionId, t);
    }

    @Override // com.kwad.sdk.core.report.InterfaceC15114l
    public final synchronized long size() {
        int size;
        size = this.aVr.size();
        C14994c.m68247d("MemReportCache", "size() = " + size);
        return size;
    }

    @Override // com.kwad.sdk.core.report.InterfaceC15114l
    /* JADX INFO: renamed from: eE */
    public final synchronized List<T> mo68711eE(int i) {
        ArrayList arrayList;
        arrayList = new ArrayList(Math.min(this.aVr.size(), 200));
        Iterator<Map.Entry<String, T>> it = this.aVr.entrySet().iterator();
        for (int i2 = 0; i2 < 200; i2++) {
            if (!it.hasNext()) {
                break;
            }
            arrayList.add(it.next().getValue());
        }
        return arrayList;
    }

    @Override // com.kwad.sdk.core.report.InterfaceC15114l
    /* JADX INFO: renamed from: H */
    public final synchronized void mo68706H(List<T> list) {
        for (T t : list) {
            if (t != null) {
                this.aVr.remove(t.actionId);
            }
        }
    }
}
