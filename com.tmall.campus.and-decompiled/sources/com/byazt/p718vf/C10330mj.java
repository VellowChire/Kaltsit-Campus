package com.byazt.p718vf;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.vf.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 16, 120})
public class C10330mj {

    /* JADX INFO: renamed from: a */
    public final String f46934a;

    /* JADX INFO: renamed from: dt */
    public final String f46935dt;

    /* JADX INFO: renamed from: i */
    public String f46936i;

    /* JADX INFO: renamed from: t */
    public final JSONObject f46937t;

    /* JADX INFO: renamed from: vf */
    public final Map<String, List<String>> f46938vf;

    /* JADX INFO: renamed from: w */
    public String f46939w;

    public C10330mj(String str, String str2, Map<String, List<String>> map, JSONObject jSONObject) {
        this.f46934a = str;
        this.f46935dt = str2;
        this.f46938vf = map;
        this.f46937t = jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public void m50465vf(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        List<String> list = this.f46938vf.get(str);
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str2);
            this.f46938vf.put(str, arrayList);
            return;
        }
        list.add(str2);
    }

    /* JADX INFO: renamed from: vf */
    public Map<String, List<String>> m50463vf() {
        return this.f46938vf;
    }

    /* JADX INFO: renamed from: a */
    public String m50459a() {
        return this.f46934a;
    }

    /* JADX INFO: renamed from: vf */
    public void m50464vf(String str) {
        this.f46936i = str;
    }

    /* JADX INFO: renamed from: a */
    public void m50460a(String str) {
        this.f46939w = str;
    }

    /* JADX INFO: renamed from: t */
    public String m50462t() {
        try {
            String strOptString = this.f46937t.optString("expandParams");
            String str = "apppackage=" + this.f46936i + "|appsign=" + this.f46939w;
            if (!TextUtils.isEmpty(strOptString)) {
                str = strOptString + "|" + str;
            }
            this.f46937t.put("expandParams", str);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        JSONObject jSONObject = this.f46937t;
        return jSONObject == null ? "" : jSONObject.toString();
    }

    /* JADX INFO: renamed from: dt */
    public String m50461dt() {
        return this.f46935dt;
    }
}
