package com.anythink.core.common.p157m;

import android.content.Context;
import com.anythink.core.api.AdError;
import com.anythink.core.common.C4685i;
import com.anythink.core.common.p119f.C4576a;
import com.anythink.core.common.p121h.C4615an;
import com.anythink.core.common.p202v.C5196j;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.m.m */
/* JADX INFO: loaded from: classes2.dex */
public class C4909m extends AbstractC4868b {

    /* JADX INFO: renamed from: a */
    private static final String f15277a = "m";

    /* JADX INFO: renamed from: b */
    private final C4615an f15278b;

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
    /* JADX INFO: renamed from: h */
    public final Map<String, Object> mo7202h() {
        return null;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: l */
    public final void mo7206l() {
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: m */
    public final boolean mo7207m() {
        return true;
    }

    public C4909m(C4615an c4615an) {
        this.f15278b = c4615an;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: b */
    public final String mo7196b() {
        C4685i.m10824a();
        return C4685i.m10839i();
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: c */
    public final Map<String, String> mo7197c() {
        HashMap map = new HashMap();
        map.put("Accept-Encoding", "gzip");
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: d */
    public final byte[] mo7198d() {
        try {
            return mo7205k().getBytes(SymbolExpUtil.CHARSET_UTF8);
        } catch (Exception unused) {
            return mo7205k().getBytes();
        }
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: e */
    public final String mo7199e() {
        C4615an c4615an = this.f15278b;
        return c4615an != null ? c4615an.m9029b() : "";
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: f */
    public final Context mo7200f() {
        C4615an c4615an = this.f15278b;
        if (c4615an != null) {
            return c4615an.m9024a();
        }
        return null;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: g */
    public final String mo7201g() {
        C4615an c4615an = this.f15278b;
        return c4615an != null ? c4615an.m9032c() : "";
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: i */
    public final JSONObject mo7203i() {
        JSONObject jSONObjectMo7203i = super.mo7203i();
        try {
            C4615an c4615an = this.f15278b;
            if (c4615an != null) {
                jSONObjectMo7203i.put("app_id", c4615an.m9029b());
                jSONObjectMo7203i.put(C4902f.f15217bn, this.f15278b.m9032c());
                jSONObjectMo7203i.put("t_g_id", this.f15278b.m9037f());
                jSONObjectMo7203i.put("gro_id", this.f15278b.m9038g());
            }
        } catch (Throwable unused) {
        }
        return jSONObjectMo7203i;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: k */
    public final String mo7205k() {
        String string = mo7203i().toString();
        String string2 = mo7204j().toString();
        HashMap map = new HashMap();
        String strM14469a = C5196j.m14469a(string);
        String strM14469a2 = C5196j.m14469a(string2);
        map.put("p", strM14469a);
        map.put(C4902f.f15121X, strM14469a2);
        C4615an c4615an = this.f15278b;
        if (c4615an != null) {
            JSONArray jSONArrayM9034d = c4615an.m9034d();
            if (jSONArrayM9034d != null) {
                map.put(C4902f.f15220bq, C5196j.m14469a(jSONArrayM9034d.toString()));
            }
            map.put(C4576a.a.f12003o, this.f15278b.m9036e());
        }
        Set<String> setKeySet = map.keySet();
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : setKeySet) {
                jSONObject.put(str, map.get(str));
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        } catch (OutOfMemoryError unused2) {
            System.gc();
            return null;
        }
    }
}
