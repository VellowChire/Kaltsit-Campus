package com.beizi.fusion.events;

import androidx.annotation.NonNull;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class EventBean implements Cloneable {

    /* JADX INFO: renamed from: A */
    private String f23870A;

    /* JADX INFO: renamed from: B */
    private String f23871B;

    /* JADX INFO: renamed from: C */
    private String f23872C;

    /* JADX INFO: renamed from: D */
    private String f23873D;

    /* JADX INFO: renamed from: E */
    private String f23874E;

    /* JADX INFO: renamed from: F */
    private String f23875F;

    /* JADX INFO: renamed from: G */
    private String f23876G;

    /* JADX INFO: renamed from: H */
    private String f23877H;

    /* JADX INFO: renamed from: I */
    private String f23878I;

    /* JADX INFO: renamed from: J */
    private String f23879J;

    /* JADX INFO: renamed from: K */
    private String f23880K;

    /* JADX INFO: renamed from: L */
    private String f23881L;

    /* JADX INFO: renamed from: M */
    private String f23882M;

    /* JADX INFO: renamed from: N */
    private String f23883N;

    /* JADX INFO: renamed from: O */
    private String f23884O;

    /* JADX INFO: renamed from: P */
    private String f23885P;

    /* JADX INFO: renamed from: Q */
    private int f23886Q;

    /* JADX INFO: renamed from: R */
    private String f23887R;

    /* JADX INFO: renamed from: S */
    private String f23888S;

    /* JADX INFO: renamed from: T */
    private String f23889T;

    /* JADX INFO: renamed from: U */
    private String f23890U;

    /* JADX INFO: renamed from: V */
    private String f23891V;

    /* JADX INFO: renamed from: W */
    private String f23892W;

    /* JADX INFO: renamed from: X */
    private String f23893X;

    /* JADX INFO: renamed from: Y */
    private String f23894Y;

    /* JADX INFO: renamed from: Z */
    private String f23895Z;

    /* JADX INFO: renamed from: a */
    private String f23896a;

    /* JADX INFO: renamed from: a0 */
    private String f23897a0;

    /* JADX INFO: renamed from: b */
    private String f23898b;

    /* JADX INFO: renamed from: b0 */
    private String f23899b0;

    /* JADX INFO: renamed from: c */
    private String f23900c;

    /* JADX INFO: renamed from: c0 */
    private String f23901c0;

    /* JADX INFO: renamed from: d */
    private String f23902d;

    /* JADX INFO: renamed from: d0 */
    private String f23903d0;

    /* JADX INFO: renamed from: e */
    private String f23904e;

    /* JADX INFO: renamed from: e0 */
    private String f23905e0;

    /* JADX INFO: renamed from: f */
    private String f23906f;

    /* JADX INFO: renamed from: f0 */
    private String f23907f0;

    /* JADX INFO: renamed from: g */
    private String f23908g;

    /* JADX INFO: renamed from: g0 */
    private String f23909g0;

    /* JADX INFO: renamed from: h */
    private String f23910h;

    /* JADX INFO: renamed from: h0 */
    private String f23911h0;

    /* JADX INFO: renamed from: i */
    private String f23912i;

    /* JADX INFO: renamed from: i0 */
    private String f23913i0;

    /* JADX INFO: renamed from: j */
    private String f23914j;

    /* JADX INFO: renamed from: j0 */
    private String f23915j0;

    /* JADX INFO: renamed from: k */
    private String f23916k;

    /* JADX INFO: renamed from: l */
    private String f23917l;

    /* JADX INFO: renamed from: m */
    private String f23918m;

    /* JADX INFO: renamed from: n */
    private String f23919n;

    /* JADX INFO: renamed from: o */
    private String f23920o;

    /* JADX INFO: renamed from: p */
    private String f23921p;

    /* JADX INFO: renamed from: q */
    private String f23922q;

    /* JADX INFO: renamed from: r */
    private String f23923r;

    /* JADX INFO: renamed from: s */
    private String f23924s;

    /* JADX INFO: renamed from: t */
    private String f23925t;

    /* JADX INFO: renamed from: u */
    private String f23926u;

    /* JADX INFO: renamed from: v */
    private String f23927v;

    /* JADX INFO: renamed from: w */
    private String f23928w;

    /* JADX INFO: renamed from: x */
    private String f23929x;

    /* JADX INFO: renamed from: y */
    private String f23930y;

    /* JADX INFO: renamed from: z */
    private String f23931z;

    public EventBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.f23898b = str;
        this.f23900c = str2;
        this.f23902d = str3;
        this.f23904e = str4;
        this.f23906f = str5;
        this.f23908g = str6;
        this.f23910h = str7;
        this.f23912i = str8;
        this.f23914j = str9;
        this.f23916k = "";
        this.f23917l = "";
        this.f23918m = "";
    }

    public String getAdType() {
        return this.f23904e;
    }

    public String getAdnId() {
        return this.f23903d0;
    }

    public String getAppId() {
        return this.f23906f;
    }

    public String getAppLinkId() {
        return this.f23882M;
    }

    public String getAppLinks() {
        return this.f23890U;
    }

    public String getBaiduVersion() {
        return this.f23929x;
    }

    public String getBeiZiBaseId() {
        return this.f23885P;
    }

    public String getBeiZiPrice() {
        return this.f23887R;
    }

    public int getBeiZiSrcType() {
        return this.f23886Q;
    }

    public String getBidPrice() {
        return this.f23888S;
    }

    public String getBuyerAppId() {
        return this.f23917l;
    }

    public String getBuyerId() {
        return this.f23916k;
    }

    public String getBuyerSpaceId() {
        return this.f23918m;
    }

    public String getBuyerSpaceUuId() {
        return this.f23924s;
    }

    public String getBzComponentSsid() {
        return this.f23874E;
    }

    public String getCacheTime() {
        return this.f23909g0;
    }

    public String getCallBackStrategyUuid() {
        return this.f23892W;
    }

    public String getChannelFilterSsid() {
        return this.f23875F;
    }

    public String getClickType() {
        return this.f23889T;
    }

    public String getComplain() {
        return this.f23895Z;
    }

    public String getComponentSsid() {
        return this.f23873D;
    }

    public String getCsjVersion() {
        return this.f23927v;
    }

    public String getDislikeUuid() {
        return this.f23893X;
    }

    public String getError() {
        return this.f23914j;
    }

    public String getErrorCode() {
        return this.f23920o;
    }

    public String getEulerAngleUuid() {
        return this.f23894Y;
    }

    public String getEventCode() {
        return this.f23902d;
    }

    public String getEventTime() {
        return this.f23912i;
    }

    public String getExtra() {
        return this.f23919n;
    }

    public String getForwardId() {
        return this.f23921p;
    }

    public String getFullScreenClickUuid() {
        return this.f23880K;
    }

    public String getGdtVersion() {
        return this.f23926u;
    }

    public String getGmVersion() {
        return this.f23931z;
    }

    public String getHighestLossPrice() {
        return this.f23899b0;
    }

    public String getImbVersion() {
        return this.f23930y;
    }

    public String getIsCacheAd() {
        return this.f23907f0;
    }

    public String getIsClickEye() {
        return this.f23884O;
    }

    public String getIsFiveVersion() {
        return this.f23915j0;
    }

    public String getIsImageSpeed() {
        return this.f23913i0;
    }

    public String getIsLink() {
        return this.f23883N;
    }

    public String getJdVersion() {
        return this.f23870A;
    }

    public String getKsVersion() {
        return this.f23928w;
    }

    public String getLevel() {
        return this.f23923r;
    }

    public String getLossReason() {
        return this.f23905e0;
    }

    public String getMtgVersion() {
        return this.f23871B;
    }

    public String getNativeRuleUuid() {
        return this.f23911h0;
    }

    public String getParentId() {
        return this.f23922q;
    }

    public String getPlatformFilterSsid() {
        return this.f23872C;
    }

    public String getRegionalClickUuid() {
        return this.f23881L;
    }

    public String getRenderViewSsid() {
        return this.f23876G;
    }

    public String getReqId() {
        return this.f23900c;
    }

    public String getReserveTime() {
        return this.f23910h;
    }

    public String getRollViewUuid() {
        return this.f23879J;
    }

    public String getScrollClickUuid() {
        return this.f23877H;
    }

    public String getSecondPrice() {
        return this.f23901c0;
    }

    public String getSessionID() {
        return this.f23898b;
    }

    public String getShakeViewUuid() {
        return this.f23878I;
    }

    public String getSkipType() {
        return this.f23925t;
    }

    public String getSpaceId() {
        return this.f23908g;
    }

    public String getTaskReqUrl() {
        return this.f23891V;
    }

    public String getUrl() {
        return this.f23896a;
    }

    public String getWinPrice() {
        return this.f23897a0;
    }

    public void setAdType(String str) {
        this.f23904e = str;
    }

    public void setAdnId(String str) {
        this.f23903d0 = str;
    }

    public void setAppId(String str) {
        this.f23906f = str;
    }

    public void setAppLinkId(String str) {
        this.f23882M = str;
    }

    public void setAppLinks(String str) {
        this.f23890U = str;
    }

    public void setBaiduVersion(String str) {
        this.f23929x = str;
    }

    public void setBeiZiBaseId(String str) {
        this.f23885P = str;
    }

    public void setBeiZiPrice(String str) {
        this.f23887R = str;
    }

    public void setBeiZiSrcType(int i) {
        this.f23886Q = i;
    }

    public void setBidPrice(String str) {
        this.f23888S = str;
    }

    public void setBuyerAppId(String str) {
        this.f23917l = str;
    }

    public void setBuyerId(String str) {
        this.f23916k = str;
    }

    public void setBuyerSpaceId(String str) {
        this.f23918m = str;
    }

    public void setBuyerSpaceUuId(String str) {
        this.f23924s = str;
    }

    public void setBzComponentSsid(String str) {
        this.f23874E = str;
    }

    public void setCacheTime(String str) {
        this.f23909g0 = str;
    }

    public void setCallBackStrategyUuid(String str) {
        this.f23892W = str;
    }

    public void setChannelFilterSsid(String str) {
        this.f23875F = str;
    }

    public void setClickType(String str) {
        this.f23889T = str;
    }

    public void setComplain(String str) {
        this.f23895Z = str;
    }

    public void setComponentSsid(String str) {
        this.f23873D = str;
    }

    public void setCsjVersion(String str) {
        this.f23927v = str;
    }

    public void setDislikeUuid(String str) {
        this.f23893X = str;
    }

    public void setError(String str) {
        this.f23914j = str;
    }

    public void setErrorCode(String str) {
        this.f23920o = str;
    }

    public void setEulerAngleUuid(String str) {
        this.f23894Y = str;
    }

    public void setEventCode(String str) {
        this.f23902d = str;
    }

    public void setEventTime(String str) {
        this.f23912i = str;
    }

    public void setExtra(String str) {
        this.f23919n = str;
    }

    public void setForwardId(String str) {
        this.f23921p = str;
    }

    public void setFullScreenClickUuid(String str) {
        this.f23880K = str;
    }

    public void setGdtVersion(String str) {
        this.f23926u = str;
    }

    public void setGmVersion(String str) {
        this.f23931z = str;
    }

    public void setHighestLossPrice(String str) {
        this.f23899b0 = str;
    }

    public void setImbVersion(String str) {
        this.f23930y = str;
    }

    public void setIsCacheAd(String str) {
        this.f23907f0 = str;
    }

    public void setIsClickEye(String str) {
        this.f23884O = str;
    }

    public void setIsFiveVersion(String str) {
        this.f23915j0 = str;
    }

    public void setIsImageSpeed(String str) {
        this.f23913i0 = str;
    }

    public void setIsLink(String str) {
        this.f23883N = str;
    }

    public void setJdVersion(String str) {
        this.f23870A = str;
    }

    public void setKsVersion(String str) {
        this.f23928w = str;
    }

    public void setLevel(String str) {
        this.f23923r = str;
    }

    public void setLossReason(String str) {
        this.f23905e0 = str;
    }

    public void setMtgVersion(String str) {
        this.f23871B = str;
    }

    public void setNativeRuleUuid(String str) {
        this.f23911h0 = str;
    }

    public void setParentId(String str) {
        this.f23922q = str;
    }

    public void setPlatformFilterSsid(String str) {
        this.f23872C = str;
    }

    public void setRegionalClickUuid(String str) {
        this.f23881L = str;
    }

    public void setRenderViewSsid(String str) {
        this.f23876G = str;
    }

    public void setReqId(String str) {
        this.f23900c = str;
    }

    public void setReserveTime(String str) {
        this.f23910h = str;
    }

    public void setRollViewUuid(String str) {
        this.f23879J = str;
    }

    public void setScrollClickUuid(String str) {
        this.f23877H = str;
    }

    public void setSecondPrice(String str) {
        this.f23901c0 = str;
    }

    public void setSessionID(String str) {
        this.f23898b = str;
    }

    public void setShakeViewUuid(String str) {
        this.f23878I = str;
    }

    public void setSkipType(String str) {
        this.f23925t = str;
    }

    public void setSpaceId(String str) {
        this.f23908g = str;
    }

    public void setTaskReqUrl(String str) {
        this.f23891V = str;
    }

    public void setUrl(String str) {
        this.f23896a = str;
    }

    public void setWinPrice(String str) {
        this.f23897a0 = str;
    }

    @NonNull
    public String toString() {
        return "EventBean{url='" + this.f23896a + DinamicTokenizer.TokenSQ + ", sessionID='" + this.f23898b + DinamicTokenizer.TokenSQ + ", reqId='" + this.f23900c + DinamicTokenizer.TokenSQ + ", eventCode='" + this.f23902d + DinamicTokenizer.TokenSQ + ", adType='" + this.f23904e + DinamicTokenizer.TokenSQ + ", appId='" + this.f23906f + DinamicTokenizer.TokenSQ + ", spaceId='" + this.f23908g + DinamicTokenizer.TokenSQ + ", reserveTime='" + this.f23910h + DinamicTokenizer.TokenSQ + ", eventTime='" + this.f23912i + DinamicTokenizer.TokenSQ + ", error='" + this.f23914j + DinamicTokenizer.TokenSQ + ", buyerId='" + this.f23916k + DinamicTokenizer.TokenSQ + ", buyerAppId='" + this.f23917l + DinamicTokenizer.TokenSQ + ", buyerSpaceId='" + this.f23918m + DinamicTokenizer.TokenSQ + ", extra='" + this.f23919n + DinamicTokenizer.TokenSQ + ", errorCode='" + this.f23920o + DinamicTokenizer.TokenSQ + ", forwardId='" + this.f23921p + DinamicTokenizer.TokenSQ + ", parentId='" + this.f23922q + DinamicTokenizer.TokenSQ + ", level='" + this.f23923r + DinamicTokenizer.TokenSQ + ", buyerSpaceUuId='" + this.f23924s + DinamicTokenizer.TokenSQ + ", skipType='" + this.f23925t + DinamicTokenizer.TokenSQ + ", gdtVersion='" + this.f23926u + DinamicTokenizer.TokenSQ + ", csjVersion='" + this.f23927v + DinamicTokenizer.TokenSQ + ", ksVersion='" + this.f23928w + DinamicTokenizer.TokenSQ + ", baiduVersion='" + this.f23929x + DinamicTokenizer.TokenSQ + ", imbVersion='" + this.f23930y + DinamicTokenizer.TokenSQ + ", platformFilterSsid='" + this.f23872C + DinamicTokenizer.TokenSQ + ", componentSsid='" + this.f23873D + DinamicTokenizer.TokenSQ + ", bzComponentSsid='" + this.f23874E + DinamicTokenizer.TokenSQ + ", channelFilterSsid='" + this.f23875F + DinamicTokenizer.TokenSQ + ", renderViewSsid='" + this.f23876G + DinamicTokenizer.TokenSQ + ", appLinkId='" + this.f23882M + DinamicTokenizer.TokenSQ + ", isLink='" + this.f23883N + DinamicTokenizer.TokenSQ + ", isClickEye='" + this.f23884O + DinamicTokenizer.TokenSQ + ", beiZiBaseId='" + this.f23885P + DinamicTokenizer.TokenSQ + ", beiZiSrcType=" + this.f23886Q + ", beiZiPrice='" + this.f23887R + DinamicTokenizer.TokenSQ + ", clickType='" + this.f23889T + DinamicTokenizer.TokenSQ + ", appLinks='" + this.f23890U + DinamicTokenizer.TokenSQ + ", taskReqUrl='" + this.f23891V + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public EventBean m86984clone() throws CloneNotSupportedException {
        return (EventBean) super.clone();
    }

    public EventBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.f23898b = str;
        this.f23900c = str2;
        this.f23902d = str3;
        this.f23904e = str4;
        this.f23906f = str5;
        this.f23908g = str6;
        this.f23910h = str7;
        this.f23912i = str8;
        this.f23914j = str9;
        this.f23916k = "";
        this.f23917l = "";
        this.f23918m = "";
        this.f23919n = str10;
    }

    public EventBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.f23898b = str;
        this.f23900c = str2;
        this.f23902d = str3;
        this.f23904e = str4;
        this.f23906f = str5;
        this.f23908g = str6;
        this.f23910h = str7;
        this.f23912i = str8;
        this.f23914j = str9;
        this.f23916k = str10;
        this.f23917l = str11;
        this.f23918m = str12;
    }

    public EventBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
        this.f23898b = str;
        this.f23900c = str2;
        this.f23902d = str3;
        this.f23904e = str4;
        this.f23906f = str5;
        this.f23908g = str6;
        this.f23910h = str7;
        this.f23912i = str8;
        this.f23914j = str9;
        this.f23920o = str10;
        this.f23916k = str11;
        this.f23917l = str12;
        this.f23918m = str13;
    }

    public EventBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f23898b = str;
        this.f23900c = str2;
        this.f23902d = str3;
        this.f23904e = str4;
        this.f23906f = str5;
        this.f23908g = str6;
        this.f23910h = str7;
        this.f23912i = str8;
        this.f23914j = str9;
        this.f23882M = str10;
        this.f23883N = str11;
        this.f23916k = "";
        this.f23917l = "";
        this.f23918m = "";
    }

    public EventBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, boolean z) {
        this.f23898b = str;
        this.f23900c = str2;
        this.f23902d = str3;
        this.f23904e = str4;
        this.f23906f = str5;
        this.f23908g = str6;
        this.f23910h = str7;
        this.f23912i = str8;
        this.f23914j = str9;
        this.f23916k = "";
        this.f23917l = "";
        this.f23918m = "";
        this.f23890U = str10;
        this.f23891V = str11;
    }
}
