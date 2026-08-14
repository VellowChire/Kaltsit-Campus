package com.kwad.components.core.innerEc.followuser;

import com.kwad.sdk.C15352i;
import com.kwad.sdk.core.network.AbstractC15084d;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.followuser.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13640c extends AbstractC15084d {

    /* JADX INFO: renamed from: Tk */
    private Map<String, String> f58852Tk;

    /* JADX INFO: renamed from: Tl */
    private C13638a f58853Tl;

    public C13640c(Map<String, String> map, C13638a c13638a) {
        this.f58852Tk = map;
        this.f58853Tl = c13638a;
        m63469ro();
        m63470rp();
    }

    /* JADX INFO: renamed from: ro */
    private void m63469ro() {
        addHeader("Cookie", m63468d(this.f58852Tk));
    }

    /* JADX INFO: renamed from: rp */
    private void m63470rp() {
        putBody("toUserId", this.f58853Tl.f58848Tg);
        putBody("fType", this.f58853Tl.f58849Th);
    }

    /* JADX INFO: renamed from: d */
    private static String m63468d(Map<String, String> map) {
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

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final String getUrl() {
        return C15352i.m69951EM();
    }
}
