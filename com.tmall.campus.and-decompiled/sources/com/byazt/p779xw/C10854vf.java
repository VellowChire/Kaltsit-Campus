package com.byazt.p779xw;

import android.content.Context;
import android.text.TextUtils;
import com.byakv.p250z.TTEncryptUtils;
import com.byazt.p444iq.AbstractC8394vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p775xr.C10823vf;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.byazt.xw.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1992, 16})
public class C10854vf extends AbstractC8394vf {
    public C10854vf(Context context, JSONObject jSONObject) {
        super(context, jSONObject);
    }

    @Override // com.byazt.p444iq.AbstractC8394vf
    /* JADX INFO: renamed from: a */
    public String mo38440a() {
        JSONArray jSONArrayOptJSONArray = this.f36953dt.optJSONArray(FileProvider.ATTR_PATH);
        if (jSONArrayOptJSONArray == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            try {
                String string = jSONArrayOptJSONArray.getString(i);
                jSONObject.put(string, m53006vf(string));
            } catch (Exception e) {
                if (e.getCause() != null) {
                    this.f36954t = e.getCause().getMessage();
                } else {
                    this.f36954t = e.getMessage();
                }
            }
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: vf */
    public String m53006vf(String str) {
        try {
            String dA0Result = TTEncryptUtils.getDA0Result(str);
            if (C10823vf.m52889a()) {
                C10823vf.m52894vf("__kite", "p：" + str + " r:" + dA0Result);
            }
            return !TextUtils.isEmpty(dA0Result) ? dA0Result : "";
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.byazt.p444iq.AbstractC8394vf
    /* JADX INFO: renamed from: t */
    public String mo38441t() {
        return "d_a0";
    }
}
