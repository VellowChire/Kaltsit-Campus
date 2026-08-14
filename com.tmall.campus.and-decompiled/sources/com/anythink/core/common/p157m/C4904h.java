package com.anythink.core.common.p157m;

import android.content.Context;
import com.anythink.core.api.AdError;
import com.anythink.core.common.C4685i;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p120g.C4598c;
import com.anythink.core.common.p157m.p160b.C4872d;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.anythink.core.common.p202v.C5196j;
import com.anythink.core.common.p202v.C5200n;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.util.Constants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.m.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C4904h extends AbstractC4868b {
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
    /* JADX INFO: renamed from: f */
    public final Context mo7200f() {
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
    /* JADX INFO: renamed from: m */
    public final boolean mo7207m() {
        return true;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: b */
    public final String mo7196b() {
        C4685i.m10824a();
        return C4598c.m8739a().m8779a(C4685i.m10838h() ? C4559i.e.f11377P : C4559i.e.f11400u);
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
        try {
            return mo7205k().getBytes(SymbolExpUtil.CHARSET_UTF8);
        } catch (Exception unused) {
            return mo7205k().getBytes();
        }
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: i */
    public final JSONObject mo7203i() {
        JSONObject jSONObjectMo7203i = super.mo7203i();
        try {
            jSONObjectMo7203i.put("app_id", C4569s.m8182b().m8334p());
            jSONObjectMo7203i.put("curr_ts", System.currentTimeMillis());
        } catch (Exception unused) {
        }
        return jSONObjectMo7203i;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: k */
    public final String mo7205k() {
        HashMap map = new HashMap();
        String strM14469a = C5196j.m14469a(mo7203i().toString());
        map.put(C4902f.f15113P, "1.0");
        map.put("p", strM14469a);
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
            map.put("sign", URLEncoder.encode(C5200n.m14601c(C4569s.m8182b().m8337q() + sb.toString()), SymbolExpUtil.CHARSET_UTF8));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        return new JSONObject((Map<?, ?>) map).toString();
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: e */
    public final String mo7199e() {
        return C4569s.m8182b().m8334p();
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: g */
    public final String mo7201g() {
        return C4569s.m8182b().m8337q();
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: o */
    public final C4872d mo7209o() {
        return C4872d.m11682a(C4875g.f14989d);
    }
}
