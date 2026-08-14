package com.smartdigimkt.p1300c;

import com.anythink.core.common.p119f.C4582g;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.c.q */
/* JADX INFO: loaded from: classes6.dex */
public final class C17579q {

    /* JADX INFO: renamed from: a */
    public final String f65216a;

    /* JADX INFO: renamed from: b */
    public final String f65217b;

    /* JADX INFO: renamed from: c */
    public final String f65218c;

    /* JADX INFO: renamed from: d */
    public final long f65219d;

    /* JADX INFO: renamed from: e */
    public final long f65220e;

    /* JADX INFO: renamed from: f */
    public final String f65221f;

    /* JADX INFO: renamed from: g */
    public final int f65222g;

    /* JADX INFO: renamed from: h */
    public final JSONObject f65223h;

    public C17579q(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                this.f65223h = jSONObject;
                this.f65222g = jSONObject.optInt("forbid", 1);
                String strOptString = jSONObject.optString("update_ver");
                this.f65216a = strOptString;
                try {
                    this.f65221f = strOptString.split("-")[0];
                } catch (Throwable unused) {
                    this.f65216a = "";
                }
                this.f65217b = jSONObject.optString("dl_url");
                this.f65218c = jSONObject.optString("md5");
                this.f65219d = jSONObject.optLong("update_ts");
                this.f65220e = jSONObject.optLong(C4582g.a.f12037D, 0L);
            } catch (Throwable unused2) {
            }
        }
    }

    public final String toString() {
        return "{pl_update_ver='" + this.f65216a + "', pl_url='" + this.f65217b + "', pl_md5='" + this.f65218c + "', pl_update_time=" + this.f65219d + ", pl_file_size=" + this.f65220e + ", pl_id=" + this.f65221f + ", pl_forbid=" + this.f65222g + DinamicTokenizer.TokenRBR;
    }
}
