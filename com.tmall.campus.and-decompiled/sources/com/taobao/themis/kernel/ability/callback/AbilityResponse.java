package com.taobao.themis.kernel.ability.callback;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.tmall.campus.messager.chat.bean.ErrorMessageInfo;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class AbilityResponse {
    public JSONObject data;
    public boolean isSuccess;

    public AbilityResponse(boolean z, JSONObject jSONObject) {
        this.isSuccess = z;
        this.data = jSONObject;
    }

    public AbilityResponse(boolean z) {
        this.isSuccess = z;
    }

    public JSONObject getData() {
        return this.data;
    }

    @Nullable
    public String getErrorCode() {
        if (getData() != null) {
            return getData().getString("error");
        }
        return null;
    }

    @Nullable
    public String getErrorMsg() {
        if (getData() != null) {
            return getData().getString(ErrorMessageInfo.KEY);
        }
        return null;
    }

    public boolean isSuccess() {
        return this.isSuccess;
    }

    public static Error newError(String str, String str2) {
        return new Error(str, str2);
    }

    public static class Error extends AbilityResponse {
        public String errorCode;
        public String errorMessage;
        public String signature;

        public Error(String str, String str2) {
            super(false);
            this.errorCode = str;
            this.errorMessage = str2;
        }

        @Override // com.taobao.themis.kernel.ability.callback.AbilityResponse
        public JSONObject getData() {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error", (Object) this.errorCode);
            jSONObject.put("message", (Object) this.errorMessage);
            jSONObject.put(ErrorMessageInfo.KEY, (Object) this.errorMessage);
            if (!TextUtils.isEmpty(this.signature)) {
                jSONObject.put(ProtocolConst.KEY_SIGNATURE, (Object) this.signature);
            }
            return jSONObject;
        }
    }
}
