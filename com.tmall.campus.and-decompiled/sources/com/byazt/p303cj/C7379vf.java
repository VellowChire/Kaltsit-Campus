package com.byazt.p303cj;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p600qa.C9549fo;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cj.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 759, 16})
public class C7379vf extends AbstractC7377t {

    /* JADX INFO: renamed from: i */
    public final Context f31086i;

    /* JADX INFO: renamed from: w */
    public final C7381y f31087w;

    public C7379vf(Context context, C7381y c7381y) {
        super(true, false);
        this.f31086i = context;
        this.f31087w = c7381y;
    }

    @Override // com.byazt.p303cj.AbstractC7377t
    /* JADX INFO: renamed from: vf */
    public boolean mo31043vf(JSONObject jSONObject) throws JSONException, SecurityException {
        if (!TextUtils.isEmpty(this.f31087w.m31119xj())) {
            jSONObject.put("ab_client", this.f31087w.m31119xj());
        }
        if (!TextUtils.isEmpty(this.f31087w.m31113tn())) {
            if (C9549fo.f42876a) {
                C9549fo.m45787vf("init config has abversion:" + this.f31087w.m31113tn(), null);
            }
            jSONObject.put("ab_version", this.f31087w.m31113tn());
        }
        if (!TextUtils.isEmpty(this.f31087w.m31085fj())) {
            jSONObject.put("ab_group", this.f31087w.m31085fj());
        }
        if (TextUtils.isEmpty(this.f31087w.m31104po())) {
            return true;
        }
        jSONObject.put("ab_feature", this.f31087w.m31104po());
        return true;
    }
}
