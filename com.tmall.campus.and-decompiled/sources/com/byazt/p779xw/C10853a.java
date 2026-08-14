package com.byazt.p779xw;

import android.content.Context;
import com.byakv.p250z.TTEncryptUtils;
import com.byazt.p444iq.AbstractC8394vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p775xr.C10823vf;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.byazt.xw.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1992, 63})
public class C10853a extends AbstractC8394vf {
    public C10853a(Context context, JSONObject jSONObject) {
        super(context, jSONObject);
    }

    @Override // com.byazt.p444iq.AbstractC8394vf
    /* JADX INFO: renamed from: a */
    public String mo38440a() {
        JSONArray jSONArrayOptJSONArray = this.f36953dt.optJSONArray(FileProvider.ATTR_PATH);
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return "";
        }
        int length = jSONArrayOptJSONArray.length();
        String[] strArr = new String[length];
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            try {
                strArr[i] = jSONArrayOptJSONArray.getString(i);
            } catch (JSONException e) {
                C10823vf.m52887a("__kite" + mo38441t() + "jsonArray parse error " + e.getMessage());
            }
        }
        if (C10823vf.m52889a()) {
            C10823vf.m52893vf("__kite" + mo38441t() + " plist size: " + length);
        }
        try {
            return m53005vf(strArr);
        } catch (Exception e2) {
            if (e2.getCause() != null) {
                this.f36954t = e2.getCause().getMessage();
            } else {
                this.f36954t = e2.getMessage();
            }
            return "";
        }
    }

    /* JADX INFO: renamed from: vf */
    public String m53005vf(String[] strArr) {
        try {
            int[] dI0Result = TTEncryptUtils.getDI0Result(strArr);
            if (dI0Result != null && dI0Result.length > 0) {
                JSONObject jSONObject = new JSONObject();
                for (int i = 0; i < dI0Result.length; i++) {
                    jSONObject.put(strArr[i], dI0Result[i]);
                }
                return jSONObject.toString();
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.byazt.p444iq.AbstractC8394vf
    /* JADX INFO: renamed from: t */
    public String mo38441t() {
        return "d_i0";
    }
}
