package com.kwad.components.p890ad.reward.model;

import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kwad.components.core.internal.api.C13760e;
import com.kwad.components.core.p974c.C13579f;
import com.kwad.components.p890ad.reward.KSRewardVideoActivityProxy;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.diskcache.p1110b.C15000a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdGlobalConfigInfo;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.C15548ac;
import java.io.File;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.model.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13345c {
    private AdInfo mAdInfo;
    private AdResultData mAdResultData;
    private AdTemplate mAdTemplate;
    private JSONObject mReportExtData;
    public int mScreenOrientation;
    private KsVideoPlayConfig mVideoPlayConfig;
    private int rewardType = 1;

    /* JADX INFO: renamed from: jM */
    public final boolean f56848jM = C13256b.m60909hZ();

    @Nullable
    /* JADX INFO: renamed from: a */
    public static C13345c m61312a(Intent intent) {
        KsVideoPlayConfig ksVideoPlayConfigM63941b;
        if (C14969e.m68151KC()) {
            ksVideoPlayConfigM63941b = C13760e.m63941b(intent.getStringExtra("key_video_play_config_json"), true);
        } else {
            Serializable serializableExtra = intent.getSerializableExtra("key_video_play_config");
            if (!(serializableExtra instanceof KsVideoPlayConfig)) {
                C14994c.m68249e("RewardActivityModel", "data is not instanceof VideoPlayConfigImpl:" + serializableExtra);
                return null;
            }
            ksVideoPlayConfigM63941b = (KsVideoPlayConfig) serializableExtra;
        }
        int intExtra = intent.getIntExtra(KSRewardVideoActivityProxy.KEY_REWARD_TYPE, 1);
        try {
            AdResultData adResultDataM63025d = C13579f.m63023oU().m63025d(intent.getIntExtra("key_ad_result_cache_idx", 0), true);
            if (adResultDataM63025d == null) {
                return null;
            }
            return m61313a(adResultDataM63025d, intExtra, ksVideoPlayConfigM63941b);
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static C13345c m61313a(AdResultData adResultData, int i, KsVideoPlayConfig ksVideoPlayConfig) {
        C13345c c13345c = new C13345c();
        AdTemplate adTemplateM69145r = C15134c.m69145r(adResultData);
        if (adTemplateM69145r == null) {
            C14994c.m68249e("RewardActivityModel", "data is null:");
            return null;
        }
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplateM69145r);
        if (!m61314c(adTemplateM69145r, adInfoM69168eO)) {
            return null;
        }
        boolean zIsShowLandscape = ksVideoPlayConfig.isShowLandscape();
        adTemplateM69145r.mInitVoiceStatus = ksVideoPlayConfig.isVideoSoundEnable() ? 2 : 1;
        if (!TextUtils.isEmpty(ksVideoPlayConfig.getShowScene())) {
            JSONObject jSONObject = new JSONObject();
            C15548ac.putValue(jSONObject, "ext_showscene", ksVideoPlayConfig.getShowScene());
            c13345c.mReportExtData = jSONObject;
        }
        c13345c.mVideoPlayConfig = ksVideoPlayConfig;
        c13345c.mAdResultData = adResultData;
        c13345c.mAdTemplate = adTemplateM69145r;
        c13345c.mAdInfo = adInfoM69168eO;
        c13345c.mScreenOrientation = zIsShowLandscape ? 1 : 0;
        c13345c.rewardType = i;
        return c13345c;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m61314c(AdTemplate adTemplate, AdInfo adInfo) {
        if (!C14969e.m68151KC() && C15136e.m69184fe(adTemplate) < 0) {
            File fileM68332cO = C15000a.m68327Lx().m68332cO(C15132a.m68775M(adInfo));
            if (fileM68332cO == null || !fileM68332cO.exists()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: iF */
    public final boolean m61317iF() {
        return C15136e.m69193n(getAdTemplate(), C13256b.m60913l(m61315da()));
    }

    /* JADX INFO: renamed from: iG */
    public final boolean m61318iG() {
        return C15136e.m69156S(getAdTemplate());
    }

    /* JADX INFO: renamed from: db */
    public final boolean m61316db() {
        return C15136e.m69180fa(this.mAdTemplate);
    }

    public final AdTemplate getAdTemplate() {
        return this.mAdTemplate;
    }

    /* JADX INFO: renamed from: iH */
    public final AdResultData m61319iH() {
        return this.mAdResultData;
    }

    /* JADX INFO: renamed from: da */
    public final AdInfo m61315da() {
        return this.mAdInfo;
    }

    /* JADX INFO: renamed from: iI */
    public final KsVideoPlayConfig m61320iI() {
        return this.mVideoPlayConfig;
    }

    /* JADX INFO: renamed from: iJ */
    public final int m61321iJ() {
        return this.rewardType;
    }

    public final int getScreenOrientation() {
        return this.mScreenOrientation;
    }

    /* JADX INFO: renamed from: iK */
    public final JSONObject m61322iK() {
        return this.mReportExtData;
    }

    /* JADX INFO: renamed from: iL */
    public final AdGlobalConfigInfo m61323iL() {
        AdResultData adResultData = this.mAdResultData;
        if (adResultData != null) {
            return adResultData.adGlobalConfigInfo;
        }
        return null;
    }
}
