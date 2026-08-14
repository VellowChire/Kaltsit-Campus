package com.anythink.core.common.p157m.p162d;

import android.text.TextUtils;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p202v.C5196j;
import com.anythink.core.common.p202v.C5198l;
import com.anythink.core.common.p202v.C5200n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.m.d.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4894b extends AbstractC4898f {

    /* JADX INFO: renamed from: a */
    List<String> f15058a;

    /* JADX INFO: renamed from: b */
    int f15059b;

    /* JADX INFO: renamed from: c */
    boolean f15060c;

    /* JADX INFO: renamed from: n */
    private final String f15061n = C4894b.class.getSimpleName();

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: a */
    public final int mo11732a() {
        return 2;
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: b */
    public final int mo11733b() {
        return 3;
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: d */
    public final boolean mo11735d() {
        return false;
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: e */
    public final void mo11736e() {
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: f */
    public final int mo11737f() {
        return 4;
    }

    public C4894b(List<String> list) {
        this.f15058a = list;
        this.f15059b = list.size();
    }

    /* JADX INFO: renamed from: g */
    public final void m11751g() {
        this.f15060c = true;
    }

    /* JADX INFO: renamed from: j */
    private int m11749j() {
        return this.f15059b;
    }

    @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f
    /* JADX INFO: renamed from: c */
    public final byte[] mo11734c() {
        return AbstractC4898f.m11759a(m11750k());
    }

    /* JADX INFO: renamed from: k */
    private String m11750k() {
        JSONObject jSONObjectM11762h = super.m11762h();
        JSONObject jSONObjectM11763i = super.m11763i();
        if (jSONObjectM11762h != null) {
            try {
                jSONObjectM11762h.put("app_id", C4569s.m8182b().m8334p());
                jSONObjectM11762h.put("nw_ver", C5198l.m14540h());
                JSONArray jSONArray = new JSONArray();
                List<String> list = this.f15058a;
                if (list != null && list.size() > 0) {
                    for (String str : this.f15058a) {
                        if (!TextUtils.isEmpty(str)) {
                            jSONArray.put(new JSONObject(str));
                        }
                    }
                }
                jSONObjectM11762h.put("data", jSONArray);
            } catch (Exception unused) {
            }
        }
        if (jSONObjectM11763i != null) {
            try {
                jSONObjectM11763i.put(C4902f.f15116S, this.f15079l);
                jSONObjectM11763i.put(C4902f.f15118U, this.f15080m);
            } catch (Exception unused2) {
            }
        }
        HashMap map = new HashMap();
        String strM14469a = C5196j.m14469a(jSONObjectM11762h.toString());
        String strM14469a2 = C5196j.m14469a(jSONObjectM11763i.toString());
        map.put(C4902f.f15113P, "1.0");
        map.put("p", strM14469a);
        map.put(C4902f.f15121X, strM14469a2);
        ArrayList<String> arrayList = new ArrayList(map.size());
        arrayList.addAll(map.keySet());
        Collections.sort(arrayList);
        StringBuilder sb = new StringBuilder();
        for (String str2 : arrayList) {
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(str2);
            sb.append("=");
            sb.append(map.get(str2));
        }
        map.put("sign", C5200n.m14601c(C4569s.m8182b().m8337q() + sb.toString()));
        return new JSONObject((Map<?, ?>) map).toString();
    }
}
