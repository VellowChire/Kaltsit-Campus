package com.kwad.sdk.core.response.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.commercial.p1091d.C14481a;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.p1100a.InterfaceC14539e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdGlobalConfigInfo;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15554ai;
import com.kwad.sdk.utils.C15592br;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class AdResultData extends BaseResultData implements InterfaceC14555b {
    private static final String TAG = "AdResultData";
    private static final long serialVersionUID = -818939163644825380L;
    public AdGlobalConfigInfo adGlobalConfigInfo;
    public boolean hasMore;
    public int mAdCacheId;
    private String mAdSource;
    private List<AdTemplate> mAdTemplateList;

    @Nullable
    protected String mOriginalJson;
    private Map<Long, SceneImpl> mRequestAdSceneMap;
    private SceneImpl mScene;
    public PageInfo pageInfo;
    public String pcursor;

    @Override // com.kwad.sdk.core.response.model.BaseResultData
    public boolean isDataEmpty() {
        return false;
    }

    public static AdResultData createFromResponseJson(String str, SceneImpl sceneImpl) {
        JSONObject jSONObject = new JSONObject(str);
        AdResultData adResultData = new AdResultData(sceneImpl);
        adResultData.parseJson(jSONObject);
        adResultData.mOriginalJson = str;
        return adResultData;
    }

    public AdResultData() {
        this.pageInfo = new PageInfo();
        this.mAdTemplateList = new ArrayList();
    }

    public AdResultData(SceneImpl sceneImpl) {
        this.pageInfo = new PageInfo();
        this.mAdTemplateList = new ArrayList();
        this.mScene = sceneImpl;
        if (sceneImpl != null) {
            HashMap map = new HashMap(1);
            this.mRequestAdSceneMap = map;
            map.put(Long.valueOf(sceneImpl.getPosId()), sceneImpl);
        }
    }

    public AdResultData(BaseResultData baseResultData, SceneImpl sceneImpl, List<AdTemplate> list) {
        this(sceneImpl);
        if (baseResultData == null) {
            return;
        }
        super.parseJson(baseResultData.baseToJson());
        if (list != null) {
            getAdTemplateList().addAll(list);
        }
    }

    public AdResultData(List<SceneImpl> list) {
        this.pageInfo = new PageInfo();
        this.mAdTemplateList = new ArrayList();
        setRequestAdSceneList(list);
    }

    public void setRequestAdSceneList(List<SceneImpl> list) {
        if (list != null) {
            this.mRequestAdSceneMap = new HashMap(list.size());
            for (SceneImpl sceneImpl : list) {
                this.mRequestAdSceneMap.put(Long.valueOf(sceneImpl.getPosId()), sceneImpl);
            }
        }
    }

    @NonNull
    public List<AdTemplate> getProceedTemplateList() {
        ArrayList arrayList = new ArrayList();
        List<AdTemplate> adTemplateList = getAdTemplateList();
        if (adTemplateList == null) {
            return arrayList;
        }
        int size = adTemplateList.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(adTemplateList.get(i));
        }
        return arrayList;
    }

    public AdTemplate getFirstAdTemplate() {
        List<AdTemplate> adTemplateList = getAdTemplateList();
        if (adTemplateList == null || adTemplateList.size() == 0) {
            return null;
        }
        return adTemplateList.get(0);
    }

    public boolean isBidding() {
        List<AdTemplate> proceedTemplateList = getProceedTemplateList();
        return proceedTemplateList.size() != 0 && C15136e.m69182fc(proceedTemplateList.get(0)) > 0;
    }

    public SceneImpl getDefaultAdScene() {
        return getAdScene(getPosId());
    }

    public long getPosId() {
        List<AdTemplate> proceedTemplateList = getProceedTemplateList();
        if (proceedTemplateList.size() == 0) {
            return 0L;
        }
        return proceedTemplateList.get(0).posId;
    }

    public SceneImpl getAdScene(long j) {
        Map<Long, SceneImpl> map = this.mRequestAdSceneMap;
        SceneImpl sceneImpl = map != null ? map.get(Long.valueOf(j)) : null;
        return sceneImpl == null ? new SceneImpl(j) : sceneImpl;
    }

    public String getAdSource() {
        String str = this.mAdSource;
        return str != null ? str : "network";
    }

    public void setAdSource(String str) {
        this.mAdSource = str;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x007c -> B:55:0x0083). Please report as a decompilation issue!!! */
    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.InterfaceC14555b
    public void parseJson(JSONObject jSONObject) {
        JSONArray jSONArray;
        super.parseJson(jSONObject);
        if (jSONObject == null) {
            return;
        }
        try {
            this.pcursor = jSONObject.optString("pcursor");
            this.hasMore = jSONObject.optBoolean(ProtocolConst.KEY_HAS_MORE);
            String strOptString = jSONObject.optString("adGlobalConfigInfo");
            InterfaceC14539e interfaceC14539e = (InterfaceC14539e) C14513d.m67002f(InterfaceC14539e.class);
            if (!C15592br.isNullString(strOptString)) {
                String responseData = interfaceC14539e.getResponseData(strOptString);
                AdGlobalConfigInfo adGlobalConfigInfo = new AdGlobalConfigInfo();
                this.adGlobalConfigInfo = adGlobalConfigInfo;
                adGlobalConfigInfo.parseJson(new JSONObject(responseData));
                C15554ai.m70943e(ServiceProvider.getContext(), this.adGlobalConfigInfo.uaidEnable);
                try {
                    AdGlobalConfigInfo adGlobalConfigInfo2 = this.adGlobalConfigInfo;
                    if (adGlobalConfigInfo2.authError == AdGlobalConfigInfo.AUTH_SERVICE_TOKEN_CHECK_FAIL) {
                        C15554ai.m70949g(ServiceProvider.getContext(), true);
                    } else {
                        AdGlobalConfigInfo.RefreshToken refreshToken = adGlobalConfigInfo2.refreshToken;
                        if (refreshToken != null && refreshToken.isDataValid()) {
                            C15554ai.m70927c(ServiceProvider.getContext(), this.adGlobalConfigInfo.refreshToken.toJson().toString(), true);
                        }
                    }
                } catch (Throwable th) {
                    C14994c.printStackTrace(th);
                }
            }
            try {
                String strOptString2 = jSONObject.optString("pageInfo");
                if (!C15592br.isNullString(strOptString2)) {
                    this.pageInfo.parseJson(new JSONObject(interfaceC14539e.getResponseData(strOptString2)));
                }
            } catch (Exception e) {
                C14994c.m68247d("json bug", e.toString());
                C14994c.printStackTrace(e);
            }
            String strOptString3 = jSONObject.optString("impAdInfo");
            if (TextUtils.isEmpty(strOptString3)) {
                return;
            }
            String responseData2 = interfaceC14539e.getResponseData(strOptString3);
            try {
                if (C15592br.isNullString(responseData2)) {
                    return;
                }
                try {
                    jSONArray = new JSONArray(responseData2);
                } catch (Throwable unused) {
                    C14481a.m66898a(this.mScene, this.llsid, strOptString3, responseData2);
                    jSONArray = null;
                }
                if (jSONArray == null || jSONArray.length() <= 0) {
                    return;
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        AdTemplate adTemplate = new AdTemplate();
                        adTemplate.parseJson(jSONObjectOptJSONObject);
                        adTemplate.llsid = this.llsid;
                        adTemplate.extra = this.extra;
                        adTemplate.mAdScene = getAdScene(adTemplate.posId);
                        adTemplate.mPageInfo = this.pageInfo;
                        this.mAdTemplateList.add(adTemplate);
                        C14481a.m66900ci(adTemplate);
                        SceneImpl sceneImpl = this.mScene;
                        if (sceneImpl != null && !styleMatch(sceneImpl, adTemplate)) {
                            C14481a.m66896a(this.mScene.adStyle, adTemplate, "ad_style", String.valueOf(adTemplate.adStyle));
                        }
                    }
                }
            } catch (Throwable unused2) {
                C14481a.m66897a(this.mScene, this.llsid, strOptString3);
            }
        } catch (Throwable th2) {
            C14994c.printStackTrace(th2);
        }
    }

    private static boolean styleMatch(SceneImpl sceneImpl, AdTemplate adTemplate) {
        int i = sceneImpl.adStyle;
        int i2 = adTemplate.adStyle;
        return i == 23 ? i2 == 13 || i2 == 23 : i == i2;
    }

    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.InterfaceC14555b
    public JSONObject toJson() {
        JSONObject json = super.toJson();
        C15548ac.putValue(json, "pcursor", this.pcursor);
        C15548ac.putValue(json, ProtocolConst.KEY_HAS_MORE, this.hasMore);
        C15548ac.m70816a(json, "pageInfo", this.pageInfo);
        C15548ac.putValue(json, "impAdInfo", getAdTemplateList());
        C15548ac.m70816a(json, "adGlobalConfigInfo", this.adGlobalConfigInfo);
        int i = this.mAdCacheId;
        if (i != 0) {
            C15548ac.putValue(json, "adCacheId", i);
        }
        return json;
    }

    public boolean isAdResultDataEmpty() {
        List<AdTemplate> adTemplateList = getAdTemplateList();
        if (adTemplateList.isEmpty()) {
            C14994c.m68256w(TAG, "adTemplateList is empty");
            return true;
        }
        C14994c.m68247d(TAG, "adTemplateList size = " + adTemplateList.size());
        List<AdInfo> list = adTemplateList.get(0).adInfoList;
        if (list.isEmpty()) {
            C14994c.m68256w(TAG, "adInfoList is empty");
            return true;
        }
        if (list.get(0) != null) {
            return false;
        }
        C14994c.m68256w(TAG, "adInfo is null");
        return true;
    }

    @NonNull
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AdResultData m87129clone() {
        AdResultData adResultData = new AdResultData();
        try {
            adResultData.parseJson(toJson());
            return adResultData;
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            return adResultData;
        }
    }

    public String getResponseJson() {
        String str = this.mOriginalJson;
        if (str != null) {
            return str;
        }
        JSONObject json = super.toJson();
        C15548ac.putValue(json, "pcursor", this.pcursor);
        C15548ac.m70816a(json, "pageInfo", this.pageInfo);
        C15548ac.putValue(json, "impAdInfo", ((InterfaceC14539e) C14513d.m67002f(InterfaceC14539e.class)).mo63382ax(C15548ac.m70812Y(getAdTemplateList()).toString()));
        return json.toString();
    }

    public List<AdTemplate> getAdTemplateList() {
        return this.mAdTemplateList;
    }

    public void setAdTemplateList(List<AdTemplate> list) {
        this.mAdTemplateList = list;
    }

    public static AdVideoPreCacheConfig obtainVideoPreCacheConfig(AdResultData adResultData, int i) {
        AdVideoPreCacheConfig adVideoPreCacheConfig;
        if (adResultData == null) {
            return null;
        }
        AdGlobalConfigInfo adGlobalConfigInfo = adResultData.adGlobalConfigInfo;
        return (adGlobalConfigInfo == null || (adVideoPreCacheConfig = adGlobalConfigInfo.adVideoPreCacheConfig) == null) ? new AdVideoPreCacheConfig(i, false) : adVideoPreCacheConfig;
    }
}
