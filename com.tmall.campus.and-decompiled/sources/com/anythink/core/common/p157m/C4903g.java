package com.anythink.core.common.p157m;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.AdError;
import com.anythink.core.common.C4685i;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p120g.C4598c;
import com.anythink.core.common.p121h.C4680v;
import com.anythink.core.common.p143j.C4809a;
import com.anythink.core.common.p157m.p160b.C4872d;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5198l;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.p215e.C5263b;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.m.g */
/* JADX INFO: loaded from: classes2.dex */
public class C4903g extends AbstractC4868b {

    /* JADX INFO: renamed from: a */
    public static final String f15254a = "custom";

    /* JADX INFO: renamed from: b */
    private static final String f15255b = "g";

    /* JADX INFO: renamed from: c */
    private String f15256c;

    /* JADX INFO: renamed from: l */
    private String f15257l;

    /* JADX INFO: renamed from: m */
    private String f15258m;

    /* JADX INFO: renamed from: n */
    private Context f15259n;

    /* JADX INFO: renamed from: o */
    private long f15260o;

    /* JADX INFO: renamed from: p */
    private long f15261p;

    /* JADX INFO: renamed from: q */
    private Map<String, Object> f15262q;

    /* JADX INFO: renamed from: r */
    private Map<String, String> f15263r;

    /* JADX INFO: renamed from: s */
    private String f15264s;

    /* JADX INFO: renamed from: t */
    private String f15265t;

    /* JADX INFO: renamed from: u */
    private boolean f15266u;

    /* JADX INFO: renamed from: v */
    private String f15267v;

    /* JADX INFO: renamed from: w */
    private String f15268w;

    /* JADX INFO: renamed from: x */
    private C4680v f15269x;

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final int mo7192a() {
        return 1;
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

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: n */
    public int mo7208n() {
        return MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PROBE_COUNT;
    }

    public C4903g(Context context, C4680v c4680v) {
        if (c4680v == null) {
            return;
        }
        this.f15269x = c4680v;
        this.f15262q = C4569s.m8182b().m8329m();
        this.f15256c = c4680v.m10390a();
        this.f15257l = c4680v.m10393b();
        this.f15259n = context;
        this.f15263r = c4680v.m10397d();
        this.f15258m = c4680v.m10395c();
        this.f15265t = c4680v.m10399f();
        this.f15267v = c4680v.m10400g();
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final void mo7194a(int i, InterfaceC4915s interfaceC4915s) {
        this.f15260o = System.currentTimeMillis();
        this.f15261p = SystemClock.elapsedRealtime();
        super.mo7194a(i, interfaceC4915s);
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: b */
    public final String mo7196b() {
        String strM10829a;
        if (!TextUtils.isEmpty(this.f15264s)) {
            strM10829a = this.f15264s;
        } else {
            C4685i.m10824a();
            strM10829a = C4685i.m10829a(true);
        }
        if (!TextUtils.isEmpty(strM10829a)) {
            this.f15268w = C5202p.m14677e(strM10829a);
        }
        return strM10829a;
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
        return this.f15256c;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: f */
    public final Context mo7200f() {
        return this.f15259n;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: g */
    public final String mo7201g() {
        return this.f15257l;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: i */
    public final JSONObject mo7203i() {
        Object obj;
        JSONObject jSONObjectMo7203i = super.mo7203i();
        try {
            jSONObjectMo7203i.put("app_id", this.f15256c);
            jSONObjectMo7203i.put("nw_ver", C5198l.m14540h());
            String strM8228E = C4569s.m8182b().m8228E();
            if (!TextUtils.isEmpty(strM8228E)) {
                jSONObjectMo7203i.put("sy_id", strM8228E);
            }
            String strM8229F = C4569s.m8182b().m8229F();
            if (!TextUtils.isEmpty(strM8229F)) {
                jSONObjectMo7203i.put("bk_id", strM8229F);
            } else {
                C4569s.m8182b().m8325k(C4569s.m8182b().m8227D());
                jSONObjectMo7203i.put("bk_id", C4569s.m8182b().m8227D());
            }
            JSONObject jSONObjectM11769a = C4902f.m11769a();
            if (jSONObjectM11769a != null) {
                jSONObjectMo7203i.put("custom", jSONObjectM11769a);
            }
            jSONObjectMo7203i.put("deny", C5198l.m14553m(C4569s.m8182b().m8317g()));
            if (C4569s.m8182b().m8225B()) {
                jSONObjectMo7203i.put("is_test", 1);
            }
            Map<String, String> map = this.f15263r;
            if (map != null && map.size() != 0) {
                try {
                    jSONObjectMo7203i.put("cached", new JSONObject((Map<?, ?>) this.f15263r));
                } catch (Throwable unused) {
                }
            }
            try {
                JSONObject jSONObject = new JSONObject();
                C4809a.m11377a().m11392a(jSONObject);
                if (jSONObject.length() > 0) {
                    jSONObjectMo7203i.put(C4902f.f15213bj, jSONObject.toString());
                }
            } catch (Throwable unused2) {
            }
            jSONObjectMo7203i.putOpt(C4902f.f15214bk, 1);
            if (!TextUtils.isEmpty(this.f15258m)) {
                jSONObjectMo7203i.put(C4902f.f15219bp, this.f15258m);
            }
            jSONObjectMo7203i.put(C4902f.f15179bB, C4569s.m8182b().m8230G());
            Pair<Integer, List<String>> pairM8233K = C4569s.m8182b().m8233K();
            if (pairM8233K != null && (obj = pairM8233K.first) != null) {
                jSONObjectMo7203i.put(C4902f.f15180bC, ((Integer) obj).intValue());
            }
            C4569s.m8182b();
            JSONObject jSONObject2 = new JSONObject();
            C4569s.m8182b();
            jSONObject2.put("t_type", 100);
            jSONObject2.put(C5263b.a.f18272H, C4598c.m8739a().m8785b());
            jSONObject2.put(C5263b.a.f18273I, C4598c.m8739a().m8787c());
            jSONObjectMo7203i.put("open_ns", jSONObject2);
            if (!TextUtils.isEmpty(this.f15267v)) {
                if (this.f15266u) {
                    this.f15267v += "_cdn";
                }
                jSONObjectMo7203i.put(C4902f.f15197bT, this.f15267v);
            }
            C4680v c4680v = this.f15269x;
            if (c4680v != null && !TextUtils.isEmpty(c4680v.m10399f())) {
                jSONObjectMo7203i.put(C4902f.f15196bS, this.f15269x.m10399f());
            }
            if (!TextUtils.isEmpty(this.f15268w)) {
                jSONObjectMo7203i.put("host", this.f15268w);
            }
        } catch (JSONException unused3) {
        }
        return jSONObjectMo7203i;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: j */
    public final JSONObject mo7204j() {
        return super.mo7204j();
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final Object mo7193a(Object obj) {
        try {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                if (this.f15262q != null) {
                    jSONObject.put("custom", new JSONObject((Map<?, ?>) this.f15262q));
                }
            }
        } catch (Exception unused) {
        }
        C5160f.m14143a("app", (String) null, this.f15260o, System.currentTimeMillis(), SystemClock.elapsedRealtime() - this.f15261p, (ATAdRequest) null, this.f15265t);
        return obj;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final void mo7195a(AdError adError) {
        C5160f.m14163a("app", adError.getPlatformCode(), adError.getPlatformMSG(), mo7196b(), "", "", "", (ATAdRequest) null, this.f15265t, 0);
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: r */
    public final List<String> mo7590r() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C4559i.ab.f11308a);
        arrayList.add("http_type");
        return arrayList;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: o */
    public final C4872d mo7209o() {
        return C4872d.m11683a(C4875g.f14987b, this.f15256c);
    }

    /* JADX INFO: renamed from: b */
    public final C4903g m11783b(String str) {
        this.f15264s = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    private C4903g m11781c(String str) {
        this.f15265t = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final C4903g m11782a(boolean z) {
        this.f15266u = z;
        return this;
    }
}
