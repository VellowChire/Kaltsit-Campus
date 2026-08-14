package com.byazt.p264aq;

import android.text.TextUtils;
import com.anythink.core.common.p119f.C4576a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.aq.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1840, 63})
public class C7035a {

    /* JADX INFO: renamed from: a */
    public JSONObject f28544a;

    /* JADX INFO: renamed from: dt */
    public String f28545dt;

    /* JADX INFO: renamed from: i */
    public String f28546i;

    /* JADX INFO: renamed from: mj */
    public int f28547mj;

    /* JADX INFO: renamed from: t */
    public int f28548t;

    /* JADX INFO: renamed from: vf */
    public List<Integer> f28549vf;

    /* JADX INFO: renamed from: w */
    public String f28550w;

    public C7035a(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("behavior_state");
        if (jSONArrayOptJSONArray != null) {
            this.f28549vf = new LinkedList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    this.f28549vf.add(Integer.valueOf(jSONArrayOptJSONArray.getInt(i)));
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rule_excs");
        if (jSONObjectOptJSONObject != null) {
            this.f28547mj = jSONObjectOptJSONObject.optInt("condition");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("perform");
            this.f28544a = jSONObjectOptJSONObject2;
            if (jSONObjectOptJSONObject2 != null) {
                this.f28548t = jSONObjectOptJSONObject2.optInt("condition");
                this.f28545dt = this.f28544a.optString("opt");
                this.f28546i = this.f28544a.optString(C4576a.a.f12003o);
                this.f28550w = this.f28544a.optString("rule_timestamp");
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public int m27062vf() {
        return this.f28548t;
    }

    /* JADX INFO: renamed from: a */
    public int m27056a() {
        return this.f28547mj;
    }

    /* JADX INFO: renamed from: t */
    public String m27060t() {
        return this.f28546i;
    }

    /* JADX INFO: renamed from: dt */
    public String m27057dt() {
        return this.f28550w;
    }

    /* JADX INFO: renamed from: i */
    public JSONObject m27058i() {
        return this.f28544a;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m27063vf(int i) {
        List<Integer> list = this.f28549vf;
        if (list != null) {
            return list.contains(Integer.valueOf(i));
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public String m27065w() {
        return this.f28545dt;
    }

    /* JADX INFO: renamed from: mj */
    public boolean m27059mj() {
        return "1".equals(this.f28545dt) || "2".equals(this.f28545dt) || "3".equals(this.f28545dt) || "4".equals(this.f28545dt) || "5".equals(this.f28545dt);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m27064vf(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = this.f28544a.optJSONObject("prime_rits");
        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(str)) == null) {
            return false;
        }
        return (jSONObjectOptJSONObject.optJSONObject("ssr") == null && jSONObjectOptJSONObject.optJSONObject("srr") == null) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public double m27061vf(String str, String str2) {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || (jSONObject = this.f28544a) == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("prime_rits")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(str2)) == null || (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("ssr")) == null) {
            return 0.0d;
        }
        return jSONObjectOptJSONObject3.optDouble(str, 0.0d);
    }

    /* JADX INFO: renamed from: a */
    public double m27055a(String str, String str2) {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || (jSONObject = this.f28544a) == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("prime_rits")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(str2)) == null || (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("srr")) == null) {
            return 0.0d;
        }
        return jSONObjectOptJSONObject3.optDouble(str, 0.0d);
    }
}
