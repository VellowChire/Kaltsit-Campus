package com.kwad.sdk;

import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.network.idc.C15090a;

/* JADX INFO: renamed from: com.kwad.sdk.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C15352i {
    /* JADX INFO: renamed from: EI */
    public static String m69947EI() {
        String str = "https://" + C15090a.m68628Mo().m68645Z("api", "open.e.kuaishou.com");
        C14513d.m67002f(DevelopMangerComponents.class);
        return str;
    }

    /* JADX INFO: renamed from: EJ */
    private static String m69948EJ() {
        String str = "https://" + C15090a.m68628Mo().m68645Z("eapi", "api.e.kuaishou.com");
        C14513d.m67002f(DevelopMangerComponents.class);
        return str;
    }

    /* JADX INFO: renamed from: EK */
    public static String m69949EK() {
        return m69947EI() + "/rest/e/v3/open/univ";
    }

    /* JADX INFO: renamed from: EL */
    public static String m69950EL() {
        return m69947EI() + "/rest/e/v4/open/univ";
    }

    /* JADX INFO: renamed from: EM */
    public static String m69951EM() {
        return m69947EI() + "/rest/e/open/user/follow";
    }

    /* JADX INFO: renamed from: EN */
    public static String m69952EN() {
        return m69948EJ() + "/rest/e/v1/x7coupon/receive";
    }

    /* JADX INFO: renamed from: EO */
    public static String m69953EO() {
        return m69947EI() + "/rest/e/v4/open/univ/bidding";
    }

    /* JADX INFO: renamed from: EP */
    public static String m69954EP() {
        return m69947EI() + "/rest/e/v4/open/univ/getMaterial";
    }

    /* JADX INFO: renamed from: EQ */
    public static String m69955EQ() {
        return m69947EI() + "/rest/e/v3/open/logBatch";
    }

    /* JADX INFO: renamed from: ER */
    public static String m69956ER() {
        return m69947EI() + "/rest/e/v3/open/config";
    }

    /* JADX INFO: renamed from: ES */
    public static String m69957ES() {
        return m69947EI() + "/rest/e/v3/open/callback";
    }

    /* JADX INFO: renamed from: ET */
    public static String m69958ET() {
        return m69947EI() + "/rest/e/v3/open/crashLog";
    }

    /* JADX INFO: renamed from: EU */
    public static String m69959EU() {
        return m69947EI() + "/rest/e/v3/open/appCheck";
    }

    /* JADX INFO: renamed from: EV */
    public static String m69960EV() {
        return m69947EI() + "/rest/e/v3/open/collect";
    }

    /* JADX INFO: renamed from: cN */
    public static String m69978cN(String str) {
        return str + "/rest/e/system/speed";
    }

    /* JADX INFO: renamed from: EW */
    public static String m69961EW() {
        return m69947EI() + "/rest/e/v3/open/checkReward";
    }

    /* JADX INFO: renamed from: EX */
    public static String m69962EX() {
        return m69947EI() + "/rest/e/v3/open/rewardFraudVerify";
    }

    /* JADX INFO: renamed from: EY */
    public static String m69963EY() {
        return m69947EI() + "/rest/e/v3/open/kwaiGeoLocation";
    }

    /* JADX INFO: renamed from: EZ */
    public static String m69964EZ() {
        return m69947EI() + "/rest/e/v3/open/getMiMarketUrl";
    }

    /* JADX INFO: renamed from: Fa */
    public static String m69965Fa() {
        return m69947EI() + "/rest/e/v3/open/user/auth";
    }

    /* JADX INFO: renamed from: Fb */
    public static String m69966Fb() {
        return "https://style-browse-openapi.test.gifshow.com//rest/e/internal/adBrowse";
    }

    /* JADX INFO: renamed from: Fc */
    public static String m69967Fc() {
        return m69947EI() + "/rest/e/v3/open/conversionStatus";
    }

    /* JADX INFO: renamed from: Fd */
    public static String m69968Fd() {
        return m69947EI() + "/rest/e/v3/open/uaid";
    }

    /* JADX INFO: renamed from: Fe */
    public static String m69969Fe() {
        return "https://msg.cmpassport.com/h5/uaidAdGetMobile";
    }

    /* JADX INFO: renamed from: Ff */
    public static String m69970Ff() {
        return m69947EI() + "/rest/e/v3/open/sdk/warmup";
    }

    /* JADX INFO: renamed from: Fg */
    public static String m69971Fg() {
        return m69947EI() + "/rest/e/open/live/like/send";
    }

    /* JADX INFO: renamed from: Fh */
    public static String m69972Fh() {
        return m69947EI() + "/rest/e/open/live/comment/history";
    }

    /* JADX INFO: renamed from: Fi */
    public static String m69973Fi() {
        return m69947EI() + "/rest/e/open/live/comment/send";
    }

    /* JADX INFO: renamed from: Fj */
    public static String m69974Fj() {
        return m69947EI() + "/rest/e/open/live/startPlay";
    }

    /* JADX INFO: renamed from: Fk */
    public static String m69975Fk() {
        return m69947EI() + "/rest/e/open/live/stop";
    }

    /* JADX INFO: renamed from: Fl */
    public static String m69976Fl() {
        return m69947EI() + "/rest/e/open/live/newPlayurl";
    }

    /* JADX INFO: renamed from: Fm */
    public static String m69977Fm() {
        return m69947EI() + "/rest/e/open/emotion/package";
    }
}
