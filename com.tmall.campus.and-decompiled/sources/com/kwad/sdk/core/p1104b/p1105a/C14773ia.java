package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.LiveInfo;
import com.kwad.sdk.core.response.model.LiveRewardInfo;
import com.kwad.sdk.core.scene.URLPackage;
import com.kwad.sdk.utils.C15548ac;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ia */
/* JADX INFO: loaded from: classes5.dex */
public final class C14773ia implements InterfaceC14990d<LiveInfo> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67667a((LiveInfo) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67668b((LiveInfo) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67667a(LiveInfo liveInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        liveInfo.livingLink = jSONObject.optString("livingLink");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(liveInfo.livingLink)) {
            liveInfo.livingLink = "";
        }
        liveInfo.shennongjiaLog = jSONObject.optString("shennongjiaLog");
        if (obj.toString().equals(liveInfo.shennongjiaLog)) {
            liveInfo.shennongjiaLog = "";
        }
        liveInfo.nebulaKwaiLink = jSONObject.optString("nebulaKwaiLink");
        if (obj.toString().equals(liveInfo.nebulaKwaiLink)) {
            liveInfo.nebulaKwaiLink = "";
        }
        liveInfo.linkCode = jSONObject.optString("linkCode");
        if (obj.toString().equals(liveInfo.linkCode)) {
            liveInfo.linkCode = "";
        }
        liveInfo.liveStreamId = jSONObject.optString("liveStreamId");
        if (obj.toString().equals(liveInfo.liveStreamId)) {
            liveInfo.liveStreamId = "";
        }
        liveInfo.authorId = jSONObject.optLong(URLPackage.KEY_AUTHOR_ID);
        liveInfo.title = jSONObject.optString("title");
        if (obj.toString().equals(liveInfo.title)) {
            liveInfo.title = "";
        }
        liveInfo.coverUrl = jSONObject.optString("coverUrl");
        if (obj.toString().equals(liveInfo.coverUrl)) {
            liveInfo.coverUrl = "";
        }
        LiveInfo.User user = new LiveInfo.User();
        liveInfo.user = user;
        user.parseJson(jSONObject.optJSONObject("user"));
        LiveInfo.CoverUrlCdn coverUrlCdn = new LiveInfo.CoverUrlCdn();
        liveInfo.coverUrlCdn = coverUrlCdn;
        coverUrlCdn.parseJson(jSONObject.optJSONObject("coverUrlCdn"));
        liveInfo.audienceCount = jSONObject.optInt("audienceCount");
        liveInfo.caption = jSONObject.optString("caption");
        if (obj.toString().equals(liveInfo.caption)) {
            liveInfo.caption = "";
        }
        liveInfo.cover_thumbnail_urls = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cover_thumbnail_urls");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                LiveInfo.CoverThumbnailUrl coverThumbnailUrl = new LiveInfo.CoverThumbnailUrl();
                coverThumbnailUrl.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                liveInfo.cover_thumbnail_urls.add(coverThumbnailUrl);
            }
        }
        liveInfo.exp_tag = jSONObject.optString("exp_tag");
        if (JSONObject.NULL.toString().equals(liveInfo.exp_tag)) {
            liveInfo.exp_tag = "";
        }
        liveInfo.liveStreamPlayCdnList = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("liveStreamPlayCdnList");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                LiveInfo.LiveStreamPlayCDNNode liveStreamPlayCDNNode = new LiveInfo.LiveStreamPlayCDNNode();
                liveStreamPlayCDNNode.parseJson(jSONArrayOptJSONArray2.optJSONObject(i2));
                liveInfo.liveStreamPlayCdnList.add(liveStreamPlayCDNNode);
            }
        }
        liveInfo.livePageType = jSONObject.optInt("livePageType");
        liveInfo.pageDataKey = jSONObject.optString("pageDataKey");
        Object obj2 = JSONObject.NULL;
        if (obj2.toString().equals(liveInfo.pageDataKey)) {
            liveInfo.pageDataKey = "";
        }
        liveInfo.kwaiUserId = jSONObject.optString("kwaiUserId");
        if (obj2.toString().equals(liveInfo.kwaiUserId)) {
            liveInfo.kwaiUserId = "";
        }
        liveInfo.shopItemId = jSONObject.optString("shopItemId");
        if (obj2.toString().equals(liveInfo.shopItemId)) {
            liveInfo.shopItemId = "";
        }
        LiveRewardInfo liveRewardInfo = new LiveRewardInfo();
        liveInfo.rewardInfo = liveRewardInfo;
        liveRewardInfo.parseJson(jSONObject.optJSONObject("rewardInfo"));
        liveInfo.deeplink = jSONObject.optString("deeplink");
        if (obj2.toString().equals(liveInfo.deeplink)) {
            liveInfo.deeplink = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67668b(LiveInfo liveInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = liveInfo.livingLink;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "livingLink", liveInfo.livingLink);
        }
        String str2 = liveInfo.shennongjiaLog;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "shennongjiaLog", liveInfo.shennongjiaLog);
        }
        String str3 = liveInfo.nebulaKwaiLink;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "nebulaKwaiLink", liveInfo.nebulaKwaiLink);
        }
        String str4 = liveInfo.linkCode;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "linkCode", liveInfo.linkCode);
        }
        String str5 = liveInfo.liveStreamId;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "liveStreamId", liveInfo.liveStreamId);
        }
        long j = liveInfo.authorId;
        if (j != 0) {
            C15548ac.putValue(jSONObject, URLPackage.KEY_AUTHOR_ID, j);
        }
        String str6 = liveInfo.title;
        if (str6 != null && !str6.equals("")) {
            C15548ac.putValue(jSONObject, "title", liveInfo.title);
        }
        String str7 = liveInfo.coverUrl;
        if (str7 != null && !str7.equals("")) {
            C15548ac.putValue(jSONObject, "coverUrl", liveInfo.coverUrl);
        }
        C15548ac.m70816a(jSONObject, "user", liveInfo.user);
        C15548ac.m70816a(jSONObject, "coverUrlCdn", liveInfo.coverUrlCdn);
        int i = liveInfo.audienceCount;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "audienceCount", i);
        }
        String str8 = liveInfo.caption;
        if (str8 != null && !str8.equals("")) {
            C15548ac.putValue(jSONObject, "caption", liveInfo.caption);
        }
        C15548ac.putValue(jSONObject, "cover_thumbnail_urls", liveInfo.cover_thumbnail_urls);
        String str9 = liveInfo.exp_tag;
        if (str9 != null && !str9.equals("")) {
            C15548ac.putValue(jSONObject, "exp_tag", liveInfo.exp_tag);
        }
        C15548ac.putValue(jSONObject, "liveStreamPlayCdnList", liveInfo.liveStreamPlayCdnList);
        int i2 = liveInfo.livePageType;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "livePageType", i2);
        }
        String str10 = liveInfo.pageDataKey;
        if (str10 != null && !str10.equals("")) {
            C15548ac.putValue(jSONObject, "pageDataKey", liveInfo.pageDataKey);
        }
        String str11 = liveInfo.kwaiUserId;
        if (str11 != null && !str11.equals("")) {
            C15548ac.putValue(jSONObject, "kwaiUserId", liveInfo.kwaiUserId);
        }
        String str12 = liveInfo.shopItemId;
        if (str12 != null && !str12.equals("")) {
            C15548ac.putValue(jSONObject, "shopItemId", liveInfo.shopItemId);
        }
        C15548ac.m70816a(jSONObject, "rewardInfo", liveInfo.rewardInfo);
        String str13 = liveInfo.deeplink;
        if (str13 != null && !str13.equals("")) {
            C15548ac.putValue(jSONObject, "deeplink", liveInfo.deeplink);
        }
        return jSONObject;
    }
}
