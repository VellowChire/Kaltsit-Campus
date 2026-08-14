package com.kwad.components.p890ad.reward.retryReward;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.anythink.network.p221ks.KSATConst;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.p1100a.InterfaceC14539e;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.service.ServiceProvider;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class RewardRetryTaskParams extends BaseResultData {
    private final Map<Long, C13453a> mTaskResultMap = new HashMap();

    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.InterfaceC14555b
    public void parseJson(@Nullable JSONObject jSONObject) {
        super.parseJson(jSONObject);
        if (jSONObject == null) {
            return;
        }
        try {
            String strOptString = jSONObject.optString("data");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            InterfaceC14539e interfaceC14539e = (InterfaceC14539e) C14513d.m67002f(InterfaceC14539e.class);
            if (interfaceC14539e != null) {
                strOptString = interfaceC14539e.getResponseData(strOptString);
            }
            JSONArray jSONArrayOptJSONArray = new JSONObject(strOptString).optJSONArray("taskInfoList");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            for (int i = 0; jSONArrayOptJSONArray.length() > i; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                long jOptLong = jSONObjectOptJSONObject.optLong(KSATConst.KS_LLS_ID);
                this.mTaskResultMap.put(Long.valueOf(jOptLong), new C13453a(jOptLong, jSONObjectOptJSONObject.optLong("creativeId"), jSONObjectOptJSONObject.optInt("conversionStatus")));
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public Map<Long, C13453a> getTaskResultMap() {
        return this.mTaskResultMap;
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.retryReward.RewardRetryTaskParams$a */
    public static class C13453a {
        public int conversionStatus;
        public long creativeId;
        public long llsid;

        public C13453a(long j, long j2, int i) {
            this.llsid = j;
            this.conversionStatus = i;
            this.creativeId = j2;
        }
    }
}
