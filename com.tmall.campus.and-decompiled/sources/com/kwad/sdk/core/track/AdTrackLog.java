package com.kwad.sdk.core.track;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15564as;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class AdTrackLog extends C15131a implements Serializable {
    public static final int NEGATIVE_RESULT = 2;
    public static final int POSITIVE_RESULT = 1;
    private static int sLiveSupportMode = 2;
    private static final long serialVersionUID = 6629369763953107007L;
    public int adLiveComponentReady;
    public int adLiveSwitch;
    public int adTkLiveSwitch;
    public String apiSdkVersion;
    public int isPlugin;
    public int ksUaPattern;
    public int preLandingPageShowType;
    public int preLandingPageSwitch;
    public int rewardAdvanceSwitch;
    public int rewardDetailCallPositionY;
    public int rewardDetailStatusBarHeight;
    public int rewardSkipShowTime;
    public String sceneId;
    public int screenOrientation;
    public int serverCheckSwitch;
    public String templateId;
    public int unionMark;

    private int toReportInt(boolean z) {
        return z ? 1 : 2;
    }

    @Nullable
    public static AdTrackLog createFromJson(String str) {
        try {
            AdTrackLog adTrackLog = new AdTrackLog();
            adTrackLog.parseJson(new JSONObject(str));
            return adTrackLog;
        } catch (Exception unused) {
            return null;
        }
    }

    private AdTrackLog() {
    }

    public AdTrackLog(String str, String str2) {
        this.templateId = str;
        this.sceneId = str2;
    }

    public void bindABParams(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return;
        }
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        this.adLiveComponentReady = toReportInt(((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70125tu());
        this.adLiveSwitch = toReportInt(C15132a.m68925cY(adInfoM69168eO));
        this.adTkLiveSwitch = toReportInt(TextUtils.isEmpty(C15133b.m69084eL(adInfoM69168eO)));
        if (sLiveSupportMode == 2 && ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70125tu()) {
            sLiveSupportMode = 1;
        }
        this.adLiveComponentReady = sLiveSupportMode;
        this.serverCheckSwitch = toReportInt(C15132a.m68973dm(adInfoM69168eO));
        this.rewardAdvanceSwitch = toReportInt(C15132a.m68974dn(adInfoM69168eO));
        this.rewardSkipShowTime = C15132a.m68825ai(adInfoM69168eO);
        this.preLandingPageSwitch = toReportInt(C15133b.m69082eJ(adInfoM69168eO));
        this.preLandingPageShowType = C15133b.m69083eK(adInfoM69168eO);
        this.apiSdkVersion = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersion();
        this.isPlugin = toReportInt(((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70114Fu());
        this.screenOrientation = toReportInt(C15564as.isOrientationPortrait());
    }

    public void setUnionMark(boolean z) {
        this.unionMark = toReportInt(z);
    }

    public void setKsUaPattern(boolean z) {
        this.ksUaPattern = toReportInt(z);
    }
}
