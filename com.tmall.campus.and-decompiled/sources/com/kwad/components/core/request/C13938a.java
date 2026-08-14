package com.kwad.components.core.request;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kwad.components.core.request.model.C13951a;
import com.kwad.components.core.request.model.C13953c;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.components.p890ad.p908f.C13102a;
import com.kwad.sdk.C15352i;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.components.InterfaceC14497a;
import com.kwad.sdk.core.network.AbstractC15084d;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.request.model.C15124a;
import com.kwad.sdk.core.request.model.C15130g;
import com.kwad.sdk.internal.api.AdLabelImpl;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15547ab;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15554ai;
import com.kwad.sdk.utils.C15632t;
import com.taobao.accs.common.Constants;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.request.a */
/* JADX INFO: loaded from: classes5.dex */
public class C13938a extends AbstractC15084d {
    private static boolean ajD = true;
    ImpInfo abn;
    private int ajB;
    private boolean ajC;

    @Override // com.kwad.sdk.core.network.AbstractC15084d
    public boolean needAppList() {
        return true;
    }

    public C13938a(ImpInfo impInfo) {
        this(impInfo, null);
    }

    private C13938a(ImpInfo impInfo, C13953c c13953c) {
        this(impInfo, null, false, null);
    }

    public C13938a(C13951a c13951a) {
        this(c13951a.abn, c13951a.ajM, c13951a.ajN, c13951a.ajP);
        this.ajB = c13951a.ajO ? 1 : 0;
    }

    public C13938a(ImpInfo impInfo, @Nullable List<String> list, boolean z, C13953c c13953c) {
        super(m64617c(impInfo), impInfo.adScene);
        this.ajC = false;
        this.abn = impInfo;
        AdLabelImpl adLabelFromAdScene = impInfo.getAdLabelFromAdScene();
        if (adLabelFromAdScene != null && !adLabelFromAdScene.isAdLabelAppInfoInValid()) {
            m64616a(C15124a.m68750Np(), adLabelFromAdScene);
        }
        JSONArray jSONArray = new JSONArray();
        C15548ac.m70814a(jSONArray, impInfo.toJson());
        putBody("impInfo", jSONArray);
        putBody("universePhotoInfo", c13953c);
        int i = this.ajB;
        if (i > 0) {
            putBody("calledUnionType", i);
        }
        C14513d.m67002f(DevelopMangerComponents.class);
        String strMo66985ID = TextUtils.isEmpty("") ? ((DevelopMangerComponents) C14513d.m67002f(DevelopMangerComponents.class)).mo66985ID() : "";
        if (!TextUtils.isEmpty(strMo66985ID)) {
            putBody("universeDebugParam", strMo66985ID);
        }
        String strM64618d = m64618d(impInfo);
        if (!TextUtils.isEmpty(strM64618d)) {
            putBody("sdkDebugReqInfo", strM64618d);
        }
        C14513d.m67002f(DevelopMangerComponents.class);
        if (list != null) {
            putBody("preloadIdList", new JSONArray((Collection<?>) list));
            putBody("preloadCheck", z);
        }
        putBody("appTag", C15554ai.m70878Vo());
        C14513d.m67002f(DevelopMangerComponents.class);
        String rewardCallbackExtraByKey = this.abn.getRewardCallbackExtraByKey("thirdUserId");
        C15130g c15130gM68767Nw = C15130g.m68767Nw();
        try {
            String strM70944f = C15554ai.m70944f(ServiceProvider.getContext(), false);
            if (!TextUtils.isEmpty(strM70944f)) {
                InnerEcLocalLoginInfo innerEcLocalLoginInfo = new InnerEcLocalLoginInfo();
                innerEcLocalLoginInfo.parseJson(new JSONObject(strM70944f));
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!TextUtils.isEmpty(innerEcLocalLoginInfo.serviceToken) && jCurrentTimeMillis < innerEcLocalLoginInfo.expire) {
                    c15130gM68767Nw.m68770fk(innerEcLocalLoginInfo.serviceToken);
                }
            }
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
        if (rewardCallbackExtraByKey != null) {
            c15130gM68767Nw.m68768fi(rewardCallbackExtraByKey);
        }
        if (adLabelFromAdScene != null && !adLabelFromAdScene.isUserInfoVaild()) {
            m64615a(c15130gM68767Nw, adLabelFromAdScene);
        }
        putBody(Constants.KEY_USER_ID, c15130gM68767Nw);
        if (C13102a.f55363pd.booleanValue()) {
            try {
                InterfaceC14497a interfaceC14497a = (InterfaceC14497a) C14513d.m67002f(InterfaceC14497a.class);
                if (interfaceC14497a != null) {
                    putBody("adBrowseParam", interfaceC14497a.m66986IC());
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m64615a(C15130g c15130g, AdLabelImpl adLabelImpl) {
        int i = adLabelImpl.thirdAge;
        if (i != 0) {
            c15130g.thirdAge = i;
        }
        int i2 = adLabelImpl.thirdGender;
        if (i2 != 0) {
            c15130g.thirdGender = i2;
        }
        if (TextUtils.isEmpty(adLabelImpl.thirdInterest)) {
            return;
        }
        c15130g.thirdInterest = adLabelImpl.thirdInterest;
    }

    /* JADX INFO: renamed from: a */
    private void m64616a(JSONObject jSONObject, AdLabelImpl adLabelImpl) {
        JSONObject jSONObject2 = new JSONObject();
        if (!TextUtils.isEmpty(adLabelImpl.prevTitle)) {
            C15548ac.putValue(jSONObject2, "prevTitle", adLabelImpl.prevTitle);
        }
        if (!TextUtils.isEmpty(adLabelImpl.postTitle)) {
            C15548ac.putValue(jSONObject2, "postTitle", adLabelImpl.postTitle);
        }
        if (!TextUtils.isEmpty(adLabelImpl.historyTitle)) {
            C15548ac.putValue(jSONObject2, "historyTitle", adLabelImpl.historyTitle);
        }
        if (!TextUtils.isEmpty(adLabelImpl.channel)) {
            C15548ac.putValue(jSONObject2, "channel", adLabelImpl.channel);
        }
        C15548ac.putValue(jSONObject, "content", jSONObject2);
        putBody("appInfo", jSONObject);
    }

    /* JADX INFO: renamed from: c */
    private static int m64617c(ImpInfo impInfo) {
        try {
            return impInfo.adScene.getScreenOrientation();
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: bS */
    public final void m64619bS(int i) {
        this.ajB = i;
    }

    public final int getAdNum() {
        return this.abn.adScene.getAdNum();
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public String getUrl() {
        if (C13102a.f55363pd.booleanValue()) {
            try {
                if (((InterfaceC14497a) C14513d.m67002f(InterfaceC14497a.class)) != null) {
                    return C15352i.m69966Fb();
                }
            } catch (Throwable unused) {
            }
        }
        return C15352i.m69949EK();
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public SceneImpl getScene() {
        ImpInfo impInfo = this.abn;
        if (impInfo != null) {
            return impInfo.adScene;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private static String m64618d(ImpInfo impInfo) {
        InterfaceC15528f interfaceC15528f;
        if (ajD && (interfaceC15528f = (InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)) != null) {
            try {
                return (String) C15547ab.callMethodOrThrow(Class.forName("com.kwad.devTools.PosConfigFetcher").newInstance(), "getConfigParamByPosId", Long.valueOf(impInfo.adScene.getPosId()), interfaceC15528f.getContext());
            } catch (Exception unused) {
                ajD = false;
            }
        }
        return "";
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b
    public void onCreate() {
        C15632t.m71430ct(true);
        C13939b.m64620vQ().m64623vR();
        super.onCreate();
    }
}
