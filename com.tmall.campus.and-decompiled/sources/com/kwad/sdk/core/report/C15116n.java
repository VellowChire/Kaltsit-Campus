package com.kwad.sdk.core.report;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.PageInfo;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.scene.URLPackage;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.service.p1169a.InterfaceC15532j;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.report.n */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C15116n extends AbstractC15107e {

    /* JADX INFO: renamed from: OQ */
    public String f59629OQ;

    /* JADX INFO: renamed from: OR */
    public String f59630OR;

    /* JADX INFO: renamed from: OT */
    public long f59631OT;

    /* JADX INFO: renamed from: QY */
    public String f59632QY;
    public long aRP;
    public long aVB;
    public URLPackage aVC;
    public String aVD;
    public JSONArray aVE;
    public JSONArray aVF;
    public a aVG;
    public int aVH;
    public int aVI;
    public int aVJ;
    public int aVK;
    public String aVL;
    public int aVM;
    public int aVN;
    public String aVO;
    public JSONObject aVP;
    public JSONArray aVQ;
    public int aVR;
    public int aVS;
    public int aVT;
    public JSONArray aVV;
    public boolean aVW;
    public String aVX;
    public long aVs;
    public JSONObject aVt;
    public JSONObject aVu;
    public long aVv;
    public long aVw;
    public long aVx;
    public long aVy;
    public long aVz;
    public String aWA;
    public long aWa;
    public int aWb;
    public String aWc;
    public long aWd;
    public long aWe;
    public long aWf;
    public long aWg;
    public String aWh;
    public int aWi;
    public JSONArray aWj;
    public long aWk;
    public long aWl;
    public JSONArray aWm;
    public String aWn;
    public String aWo;
    public String aWp;
    public String aWq;
    public String aWr;
    public String aWt;
    public String aWu;
    public int aWv;
    public long aWy;
    public long aWz;
    public long actionType;
    public transient SceneImpl adScene;
    public String ajo;
    public long ajv;
    public long ajw;
    public long ajx;
    public long apv;
    public int aqR;
    public long authorId;
    public long blockDuration;
    public long clickTime;
    public int contentSourceType;
    public long creativeId;
    public long downloadDuration;
    public String entryPageSource;
    public int errorCode;
    public String errorMsg;
    public long llsid;

    @Nullable
    public transient AdTemplate mAdTemplate;
    public int pageType;
    public long photoId;
    public long posId;
    public long position;
    public String sdkApiVersion;
    public int sdkType;
    public String sessionId;
    public long timestamp;
    public String trace;
    public URLPackage urlPackage;
    public int adStyle = -1;
    public int contentType = 0;
    public int realShowType = 0;
    public long aVA = -1;
    public int aMA = 0;
    public long aVU = 0;
    public int aVY = 0;
    public int aVZ = -1;
    public int aWs = 0;
    public int aWw = BuildConfig.VERSION_CODE;
    public String sdkVersion = BuildConfig.VERSION_NAME;
    public String aWx = BuildConfig.VERSION_NAME;

    /* JADX INFO: renamed from: com.kwad.sdk.core.report.n$b */
    public static class b {
        public static int aWB;
        public static int aWC;
    }

    public C15116n(long j) {
        this.sdkApiVersion = ServiceProvider.get(InterfaceC15528f.class) == null ? "" : ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersion();
        this.sdkType = 1;
        this.aWA = "";
        this.actionType = j;
    }

    public C15116n(long j, @Nullable AdTemplate adTemplate) {
        this.sdkApiVersion = ServiceProvider.get(InterfaceC15528f.class) == null ? "" : ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersion();
        this.sdkType = 1;
        this.aWA = "";
        this.actionType = j;
        this.mAdTemplate = adTemplate;
    }

    public C15116n(long j, @Nullable AdTemplate adTemplate, String str) {
        this.sdkApiVersion = ServiceProvider.get(InterfaceC15528f.class) == null ? "" : ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersion();
        this.sdkType = 1;
        this.aWA = "";
        this.actionType = j;
        this.mAdTemplate = adTemplate;
        this.f59632QY = str;
    }

    public C15116n(String str, String str2, boolean z) {
        String apiVersion;
        if (ServiceProvider.get(InterfaceC15528f.class) != null) {
            apiVersion = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersion();
        } else {
            apiVersion = "";
        }
        this.sdkApiVersion = apiVersion;
        this.sdkType = 1;
        this.actionId = str;
        this.aWA = str2;
    }

    /* JADX INFO: renamed from: Nc */
    public final C15116n m68729Nc() {
        m68728cJ(this.mAdTemplate);
        return this;
    }

    /* JADX INFO: renamed from: Nd */
    public final void m68730Nd() {
        InterfaceC15532j interfaceC15532j = (InterfaceC15532j) ServiceProvider.get(InterfaceC15532j.class);
        this.aVR = interfaceC15532j.mo70099wg() ? 1 : 0;
        this.aVS = interfaceC15532j.mo70100wh();
        this.aVT = interfaceC15532j.mo70101wi();
    }

    /* JADX INFO: renamed from: cJ */
    private void m68728cJ(@Nullable AdTemplate adTemplate) {
        SceneImpl sceneImpl;
        try {
            this.aVI = 3;
            InterfaceC15121s interfaceC15121s = (InterfaceC15121s) ServiceProvider.get(InterfaceC15121s.class);
            if (interfaceC15121s != null) {
                this.aVY = interfaceC15121s.mo68737Af();
            }
            this.actionId = UUID.randomUUID().toString();
            this.timestamp = System.currentTimeMillis();
            this.sessionId = C15122t.m68741Nj();
            try {
                this.f59631OT = C15122t.m68742Nk();
            } catch (Exception e) {
                C14994c.printStackTraceOnly(e);
            }
            this.aVs = C15122t.m68743Nl();
            SceneImpl sceneImpl2 = this.adScene;
            if (sceneImpl2 != null) {
                this.posId = sceneImpl2.getPosId();
                this.urlPackage = this.adScene.getUrlPackage();
                this.adStyle = this.adScene.getAdStyle();
            } else if (adTemplate != null && (sceneImpl = adTemplate.mAdScene) != null) {
                this.adScene = sceneImpl;
                this.posId = sceneImpl.getPosId();
                this.urlPackage = this.adScene.getUrlPackage();
                this.adStyle = this.adScene.getAdStyle();
            }
            if (adTemplate != null) {
                this.position = adTemplate.getShowPosition() + 1;
                this.aVv = adTemplate.getServerPosition() + 1;
                this.llsid = C15136e.m69165eL(adTemplate);
                String strM69166eM = C15136e.m69166eM(adTemplate);
                if (!TextUtils.isEmpty(strM69166eM)) {
                    try {
                        this.aVt = new JSONObject(strM69166eM);
                    } catch (Exception e2) {
                        C14994c.printStackTraceOnly(e2);
                    }
                }
                String strM69167eN = C15136e.m69167eN(adTemplate);
                if (!TextUtils.isEmpty(strM69167eN)) {
                    try {
                        this.aVu = new JSONObject(strM69167eN);
                    } catch (Exception e3) {
                        C14994c.printStackTraceOnly(e3);
                    }
                }
                this.posId = C15136e.m69161eH(adTemplate);
                this.contentType = C15136e.m69164eK(adTemplate);
                this.realShowType = adTemplate.realShowType;
                this.photoId = C15136e.m69174eU(adTemplate);
                if (this.realShowType == 2) {
                    AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
                    this.creativeId = adInfoM69168eO.adBaseInfo.creativeId;
                    this.aVw = C15132a.m68776N(adInfoM69168eO) * 1000;
                    this.authorId = adInfoM69168eO.advertiserInfo.userId;
                }
                this.aVH = adTemplate.mMediaPlayerType;
                this.aVJ = adTemplate.mIsLeftSlipStatus;
                this.aVK = adTemplate.mPhotoResponseType;
                PageInfo pageInfo = adTemplate.mPageInfo;
                if (pageInfo != null) {
                    this.pageType = pageInfo.pageType;
                }
                this.contentSourceType = C15136e.m69175eV(adTemplate);
            }
            this.aVG = a.m68731Ne();
            if (this.adScene == null && adTemplate != null) {
                this.adScene = adTemplate.mAdScene;
            }
            SceneImpl sceneImpl3 = this.adScene;
            if (sceneImpl3 != null) {
                this.posId = sceneImpl3.getPosId();
                this.urlPackage = this.adScene.getUrlPackage();
            }
        } catch (Exception e4) {
            C14994c.printStackTraceOnly(e4);
        }
    }

    @Override // com.kwad.sdk.core.report.AbstractC15107e, com.kwad.sdk.core.response.p1125a.C15131a
    public void afterParseJson(@Nullable JSONObject jSONObject) {
        super.afterParseJson(jSONObject);
        if (jSONObject == null) {
            return;
        }
        this.aVI = 3;
        this.adStyle = jSONObject.optInt("adStyle", -1);
        this.aVN = jSONObject.optInt("num");
        this.aVM = jSONObject.optInt("state");
        this.aVU = jSONObject.optLong("timeSpend");
        this.aWk = jSONObject.optLong("loadingDuration");
        this.aWl = jSONObject.optLong("loadingDurationLimt");
        this.aVZ = jSONObject.optInt("playerTypeInfo", -1);
        if (jSONObject.has("actionId")) {
            this.actionId = jSONObject.optString("actionId");
        }
    }

    @Override // com.kwad.sdk.core.report.AbstractC15107e, com.kwad.sdk.core.response.p1125a.C15131a
    public void afterToJson(JSONObject jSONObject) {
        super.afterToJson(jSONObject);
        C15548ac.putValue(jSONObject, "actionId", this.actionId);
        int i = this.adStyle;
        if (i > 0) {
            C15548ac.putValue(jSONObject, "adStyle", i);
        }
        int i2 = this.aVN;
        if (i2 > 0) {
            C15548ac.putValue(jSONObject, "num", i2);
        }
        int i3 = this.aVM;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "state", i3);
        }
        long j = this.aVU;
        if (j > 0) {
            C15548ac.putValue(jSONObject, "timeSpend", j);
        }
        long j2 = this.aWk;
        if (j2 > 0) {
            C15548ac.putValue(jSONObject, "loadingDuration", j2);
        }
        long j3 = this.aWl;
        if (j3 > 0) {
            C15548ac.putValue(jSONObject, "loadingDurationLimt", j3);
        }
        C15548ac.putValue(jSONObject, "playerTypeInfo", this.aVZ);
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.report.n$a */
    @KsJson
    public static final class a extends C15131a {
        public int aWB;
        public int aWC;

        /* JADX INFO: renamed from: Ne */
        public static a m68731Ne() {
            a aVar = new a();
            aVar.aWB = b.aWB;
            aVar.aWC = b.aWC;
            return aVar;
        }
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a
    @NonNull
    public String toString() {
        if (TextUtils.isEmpty(this.aWA)) {
            return super.toString();
        }
        return "ReportAction{actionJSONString=" + this.aWA + DinamicTokenizer.TokenRBR;
    }
}
