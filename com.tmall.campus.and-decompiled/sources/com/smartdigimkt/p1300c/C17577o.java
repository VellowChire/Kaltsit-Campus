package com.smartdigimkt.p1300c;

import android.text.TextUtils;
import com.anythink.core.common.p120g.C4598c;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import com.smartdigimkt.sdk.api.AdError;
import java.util.ArrayList;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.c.o */
/* JADX INFO: loaded from: classes6.dex */
public final class C17577o implements InterfaceC18021b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f65212a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17580r f65213b;

    public C17577o(C17580r c17580r, long j) {
        this.f65213b = c17580r;
        this.f65212a = j;
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76494a(int i) {
        this.f65213b.f65229e = true;
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76495a(int i, Object obj) {
        Objects.toString(obj);
        try {
            this.f65213b.f65229e = false;
            if (!(obj instanceof String) || TextUtils.isEmpty((String) obj)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(String.valueOf(obj));
            if (jSONObject.getInt("code") == 200) {
                String.valueOf(C4598c.f12292a);
                AbstractC19029h.m77936a("1", "", "", "1", "", this.f65212a);
                JSONArray jSONArrayOptJSONArray = new JSONObject(AbstractC19240d.m78251d(jSONObject.getString("data"))).optJSONArray("pg_items");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                    return;
                }
                this.f65213b.f65227c = jSONArrayOptJSONArray.length();
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    this.f65213b.m76549a(jSONArrayOptJSONArray.getJSONObject(i2));
                }
                return;
            }
            String string = jSONObject.toString();
            String.valueOf(C4598c.f12292a);
            AbstractC19029h.m77936a("1", "", "", "2", string, this.f65212a);
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76496a(int i, String str, AdError adError) {
        this.f65213b.f65229e = false;
        String errorInfo = adError.getErrorInfo();
        String.valueOf(C4598c.f12292a);
        AbstractC19029h.m77936a("1", "", "", "2", errorInfo, this.f65212a);
        C17581s c17581s = this.f65213b.f65225a;
        if (c17581s != null) {
            C17583u.m76553a(c17581s.f65230a, new ArrayList());
        }
    }
}
