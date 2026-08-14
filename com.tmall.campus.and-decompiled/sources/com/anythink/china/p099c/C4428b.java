package com.anythink.china.p099c;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.anythink.china.p098b.C4424a;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.AdError;
import com.anythink.core.common.C4685i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p120g.C4598c;
import com.anythink.core.common.p143j.C4809a;
import com.anythink.core.common.p157m.AbstractC4868b;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p157m.p160b.C4872d;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5196j;
import com.anythink.core.common.p202v.C5198l;
import com.anythink.core.common.p202v.C5200n;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.china.c.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4428b extends AbstractC4868b {

    /* JADX INFO: renamed from: l */
    private static final String f10239l = "b";

    /* JADX INFO: renamed from: a */
    long f10240a;

    /* JADX INFO: renamed from: b */
    long f10241b;

    /* JADX INFO: renamed from: c */
    Map<String, String> f10242c;

    /* JADX INFO: renamed from: m */
    private String f10243m;

    /* JADX INFO: renamed from: n */
    private String f10244n;

    /* JADX INFO: renamed from: o */
    private String f10245o;

    /* JADX INFO: renamed from: p */
    private Context f10246p;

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
    public final int mo7208n() {
        return MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PROBE_COUNT;
    }

    public C4428b(Context context, String str, String str2, Map<String, String> map) {
        this(context, str, str2, map, "");
    }

    private C4428b(Context context, String str, String str2, Map<String, String> map, String str3) {
        this.f10243m = str;
        this.f10244n = str2;
        this.f10246p = context;
        this.f10242c = map;
        this.f10245o = str3;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final void mo7194a(int i, InterfaceC4915s interfaceC4915s) {
        this.f10240a = System.currentTimeMillis();
        this.f10241b = SystemClock.elapsedRealtime();
        super.mo7194a(i, interfaceC4915s);
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: b */
    public final String mo7196b() {
        C4685i.m10824a();
        return C4598c.m8739a().m8780a(C4685i.m10838h() ? C4424a.a.f10219b : C4424a.a.f10218a, "");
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
        return this.f10243m;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: f */
    public final Context mo7200f() {
        return this.f10246p;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: g */
    public final String mo7201g() {
        return this.f10244n;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: i */
    public final JSONObject mo7203i() {
        JSONObject jSONObjectMo7203i = super.mo7203i();
        try {
            jSONObjectMo7203i.put("app_id", this.f10243m);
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
            Map<String, String> map = this.f10242c;
            if (map != null && !map.isEmpty()) {
                try {
                    jSONObjectMo7203i.put("cached", new JSONObject((Map<?, ?>) this.f10242c));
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
            if (!TextUtils.isEmpty(this.f10245o)) {
                jSONObjectMo7203i.put(C4902f.f15219bp, this.f10245o);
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
    /* JADX INFO: renamed from: k */
    public final String mo7205k() {
        try {
            HashMap map = new HashMap();
            String strM14469a = C5196j.m14469a(mo7203i().toString());
            String strM14469a2 = C5196j.m14469a(mo7204j().toString());
            String strM14469a3 = C5196j.m14469a(C4432f.m7248a().m7254a(C4432f.m7248a().m7257b()));
            map.put(C4902f.f15113P, mo11639q());
            map.put("p", strM14469a);
            map.put(C4902f.f15121X, strM14469a2);
            map.put("p3", strM14469a3);
            ArrayList<String> arrayList = new ArrayList(map.size());
            arrayList.addAll(map.keySet());
            Collections.sort(arrayList);
            StringBuilder sb = new StringBuilder();
            for (String str : arrayList) {
                if (sb.length() > 0) {
                    sb.append("&");
                }
                sb.append(str);
                sb.append("=");
                sb.append(map.get(str));
            }
            map.put("sign", C5200n.m14601c(this.f10244n + sb.toString()));
            return new JSONObject((Map<?, ?>) map).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final Object mo7193a(Object obj) {
        C5160f.m14142a("hf", (String) null, this.f10240a, System.currentTimeMillis(), SystemClock.elapsedRealtime() - this.f10241b, (ATAdRequest) null);
        return obj;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final void mo7195a(AdError adError) {
        C5160f.m14162a("hf", adError.getPlatformCode(), adError.getPlatformMSG(), mo7196b(), "", "", "", (ATAdRequest) null);
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: o */
    public final C4872d mo7209o() {
        return C4872d.m11683a(C4875g.f14990e, this.f10243m);
    }
}
