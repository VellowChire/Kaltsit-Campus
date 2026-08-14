package com.byazt.p303cj;

import android.annotation.SuppressLint;
import android.content.Context;
import com.byazt.p600qa.C9551i;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cj.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 759, 3})
public class C7371ju extends AbstractC7377t {

    /* JADX INFO: renamed from: i */
    public final Context f31070i;

    public C7371ju(Context context) {
        super(true, true);
        this.f31070i = context;
    }

    @Override // com.byazt.p303cj.AbstractC7377t
    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: vf */
    public boolean mo31043vf(JSONObject jSONObject) throws JSONException {
        C7367g.m31050vf(jSONObject, "access", C9551i.m45791vf(this.f31070i));
        return true;
    }
}
