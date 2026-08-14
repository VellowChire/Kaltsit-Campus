package com.kwad.sdk.core.response.model;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class LiveRewardInfo extends C15131a implements Serializable {
    private static final long serialVersionUID = 3720115328871870367L;
    public long rewardTimeSecond = 0;
    public long rewardAmount = 0;
    public int rewardType = 0;
    public boolean rewardVerified = false;

    public boolean isValid() {
        return this.rewardTimeSecond > 0 && this.rewardAmount > 0;
    }
}
