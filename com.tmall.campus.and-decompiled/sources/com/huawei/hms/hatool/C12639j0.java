package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.hatool.j0 */
/* JADX INFO: loaded from: classes5.dex */
public class C12639j0 implements InterfaceRunnableC12648m0 {

    /* JADX INFO: renamed from: a */
    public Context f53326a = AbstractC12614b.m56702f();

    /* JADX INFO: renamed from: b */
    public String f53327b;

    /* JADX INFO: renamed from: c */
    public JSONObject f53328c;

    /* JADX INFO: renamed from: d */
    public String f53329d;

    /* JADX INFO: renamed from: e */
    public String f53330e;

    /* JADX INFO: renamed from: f */
    public String f53331f;

    /* JADX INFO: renamed from: g */
    public String f53332g;

    /* JADX INFO: renamed from: h */
    public Boolean f53333h;

    public C12639j0(String str, JSONObject jSONObject, String str2, String str3, long j) {
        this.f53327b = str;
        this.f53328c = jSONObject;
        this.f53329d = str2;
        this.f53330e = str3;
        this.f53331f = String.valueOf(j);
        if (AbstractC12611a.m56684i(str2, "oper")) {
            C12627f0 c12627f0M56767a = C12624e0.m56764a().m56767a(str2, j);
            this.f53332g = c12627f0M56767a.m56784a();
            this.f53333h = Boolean.valueOf(c12627f0M56767a.m56786b());
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray jSONArray;
        C12672y.m57055c("hmsSdk", "Begin to run EventRecordTask...");
        int iM56701e = AbstractC12614b.m56701e();
        int iM56724k = AbstractC12617c.m56724k(this.f53329d, this.f53330e);
        if (C12655p0.m56960a(this.f53326a, "stat_v2_1", iM56701e * 1048576)) {
            C12672y.m57055c("hmsSdk", "stat sp file reach max limited size, discard new event");
            C12633h0.m56816a().m56821a("", "alltype");
            return;
        }
        C12656q c12656q = new C12656q();
        c12656q.m56965b(this.f53327b);
        c12656q.m56962a(this.f53328c.toString());
        c12656q.m56969d(this.f53330e);
        c12656q.m56967c(this.f53331f);
        c12656q.m56971f(this.f53332g);
        Boolean bool = this.f53333h;
        c12656q.m56970e(bool == null ? null : String.valueOf(bool));
        try {
            JSONObject jSONObjectM56968d = c12656q.m56968d();
            String strM56992a = AbstractC12661s0.m56992a(this.f53329d, this.f53330e);
            String strM56800a = C12630g0.m56800a(this.f53326a, "stat_v2_1", strM56992a, "");
            try {
                jSONArray = !TextUtils.isEmpty(strM56800a) ? new JSONArray(strM56800a) : new JSONArray();
            } catch (JSONException unused) {
                C12672y.m57057d("hmsSdk", "Cached data corrupted: stat_v2_1");
                jSONArray = new JSONArray();
            }
            jSONArray.put(jSONObjectM56968d);
            C12630g0.m56805b(this.f53326a, "stat_v2_1", strM56992a, jSONArray.toString());
            if (jSONArray.toString().length() > iM56724k * 1024) {
                C12633h0.m56816a().m56821a(this.f53329d, this.f53330e);
            }
        } catch (JSONException unused2) {
            C12672y.m57059e("hmsSdk", "eventRecord toJson error! The record failed.");
        }
    }
}
