package com.kwad.components.p890ad.reward.model;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.p890ad.reward.p954n.C13370r;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15135d;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.CouponInfo;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.model.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13343a {
    private String liveStartTime;

    @Nullable
    private C13609d mApkDownloadHelper;
    private String originPrice;
    private int playableStyle;
    private String price;

    /* JADX INFO: renamed from: tT */
    private String f56833tT;

    /* JADX INFO: renamed from: tU */
    private String f56834tU;
    private String title;

    /* JADX INFO: renamed from: vO */
    private List<String> f56835vO;

    /* JADX INFO: renamed from: vP */
    private String f56836vP;

    /* JADX INFO: renamed from: vQ */
    private String f56837vQ;

    /* JADX INFO: renamed from: vR */
    private String f56838vR;

    /* JADX INFO: renamed from: vS */
    private boolean f56839vS;

    /* JADX INFO: renamed from: vT */
    private String f56840vT;

    /* JADX INFO: renamed from: vU */
    private String f56841vU = "查看详情";

    /* JADX INFO: renamed from: vV */
    private String f56842vV = "立即预约";

    /* JADX INFO: renamed from: vW */
    private List<String> f56843vW;

    /* JADX INFO: renamed from: vX */
    @Nullable
    private AdTemplate f56844vX;

    @Nullable
    /* JADX INFO: renamed from: V */
    public static C13343a m61292V(AdTemplate adTemplate) {
        CouponInfo firstCouponList;
        if (adTemplate == null) {
            return null;
        }
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        AdProductInfo adProductInfoM68963dc = C15132a.m68963dc(adInfoM69168eO);
        C13343a c13343a = new C13343a();
        String name = adProductInfoM68963dc.getName();
        c13343a.title = name;
        if (TextUtils.isEmpty(name)) {
            c13343a.title = C15132a.m68794aD(adInfoM69168eO);
        }
        c13343a.f56833tT = adProductInfoM68963dc.getIcon();
        c13343a.f56834tU = C15132a.m68791aA(adInfoM69168eO);
        c13343a.price = adProductInfoM68963dc.getPrice();
        c13343a.originPrice = adProductInfoM68963dc.getOriginPrice();
        if (!adProductInfoM68963dc.isCouponListEmpty() && (firstCouponList = adProductInfoM68963dc.getFirstCouponList()) != null) {
            c13343a.m61291U(CouponInfo.jinniuFormatCoupon(firstCouponList));
            c13343a.m61290T(firstCouponList.getFormattedJinniuPrefix());
        }
        return c13343a;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static C13343a m61294a(C13370r c13370r, boolean z) {
        AdTemplate adTemplate;
        if (c13370r == null || (adTemplate = c13370r.getAdTemplate()) == null) {
            return null;
        }
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        C13343a c13343a = new C13343a();
        c13343a.title = C15132a.m68945cs(adInfoM69168eO);
        c13343a.f56833tT = C15132a.m68948cv(adInfoM69168eO);
        c13343a.f56834tU = C15132a.m68791aA(adInfoM69168eO);
        c13343a.f56835vO = C15135d.m69154eF(adTemplate);
        c13343a.f56836vP = C15132a.m68801aK(adInfoM69168eO);
        c13343a.playableStyle = C15136e.m69194o(adTemplate, z);
        c13343a.f56844vX = adTemplate;
        c13343a.mApkDownloadHelper = c13370r.m61502iv();
        return c13343a;
    }

    @Nullable
    /* JADX INFO: renamed from: W */
    public static C13343a m61293W(AdTemplate adTemplate) {
        AdMatrixInfo.MerchantLiveReservationInfo merchantLiveReservationInfoM69035dU = C15133b.m69035dU(adTemplate);
        C13343a c13343a = new C13343a();
        c13343a.f56833tT = merchantLiveReservationInfoM69035dU.userHeadUrl;
        c13343a.liveStartTime = merchantLiveReservationInfoM69035dU.liveStartTime;
        c13343a.title = merchantLiveReservationInfoM69035dU.title;
        c13343a.f56839vS = merchantLiveReservationInfoM69035dU.needShowSubscriberCount();
        c13343a.f56840vT = merchantLiveReservationInfoM69035dU.getFormattedLiveSubscribeCount();
        c13343a.f56843vW = merchantLiveReservationInfoM69035dU.bookUserUrlList;
        AdMatrixInfo.MerchantLiveReservationInfo.LiveReservationPlayEndInfo liveReservationPlayEndInfo = merchantLiveReservationInfoM69035dU.playEndCard;
        c13343a.f56841vU = liveReservationPlayEndInfo.detailBtnTitle;
        c13343a.f56842vV = liveReservationPlayEndInfo.reservationBtnTitle;
        c13343a.f56844vX = adTemplate;
        return c13343a;
    }

    /* JADX INFO: renamed from: hA */
    public final String m61295hA() {
        return this.f56833tT;
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: hB */
    public final String m61296hB() {
        return this.f56834tU;
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getOriginPrice() {
        return this.originPrice;
    }

    /* JADX INFO: renamed from: is */
    public final String m61301is() {
        return this.f56838vR;
    }

    /* JADX INFO: renamed from: it */
    public final String m61302it() {
        return this.f56837vQ;
    }

    /* JADX INFO: renamed from: T */
    private void m61290T(String str) {
        this.f56837vQ = str;
    }

    /* JADX INFO: renamed from: U */
    private void m61291U(String str) {
        this.f56838vR = str;
    }

    @Nullable
    /* JADX INFO: renamed from: iu */
    public final AdTemplate m61303iu() {
        return this.f56844vX;
    }

    @Nullable
    /* JADX INFO: renamed from: iv */
    public final C13609d m61304iv() {
        return this.mApkDownloadHelper;
    }

    /* JADX INFO: renamed from: iw */
    public final List<String> m61305iw() {
        return this.f56835vO;
    }

    /* JADX INFO: renamed from: ix */
    public final boolean m61306ix() {
        List<String> list = this.f56835vO;
        return list == null || list.size() == 0;
    }

    /* JADX INFO: renamed from: iy */
    public final int m61307iy() {
        return this.playableStyle;
    }

    /* JADX INFO: renamed from: iz */
    public final String m61308iz() {
        return this.f56840vT;
    }

    /* JADX INFO: renamed from: iA */
    public final String m61297iA() {
        return this.f56842vV;
    }

    /* JADX INFO: renamed from: iB */
    public final boolean m61298iB() {
        return this.f56839vS;
    }

    /* JADX INFO: renamed from: iC */
    public final List<String> m61299iC() {
        return this.f56843vW;
    }

    /* JADX INFO: renamed from: iE */
    public final String m61300iE() {
        return this.liveStartTime;
    }
}
