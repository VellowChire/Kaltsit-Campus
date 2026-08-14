package com.byazt.p429ia;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ia.lg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 888, 68})
public final class C8223lg {

    /* JADX INFO: renamed from: vf */
    public final Map<String, Object> f35902vf = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public static C8223lg m37315vf() {
        return new C8223lg();
    }

    private C8223lg() {
    }

    /* JADX INFO: renamed from: vf */
    public C8223lg m37317vf(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            this.f35902vf.put(str, obj);
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m37316a() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : this.f35902vf.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }
}
