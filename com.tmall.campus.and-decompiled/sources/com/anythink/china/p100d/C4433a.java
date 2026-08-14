package com.anythink.china.p100d;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.anythink.china.p098b.C4424a;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.ATUserDeviceInfo;
import com.anythink.core.api.AdError;
import com.anythink.core.common.C4685i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4571u;
import com.anythink.core.common.p120g.C4598c;
import com.anythink.core.common.p157m.AbstractC4868b;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p157m.p160b.C4872d;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5196j;
import com.anythink.core.common.p202v.C5198l;
import com.anythink.core.common.p202v.C5200n;
import com.anythink.core.common.p202v.C5201o;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.china.d.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4433a extends AbstractC4868b {

    /* JADX INFO: renamed from: c */
    private static final String f10273c = "a";

    /* JADX INFO: renamed from: a */
    long f10274a;

    /* JADX INFO: renamed from: b */
    long f10275b;

    /* JADX INFO: renamed from: l */
    private final String f10276l;

    /* JADX INFO: renamed from: m */
    private final String f10277m;

    /* JADX INFO: renamed from: n */
    private final String f10278n;

    /* JADX INFO: renamed from: o */
    private final Context f10279o;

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

    public C4433a(Context context, String str, String str2, String str3) {
        this.f10276l = str;
        this.f10277m = str2;
        this.f10279o = context;
        this.f10278n = str3;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final void mo7194a(int i, InterfaceC4915s interfaceC4915s) {
        this.f10274a = System.currentTimeMillis();
        this.f10275b = SystemClock.elapsedRealtime();
        super.mo7194a(i, interfaceC4915s);
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: b */
    public final String mo7196b() {
        C4685i.m10824a();
        return C4598c.m8739a().m8780a(C4685i.m10838h() ? C4424a.a.f10221d : C4424a.a.f10220c, "");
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
        return this.f10276l;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: f */
    public final Context mo7200f() {
        return this.f10279o;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: g */
    public final String mo7201g() {
        return this.f10277m;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: i */
    public final JSONObject mo7203i() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_id", this.f10276l);
            jSONObject.put("system", 1);
            jSONObject.put("platform", 1);
            jSONObject.put("package_name", C5198l.m14546j(this.f10279o));
            jSONObject.put("sdk_ver", C5201o.m14605a());
            jSONObject.put("upid", C4571u.m8354a(this.f10279o).m8362b() ? C4569s.m8182b().m8227D() : "");
            if (!TextUtils.isEmpty(C4569s.m8182b().m8330n())) {
                jSONObject.put("channel", C4569s.m8182b().m8330n());
            }
            if (!TextUtils.isEmpty(C4569s.m8182b().m8332o())) {
                jSONObject.put("sub_channel", C4569s.m8182b().m8332o());
            }
            jSONObject.put(C4902f.f15108K, C4569s.m8182b().m8319h());
            jSONObject.put(C4902f.f15109L, C4569s.m8182b().m8321i());
            String strM8228E = C4569s.m8182b().m8228E();
            if (!TextUtils.isEmpty(strM8228E)) {
                jSONObject.put("sy_id", strM8228E);
            }
            String strM8229F = C4569s.m8182b().m8229F();
            if (!TextUtils.isEmpty(strM8229F)) {
                jSONObject.put("bk_id", strM8229F);
            } else {
                C4569s.m8182b().m8325k(C4569s.m8182b().m8227D());
                jSONObject.put("bk_id", C4569s.m8182b().m8227D());
            }
            String strM14550l = C5198l.m14550l();
            if (!TextUtils.isEmpty(strM14550l)) {
                jSONObject.put(C4902f.f15156af, Integer.parseInt(strM14550l));
            }
            jSONObject.put(C4902f.f15179bB, C4569s.m8182b().m8230G());
            if (ATSDK.isCnSDK()) {
                jSONObject.put("is_cn_sdk", "1");
            } else {
                jSONObject.put("is_cn_sdk", "0");
            }
            try {
                ATUserDeviceInfo aTUserDeviceInfoM8241S = C4569s.m8182b().m8241S();
                if (aTUserDeviceInfoM8241S != null) {
                    String devGaid = aTUserDeviceInfoM8241S.getDevGaid();
                    String devImei = aTUserDeviceInfoM8241S.getDevImei();
                    String devOaid = aTUserDeviceInfoM8241S.getDevOaid();
                    JSONObject jSONObject2 = new JSONObject();
                    if (!TextUtils.isEmpty(devGaid)) {
                        jSONObject2.put("set_gaid", devGaid);
                    }
                    if (!TextUtils.isEmpty(devImei)) {
                        jSONObject2.put("set_imei", devImei);
                    }
                    if (!TextUtils.isEmpty(devOaid)) {
                        jSONObject2.put("set_oaid", devOaid);
                    }
                    jSONObject.put(C4902f.f15105H, jSONObject2);
                    String devUID2Token = aTUserDeviceInfoM8241S.getDevUID2Token();
                    if (!TextUtils.isEmpty(devUID2Token)) {
                        jSONObject.put(C4902f.f15178bA, devUID2Token);
                    }
                }
            } catch (Exception unused) {
            }
            jSONObject.put("app_vn", C5198l.m14539h(this.f10279o));
            jSONObject.put("app_vc", C5198l.m14537g(this.f10279o));
            jSONObject.put(C4902f.f15194bQ, this.f10278n);
        } catch (Exception unused2) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private static void m7268a(JSONObject jSONObject) {
        try {
            ATUserDeviceInfo aTUserDeviceInfoM8241S = C4569s.m8182b().m8241S();
            if (aTUserDeviceInfoM8241S != null) {
                String devGaid = aTUserDeviceInfoM8241S.getDevGaid();
                String devImei = aTUserDeviceInfoM8241S.getDevImei();
                String devOaid = aTUserDeviceInfoM8241S.getDevOaid();
                JSONObject jSONObject2 = new JSONObject();
                if (!TextUtils.isEmpty(devGaid)) {
                    jSONObject2.put("set_gaid", devGaid);
                }
                if (!TextUtils.isEmpty(devImei)) {
                    jSONObject2.put("set_imei", devImei);
                }
                if (!TextUtils.isEmpty(devOaid)) {
                    jSONObject2.put("set_oaid", devOaid);
                }
                jSONObject.put(C4902f.f15105H, jSONObject2);
                String devUID2Token = aTUserDeviceInfoM8241S.getDevUID2Token();
                if (TextUtils.isEmpty(devUID2Token)) {
                    return;
                }
                jSONObject.put(C4902f.f15178bA, devUID2Token);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: k */
    public final String mo7205k() {
        try {
            HashMap map = new HashMap();
            String strM14469a = C5196j.m14469a(mo7203i().toString());
            map.put(C4902f.f15113P, mo11639q());
            map.put("common", strM14469a);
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
            try {
                map.put("sign", URLEncoder.encode(C5200n.m14601c(this.f10277m + sb.toString()), SymbolExpUtil.CHARSET_UTF8));
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            return new JSONObject((Map<?, ?>) map).toString();
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final Object mo7193a(Object obj) {
        C5160f.m14142a("user", (String) null, this.f10274a, System.currentTimeMillis(), SystemClock.elapsedRealtime() - this.f10275b, (ATAdRequest) null);
        return obj;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final void mo7195a(AdError adError) {
        C5160f.m14162a("user", adError.getPlatformCode(), adError.getPlatformMSG(), mo7196b(), "", "", "", (ATAdRequest) null);
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: o */
    public final C4872d mo7209o() {
        return C4872d.m11683a(C4875g.f14998m, this.f10276l);
    }
}
