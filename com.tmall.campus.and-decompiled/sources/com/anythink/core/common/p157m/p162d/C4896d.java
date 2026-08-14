package com.anythink.core.common.p157m.p162d;

import com.anythink.core.common.C4685i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4621at;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p157m.p160b.C4876h;
import com.anythink.core.common.p157m.p162d.AbstractC4898f;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.m.d.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4896d extends AbstractC4898f {

    /* JADX INFO: renamed from: a */
    List<C4621at> f15064a;

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: a */
    public final int mo11732a() {
        return 9;
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: b */
    public final int mo11733b() {
        return 3;
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: d */
    public final boolean mo11735d() {
        return false;
    }

    public C4896d(List<C4621at> list) {
        this.f15064a = list;
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: c */
    public final byte[] mo11734c() {
        return AbstractC4898f.m11759a(m11757j());
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: a_ */
    public final C4876h mo11754a_() {
        try {
            C4685i.m10824a();
            return new C4876h(C4685i.m10841k(), C4685i.m10842l());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    private String m11757j() {
        try {
            JSONObject jSONObject = new JSONObject();
            C4902f.m11774a(C4569s.m8182b().m8317g(), jSONObject);
            List<C4621at> list = this.f15064a;
            if (list != null && !list.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                for (C4621at c4621at : this.f15064a) {
                    if (c4621at != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        c4621at.m9093b(jSONObject2);
                        jSONArray.put(jSONObject2);
                    }
                }
                jSONObject.put("t_items", jSONArray);
            }
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m11758a(final InterfaceC4915s interfaceC4915s) {
        m11761a(new AbstractC4898f.a() { // from class: com.anythink.core.common.m.d.d.1
            @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f.a
            /* JADX INFO: renamed from: a */
            public final void mo11755a(Object obj) {
                InterfaceC4915s interfaceC4915s2 = interfaceC4915s;
                if (interfaceC4915s2 != null) {
                    interfaceC4915s2.onLoadFinish(0, obj);
                }
            }

            @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f.a
            /* JADX INFO: renamed from: a */
            public final void mo11756a(Throwable th) {
                InterfaceC4915s interfaceC4915s2 = interfaceC4915s;
                if (interfaceC4915s2 != null) {
                    interfaceC4915s2.onLoadError(0, th.getMessage(), null);
                }
            }
        });
    }
}
