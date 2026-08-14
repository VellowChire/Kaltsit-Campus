package com.kwad.components.core.urlReplace;

import androidx.annotation.Nullable;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.p1100a.InterfaceC14539e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.utils.C15592br;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class MarketUrlReplaceData extends BaseResultData implements InterfaceC14555b, Serializable {
    private static final long serialVersionUID = 4953795264697162439L;
    private urlInfo data;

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
            urlInfo urlinfo = new urlInfo();
            this.data = urlinfo;
            urlinfo.miMarketUrl = jSONObject2.optString("miMarketUrl");
            this.data.replaceSuccess = jSONObject2.optBoolean("replaceSuccess");
        } catch (Exception e) {
            C14994c.m68247d("json bug", e.toString());
            C14994c.printStackTrace(e);
        }
    }

    public boolean isParseSuccess() {
        urlInfo urlinfo = this.data;
        return (urlinfo == null || urlinfo.miMarketUrl.equals("")) ? false : true;
    }

    public boolean isReplaceSuccess() {
        urlInfo urlinfo = this.data;
        if (urlinfo == null) {
            return false;
        }
        return urlinfo.replaceSuccess;
    }

    public String getMiMarketUrl() {
        urlInfo urlinfo = this.data;
        if (urlinfo == null) {
            return "";
        }
        return urlinfo.miMarketUrl;
    }

    public class urlInfo extends C15131a implements Serializable {
        private static final long serialVersionUID = 201762827228761165L;
        public String miMarketUrl;
        public boolean replaceSuccess;

        private urlInfo() {
        }
    }
}
