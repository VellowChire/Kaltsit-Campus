package com.kwad.sdk.core.adlog;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.updatesdk.service.otaupdate.UpdateKey;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.adlog.p1103c.C14553a;
import com.kwad.sdk.core.network.AbstractC15076b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.track.AdTrackLog;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15557al;
import com.kwad.sdk.utils.C15592br;
import java.util.Iterator;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.adlog.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14543a extends AbstractC15076b {
    int aLd;

    @NonNull
    private final C14553a aLe;
    private final AdTemplate mAdTemplate;

    @Override // com.kwad.sdk.core.network.AbstractC15076b
    public final void buildBaseBody() {
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b
    public final void buildBaseHeader() {
    }

    public C14543a(@NonNull C14553a c14553a) {
        this.aLe = c14553a;
        this.mAdTemplate = c14553a.adTemplate;
        this.aLd = c14553a.aKI;
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final JSONObject getBody() {
        return this.mBodyParams;
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final String getUrl() {
        String strReplaceFirst;
        String strReplaceFirst2;
        Context context = ServiceProvider.getContext();
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.mAdTemplate);
        int i = this.aLd;
        if (i == 1) {
            String str = adInfoM69168eO.adBaseInfo.showUrl;
            if (this.mAdTemplate.mBidEcpm == 0 && ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70136FO()) {
                strReplaceFirst2 = str.replaceFirst("__PR__", String.valueOf(C15132a.m68814aX(C15136e.m69168eO(this.mAdTemplate))));
            } else {
                strReplaceFirst2 = str.replaceFirst("__PR__", String.valueOf(this.mAdTemplate.mBidEcpm));
            }
            strReplaceFirst = strReplaceFirst2.replaceFirst("__TYPE__", String.valueOf(this.mAdTemplate.mVideoPlayerStatus.mVideoPlayerType)).replaceFirst("__BEHAVIOR__", String.valueOf(this.mAdTemplate.mVideoPlayerStatus.mVideoPlayerBehavior));
            m67053a(strReplaceFirst, this.aLe);
            m67054a(strReplaceFirst, this.mAdTemplate, this.aLe);
        } else if (i == 2) {
            strReplaceFirst = C15557al.m70962av(context, C15557al.m70961a(adInfoM69168eO.adBaseInfo.clickUrl, this.aLe.f59595no)).replaceFirst("__PR__", String.valueOf(this.mAdTemplate.mBidEcpm)).replaceFirst("__TYPE__", String.valueOf(this.mAdTemplate.mVideoPlayerStatus.mVideoPlayerType)).replaceFirst("__BEHAVIOR__", String.valueOf(this.mAdTemplate.mVideoPlayerStatus.mVideoPlayerBehavior));
            m67055b(strReplaceFirst, this.aLe);
            m67054a(strReplaceFirst, this.mAdTemplate, this.aLe);
        } else {
            strReplaceFirst = adInfoM69168eO.adBaseInfo.convUrl.replaceFirst("__ACTION__", String.valueOf(i)).replaceFirst("__PR__", String.valueOf(this.mAdTemplate.mBidEcpm)).replaceFirst("__TYPE__", String.valueOf(this.mAdTemplate.mVideoPlayerStatus.mVideoPlayerType)).replaceFirst("__BEHAVIOR__", String.valueOf(this.mAdTemplate.mVideoPlayerStatus.mVideoPlayerBehavior));
            m67056c(strReplaceFirst, this.aLe);
        }
        m67052IR();
        return strReplaceFirst;
    }

    /* JADX INFO: renamed from: a */
    private void m67053a(String str, @Nullable C14553a c14553a) {
        if (c14553a == null || TextUtils.isEmpty(str)) {
            return;
        }
        int i = c14553a.aML;
        if (i >= 0) {
            putBody("adOrder", i);
        }
        int i2 = c14553a.f59588QX;
        if (i2 >= 0) {
            putBody("adInterstitialSource", i2);
        }
        if (!TextUtils.isEmpty(c14553a.aMj)) {
            putBody("adRenderArea", c14553a.aMj);
        }
        putBody("adxResult", c14553a.adxResult);
        int i3 = c14553a.aMP;
        if (i3 != 0) {
            putBody("fingerSwipeType", i3);
        }
        int i4 = c14553a.aMQ;
        if (i4 != 0) {
            putBody("fingerSwipeDistance", i4);
        }
        int i5 = c14553a.aMI;
        if (i5 != -1) {
            putBody("installStatus", i5);
        }
        a aVar = c14553a.f59590QZ;
        if (aVar != null) {
            putBody("clientExtData", aVar.toJson().toString());
        }
        String str2 = c14553a.aMT;
        if (str2 != null) {
            putBody("clientPkFailAdInfo", str2);
        }
        int i6 = c14553a.f59593Rb;
        if (i6 != -1) {
            putBody("triggerType", i6);
        }
        int i7 = c14553a.f59592Ra;
        if (i7 != 0) {
            putBody("photoSizeStyle", i7);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m67054a(String str, AdTemplate adTemplate, @Nullable C14553a c14553a) {
        if (TextUtils.isEmpty(str) || adTemplate == null) {
            return;
        }
        int i = adTemplate.mInitVoiceStatus;
        if (i != 0) {
            putBody("initVoiceStatus", i);
        }
        if (this.mAdTemplate.mBidEcpm == 0) {
            putBody("ecpmType", 2);
        } else {
            putBody("ecpmType", 1);
        }
        if (c14553a == null) {
            return;
        }
        int i2 = c14553a.aMA;
        if (i2 != 0) {
            putBody("adAggPageSource", i2);
        }
        if (TextUtils.isEmpty(c14553a.f59589QY)) {
            return;
        }
        putBody("payload", c14553a.f59589QY);
    }

    /* JADX INFO: renamed from: b */
    private void m67055b(String str, @Nullable C14553a c14553a) {
        if (c14553a == null || TextUtils.isEmpty(str)) {
            return;
        }
        int i = c14553a.f59594nm;
        if (i != 0) {
            putBody("itemClickType", i);
        }
        if (!TextUtils.isEmpty(c14553a.f59589QY)) {
            putBody("payload", c14553a.f59589QY);
        }
        int i2 = c14553a.aMA;
        if (i2 != 0) {
            putBody("adAggPageSource", i2);
        }
        int i3 = c14553a.aML;
        if (i3 >= 0) {
            putBody("adOrder", i3);
        }
        int i4 = c14553a.f59588QX;
        if (i4 >= 0) {
            putBody("adInterstitialSource", i4);
        }
        int i5 = c14553a.f59593Rb;
        if (i5 != -1) {
            putBody("triggerType", i5);
        }
        int i6 = c14553a.aMS;
        if (i6 != 0) {
            putBody("cardCloseType", i6);
        }
        putBody("adxResult", c14553a.adxResult);
        double d = c14553a.f59596np;
        if (d > 0.0d) {
            putBody("splashShakeAcceleration", d);
        }
        if (!TextUtils.isEmpty(c14553a.aMM)) {
            putBody("splashInteractionRotateAngle", c14553a.aMM);
        }
        int i7 = c14553a.aMP;
        if (i7 != 0) {
            putBody("fingerSwipeType", i7);
        }
        int i8 = c14553a.aMQ;
        if (i8 != 0) {
            putBody("fingerSwipeDistance", i8);
        }
        long j = c14553a.f59597zV;
        if (j > 0) {
            putBody("playedDuration", j);
        }
        int i9 = c14553a.aMK;
        if (i9 > 0) {
            putBody("playedRate", i9);
        }
        String str2 = c14553a.aMT;
        if (str2 != null) {
            putBody("clientPkFailAdInfo", str2);
        }
        int i10 = c14553a.aMs;
        if (i10 != -1) {
            putBody("retainCodeType", i10);
        }
        a aVar = c14553a.f59590QZ;
        if (aVar != null) {
            putBody("clientExtData", aVar.toJson().toString());
        }
        int i11 = c14553a.aMR;
        if (i11 != 0) {
            putBody("finger_swiper_angle", i11);
        }
        int i12 = c14553a.f59592Ra;
        if (i12 != 0) {
            putBody("photoSizeStyle", i12);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m67056c(String str, @Nullable C14553a c14553a) {
        if (c14553a == null || TextUtils.isEmpty(str)) {
            return;
        }
        int i = c14553a.aMh;
        if (i != 0) {
            putBody("itemCloseType", i);
        }
        int i2 = c14553a.aMf;
        if (i2 > 0) {
            putBody("photoPlaySecond", i2);
        }
        int i3 = c14553a.aMg;
        if (i3 != 0) {
            putBody("awardReceiveStage", i3);
        }
        int i4 = c14553a.aMi;
        if (i4 != 0) {
            putBody("elementType", i4);
        }
        if (!TextUtils.isEmpty(c14553a.f59589QY)) {
            putBody("payload", c14553a.f59589QY);
        }
        a aVar = c14553a.f59590QZ;
        if (aVar != null) {
            putBody("clientExtData", aVar.toJson().toString());
        }
        int i5 = c14553a.aMt;
        if (i5 > 0) {
            putBody("deeplinkType", i5);
        }
        if (!TextUtils.isEmpty(c14553a.aMu)) {
            putBody("deeplinkAppName", c14553a.aMu);
        }
        int i6 = c14553a.aMv;
        if (i6 != 0) {
            putBody("deeplinkFailedReason", i6);
        }
        int i7 = c14553a.downloadSource;
        if (i7 > 0) {
            putBody("downloadSource", i7);
        }
        int i8 = c14553a.aMS;
        if (i8 != 0) {
            putBody("cardCloseType", i8);
        }
        int i9 = c14553a.aMw;
        if (i9 > 0) {
            putBody("isPackageChanged", i9);
        }
        putBody("installedFrom", c14553a.aMx);
        putBody("isChangedEndcard", c14553a.aMz);
        int i10 = c14553a.aMA;
        if (i10 != 0) {
            putBody("adAggPageSource", i10);
        }
        String str2 = c14553a.aMy;
        if (str2 != null) {
            putBody("downloadFailedReason", str2);
        }
        if (!C15592br.isNullString(c14553a.aMC)) {
            putBody("installedPackageName", c14553a.aMC);
        }
        if (!C15592br.isNullString(c14553a.aMB)) {
            putBody("serverPackageName", c14553a.aMB);
        }
        int i11 = c14553a.aME;
        if (i11 > 0) {
            putBody("closeButtonClickTime", i11);
        }
        int i12 = c14553a.aMD;
        if (i12 > 0) {
            putBody("closeButtonImpressionTime", i12);
        }
        int i13 = c14553a.downloadStatus;
        if (i13 >= 0) {
            putBody(UpdateKey.MARKET_DLD_STATUS, i13);
        }
        long j = c14553a.aMF;
        if (j > 0) {
            putBody("landingPageLoadedDuration", j);
        }
        long j2 = c14553a.f59591RD;
        if (j2 > 0) {
            putBody("leaveTime", j2);
        }
        long j3 = c14553a.aMG;
        if (j3 > 0) {
            putBody("adItemClickBackDuration", j3);
        }
        int i14 = c14553a.aMs;
        if (i14 != -1) {
            putBody("retainCodeType", i14);
        }
        long j4 = c14553a.aMk;
        if (j4 > -1) {
            putBody("highestLossPrice", j4);
        }
        int i15 = c14553a.aMl;
        if (i15 >= 0 || i15 == -9999) {
            putBody("impFailReason", i15);
        }
        long j5 = c14553a.aMm;
        if (j5 > -1 || j5 == -9999) {
            putBody("winEcpm", j5);
        }
        int i16 = c14553a.adnType;
        if (i16 > 0 || i16 == -9999) {
            putBody("adnType", i16);
        }
        if (!TextUtils.isEmpty(c14553a.adnName)) {
            putBody(MediationConstant.KEY_ADN_NAME, c14553a.adnName);
        }
        if (!TextUtils.isEmpty(c14553a.aMn)) {
            putBody("adnAdvertiser", c14553a.aMn);
        }
        if (!TextUtils.isEmpty(c14553a.aMo)) {
            putBody("adnTitle", c14553a.aMo);
        }
        if (!TextUtils.isEmpty(c14553a.aMp)) {
            putBody("adnRequestId", c14553a.aMp);
        }
        putBody("adnShowType", c14553a.aMq);
        putBody("adnClickType", c14553a.aMr);
        putBody("adnMaterialType", c14553a.adnMaterialType);
        if (!TextUtils.isEmpty(c14553a.adnMaterialUrl)) {
            putBody("adnMaterialUrl", c14553a.adnMaterialUrl);
        }
        putBody("downloadCardType", c14553a.aMJ);
        putBody("landingPageType", c14553a.ads);
        int i17 = c14553a.f59588QX;
        if (i17 >= 0) {
            putBody("adInterstitialSource", i17);
        }
        int i18 = c14553a.aMN;
        if (i18 > 0) {
            putBody("downloadInstallType", i18);
        }
        int i19 = c14553a.aMP;
        if (i19 != 0) {
            putBody("fingerSwipeType", i19);
        }
        int i20 = c14553a.aMQ;
        if (i20 != 0) {
            putBody("fingerSwipeDistance", i20);
        }
        int i21 = c14553a.aMO;
        if (i21 > 0) {
            putBody("businessSceneType", i21);
        }
        long j6 = c14553a.f59597zV;
        if (j6 > 0) {
            putBody("playedDuration", j6);
        }
        int i22 = c14553a.aMK;
        if (i22 > 0) {
            putBody("playedRate", i22);
        }
        int i23 = c14553a.aMH;
        if (i23 != -1) {
            putBody("appStorePageType", i23);
        }
        int i24 = c14553a.f59593Rb;
        if (i24 != -1) {
            putBody("triggerType", i24);
        }
        int i25 = c14553a.f59592Ra;
        if (i25 != 0) {
            putBody("photoSizeStyle", i25);
        }
    }

    /* JADX INFO: renamed from: IR */
    private void m67052IR() {
        JSONObject jSONObject = this.aLe.aMe;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.putValue(jSONObject, "clientTimestamp", System.currentTimeMillis());
        putBody(AgooConstants.MESSAGE_EXT, jSONObject.toString());
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.adlog.a$a */
    @KsJson
    public static class a extends C15131a {
        public String aLA;
        public int aLB;
        public int aLC;
        public int aLD;
        public int aLE;

        @Nullable
        public AdTrackLog aLF;
        public int aLG;
        public int aLf;
        public String aLg;
        public String aLh;
        public String aLi;
        public String aLj;
        public String aLl;
        public int aLm;
        public int aLn;
        public int aLo;
        public int aLp;
        public int aLq;
        public boolean aLr;
        public String aLs;
        public JSONObject aLt;
        public int aLv;
        public int aLw;
        public int aLx;
        public int aLy;
        public String aLz;
        public String templateId;
        public int tkPublishType;
        public int aLk = -1;
        public long duration = -1;
        public int showLiveStatus = -1;
        public int aLu = 0;
        public int showLiveStyle = -1;

        @Override // com.kwad.sdk.core.response.p1125a.C15131a
        public void afterToJson(JSONObject jSONObject) {
            super.afterToJson(jSONObject);
            int i = this.aLk;
            if (i != -1) {
                C15548ac.putValue(jSONObject, "shield_reason", i);
            }
            long j = this.duration;
            if (j != -1) {
                C15548ac.putValue(jSONObject, "duration", j);
            }
            int i2 = this.showLiveStatus;
            if (i2 != -1) {
                C15548ac.putValue(jSONObject, "show_live_status", i2);
            }
            int i3 = this.showLiveStyle;
            if (i3 != -1) {
                C15548ac.putValue(jSONObject, "show_live_style", i3);
            }
            AdTrackLog adTrackLog = this.aLF;
            if (adTrackLog != null) {
                C15548ac.putValue(jSONObject, "ad_track_log", adTrackLog.toJson().toString());
            }
            JSONObject jSONObject2 = this.aLt;
            if (jSONObject2 != null) {
                try {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.putOpt(next, this.aLt.get(next));
                    }
                } catch (Throwable unused) {
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final AdTrackLog m67057a(AdTemplate adTemplate, String str, String str2, InterfaceC15341a<AdTrackLog> interfaceC15341a) {
            InterfaceC15530h interfaceC15530h;
            if (adTemplate == null || (interfaceC15530h = (InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)) == null || !interfaceC15530h.mo70147FZ()) {
                return null;
            }
            AdTrackLog adTrackLog = new AdTrackLog(str, str2);
            this.aLF = adTrackLog;
            adTrackLog.bindABParams(adTemplate);
            if (interfaceC15341a != null) {
                interfaceC15341a.accept(this.aLF);
            }
            return this.aLF;
        }
    }
}
