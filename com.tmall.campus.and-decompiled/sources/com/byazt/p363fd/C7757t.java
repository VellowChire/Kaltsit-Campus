package com.byazt.p363fd;

import android.app.Activity;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4577b;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7117vc;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.tpb.AbstractC10133a;
import com.byazt.tpb.AbstractC10135fo;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fd.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1723, 15})
public class C7757t extends AbstractC7758vf {
    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: mj */
    public int mo34077mj() {
        return 1;
    }

    public C7757t(Activity activity, C7088k c7088k, C7117vc c7117vc) {
        super(activity, c7088k, c7117vc);
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: w */
    public boolean mo34078w() {
        return (TextUtils.isEmpty(this.f45825z) || TextUtils.isEmpty(this.f45820l)) ? false : true;
    }

    @Override // com.byazt.p363fd.AbstractC7758vf, com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: vf */
    public AbstractC10133a.vf mo34072vf(AbstractC10135fo abstractC10135fo) {
        return m49469t(abstractC10135fo);
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: vf */
    public String mo34073vf() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("reward_name", this.f45825z);
            jSONObject.put("reward_amount", this.f45820l);
            jSONObject.put(C4577b.a.f12017f, this.f33145vf);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject.toString();
    }
}
