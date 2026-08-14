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
import com.anythink.core.common.p121h.C4678t;
import com.anythink.core.common.p143j.C4809a;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5196j;
import com.anythink.core.common.p202v.C5198l;
import com.anythink.core.common.p202v.C5200n;
import com.anythink.core.p215e.C5263b;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.m.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4888d extends AbstractC4868b {

    /* JADX INFO: renamed from: a */
    private final C4678t f15036a;

    /* JADX INFO: renamed from: b */
    private long f15037b;

    /* JADX INFO: renamed from: c */
    private long f15038c;

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final int mo7192a() {
        return 1;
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

    public C4888d(C4678t c4678t) {
        this.f15036a = c4678t;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: b */
    public final String mo7196b() {
        C4685i.m10824a();
        return C4685i.m10843m();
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
        C4678t c4678t = this.f15036a;
        return c4678t != null ? c4678t.m10380b() : "";
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: f */
    public final Context mo7200f() {
        return C4569s.m8182b().m8317g();
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: g */
    public final String mo7201g() {
        C4678t c4678t = this.f15036a;
        return c4678t != null ? c4678t.m10381c() : "";
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: h */
    public final Map<String, Object> mo7202h() {
        return Collections.emptyMap();
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final void mo7195a(AdError adError) {
        String platformCode = adError.getPlatformCode();
        String platformMSG = adError.getPlatformMSG();
        C4685i.m10824a();
        C5160f.m14162a(C5263b.a.f18265A, platformCode, platformMSG, C4685i.m10843m(), "", "", "", (ATAdRequest) null);
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final Object mo7193a(Object obj) {
        C5160f.m14142a(C5263b.a.f18265A, (String) null, this.f15037b, System.currentTimeMillis(), SystemClock.elapsedRealtime() - this.f15038c, (ATAdRequest) null);
        return obj;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final void mo7194a(int i, InterfaceC4915s interfaceC4915s) {
        this.f15037b = System.currentTimeMillis();
        this.f15038c = SystemClock.elapsedRealtime();
        super.mo7194a(i, interfaceC4915s);
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: k */
    public final String mo7205k() {
        try {
            HashMap map = new HashMap();
            String strM14469a = C5196j.m14469a(mo7203i().toString());
            String strM14469a2 = C5196j.m14469a(mo7204j().toString());
            map.put(C4902f.f15113P, mo11639q());
            map.put("p", strM14469a);
            map.put(C4902f.f15121X, strM14469a2);
            C4678t c4678t = this.f15036a;
            byte[] bArrM10379a = c4678t != null ? c4678t.m10379a() : null;
            if (bArrM10379a != null && bArrM10379a.length > 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("enc_d", new String(bArrM10379a));
                map.put("p3", C5196j.m14469a(jSONObject.toString()));
            }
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
            map.put("sign", C5200n.m14601c(mo7201g() + sb.toString()));
            return new JSONObject((Map<?, ?>) map).toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: i */
    public final JSONObject mo7203i() {
        Object obj;
        JSONObject jSONObjectMo7203i = super.mo7203i();
        try {
            C4678t c4678t = this.f15036a;
            jSONObjectMo7203i.put("app_id", c4678t != null ? c4678t.m10380b() : "");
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
            try {
                JSONObject jSONObject = new JSONObject();
                C4809a.m11377a().m11392a(jSONObject);
                if (jSONObject.length() > 0) {
                    jSONObjectMo7203i.put(C4902f.f15213bj, jSONObject.toString());
                }
            } catch (Throwable unused) {
            }
            jSONObjectMo7203i.putOpt(C4902f.f15214bk, 1);
            jSONObjectMo7203i.put(C4902f.f15179bB, C4569s.m8182b().m8230G());
            Pair<Integer, List<String>> pairM8233K = C4569s.m8182b().m8233K();
            if (pairM8233K != null && (obj = pairM8233K.first) != null) {
                jSONObjectMo7203i.put(C4902f.f15180bC, ((Integer) obj).intValue());
            }
        } catch (Throwable unused2) {
        }
        return jSONObjectMo7203i;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: r */
    public final List<String> mo7590r() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C4559i.ab.f11308a);
        return arrayList;
    }
}
