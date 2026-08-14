package com.kwad.sdk.core.response.model;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.anythink.network.p221ks.KSATConst;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.InterfaceC14517h;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.p1100a.InterfaceC14539e;
import com.kwad.sdk.core.response.helper.C15137f;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15592br;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseResultData implements InterfaceC14555b, Serializable {
    private static final int CODE_RESULT_OK = 1;
    private static final long serialVersionUID = -8657363515914699792L;
    public String cookie;
    public String errorMsg;
    public String extra;
    public boolean hasAd;
    public long llsid;
    public int result;
    public String testErrorMsg;

    public boolean isDataEmpty() {
        return false;
    }

    public boolean notifyFailOnResultError() {
        return true;
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public void parseJson(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.llsid = jSONObject.optLong(KSATConst.KS_LLS_ID);
        this.result = jSONObject.optInt("result");
        this.hasAd = jSONObject.optBoolean("hasAd");
        this.errorMsg = jSONObject.optString(MediationConstant.KEY_ERROR_MSG);
        this.testErrorMsg = jSONObject.optString("testErrorMsg");
        String strOptString = jSONObject.optString("extra");
        if (!C15592br.isNullString(strOptString)) {
            this.extra = ((InterfaceC14539e) C14513d.m67002f(InterfaceC14539e.class)).getResponseData(strOptString);
        }
        InterfaceC14517h interfaceC14517h = (InterfaceC14517h) C14513d.m67002f(InterfaceC14517h.class);
        if (interfaceC14517h != null) {
            interfaceC14517h.mo63378av(jSONObject.optString("egid"));
            interfaceC14517h.mo63377F(jSONObject.optLong("gidExpireTimeMs"));
        }
        String strOptString2 = jSONObject.optString("cookie");
        this.cookie = strOptString2;
        if (TextUtils.isEmpty(strOptString2)) {
            return;
        }
        C15137f.m69196Nz().m69199fn(this.cookie);
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public JSONObject toJson() {
        return baseToJson();
    }

    public JSONObject baseToJson() {
        JSONObject jSONObject = new JSONObject();
        C15548ac.putValue(jSONObject, KSATConst.KS_LLS_ID, this.llsid);
        C15548ac.putValue(jSONObject, "extra", this.extra);
        C15548ac.putValue(jSONObject, "result", this.result);
        C15548ac.putValue(jSONObject, "hasAd", this.hasAd);
        C15548ac.putValue(jSONObject, MediationConstant.KEY_ERROR_MSG, this.errorMsg);
        C15548ac.putValue(jSONObject, "testErrorMsg", this.testErrorMsg);
        C15548ac.putValue(jSONObject, "cookie", this.cookie);
        return jSONObject;
    }

    public boolean isResultOk() {
        return this.result == 1;
    }

    public boolean hasData() {
        return this.hasAd;
    }
}
