package com.byazt.ohi;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.aze.C7131dt;
import com.byazt.aze.C7140qa;
import com.byazt.aze.C7144y;
import com.byazt.p505ln.C8826qa;
import com.byazt.p581pe.C9454y;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ohi.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 906, 16})
public class C9297vf {

    /* JADX INFO: renamed from: vf */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile C9297vf f41243vf;

    /* JADX INFO: renamed from: a */
    public volatile Context f41244a;

    /* JADX INFO: renamed from: vf */
    public static C9297vf m43929vf() {
        if (f41243vf == null) {
            f41243vf = new C9297vf(C9454y.m45119dt());
        }
        return f41243vf;
    }

    private C9297vf(@NonNull Context context) {
        this.f41244a = context;
    }

    @Nullable
    /* JADX INFO: renamed from: vf */
    public String m43932vf(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() > 0) {
            try {
                return C7131dt.m29137vf(C7144y.m29220vf(this.f41244a), C7144y.m29221vf(), C9293a.m43910vf(C9454y.m45125vf().m33119vf()), jSONObject, C9293a.m43911vf());
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m43930a(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        try {
            String strM43910vf = C9293a.m43910vf(C9454y.m45125vf().m33119vf());
            String strM29137vf = C7131dt.m29137vf(C7144y.m29220vf(this.f41244a), C7144y.m29218a(), strM43910vf, jSONObject, C9293a.m43902a());
            jSONObject.put("upload_scene", "direct");
            if (C9293a.m43907vf(strM43910vf, jSONObject.toString()).m43933vf()) {
                C7131dt.m29142vf(strM29137vf);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    public void m43931t(final JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        C7140qa.m29195vf(new Runnable() { // from class: com.byazt.ohi.vf.1
            @Override // java.lang.Runnable
            public void run() {
                String strM43910vf = C9293a.m43910vf(C9454y.m45125vf().m33119vf());
                try {
                    jSONObject.put("upload_scene", "direct");
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
                C9293a.m43907vf(strM43910vf, jSONObject.toString());
            }
        });
    }
}
