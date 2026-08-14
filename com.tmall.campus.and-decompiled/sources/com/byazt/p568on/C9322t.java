package com.byazt.p568on;

import android.text.TextUtils;
import com.byazt.p649se.C9907w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.on.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1708, 15})
public class C9322t extends C9907w {

    /* JADX INFO: renamed from: a */
    public String f41305a;

    /* JADX INFO: renamed from: dt */
    public List<C9907w> f41306dt;

    /* JADX INFO: renamed from: i */
    public boolean f41307i;

    /* JADX INFO: renamed from: t */
    public boolean f41308t;

    /* JADX INFO: renamed from: vf */
    public String f41309vf;

    public C9322t(String str, String str2) {
        super(null);
        this.f41309vf = str;
        this.f41305a = str2;
    }

    public C9322t() {
        super(null);
    }

    @Override // com.byazt.p649se.C9907w
    public String getId() {
        return this.f41309vf;
    }

    public void setId(String str) {
        this.f41309vf = str;
    }

    @Override // com.byazt.p649se.C9907w
    public String getName() {
        return this.f41305a;
    }

    public void setName(String str) {
        this.f41305a = str;
    }

    @Override // com.byazt.p649se.C9907w
    public boolean getIsSelected() {
        return this.f41308t;
    }

    @Override // com.byazt.p649se.C9907w
    public void setIsSelected(boolean z) {
        this.f41308t = z;
    }

    @Override // com.byazt.p649se.C9907w
    public List<C9907w> getOptions() {
        return this.f41306dt;
    }

    public boolean isNewUi() {
        return this.f41307i;
    }

    public void setNewUi(boolean z) {
        this.f41307i = z;
    }

    @Override // com.byazt.p649se.C9907w
    public void addOption(C9907w c9907w) {
        if (c9907w == null) {
            return;
        }
        if (this.f41306dt == null) {
            this.f41306dt = new ArrayList();
        }
        this.f41306dt.add(c9907w);
    }

    @Override // com.byazt.p649se.C9907w
    public boolean isValid() {
        return (TextUtils.isEmpty(this.f41309vf) || TextUtils.isEmpty(this.f41305a)) ? false : true;
    }

    @Override // com.byazt.p649se.C9907w
    public boolean hasSecondOptions() {
        List<C9907w> list = this.f41306dt;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public static C9322t parseFromJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            C9322t c9322t = new C9322t();
            c9322t.setId(jSONObject.optString("id"));
            c9322t.setName(jSONObject.optString("name"));
            c9322t.setIsSelected(jSONObject.optBoolean("is_selected"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(WeexContainerFragment.KEY_OPTIONS);
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    C9322t fromJson = parseFromJson(jSONArrayOptJSONArray.optJSONObject(i));
                    if (fromJson != null && fromJson.isValid()) {
                        c9322t.addOption(fromJson);
                    }
                }
            }
            return c9322t;
        } catch (Throwable unused) {
            return null;
        }
    }

    public JSONObject toJson() {
        try {
            if (!isValid()) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", getId());
            jSONObject.put("name", getName());
            jSONObject.put("is_selected", getIsSelected());
            jSONObject.put("new_ui", this.f41307i);
            if (hasSecondOptions()) {
                JSONArray jSONArray = new JSONArray();
                for (C9907w c9907w : getOptions()) {
                    if (c9907w instanceof C9322t) {
                        jSONArray.put(((C9322t) c9907w).toJson());
                    }
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put(WeexContainerFragment.KEY_OPTIONS, jSONArray);
                }
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }
}
