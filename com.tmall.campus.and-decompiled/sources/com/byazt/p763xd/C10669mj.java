package com.byazt.p763xd;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p399gv.C8071mj;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xd.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 305, 120})
public class C10669mj {

    /* JADX INFO: renamed from: vf */
    public boolean f48638vf = false;

    /* JADX INFO: renamed from: a */
    public boolean f48634a = false;

    /* JADX INFO: renamed from: t */
    public boolean f48637t = false;

    /* JADX INFO: renamed from: dt */
    public boolean f48635dt = false;

    /* JADX INFO: renamed from: i */
    public boolean f48636i = false;

    /* JADX INFO: renamed from: vf */
    public static C10669mj m52127vf(String str) {
        C10669mj c10669mj = new C10669mj();
        if (TextUtils.isEmpty(str)) {
            C8071mj.m36178vf().delete();
            return c10669mj;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            c10669mj.f48638vf = jSONObject.optBoolean("use_csj_main", false);
            c10669mj.f48634a = jSONObject.optBoolean("use_layze_layout", false);
            c10669mj.f48637t = jSONObject.optBoolean("create_ad_in_io", false);
            c10669mj.f48635dt = jSONObject.optBoolean("opt_panel_view", false);
            boolean zOptBoolean = jSONObject.optBoolean("so_lock", false);
            c10669mj.f48636i = zOptBoolean;
            if (zOptBoolean) {
                C8071mj.m36178vf().mkdirs();
            } else {
                C8071mj.m36178vf().delete();
            }
        } catch (Throwable unused) {
        }
        return c10669mj;
    }

    @NonNull
    public String toString() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("use_csj_main", this.f48638vf);
            jSONObject.put("use_layze_layout", this.f48634a);
            jSONObject.put("create_ad_in_io", this.f48637t);
            jSONObject.put("opt_panel_view", this.f48635dt);
            jSONObject.put("so_lock", this.f48636i);
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }
}
