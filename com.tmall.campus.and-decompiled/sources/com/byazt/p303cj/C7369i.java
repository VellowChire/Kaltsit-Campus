package com.byazt.p303cj;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p659sp.C9973mj;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cj.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 759, 73})
public final class C7369i extends AbstractC7377t {

    /* JADX INFO: renamed from: i */
    public final C7381y f31068i;

    public C7369i(Context context, C7381y c7381y) {
        super(true, false);
        this.f31068i = c7381y;
    }

    @Override // com.byazt.p303cj.AbstractC7377t
    /* JADX INFO: renamed from: vf */
    public boolean mo31043vf(JSONObject jSONObject) throws JSONException, SecurityException {
        String strM48126vf = C9973mj.m48126vf(this.f31068i.m31090i());
        if (TextUtils.isEmpty(strM48126vf)) {
            return false;
        }
        jSONObject.put("cdid", strM48126vf);
        return true;
    }
}
