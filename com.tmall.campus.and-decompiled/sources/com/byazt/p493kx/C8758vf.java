package com.byazt.p493kx;

import com.alibaba.fastjson.asm.Opcodes;
import com.byazt.p505ln.C8826qa;
import com.byazt.p533my.C9031ju;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kx.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, Opcodes.IAND, 16})
public class C8758vf {

    /* JADX INFO: renamed from: a */
    public long f38866a;

    /* JADX INFO: renamed from: dt */
    public String f38867dt;

    /* JADX INFO: renamed from: i */
    public String f38868i;

    /* JADX INFO: renamed from: mj */
    public String f38869mj;

    /* JADX INFO: renamed from: t */
    public long f38870t;

    /* JADX INFO: renamed from: vf */
    public long f38871vf;

    /* JADX INFO: renamed from: w */
    public String f38872w;

    /* JADX INFO: renamed from: y */
    public volatile long f38873y;

    public C8758vf() {
    }

    public C8758vf(long j, long j2, long j3, String str, String str2, String str3, String str4) {
        this.f38871vf = j;
        this.f38866a = j2;
        this.f38870t = j3;
        this.f38867dt = str;
        this.f38868i = str2;
        this.f38872w = str3;
        this.f38869mj = str4;
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m40705vf() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mDownloadId", this.f38871vf);
            jSONObject.put("mAdId", this.f38866a);
            jSONObject.put("mExtValue", this.f38870t);
            jSONObject.put("mPackageName", this.f38867dt);
            jSONObject.put("mAppName", this.f38868i);
            jSONObject.put("mLogExtra", this.f38872w);
            jSONObject.put("mFileName", this.f38869mj);
            jSONObject.put("mTimeStamp", this.f38873y);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public static C8758vf m40704vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C8758vf c8758vf = new C8758vf();
        try {
            c8758vf.f38871vf = C9031ju.m42407vf(jSONObject, "mDownloadId");
            c8758vf.f38866a = C9031ju.m42407vf(jSONObject, "mAdId");
            c8758vf.f38870t = C9031ju.m42407vf(jSONObject, "mExtValue");
            c8758vf.f38867dt = jSONObject.optString("mPackageName");
            c8758vf.f38868i = jSONObject.optString("mAppName");
            c8758vf.f38872w = jSONObject.optString("mLogExtra");
            c8758vf.f38869mj = jSONObject.optString("mFileName");
            c8758vf.f38873y = C9031ju.m42407vf(jSONObject, "mTimeStamp");
            return c8758vf;
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }
}
