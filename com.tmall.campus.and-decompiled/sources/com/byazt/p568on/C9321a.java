package com.byazt.p568on;

import android.text.TextUtils;
import com.byazt.p649se.C9907w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.on.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1708, 63})
public class C9321a {

    /* JADX INFO: renamed from: a */
    public final List<C9907w> f41297a = new ArrayList();

    /* JADX INFO: renamed from: dt */
    public final boolean f41298dt;

    /* JADX INFO: renamed from: i */
    public final String f41299i;

    /* JADX INFO: renamed from: mj */
    public String f41300mj;

    /* JADX INFO: renamed from: t */
    public String f41301t;

    /* JADX INFO: renamed from: vf */
    public final int f41302vf;

    /* JADX INFO: renamed from: w */
    public final String f41303w;

    /* JADX INFO: renamed from: y */
    public boolean f41304y;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C9321a(JSONObject jSONObject, C9322t c9322t) {
        boolean z = false;
        this.f41302vf = jSONObject.optInt("dislike_control", 0);
        this.f41298dt = jSONObject.optBoolean("close_on_dislike", false);
        String id = c9322t != null ? c9322t.getId() : "";
        this.f41304y = c9322t != null ? c9322t.isNewUi() : false;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("filter_words");
        if (jSONArrayOptJSONArray != null) {
            boolean zEquals = false;
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                C9322t fromJson = C9322t.parseFromJson(jSONArrayOptJSONArray.optJSONObject(i));
                fromJson.setNewUi(this.f41304y);
                if (this.f41304y) {
                    String id2 = fromJson.getId();
                    if (!"8:1".equals(id2) && !"99:1".equals(id2)) {
                        if (fromJson.isValid()) {
                            this.f41297a.add(fromJson);
                            if (!zEquals) {
                                zEquals = TextUtils.equals(fromJson.getId(), id);
                            }
                        }
                    }
                }
            }
            z = zEquals;
        }
        if (c9322t != null && !z) {
            this.f41297a.add(c9322t);
        }
        this.f41299i = jSONObject.optString(MediationConstant.EXTRA_ADID);
        this.f41303w = jSONObject.optString("ext");
    }

    /* JADX INFO: renamed from: vf */
    public void m44046vf(JSONObject jSONObject) throws JSONException {
        jSONObject.put("dislike_control", this.f41302vf);
        jSONObject.put("filter_words", m44042mj());
        jSONObject.put("close_on_dislike", m44040g());
    }

    /* JADX INFO: renamed from: vf */
    public List<C9907w> m44044vf() {
        return this.f41297a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m44038a() {
        return this.f41304y;
    }

    /* JADX INFO: renamed from: vf */
    public void m44045vf(String str) {
        this.f41301t = str;
    }

    /* JADX INFO: renamed from: t */
    public String m44043t() {
        return this.f41301t;
    }

    /* JADX INFO: renamed from: dt */
    public String m44039dt() {
        return this.f41299i;
    }

    /* JADX INFO: renamed from: i */
    public String m44041i() {
        return this.f41303w;
    }

    /* JADX INFO: renamed from: w */
    public boolean m44047w() {
        return this.f41302vf == 1;
    }

    /* JADX INFO: renamed from: mj */
    public JSONArray m44042mj() {
        JSONObject json;
        JSONArray jSONArray = new JSONArray();
        List<C9907w> list = this.f41297a;
        if (list != null) {
            for (C9907w c9907w : list) {
                if ((c9907w instanceof C9322t) && (json = ((C9322t) c9907w).toJson()) != null) {
                    jSONArray.put(json);
                }
            }
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: a */
    public void m44037a(String str) {
        this.f41300mj = str;
    }

    /* JADX INFO: renamed from: y */
    public String m44048y() {
        return this.f41300mj;
    }

    /* JADX INFO: renamed from: g */
    public boolean m44040g() {
        return this.f41298dt;
    }
}
