package com.kwad.components.core.innerEc.live.comment.history;

import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.kwad.components.core.innerEc.C13637f;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PBHelper;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbCommentFeed;
import com.kwad.sdk.core.p1100a.C14538d;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.BaseResultData;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class HistoryCommentsResponse extends BaseResultData {
    private static final String TAG = "HistoryCommentsResponse";
    private static final long serialVersionUID = -4823133990581662360L;
    public int autoBackTraceSize;
    public List<PbCommentFeed> historyFeedList = new ArrayList();

    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.InterfaceC14555b
    public void parseJson(@Nullable JSONObject jSONObject) {
        super.parseJson(jSONObject);
        if (jSONObject == null) {
            return;
        }
        try {
            PBHelper pBHelperM63462ri = C13637f.m63462ri();
            String responseData = C14538d.getResponseData(jSONObject.optString("data"));
            if (TextUtils.isEmpty(responseData)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject(responseData);
            this.autoBackTraceSize = jSONObject2.optInt("autoBackTraceSize", 0);
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("feed");
            if (jSONArrayOptJSONArray != null) {
                for (int length = jSONArrayOptJSONArray.length() - 1; length >= 0; length--) {
                    this.historyFeedList.add((PbCommentFeed) pBHelperM63462ri.parseFrom(Base64.decode(jSONArrayOptJSONArray.optString(length), 0), PbCommentFeed.class));
                }
            }
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }
}
