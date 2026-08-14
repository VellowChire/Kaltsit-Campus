package com.byazt.p604qe;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qe.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 750, 16})
public class C9573vf {

    /* JADX INFO: renamed from: a */
    public String f42955a;

    /* JADX INFO: renamed from: dt */
    public long f42956dt;

    /* JADX INFO: renamed from: i */
    public long f42957i;

    /* JADX INFO: renamed from: t */
    public String f42958t;

    /* JADX INFO: renamed from: vf */
    public long f42959vf;

    public C9573vf(JSONObject jSONObject) {
        this.f42959vf = jSONObject.optLong(InnoMain.INNO_KEY_CID);
        this.f42955a = jSONObject.optString("url");
        this.f42958t = jSONObject.optString("file_hash");
        this.f42956dt = jSONObject.optLong("effective_time");
        this.f42957i = jSONObject.optLong("expiration_time");
    }

    /* JADX INFO: renamed from: vf */
    public String m45917vf() {
        return this.f42955a;
    }

    /* JADX INFO: renamed from: a */
    public String m45911a() {
        return this.f42958t;
    }

    /* JADX INFO: renamed from: t */
    public long m45915t() {
        return this.f42956dt;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m45913dt() {
        return System.currentTimeMillis() >= this.f42957i;
    }

    /* JADX INFO: renamed from: vf */
    public long m45916vf(String str) {
        File file = new File(str, this.f42958t);
        if (file.exists()) {
            return file.lastModified();
        }
        return System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: i */
    public JSONObject m45914i() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(InnoMain.INNO_KEY_CID, this.f42959vf);
            jSONObject.put("url", this.f42955a);
            jSONObject.put("file_hash", this.f42958t);
            jSONObject.put("effective_time", this.f42956dt);
            jSONObject.put("expiration_time", this.f42957i);
        } catch (Exception e) {
            C8826qa.m41121a("BrandVideo", e.getMessage());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public boolean m45912a(String str) {
        File file = new File(str, this.f42958t);
        if (!file.exists()) {
            return false;
        }
        try {
            return file.delete();
        } catch (Exception unused) {
            return false;
        }
    }
}
