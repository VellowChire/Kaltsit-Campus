package com.kwad.components.core.innerEc;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.p1100a.InterfaceC14539e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.utils.C15592br;
import com.taobao.android.ultron.datamodel.imp.DMRequester;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class InnerEcLoginBindResultDate extends BaseResultData implements InterfaceC14555b, Serializable {
    private static final long serialVersionUID = 3673908042518000752L;
    private InnerEcUserLoginBindInfo data;

    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.InterfaceC14555b
    public void parseJson(@Nullable JSONObject jSONObject) {
        super.parseJson(jSONObject);
        if (jSONObject == null) {
            return;
        }
        try {
            String strOptString = jSONObject.optString("data");
            InterfaceC14539e interfaceC14539e = (InterfaceC14539e) C14513d.m67002f(InterfaceC14539e.class);
            if (C15592br.isNullString(strOptString) || interfaceC14539e == null) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject(interfaceC14539e.getResponseData(strOptString));
            InnerEcUserLoginBindInfo innerEcUserLoginBindInfo = new InnerEcUserLoginBindInfo();
            this.data = innerEcUserLoginBindInfo;
            innerEcUserLoginBindInfo.userId = jSONObject2.optLong("userId");
            this.data.userName = jSONObject2.optString(DMRequester.KEY_USER_NAME);
            this.data.serviceToken = jSONObject2.optString("serviceToken");
            this.data.expire = jSONObject2.optLong("expire");
            this.data.sid = jSONObject2.optString("sid");
        } catch (Exception e) {
            C14994c.m68247d("json bug", e.toString());
            C14994c.printStackTrace(e);
        }
    }

    public boolean isParseSuccess() {
        InnerEcUserLoginBindInfo innerEcUserLoginBindInfo = this.data;
        if (innerEcUserLoginBindInfo == null || TextUtils.isEmpty(innerEcUserLoginBindInfo.serviceToken) || TextUtils.isEmpty(this.data.sid) || this.data.userId <= 0) {
            return false;
        }
        return this.data.expire > System.currentTimeMillis();
    }

    public InnerEcUserLoginBindInfo getData() {
        return this.data;
    }
}
