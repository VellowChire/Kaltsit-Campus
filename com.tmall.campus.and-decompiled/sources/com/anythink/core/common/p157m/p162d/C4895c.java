package com.anythink.core.common.p157m.p162d;

import android.text.TextUtils;
import com.anythink.core.common.C4685i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p120g.C4598c;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p157m.p160b.C4876h;
import com.anythink.core.common.p157m.p162d.AbstractC4898f;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.p215e.C5263b;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.m.d.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4895c extends AbstractC4898f {
    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: a */
    public final int mo11732a() {
        return 6;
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

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: c */
    public final byte[] mo11734c() {
        return AbstractC4898f.m11759a(m11752j());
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
    private static String m11752j() {
        try {
            JSONObject jSONObject = new JSONObject();
            String strM8334p = C4569s.m8182b().m8334p();
            String strM8785b = C4598c.m8739a().m8785b();
            String strM8787c = C4598c.m8739a().m8787c();
            if (TextUtils.isEmpty(strM8334p) || TextUtils.isEmpty(strM8785b) || TextUtils.isEmpty(strM8787c)) {
                C5160f.m14180b("cdn error 1", strM8334p + "--" + strM8785b + "--" + strM8787c, C4569s.m8182b().m8338r());
            }
            jSONObject.put("app_id", strM8334p);
            jSONObject.put(C5263b.a.f18272H, strM8785b);
            jSONObject.put(C5263b.a.f18273I, strM8787c);
            C4569s.m8182b();
            jSONObject.put("t_type", 100);
            jSONObject.put("sdk_ver", "UA_6.5.73");
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m11753a(final InterfaceC4915s interfaceC4915s) {
        m11761a(new AbstractC4898f.a() { // from class: com.anythink.core.common.m.d.c.1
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
