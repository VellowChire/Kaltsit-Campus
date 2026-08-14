package com.anythink.core.common.inner.mixad.p134e;

import android.util.Log;
import com.anythink.core.api.ATAdAppInfo;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p145l.p156g.C4848d;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.e.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4723a extends AbstractC4681w implements Serializable {

    /* JADX INFO: renamed from: a */
    final String f14012a;

    @Override // com.anythink.core.common.p121h.AbstractC4681w
    /* JADX INFO: renamed from: E */
    public final boolean mo10451E() {
        return true;
    }

    @Override // com.anythink.core.common.p121h.AbstractC4681w
    /* JADX INFO: renamed from: a */
    public final int mo9201a() {
        return 10;
    }

    public C4723a(C4848d c4848d) {
        String simpleName = C4723a.class.getSimpleName();
        this.f14012a = simpleName;
        m10512n(c4848d.getIconImageUrl());
        Double starRating = c4848d.getStarRating();
        if (starRating != null) {
            m10496i(starRating.intValue());
        }
        m10518p(c4848d.getMainImageUrl());
        m10506l(c4848d.getTitle());
        m10522r(c4848d.getCallToActionText());
        m10509m(c4848d.getDescriptionText());
        m10520q(c4848d.getAdChoiceIconUrl());
        m10475a(c4848d.getAdLogo());
        m10450E(c4848d.getAdFrom());
        m10448D(c4848d.getWarning());
        m10447C(c4848d.getDomain());
        ATAdAppInfo adAppInfo = c4848d.getAdAppInfo();
        if (adAppInfo != null) {
            if (C4569s.m8182b().m8231H()) {
                Log.i(simpleName, "AdAppInfo:" + c4848d.getAdAppInfo().toString());
            }
            m10534x(adAppInfo.getPublisher());
            m10536y(adAppInfo.getAppVersion());
            m10538z(adAppInfo.getAppPrivacyUrl());
            m10443A(adAppInfo.getAppPermissonUrl());
            m10480c(adAppInfo.getFunctionUrl());
        }
        m10476a(new C4725c(c4848d));
    }

    @Override // com.anythink.core.common.p121h.AbstractC4681w
    /* JADX INFO: renamed from: b */
    public final List<String> mo9211b(AbstractC4683y abstractC4683y) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m10510n());
        return arrayList;
    }

    @Override // com.anythink.core.common.p121h.AbstractC4681w
    /* JADX INFO: renamed from: c */
    public final List<String> mo9213c(AbstractC4683y abstractC4683y) {
        return new ArrayList();
    }

    @Override // com.anythink.core.common.p121h.AbstractC4681w
    /* JADX INFO: renamed from: h */
    public final String mo9215h() {
        return "";
    }

    public String toString() {
        return "ThirdPartyAdContent{, offerId='" + this.f13625m + DinamicTokenizer.TokenSQ + ", creativeId='" + this.f13626n + DinamicTokenizer.TokenSQ + ", title='" + this.f13627o + DinamicTokenizer.TokenSQ + ", desc='" + this.f13628p + DinamicTokenizer.TokenSQ + ", iconUrl='" + this.f13629q + DinamicTokenizer.TokenSQ + ", mainImageUrl='" + this.f13630r + DinamicTokenizer.TokenSQ + ", endCardImageUrl='" + this.f13631s + DinamicTokenizer.TokenSQ + ", adChoiceUrl='" + this.f13632t + DinamicTokenizer.TokenSQ + ", ctaText='" + this.f13633u + DinamicTokenizer.TokenSQ + ", videoUrl='" + this.f13634v + DinamicTokenizer.TokenSQ + ", previewUrl='" + this.f13635w + DinamicTokenizer.TokenSQ + ", deeplinkUrl='" + this.f13636x + DinamicTokenizer.TokenSQ + ", clickUrl='" + this.f13637y + DinamicTokenizer.TokenSQ + ", pkgName='" + this.f13638z + DinamicTokenizer.TokenSQ + ", unitType=" + this.f13573A + ", clickType=" + this.f13574D + ", rating=" + this.f13575E + ", adLogoTitle='" + this.f13576F + DinamicTokenizer.TokenSQ + ", offerNetworkFirmId=" + this.f13577G + ", jumpUrl='" + this.f13578H + DinamicTokenizer.TokenSQ + ", publisher='" + this.f13579I + DinamicTokenizer.TokenSQ + ", appVersion='" + this.f13580J + DinamicTokenizer.TokenSQ + ", privacyUrl='" + this.f13581K + DinamicTokenizer.TokenSQ + ", permissionUrl='" + this.f13582L + DinamicTokenizer.TokenSQ + ", functionUrl='" + this.f13583M + DinamicTokenizer.TokenSQ + ", templateVersion='" + this.f13584N + DinamicTokenizer.TokenSQ + ", adLogo=" + this.f13585O + ", baseAdSetting=" + this.f13586P + ", requestId='" + this.f13587Q + DinamicTokenizer.TokenSQ + ", webControlObject='" + this.f13588R + DinamicTokenizer.TokenSQ + ", protocolType=" + this.f13589S + ", offerHtml='" + this.f13590T + DinamicTokenizer.TokenSQ + ", offerUrl='" + this.f13591U + DinamicTokenizer.TokenSQ + ", wxUserName='" + this.f13592V + DinamicTokenizer.TokenSQ + ", wxPath='" + this.f13593W + DinamicTokenizer.TokenSQ + ", offerWidth=" + this.f13594X + ", offerHeight=" + this.f13595Y + ", mApkDownloadStatus=" + this.f13596Z + ", mNativeMainImageWidth=" + this.f13598aa + ", mNativeMainImageHeight=" + this.f13599ab + ", mVideoWidth=" + this.f13600ac + ", mVideoHeight=" + this.f13601ad + ", mVideoDuration=" + this.f13602ae + ", deeplinkPackageInstallState=" + this.f13603af + ", mraidJSUrl='" + this.f13605ah + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
