package com.byazt.p271az;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.yq */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 737})
public class C7127yq {

    /* JADX INFO: renamed from: a */
    public String f29783a;

    /* JADX INFO: renamed from: dt */
    public String f29784dt;

    /* JADX INFO: renamed from: i */
    public String f29785i;

    /* JADX INFO: renamed from: t */
    public String f29786t;

    /* JADX INFO: renamed from: vf */
    public int f29787vf;

    /* JADX INFO: renamed from: w */
    public ArrayList<C7117vc> f29788w;

    public C7127yq(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        this.f29787vf = 0;
        this.f29786t = "再看一个获取";
        this.f29784dt = "更多奖励";
        this.f29788w = new ArrayList<>();
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("play_again")) == null) {
            return;
        }
        this.f29787vf = jSONObjectOptJSONObject.optInt("again_type", 0);
        this.f29786t = jSONObjectOptJSONObject.optString("entrance_prefix", "再看一个获取");
        this.f29784dt = jSONObjectOptJSONObject.optString("entrance_suffix", "更多奖励");
        this.f29783a = jSONObjectOptJSONObject.optString("pre_sessions");
        this.f29785i = jSONObjectOptJSONObject.optString("play_again_rit");
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("again_dialog_config");
        if (jSONArrayOptJSONArray != null) {
            this.f29788w = new ArrayList<>();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null) {
                    this.f29788w.add(new C7117vc(jSONObjectOptJSONObject2));
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m29116vf(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("again_type", this.f29787vf);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        try {
            jSONObject2.put("entrance_prefix", this.f29786t);
        } catch (JSONException e2) {
            C8826qa.m41139vf(e2);
        }
        try {
            jSONObject2.put("entrance_suffix", this.f29784dt);
        } catch (JSONException e3) {
            C8826qa.m41139vf(e3);
        }
        try {
            jSONObject2.put("pre_sessions", this.f29783a);
        } catch (JSONException e4) {
            C8826qa.m41139vf(e4);
        }
        try {
            jSONObject2.put("play_again_rit", this.f29785i);
        } catch (JSONException e5) {
            C8826qa.m41139vf(e5);
        }
        try {
            JSONArray jSONArray = new JSONArray();
            ArrayList<C7117vc> arrayList = this.f29788w;
            if (arrayList != null && arrayList.size() != 0) {
                Iterator<C7117vc> it = this.f29788w.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().m28911vf());
                }
            }
            jSONObject2.put("again_dialog_config", jSONArray);
            try {
                jSONObject.put("play_again", jSONObject2);
            } catch (JSONException e6) {
                C8826qa.m41139vf(e6);
            }
        } catch (JSONException e7) {
            throw new RuntimeException(e7);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m29114vf(C7088k c7088k) {
        C7127yq c7127yqM29115w = m29115w(c7088k);
        if (c7127yqM29115w == null || C7086jr.m28091vf(c7088k)) {
            return false;
        }
        int i = c7127yqM29115w.f29787vf;
        return (i == 1 || i == 2 || i == 3) && !TextUtils.isEmpty(c7127yqM29115w.f29783a);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m29108a(C7088k c7088k) {
        C7127yq c7127yqM29115w = m29115w(c7088k);
        if (c7127yqM29115w == null) {
            return false;
        }
        int i = c7127yqM29115w.f29787vf;
        return (i == 1 || i == 3) && m29114vf(c7088k);
    }

    /* JADX INFO: renamed from: t */
    public static String m29111t(C7088k c7088k) {
        C7127yq c7127yqM29115w = m29115w(c7088k);
        if (c7127yqM29115w == null) {
            return null;
        }
        return c7127yqM29115w.f29783a;
    }

    /* JADX INFO: renamed from: dt */
    public static String m29109dt(C7088k c7088k) {
        C7127yq c7127yqM29115w = m29115w(c7088k);
        if (c7127yqM29115w == null) {
            return null;
        }
        return c7127yqM29115w.f29785i;
    }

    /* JADX INFO: renamed from: vf */
    public static String m29113vf(String str) {
        return str + "again";
    }

    /* JADX INFO: renamed from: a */
    public static String m29107a(String str) {
        return str + "custom_again";
    }

    /* JADX INFO: renamed from: vf */
    public static String m29112vf(C7088k c7088k, String str, String str2) {
        C7127yq c7127yqM29115w = m29115w(c7088k);
        if (c7127yqM29115w == null) {
            if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                return "再看一个获取" + str2 + str;
            }
            return "再看一个获取更多奖励";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(TextUtils.isEmpty(c7127yqM29115w.f29786t) ? "再看一个获取" : c7127yqM29115w.f29786t);
        if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
            sb.append(str2);
            sb.append(str);
        } else {
            sb.append(TextUtils.isEmpty(c7127yqM29115w.f29784dt) ? "更多奖励" : c7127yqM29115w.f29784dt);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: i */
    public static ArrayList<C7117vc> m29110i(C7088k c7088k) {
        C7127yq c7127yqM29115w = m29115w(c7088k);
        if (c7127yqM29115w != null) {
            return c7127yqM29115w.f29788w;
        }
        return new ArrayList<>();
    }

    /* JADX INFO: renamed from: w */
    private static C7127yq m29115w(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        return c7088k.m28216gd();
    }
}
