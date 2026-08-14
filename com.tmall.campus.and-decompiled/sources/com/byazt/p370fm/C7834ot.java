package com.byazt.p370fm;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p481ki.C8625vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fm.ot */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, 5})
public class C7834ot {

    /* JADX INFO: renamed from: a */
    public String f33551a;

    /* JADX INFO: renamed from: vf */
    public Map<String, vf> f33552vf;

    public C7834ot(String str) {
        this.f33551a = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m34565vf(Map<String, vf> map) {
        this.f33552vf = map;
    }

    /* JADX INFO: renamed from: vf */
    public int m34564vf(String str) {
        int iM34561vf = m34561vf(true);
        Map<String, vf> map = this.f33552vf;
        if (map != null && map.containsKey(str)) {
            vf vfVar = this.f33552vf.get(str);
            iM34561vf = vfVar != null ? iM34561vf + vfVar.m34567vf() : iM34561vf + 5000;
        }
        return iM34561vf + 5000;
    }

    /* JADX INFO: renamed from: a */
    public int m34563a(String str) {
        int iM34561vf = m34561vf(false);
        Map<String, vf> map = this.f33552vf;
        if (map != null && map.containsKey(str)) {
            vf vfVar = this.f33552vf.get(str);
            iM34561vf = vfVar != null ? iM34561vf + vfVar.m34566a() : iM34561vf + 5000;
        }
        return iM34561vf + 5000;
    }

    /* JADX INFO: renamed from: vf */
    private int m34561vf(boolean z) {
        float fM52439zi;
        int iM52296in = 0;
        if (!C9390c.m44357a().m52392tm()) {
            return 0;
        }
        double d = 0.0d;
        try {
            String strM39969vf = C8625vf.m39967vf().m39969vf("DeviceRate", "bytebench_value", this.f33551a);
            if (!TextUtils.isEmpty(strM39969vf)) {
                double d2 = Double.parseDouble(strM39969vf);
                if (d2 >= 0.0d) {
                    try {
                        if (d2 < C9390c.m44357a().m52379su()) {
                            iM52296in = C9390c.m44357a().m52296in();
                        }
                    } catch (NumberFormatException e) {
                        e = e;
                        d = d2;
                        C8826qa.m41139vf(e);
                    }
                }
                d = d2;
            }
        } catch (NumberFormatException e2) {
            e = e2;
        }
        try {
            int i = Integer.parseInt(C8625vf.m39967vf().m39969vf("ugen_render", z ? "h5_render_success" : "native_render_success", this.f33551a));
            int i2 = Integer.parseInt(C8625vf.m39967vf().m39969vf("ugen_render", z ? "h5_render_fail" : "native_render_fail", this.f33551a));
            int i3 = i + i2;
            float f = i3 > 0 ? (i2 / i3) * 100.0f : 0.0f;
            C8826qa.m41136vf("RenderTimeoutControl", "successCount: " + i + "failCount: " + i2 + " errorRate: " + f);
            if (z) {
                fM52439zi = C9390c.m44357a().m52417wq();
            } else {
                fM52439zi = C9390c.m44357a().m52439zi();
            }
            if (f >= fM52439zi) {
                iM52296in += C9390c.m44357a().m52296in();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isH5", z);
            jSONObject.put("bytebenchScore", d);
            jSONObject.put(TLogEventConst.PARAM_UPLOAD_SUCCESS_COUNT, i);
            jSONObject.put("failCount", i2);
            jSONObject.put("errorRate", f);
            jSONObject.put("result", iM52296in);
            C10944h.m53426vf().m53497y(jSONObject);
        } catch (NumberFormatException e3) {
            e = e3;
            C8826qa.m41139vf(e);
        } catch (JSONException e4) {
            e = e4;
            C8826qa.m41139vf(e);
        }
        return iM52296in;
    }

    @NonNull
    public String toString() {
        if (this.f33552vf == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, vf> entry : this.f33552vf.entrySet()) {
            vf value = entry.getValue();
            JSONArray jSONArray = new JSONArray();
            if (value != null) {
                jSONArray.put(value.m34567vf());
                jSONArray.put(value.m34566a());
                try {
                    jSONObject.put(entry.getKey(), jSONArray);
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: vf */
    public static C7834ot m34562vf(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C7834ot c7834ot = new C7834ot(str2);
        try {
            JSONObject jSONObject = new JSONObject(str);
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() == 2) {
                    map.put(next, new vf(jSONArrayOptJSONArray.optInt(0), jSONArrayOptJSONArray.optInt(1)));
                }
            }
            c7834ot.m34565vf(map);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return c7834ot;
    }

    /* JADX INFO: renamed from: com.byazt.fm.ot$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 29, 1102})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public int f33553a;

        /* JADX INFO: renamed from: vf */
        public int f33554vf;

        public vf(int i, int i2) {
            this.f33554vf = i;
            this.f33553a = i2;
        }

        public vf() {
        }

        /* JADX INFO: renamed from: vf */
        public int m34567vf() {
            return this.f33554vf;
        }

        /* JADX INFO: renamed from: a */
        public int m34566a() {
            return this.f33553a;
        }
    }
}
