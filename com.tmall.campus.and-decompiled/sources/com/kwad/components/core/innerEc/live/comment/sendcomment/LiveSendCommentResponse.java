package com.kwad.components.core.innerEc.live.comment.sendcomment;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1100a.C14538d;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.BaseResultData;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class LiveSendCommentResponse extends BaseResultData {
    private static final long serialVersionUID = 7815753927934092662L;
    public int commentCode;
    public String commentId;

    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.InterfaceC14555b
    public void parseJson(@Nullable JSONObject jSONObject) {
        super.parseJson(jSONObject);
        if (jSONObject == null) {
            return;
        }
        try {
            String responseData = C14538d.getResponseData(jSONObject.optString("data"));
            if (TextUtils.isEmpty(responseData)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject(responseData);
            this.commentId = jSONObject2.optString("commentId");
            this.commentCode = jSONObject2.optInt("commentCode");
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
        }
    }
}
