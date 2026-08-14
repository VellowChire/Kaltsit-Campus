package com.smartdigimkt.p1321f;

import com.smartdigimkt.p1327g.C17892r;
import com.smartdigimkt.p1327g.EnumC17875c;
import com.smartdigimkt.p1327g.InterfaceC17888n;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.f.h */
/* JADX INFO: loaded from: classes6.dex */
public final class C17826h implements InterfaceC17888n {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC17888n f65953a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17839u f65954b;

    public C17826h(C17839u c17839u, InterfaceC17888n interfaceC17888n) {
        this.f65954b = c17839u;
        this.f65953a = interfaceC17888n;
    }

    @Override // com.smartdigimkt.p1327g.InterfaceC17888n
    public final void onCallback(C17892r c17892r) {
        ConcurrentHashMap concurrentHashMap;
        if (c17892r != null && c17892r.f66156s == EnumC17875c.LOADING && ((concurrentHashMap = this.f65954b.f65986c) == null || !concurrentHashMap.containsKey(c17892r.f66152o))) {
            AbstractC18074c abstractC18074c = c17892r.f66147j;
            if (abstractC18074c != null) {
                abstractC18074c.f66746H = 7;
            }
            c17892r.f66156s = EnumC17875c.PAUSE;
        }
        InterfaceC17888n interfaceC17888n = this.f65953a;
        if (interfaceC17888n != null) {
            interfaceC17888n.onCallback(c17892r);
        }
    }
}
