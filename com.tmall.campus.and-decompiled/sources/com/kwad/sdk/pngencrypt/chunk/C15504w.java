package com.kwad.sdk.pngencrypt.chunk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.chunk.w */
/* JADX INFO: loaded from: classes5.dex */
public final class C15504w {
    private final C15486e bmq;
    private final boolean bmr;

    public C15504w(C15486e c15486e) {
        this.bmq = c15486e;
        if (c15486e instanceof C15487f) {
            this.bmr = false;
        } else {
            this.bmr = true;
        }
    }

    /* JADX INFO: renamed from: ht */
    private List<? extends AbstractC15501t> m70561ht(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.bmq.m70540ap("tEXt", str));
        arrayList.addAll(this.bmq.m70540ap("zTXt", str));
        arrayList.addAll(this.bmq.m70540ap("iTXt", str));
        return arrayList;
    }

    /* JADX INFO: renamed from: hu */
    public final String m70562hu(String str) {
        List<? extends AbstractC15501t> listM70561ht = m70561ht(str);
        if (listM70561ht.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<? extends AbstractC15501t> it = listM70561ht.iterator();
        while (it.hasNext()) {
            sb.append(it.next().m70560TA());
            sb.append("\n");
        }
        return sb.toString().trim();
    }
}
