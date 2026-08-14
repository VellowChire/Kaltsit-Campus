package com.kwad.sdk.core.response.model;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class AdGlobalConfigInfo extends C15131a implements Serializable {
    public static final long AUTH_SERVICE_TOKEN_CHECK_FAIL = 180003;
    private static final long serialVersionUID = -2622260965144406821L;

    @Nullable
    public AdVideoPreCacheConfig adVideoPreCacheConfig;
    public long authError;
    public CycleAggregationInfo cycleAggregationInfo;
    public int neoPageType;
    public NeoScanAggregationSceneInfo neoScanAggregationSceneInfo;
    public RefreshToken refreshToken;
    public boolean uaidEnable;

    @KsJson
    public static class CycleAggregationInfo extends C15131a implements Serializable {
        private static final long serialVersionUID = 6065877559133029298L;
        public int cycleAggregationInterval;
        public boolean cycleAggregationSwitch;
    }

    @KsJson
    public static class NeoScanAggregationSceneInfo extends C15131a implements Serializable {
        private static final long serialVersionUID = -4381505798843439175L;
        public boolean guidSwipezShowMore;
        public boolean mute;
        public boolean neoCountDownNeedSwipeTrigger;
        public int neoCountDownTime;
        public boolean noActionStopCountDown;
        public int noActionTime;
    }

    public boolean isNeoScan() {
        return this.neoPageType == 1;
    }

    @KsJson
    public static class RefreshToken extends C15131a implements Serializable {
        private static final long serialVersionUID = 947047463687920991L;
        public long expire;
        public String serviceToken;
        public String sid;
        public long userId;
        public String userName;

        public long getUserId() {
            return this.userId;
        }

        public String getServiceToken() {
            return this.serviceToken;
        }

        public long getExpire() {
            return this.expire;
        }

        public String getSid() {
            return this.sid;
        }

        public String getUserName() {
            return this.userName;
        }

        public boolean isDataValid() {
            return this.expire > 0 && !TextUtils.isEmpty(this.serviceToken) && !TextUtils.isEmpty(this.sid) && this.userId > 0;
        }
    }
}
