package com.huawei.hms.framework.network.grs.p851c.p853b;

import android.content.Context;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.p850b.C12571b;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.c.b.c */
/* JADX INFO: loaded from: classes5.dex */
public class C12582c {

    /* JADX INFO: renamed from: a */
    private GrsBaseInfo f53174a;

    /* JADX INFO: renamed from: b */
    private Context f53175b;

    /* JADX INFO: renamed from: c */
    private Set<String> f53176c = new HashSet();

    public C12582c(GrsBaseInfo grsBaseInfo, Context context) {
        this.f53174a = grsBaseInfo;
        this.f53175b = context;
    }

    /* JADX INFO: renamed from: e */
    private String m56543e() {
        Set<String> setM56526b = C12571b.m56519a(this.f53175b.getPackageName(), this.f53174a).m56526b();
        if (setM56526b.isEmpty()) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = setM56526b.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            jSONObject.put("services", jSONArray);
            Logger.m56458i("GrsRequestInfo", "post service list is:%s", jSONObject.toString());
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: f */
    private String m56544f() {
        Logger.m56459v("GrsRequestInfo", "getGeoipService enter");
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = this.f53176c.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            jSONObject.put("services", jSONArray);
            Logger.m56460v("GrsRequestInfo", "post query service list is:%s", jSONObject.toString());
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public Context m56545a() {
        return this.f53175b;
    }

    /* JADX INFO: renamed from: a */
    public void m56546a(String str) {
        this.f53176c.add(str);
    }

    /* JADX INFO: renamed from: b */
    public GrsBaseInfo m56547b() {
        return this.f53174a;
    }

    /* JADX INFO: renamed from: c */
    public String m56548c() {
        return this.f53176c.size() == 0 ? m56543e() : m56544f();
    }

    /* JADX INFO: renamed from: d */
    public Set<String> m56549d() {
        return this.f53176c;
    }
}
