package com.kwad.sdk.mobileid.model;

import androidx.annotation.Nullable;
import com.ali.user.open.core.util.ParamsConstants;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15592br;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.unionpay.tsmservice.mini.data.Constant;
import java.io.Serializable;
import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class CMTokenResponse extends BaseResultData implements Serializable {
    private static final long serialVersionUID = -8501365728042530876L;
    public Header mHeader = new Header();
    public Body mBody = new Body();

    @Override // com.kwad.sdk.core.response.model.BaseResultData
    public boolean isResultOk() {
        String str = this.mBody.mResultCode;
        return str != null && str.equals("103000");
    }

    public String getResultCode() {
        return this.mBody.mResultCode;
    }

    public String getResultMsg() {
        return this.mBody.mResultDesc;
    }

    public String getResultToken() {
        return this.mBody.mToken;
    }

    public String toString() {
        return "UaidTokenResponse{mHeader=" + this.mHeader + ", mBody=" + this.mBody + DinamicTokenizer.TokenRBR;
    }

    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.InterfaceC14555b
    public void parseJson(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            String strOptString = jSONObject.optString(ProtocolConst.VAL_POSITION_HEADER);
            String strOptString2 = jSONObject.optString(AgooConstants.MESSAGE_BODY);
            if (C15592br.isNullString(strOptString)) {
                return;
            }
            try {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                Header header = new Header();
                this.mHeader = header;
                header.parseJson(jSONObject2);
                JSONObject jSONObject3 = new JSONObject(strOptString2);
                Body body = new Body();
                this.mBody = body;
                body.parseJson(jSONObject3);
            } catch (JSONException e) {
                ServiceProvider.reportSdkCaughtException(e);
            }
        } catch (Throwable unused) {
        }
    }

    public static class Header extends C15131a implements Serializable {
        private static final long serialVersionUID = -1244494639407773564L;
        public String mAppId;
        public String mTimestamp;
        public String mTraceId;

        @Override // com.kwad.sdk.core.response.p1125a.C15131a
        public String toString() {
            return "Header{mTraceId='" + this.mTraceId + DinamicTokenizer.TokenSQ + ", mTimestamp='" + this.mTimestamp + DinamicTokenizer.TokenSQ + ", mAppId='" + this.mAppId + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
        }

        @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
        public void parseJson(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.mTraceId = jSONObject.optString(ParamsConstants.Key.PARAM_TRACE_ID);
            this.mTimestamp = jSONObject.optString("timestamp");
            this.mAppId = jSONObject.optString("appId");
        }
    }

    public static class Body extends C15131a implements Serializable {
        private static final long serialVersionUID = -4941153252697477901L;
        public String mResultCode;
        public String mResultDesc;
        public String mToken;

        @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
        public void parseJson(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.mResultCode = jSONObject.optString(Constant.KEY_RESULT_CODE);
            this.mResultDesc = jSONObject.optString("resultDesc");
            this.mToken = jSONObject.optString("token");
        }

        @Override // com.kwad.sdk.core.response.p1125a.C15131a
        public String toString() {
            return "Body{mResultCode='" + this.mResultCode + DinamicTokenizer.TokenSQ + ", mResultDesc='" + this.mResultDesc + DinamicTokenizer.TokenSQ + ", mToken='" + this.mToken + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
        }
    }
}
