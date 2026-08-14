package com.kwad.components.p890ad.reward.retryReward;

import androidx.annotation.Nullable;
import com.anythink.network.p221ks.KSATConst;
import com.kwad.sdk.C15352i;
import com.kwad.sdk.api.model.KSAdInfoData;
import com.kwad.sdk.api.model.KSAdRewardRetryTaskResult;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.network.AbstractC15084d;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15548ac;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class RewardRetryTaskNetRequest extends AbstractC15084d {
    @Override // com.kwad.sdk.core.network.AbstractC15084d, com.kwad.sdk.core.network.AbstractC15076b
    public final void buildBaseBody() {
    }

    public RewardRetryTaskNetRequest(List<KSAdRewardRetryTaskResult> list) {
        KSAdInfoData kSAdInfoData;
        if (list != null) {
            try {
                if (list.isEmpty()) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (KSAdRewardRetryTaskResult kSAdRewardRetryTaskResult : list) {
                    if (kSAdRewardRetryTaskResult != null && (kSAdInfoData = kSAdRewardRetryTaskResult.ksAdInfoData) != null) {
                        arrayList.add(new TaskInfo(Long.parseLong(kSAdInfoData.getLlsid()), kSAdRewardRetryTaskResult.ksAdInfoData.getCreativeId()));
                    }
                }
                putBody("taskInfoList", arrayList);
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final String getUrl() {
        return C15352i.m69967Fc();
    }

    public static class TaskInfo implements InterfaceC14555b, Serializable {
        public long creativeId;
        public long llsid;

        public TaskInfo(long j, long j2) {
            this.llsid = j;
            this.creativeId = j2;
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public void parseJson(@Nullable JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.llsid = jSONObject.optLong(KSATConst.KS_LLS_ID);
            this.creativeId = jSONObject.optLong("creativeId");
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C15548ac.putValue(jSONObject, KSATConst.KS_LLS_ID, this.llsid);
            C15548ac.putValue(jSONObject, "creativeId", this.creativeId);
            return jSONObject;
        }
    }
}
