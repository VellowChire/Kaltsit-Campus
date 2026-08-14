package com.meizu.cloud.pushsdk.p1195d.p1196a;

import com.meizu.cloud.pushsdk.p1195d.p1203f.C16651c;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16652d;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16653e;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.a.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16627b implements InterfaceC16626a {

    /* JADX INFO: renamed from: a */
    public final String f61868a = C16627b.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    public final HashMap<String, Object> f61869b = new HashMap<>();

    public C16627b(String str, Object obj) {
        m72794a(str);
        m72793a(obj);
    }

    /* JADX INFO: renamed from: a */
    public C16627b m72793a(Object obj) {
        if (obj == null) {
            return this;
        }
        this.f61869b.put("dt", obj);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C16627b m72794a(String str) {
        C16652d.m72928a(str, "schema cannot be null");
        C16652d.m72929a(!str.isEmpty(), "schema cannot be empty.");
        this.f61869b.put("sa", str);
        return this;
    }

    @Override // com.meizu.cloud.pushsdk.p1195d.p1196a.InterfaceC16626a
    /* JADX INFO: renamed from: a */
    public Map<String, Object> mo72790a() {
        return this.f61869b;
    }

    @Override // com.meizu.cloud.pushsdk.p1195d.p1196a.InterfaceC16626a
    @Deprecated
    /* JADX INFO: renamed from: a */
    public void mo72791a(String str, String str2) {
        C16651c.m72926c(this.f61868a, "Payload: add(String, String) method called - Doing nothing.", new Object[0]);
    }

    @Override // com.meizu.cloud.pushsdk.p1195d.p1196a.InterfaceC16626a
    /* JADX INFO: renamed from: b */
    public long mo72792b() {
        return C16653e.m72930a(toString());
    }

    public String toString() {
        return C16653e.m72932a(this.f61869b).toString();
    }
}
