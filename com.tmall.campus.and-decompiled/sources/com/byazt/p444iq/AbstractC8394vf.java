package com.byazt.p444iq;

import android.content.Context;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p735wa.C10399vf;
import com.byazt.p775xr.C10823vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.iq.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 776, 16})
public abstract class AbstractC8394vf {

    /* JADX INFO: renamed from: dt */
    public JSONObject f36953dt;

    /* JADX INFO: renamed from: vf */
    public Context f36955vf;

    /* JADX INFO: renamed from: t */
    public String f36954t = "";

    /* JADX INFO: renamed from: a */
    public final C10399vf f36952a = new C10399vf();

    /* JADX INFO: renamed from: a */
    public abstract String mo38440a();

    /* JADX INFO: renamed from: t */
    public abstract String mo38441t();

    public AbstractC8394vf(Context context, JSONObject jSONObject) {
        this.f36955vf = context;
        this.f36953dt = jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public C10399vf m38442vf() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strMo38440a = mo38440a();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            this.f36952a.m50798a(strMo38440a);
            this.f36952a.m50804vf(mo38441t());
            this.f36952a.m50803vf(jCurrentTimeMillis2 - jCurrentTimeMillis);
            this.f36952a.m50800t(m38439dt());
            this.f36952a.m50799t();
            if (this.f36953dt.has("index")) {
                this.f36952a.m50802vf(this.f36953dt.optInt("index"));
            }
            return this.f36952a;
        } catch (Exception e) {
            C10823vf.m52887a("__kite" + mo38441t() + " doLoad# error " + e.getMessage());
            return this.f36952a;
        }
    }

    /* JADX INFO: renamed from: dt */
    private String m38439dt() {
        return this.f36954t;
    }
}
