package com.meizu.cloud.pushsdk.p1195d.p1196a;

import com.meizu.cloud.pushsdk.p1195d.p1203f.C16651c;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16653e;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.a.c */
/* JADX INFO: loaded from: classes5.dex */
public class C16628c implements InterfaceC16626a {

    /* JADX INFO: renamed from: a */
    public final String f61870a = C16628c.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    public final HashMap<String, Object> f61871b = new HashMap<>();

    @Override // com.meizu.cloud.pushsdk.p1195d.p1196a.InterfaceC16626a
    /* JADX INFO: renamed from: a */
    public Map mo72790a() {
        return this.f61871b;
    }

    /* JADX INFO: renamed from: a */
    public void m72795a(String str, Object obj) {
        if (obj != null) {
            this.f61871b.put(str, obj);
            return;
        }
        C16651c.m72926c(this.f61870a, "The keys value is empty, returning without adding key: " + str, new Object[0]);
    }

    @Override // com.meizu.cloud.pushsdk.p1195d.p1196a.InterfaceC16626a
    /* JADX INFO: renamed from: a */
    public void mo72791a(String str, String str2) {
        if (str2 != null && !str2.isEmpty()) {
            this.f61871b.put(str, str2);
            return;
        }
        C16651c.m72926c(this.f61870a, "The keys value is empty, returning without adding key: " + str, new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    public void m72796a(Map<String, Object> map) {
        if (map == null) {
            C16651c.m72926c(this.f61870a, "Map passed in is null, returning without adding map.", new Object[0]);
        } else {
            this.f61871b.putAll(map);
        }
    }

    @Override // com.meizu.cloud.pushsdk.p1195d.p1196a.InterfaceC16626a
    /* JADX INFO: renamed from: b */
    public long mo72792b() {
        return C16653e.m72930a(toString());
    }

    public String toString() {
        return C16653e.m72932a(this.f61871b).toString();
    }
}
