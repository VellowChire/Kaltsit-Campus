package com.byazt.p426hy;

import android.content.Context;
import com.byazt.p271az.AbstractC7087ju;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7114td;
import com.byazt.p491kv.C8723t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p821zr.C11178a;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hy.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 772, 16})
public class C8190vf {

    /* JADX INFO: renamed from: a */
    public JSONObject f35719a;

    /* JADX INFO: renamed from: dt */
    public final Context f35720dt = C9390c.getContext();

    /* JADX INFO: renamed from: i */
    public C7088k f35721i;

    /* JADX INFO: renamed from: t */
    public InterfaceC8188a f35722t;

    /* JADX INFO: renamed from: vf */
    public C11178a f35723vf;

    /* JADX INFO: renamed from: w */
    public AbstractC7087ju f35724w;

    public C8190vf(C7088k c7088k, AbstractC7087ju abstractC7087ju) {
        this.f35721i = c7088k;
        this.f35724w = abstractC7087ju;
    }

    /* JADX INFO: renamed from: vf */
    public void m37183vf(C11178a c11178a) {
        this.f35723vf = c11178a;
    }

    /* JADX INFO: renamed from: vf */
    public void m37182vf(InterfaceC8188a interfaceC8188a) {
        this.f35722t = interfaceC8188a;
    }

    /* JADX INFO: renamed from: vf */
    public C7088k m37179vf() {
        return this.f35721i;
    }

    public Context getContext() {
        return this.f35720dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m37180vf(C7088k c7088k) {
        if (this.f35723vf != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("style_category", String.valueOf(C7114td.m28836dt(c7088k)));
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
            this.f35723vf.m54857vf(jSONObject);
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m37177a() {
        JSONObject jSONObject = new JSONObject();
        if (!C7114td.m28840vf()) {
            return jSONObject;
        }
        try {
            C11178a c11178a = this.f35723vf;
            if (c11178a != null) {
                JSONObject jSONObjectM54856vf = c11178a.m54856vf();
                this.f35719a = jSONObjectM54856vf;
                return jSONObjectM54856vf;
            }
        } catch (Exception e) {
            C8826qa.m41121a("xeasy", e.getMessage());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public void m37184vf(boolean z, JSONObject jSONObject) {
        if (C7114td.m28840vf()) {
            C8826qa.m41136vf("xeasy", "er:".concat(String.valueOf(z)));
            C11178a c11178a = this.f35723vf;
            if (c11178a != null) {
                if (z) {
                    c11178a.m54854a(jSONObject);
                    return;
                }
                HashMap map = new HashMap();
                map.put("estimatedArea", this.f35719a);
                map.put("realArea", this.f35722t.getMaxRectJson());
                map.put("exceedAreaRate", Double.valueOf(this.f35722t.getExceedAreaRate()));
                map.put("widgetArea", this.f35722t.getActualRectJson());
                C8723t.m40419a(this.f35721i, this.f35724w, false, 100, new JSONObject((Map<?, ?>) map));
                this.f35723vf.m54855t(jSONObject);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public void m37178t() {
        if (C7114td.m28840vf()) {
            C8826qa.m41136vf("xeasy", "oc");
            C11178a c11178a = this.f35723vf;
            if (c11178a != null) {
                c11178a.m54853a();
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m37181vf(C7088k c7088k, float f, float f2, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("convert", 0);
            jSONObject.put("down_x", f);
            jSONObject.put("down_y", f2);
        } catch (Exception e) {
            C8826qa.m41136vf("xeasy", "e:" + e.getMessage());
        }
        C8723t.m40420a(c7088k, this.f35724w, false, jSONObject);
    }
}
