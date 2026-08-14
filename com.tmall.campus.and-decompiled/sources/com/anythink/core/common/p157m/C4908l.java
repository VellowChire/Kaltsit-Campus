package com.anythink.core.common.p157m;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.AdError;
import com.anythink.core.common.C4685i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p120g.C4598c;
import com.anythink.core.common.p157m.p160b.C4872d;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.p215e.C5263b;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.m.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C4908l extends AbstractC4868b {
    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final int mo7192a() {
        return 1;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final Object mo7193a(Object obj) {
        return obj;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final void mo7195a(AdError adError) {
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final boolean mo11548a(int i) {
        return false;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: c */
    public final Map<String, String> mo7197c() {
        return null;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: f */
    public final Context mo7200f() {
        return null;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: g */
    public final String mo7201g() {
        return null;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: h */
    public final Map<String, Object> mo7202h() {
        return null;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: l */
    public final void mo7206l() {
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: b */
    public final String mo7196b() {
        C4685i.m10824a();
        return C4685i.m10840j();
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: d */
    public final byte[] mo7198d() {
        return m11786t().getBytes();
    }

    /* JADX INFO: renamed from: t */
    private static String m11786t() {
        try {
            JSONObject jSONObject = new JSONObject();
            String strM8334p = C4569s.m8182b().m8334p();
            String strM8785b = C4598c.m8739a().m8785b();
            String strM8787c = C4598c.m8739a().m8787c();
            if (TextUtils.isEmpty(strM8334p) || TextUtils.isEmpty(strM8785b) || TextUtils.isEmpty(strM8787c)) {
                C5160f.m14180b("cdn error 2", strM8334p + "--" + strM8785b + "--" + strM8787c, C4569s.m8182b().m8338r());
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

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: e */
    public final String mo7199e() {
        return C4569s.m8182b().m8334p();
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: o */
    public final C4872d mo7209o() {
        return C4872d.m11682a(C4875g.f14991f);
    }
}
