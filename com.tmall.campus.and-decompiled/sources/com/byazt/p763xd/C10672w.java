package com.byazt.p763xd;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xd.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 305, 80})
public class C10672w {

    /* JADX INFO: renamed from: vf */
    public boolean f48675vf = false;

    /* JADX INFO: renamed from: a */
    public boolean f48674a = true;

    /* JADX INFO: renamed from: vf */
    public static C10672w m52169vf(String str) {
        C10672w c10672w = new C10672w();
        if (TextUtils.isEmpty(str)) {
            return c10672w;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            c10672w.f48675vf = jSONObject.optBoolean("encrypt", false);
            c10672w.f48674a = jSONObject.optBoolean("wait_io", true);
        } catch (Throwable unused) {
        }
        return c10672w;
    }

    @NonNull
    public String toString() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("encrypt", this.f48675vf);
            jSONObject.put("wait_io", this.f48674a);
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }
}
