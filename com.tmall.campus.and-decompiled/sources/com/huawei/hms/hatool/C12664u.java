package com.huawei.hms.hatool;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.hatool.u */
/* JADX INFO: loaded from: classes5.dex */
public class C12664u {

    /* JADX INFO: renamed from: a */
    public String f53419a;

    /* JADX INFO: renamed from: b */
    public String f53420b;

    /* JADX INFO: renamed from: c */
    public String f53421c;

    /* JADX INFO: renamed from: d */
    public List<C12656q> f53422d;

    /* JADX INFO: renamed from: e */
    public String f53423e;

    public C12664u(String str, String str2, String str3, List<C12656q> list, String str4) {
        this.f53419a = str;
        this.f53420b = str2;
        this.f53421c = str3;
        this.f53422d = list;
        this.f53423e = str4;
    }

    /* JADX INFO: renamed from: a */
    public final String m57001a(String str, String str2) {
        String str3;
        String strM56719f = AbstractC12617c.m56719f(str, str2);
        if (TextUtils.isEmpty(strM56719f)) {
            C12672y.m57050a("hmsSdk", "No report address,TAG : %s,TYPE: %s ", str, str2);
            return "";
        }
        if ("oper".equals(str2)) {
            str3 = "{url}/common/hmshioperqrt";
        } else if ("maint".equals(str2)) {
            str3 = "{url}/common/hmshimaintqrt";
        } else {
            if (!"diffprivacy".equals(str2)) {
                return "";
            }
            str3 = "{url}/common/common2";
        }
        return str3.replace("{url}", strM56719f);
    }

    /* JADX INFO: renamed from: a */
    public void m57002a() {
        InterfaceRunnableC12648m0 c12645l0;
        C12651n0 c12651n0M56942b;
        String str;
        String strM57001a = m57001a(this.f53419a, this.f53420b);
        if (!TextUtils.isEmpty(strM57001a) || "preins".equals(this.f53420b)) {
            if (!"_hms_config_tag".equals(this.f53419a) && !"_openness_config_tag".equals(this.f53419a)) {
                m57004b();
            }
            C12658r c12658rM57006d = m57006d();
            if (c12658rM57006d != null) {
                byte[] bArrM57003a = m57003a(c12658rM57006d);
                if (bArrM57003a.length == 0) {
                    str = "request body is empty";
                } else {
                    c12645l0 = new C12636i0(bArrM57003a, strM57001a, this.f53419a, this.f53420b, this.f53423e, this.f53422d);
                    c12651n0M56942b = C12651n0.m56941a();
                }
            } else {
                c12645l0 = new C12645l0(this.f53422d, this.f53419a, this.f53423e, this.f53420b);
                c12651n0M56942b = C12651n0.m56942b();
            }
            c12651n0M56942b.m56943a(c12645l0);
            return;
        }
        str = "collectUrl is empty";
        C12672y.m57059e("hmsSdk", str);
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m57003a(C12658r c12658r) {
        String str;
        try {
            JSONObject jSONObjectMo56739a = c12658r.mo56739a();
            if (jSONObjectMo56739a != null) {
                return C12659r0.m56988a(jSONObjectMo56739a.toString().getBytes("UTF-8"));
            }
            C12672y.m57059e("hmsSdk", "uploadEvents is null");
            return new byte[0];
        } catch (UnsupportedEncodingException unused) {
            str = "sendData(): getBytes - Unsupported coding format!!";
            C12672y.m57059e("hmsSdk", str);
            return new byte[0];
        } catch (JSONException unused2) {
            str = "uploadEvents to json error";
            C12672y.m57059e("hmsSdk", str);
            return new byte[0];
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m57004b() {
        if (C12655p0.m56960a(AbstractC12614b.m56702f(), "backup_event", 5242880)) {
            C12672y.m57057d("hmsSdk", "backup file reach max limited size, discard new event ");
            return;
        }
        JSONArray jSONArrayM57005c = m57005c();
        String strM56993a = AbstractC12661s0.m56993a(this.f53419a, this.f53420b, this.f53423e);
        C12672y.m57055c("hmsSdk", "Update data cached into backup,spKey: " + strM56993a);
        C12630g0.m56805b(AbstractC12614b.m56702f(), "backup_event", strM56993a, jSONArrayM57005c.toString());
    }

    /* JADX INFO: renamed from: c */
    public final JSONArray m57005c() {
        JSONArray jSONArray = new JSONArray();
        Iterator<C12656q> it = this.f53422d.iterator();
        while (it.hasNext()) {
            try {
                jSONArray.put(it.next().m56968d());
            } catch (JSONException unused) {
                C12672y.m57055c("hmsSdk", "handleEvents: json error,Abandon this data");
            }
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: d */
    public final C12658r m57006d() {
        return C12616b1.m56711a(this.f53422d, this.f53419a, this.f53420b, this.f53423e, this.f53421c);
    }
}
