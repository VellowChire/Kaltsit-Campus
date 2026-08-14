package com.anythink.core.common.p182q;

import android.content.Context;
import com.anythink.core.api.AdError;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.common.C4685i;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p157m.AbstractC4868b;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p157m.p160b.C4872d;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5196j;
import com.anythink.core.common.p202v.C5200n;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p215e.C5273l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.network.util.Constants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.q.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5075d extends AbstractC4868b {

    /* JADX INFO: renamed from: b */
    private Context f16755b;

    /* JADX INFO: renamed from: c */
    private int f16756c;

    /* JADX INFO: renamed from: n */
    private String f16759n;

    /* JADX INFO: renamed from: o */
    private C4672n f16760o;

    /* JADX INFO: renamed from: p */
    private C5273l f16761p;

    /* JADX INFO: renamed from: q */
    private String f16762q;

    /* JADX INFO: renamed from: r */
    private String f16763r;

    /* JADX INFO: renamed from: a */
    boolean f16754a = false;

    /* JADX INFO: renamed from: l */
    private String f16757l = C4569s.m8182b().m8334p();

    /* JADX INFO: renamed from: m */
    private String f16758m = C4569s.m8182b().m8337q();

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

    public C5075d(Context context, int i, String str, C4672n c4672n, C5273l c5273l, String str2, String str3) {
        this.f16755b = context;
        this.f16756c = i;
        this.f16760o = c4672n;
        this.f16761p = c5273l;
        this.f16762q = str2;
        this.f16763r = str3;
        this.f16759n = str;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: r */
    public final List<String> mo7590r() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C4559i.ab.f11308a);
        return arrayList;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: b */
    public final String mo7196b() {
        C4685i.m10824a();
        return C4685i.m10833c();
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
        return this.f16757l;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: f */
    public final Context mo7200f() {
        return this.f16755b;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: g */
    public final String mo7201g() {
        return this.f16758m;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: q */
    public final String mo11639q() {
        return "2.0";
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: i */
    public final JSONObject mo7203i() {
        JSONObject jSONObjectMo7203i = super.mo7203i();
        JSONObject jSONObjectMo7204j = super.mo7204j();
        try {
            jSONObjectMo7203i.put("app_id", this.f16757l);
            Iterator<String> itKeys = jSONObjectMo7204j.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectMo7203i.put(next, jSONObjectMo7204j.opt(next));
            }
            Map<String, Object> mapM8329m = C4569s.m8182b().m8329m();
            if (mapM8329m != null && mapM8329m.size() > 0) {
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
        String strM14469a = C5196j.m14469a(mo7203i().toString());
        String strM14601c = C5200n.m14601c(this.f16758m + "api_ver=2.0&common=" + strM14469a + "&data=" + this.f16759n + "&ss_a=" + this.f16756c);
        try {
            jSONObject.put("common", strM14469a);
            jSONObject.put("ss_a", this.f16756c);
            jSONObject.put("data", this.f16759n);
            jSONObject.put(C4902f.f15113P, "2.0");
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
                if (this.f16754a) {
                    C5160f.m14156a("1004658", this.f16762q, this.f16763r, this.f16760o, this.f16761p, adError.getPlatformCode(), adError.getPlatformMSG());
                    return;
                } else {
                    this.f16754a = true;
                    C5185d.m14395a().m14406a(new Runnable() { // from class: com.anythink.core.common.q.d.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C5075d c5075d = C5075d.this;
                            c5075d.mo7194a(0, ((AbstractC4868b) c5075d).f14942i);
                        }
                    }, 5000L);
                    return;
                }
            }
            C5160f.m14156a("1004658", this.f16762q, this.f16763r, this.f16760o, this.f16761p, adError.getPlatformCode(), adError.getPlatformMSG());
        } catch (Throwable unused) {
        }
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: o */
    public final C4872d mo7209o() {
        return C4872d.m11682a(C4875g.f14997l);
    }
}
