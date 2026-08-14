package com.byazt.p303cj;

import android.content.Context;
import com.byazt.p479kg.C8607vf;
import com.byazt.p659sp.C9973mj;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cj.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 759, 417})
public final class C7368h extends AbstractC7377t {

    /* JADX INFO: renamed from: i */
    public final Context f31066i;

    /* JADX INFO: renamed from: w */
    public final C7381y f31067w;

    public C7368h(Context context, C7381y c7381y) {
        super(true, false);
        this.f31066i = context;
        this.f31067w = c7381y;
    }

    @Override // com.byazt.p303cj.AbstractC7377t
    /* JADX INFO: renamed from: vf */
    public boolean mo31043vf(JSONObject jSONObject) throws JSONException, SecurityException {
        Map<String, String> mapM48128vf = C9973mj.m48128vf(this.f31066i, this.f31067w.m31090i());
        if (mapM48128vf == null) {
            return !C8607vf.f38159a;
        }
        jSONObject.put("oaid", new JSONObject((Map<?, ?>) mapM48128vf));
        return true;
    }
}
