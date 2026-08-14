package com.beizi.fusion;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.beizi.fusion.d0 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6128d0 implements InterfaceC6492pd {

    /* JADX INFO: renamed from: a */
    private final Context f23398a;

    /* JADX INFO: renamed from: b */
    private final Map f23399b = m20512a();

    public C6128d0(Context context) {
        this.f23398a = context;
    }

    /* JADX INFO: renamed from: a */
    private Map m20512a() {
        HashMap map = new HashMap();
        map.put("AttentionListUpdater", new C6103c3(this.f23398a));
        map.put("InvokeRequestByUpdate", new C6200fg(this.f23398a));
        return map;
    }

    @Override // com.beizi.fusion.InterfaceC6492pd
    /* JADX INFO: renamed from: a */
    public void mo20513a(String str) {
        if (str.equals("plugins_all")) {
            Map map = this.f23399b;
            if (map == null || map.isEmpty()) {
                return;
            }
            Iterator it = this.f23399b.values().iterator();
            while (it.hasNext()) {
                ((InterfaceC6464od) it.next()).mo22410a();
            }
            return;
        }
        Map map2 = this.f23399b;
        if (map2 == null || map2.get(str) == null) {
            return;
        }
        InterfaceC6464od interfaceC6464od = (InterfaceC6464od) this.f23399b.get(str);
        Objects.requireNonNull(interfaceC6464od);
        interfaceC6464od.mo22410a();
    }
}
