package com.anythink.core.common.p157m;

import android.content.Context;
import com.anythink.core.api.AdError;
import com.anythink.core.common.C4685i;
import com.anythink.core.common.p121h.C4626ay;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.m.o */
/* JADX INFO: loaded from: classes2.dex */
public class C4911o extends C4917u {

    /* JADX INFO: renamed from: n */
    private static final String f15282n = "o";

    /* JADX INFO: renamed from: a */
    JSONObject f15283a;

    @Override // com.anythink.core.common.p157m.C4917u, com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final void mo7195a(AdError adError) {
    }

    public C4911o(Context context, C4626ay c4626ay) {
        super(context, c4626ay);
        this.f15283a = c4626ay.m9167a();
    }

    @Override // com.anythink.core.common.p157m.C4917u, com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: b */
    public final String mo7196b() {
        C4685i.m10824a();
        return C4685i.m10837g();
    }

    @Override // com.anythink.core.common.p157m.C4917u, com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: i */
    public final JSONObject mo7203i() {
        JSONObject jSONObjectMo7203i = super.mo7203i();
        try {
            jSONObjectMo7203i.put(C4902f.f15212bi, this.f15283a);
        } catch (JSONException unused) {
        }
        return jSONObjectMo7203i;
    }

    @Override // com.anythink.core.common.p157m.C4917u, com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final Object mo7193a(Object obj) {
        try {
            if (!(obj instanceof JSONObject)) {
                return null;
            }
            JSONObject jSONObject = (JSONObject) obj;
            if (((C4917u) this).f15327c != null) {
                jSONObject.put(C4917u.f15317b, new JSONObject((Map<?, ?>) ((C4917u) this).f15327c));
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }
}
