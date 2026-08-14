package com.kwad.components.core.innerEc.p987b;

import com.kwad.sdk.core.network.AbstractC15084d;
import com.kwad.sdk.core.p1107d.C14994c;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.b.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13633a extends AbstractC15084d {

    /* JADX INFO: renamed from: Tk */
    private Map<String, String> f58821Tk;

    public AbstractC13633a(Map<String, String> map) {
        this.f58821Tk = map;
        m63430ro();
    }

    /* JADX INFO: renamed from: ro */
    private void m63430ro() {
        Map<String, String> map = this.f58821Tk;
        if (map != null) {
            addHeader("Cookie", m63429d(map));
            return;
        }
        C14994c.m68256w("BaseLoginStatusRequest", "cookieMap is null" + getUrl());
    }

    /* JADX INFO: renamed from: d */
    private static String m63429d(Map<String, String> map) {
        Set<Map.Entry<String, String>> setEntrySet = map.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : setEntrySet) {
            arrayList.add(entry.getKey() + "=" + entry.getValue());
        }
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            sb.append((String) arrayList.get(i));
            if (i != size - 1) {
                sb.append("; ");
            }
        }
        return sb.toString();
    }
}
