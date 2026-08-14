package com.anythink.core.common.p182q;

import android.content.Context;
import com.anythink.core.api.AdError;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p157m.AbstractC4868b;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5196j;
import com.anythink.core.common.p202v.C5200n;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p215e.C5273l;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import mtopsdk.network.util.Constants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.q.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5074c extends AbstractC4868b {

    /* JADX INFO: renamed from: b */
    private final Context f16744b;

    /* JADX INFO: renamed from: c */
    private final String f16745c;

    /* JADX INFO: renamed from: n */
    private final String f16748n;

    /* JADX INFO: renamed from: o */
    private final C4672n f16749o;

    /* JADX INFO: renamed from: p */
    private final C5273l f16750p;

    /* JADX INFO: renamed from: q */
    private final String f16751q;

    /* JADX INFO: renamed from: r */
    private final String f16752r;

    /* JADX INFO: renamed from: a */
    boolean f16743a = false;

    /* JADX INFO: renamed from: l */
    private final String f16746l = C4569s.m8182b().m8334p();

    /* JADX INFO: renamed from: m */
    private final String f16747m = C4569s.m8182b().m8337q();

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
    /* JADX INFO: renamed from: h */
    public final Map<String, Object> mo7202h() {
        return null;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: l */
    public final void mo7206l() {
    }

    public C5074c(Context context, String str, String str2, C4672n c4672n, C5273l c5273l, String str3, String str4) {
        this.f16744b = context;
        this.f16745c = str;
        this.f16748n = str2;
        this.f16749o = c4672n;
        this.f16750p = c5273l;
        this.f16751q = str3;
        this.f16752r = str4;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: b */
    public final String mo7196b() {
        return this.f16745c;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: c */
    public final Map<String, String> mo7197c() {
        HashMap map = new HashMap();
        map.put(Constants.Protocol.CONTENT_ENCODING, "gzip");
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: d */
    public final byte[] mo7198d() {
        return AbstractC4868b.m11616a(mo7205k());
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: e */
    public final String mo7199e() {
        return this.f16746l;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: f */
    public final Context mo7200f() {
        return this.f16744b;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: g */
    public final String mo7201g() {
        return this.f16747m;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: i */
    public final JSONObject mo7203i() {
        JSONObject jSONObjectMo7203i = super.mo7203i();
        JSONObject jSONObjectMo7204j = super.mo7204j();
        try {
            jSONObjectMo7203i.put("app_id", this.f16746l);
            Iterator<String> itKeys = jSONObjectMo7204j.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectMo7203i.put(next, jSONObjectMo7204j.opt(next));
            }
            Map<String, Object> mapM8329m = C4569s.m8182b().m8329m();
            if (mapM8329m != null && !mapM8329m.isEmpty()) {
                JSONObject jSONObject = new JSONObject();
                for (String str : mapM8329m.keySet()) {
                    Object obj = mapM8329m.get(str);
                    if (obj != null) {
                        jSONObject.put(str, obj.toString());
                    }
                }
                jSONObjectMo7203i.put("custom", jSONObject);
            }
        } catch (Throwable unused) {
        }
        return jSONObjectMo7203i;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: k */
    public final String mo7205k() {
        JSONObject jSONObject = new JSONObject();
        String strM14474d = C5196j.m14474d(mo7203i().toString());
        String strM14601c = C5200n.m14601c(this.f16747m + "api_ver=" + mo11639q() + "&common=" + strM14474d + "&data=" + this.f16748n);
        try {
            jSONObject.put("common", strM14474d);
            jSONObject.put("data", this.f16748n);
            jSONObject.put(C4902f.f15113P, mo11639q());
            jSONObject.put("sign", strM14601c);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final void mo7195a(AdError adError) {
        try {
            if (!ErrorCode.httpStatuException.equals(adError.getCode())) {
                if (this.f16743a) {
                    C5160f.m14156a("1004746", this.f16751q, this.f16752r, this.f16749o, this.f16750p, adError.getPlatformCode(), adError.getPlatformMSG());
                    return;
                } else {
                    this.f16743a = true;
                    C5185d.m14395a().m14406a(new Runnable() { // from class: com.anythink.core.common.q.c.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C5074c c5074c = C5074c.this;
                            c5074c.mo7194a(0, ((AbstractC4868b) c5074c).f14942i);
                        }
                    }, 5000L);
                    return;
                }
            }
            C5160f.m14156a("1004746", this.f16751q, this.f16752r, this.f16749o, this.f16750p, adError.getPlatformCode(), adError.getPlatformMSG());
        } catch (Throwable unused) {
        }
    }
}
