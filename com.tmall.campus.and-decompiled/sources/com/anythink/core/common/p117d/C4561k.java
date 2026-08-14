package com.anythink.core.common.p117d;

import android.text.TextUtils;
import android.util.Pair;
import com.amap.api.services.district.DistrictSearchQuery;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATCustomContentResult;
import com.anythink.core.api.ATRewardInfo;
import com.anythink.core.api.ATSDKUtils;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.basead.adx.api.IATAdxHandler;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p121h.C4602aa;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p202v.C5175af;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.C5205s;
import com.anythink.core.p215e.C5273l;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.d.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C4561k extends ATAdInfo {

    /* JADX INFO: renamed from: D */
    private Map<String, Object> f11627D;

    /* JADX INFO: renamed from: I */
    private Map<String, Object> f11632I;

    /* JADX INFO: renamed from: L */
    private double f11635L;

    /* JADX INFO: renamed from: a */
    private ATBaseAdAdapter f11645a;

    /* JADX INFO: renamed from: b */
    private Pair<Integer, String> f11646b;

    /* JADX INFO: renamed from: g */
    private double f11651g;

    /* JADX INFO: renamed from: h */
    private String f11652h;

    /* JADX INFO: renamed from: i */
    private String f11653i;

    /* JADX INFO: renamed from: j */
    private int f11654j;

    /* JADX INFO: renamed from: n */
    private Double f11658n;

    /* JADX INFO: renamed from: c */
    private int f11647c = -1;

    /* JADX INFO: renamed from: d */
    private String f11648d = "";

    /* JADX INFO: renamed from: e */
    private int f11649e = -1;

    /* JADX INFO: renamed from: f */
    private double f11650f = 0.0d;

    /* JADX INFO: renamed from: k */
    private int f11655k = 0;

    /* JADX INFO: renamed from: l */
    private String f11656l = "";

    /* JADX INFO: renamed from: m */
    private Double f11657m = Double.valueOf(0.0d);

    /* JADX INFO: renamed from: o */
    private String f11659o = "";

    /* JADX INFO: renamed from: p */
    private String f11660p = "";

    /* JADX INFO: renamed from: q */
    private String f11661q = "";

    /* JADX INFO: renamed from: r */
    private String f11662r = "";

    /* JADX INFO: renamed from: s */
    private String f11663s = "unknow";

    /* JADX INFO: renamed from: t */
    private String f11664t = "Network";

    /* JADX INFO: renamed from: u */
    private String f11665u = "";

    /* JADX INFO: renamed from: v */
    private int f11666v = 1;

    /* JADX INFO: renamed from: w */
    private int f11667w = 0;

    /* JADX INFO: renamed from: x */
    private String f11668x = "";

    /* JADX INFO: renamed from: y */
    private String f11669y = "";

    /* JADX INFO: renamed from: z */
    private int f11670z = 0;

    /* JADX INFO: renamed from: A */
    private String f11624A = "";

    /* JADX INFO: renamed from: B */
    private String f11625B = "";

    /* JADX INFO: renamed from: C */
    private Map<String, Object> f11626C = null;

    /* JADX INFO: renamed from: E */
    private String f11628E = "";

    /* JADX INFO: renamed from: F */
    private int f11629F = 0;

    /* JADX INFO: renamed from: G */
    private String f11630G = "";

    /* JADX INFO: renamed from: H */
    private int f11631H = 0;

    /* JADX INFO: renamed from: J */
    private int f11633J = 1;

    /* JADX INFO: renamed from: K */
    private String f11634K = "";

    /* JADX INFO: renamed from: M */
    private IATAdxHandler f11636M = null;

    /* JADX INFO: renamed from: N */
    private int f11637N = -1;

    /* JADX INFO: renamed from: O */
    private String f11638O = "";

    /* JADX INFO: renamed from: Q */
    private String f11640Q = "";

    /* JADX INFO: renamed from: R */
    private String f11641R = "";

    /* JADX INFO: renamed from: P */
    private Map<String, String> f11639P = new HashMap();

    /* JADX INFO: renamed from: S */
    private String f11642S = "";

    /* JADX INFO: renamed from: U */
    private ATCustomContentResult f11644U = null;

    /* JADX INFO: renamed from: T */
    private int f11643T = 0;

    @Override // com.anythink.core.api.ATAdInfo
    public final int getNetworkFirmId() {
        return this.f11647c;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getAdsourceId() {
        return this.f11648d;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final int getAdsourceIndex() {
        return this.f11649e;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final double getEcpm() {
        return this.f11650f;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.d.k$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f11671a;

        static {
            int[] iArr = new int[ATAdConst.CURRENCY.values().length];
            f11671a = iArr;
            try {
                iArr[ATAdConst.CURRENCY.RMB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11671a[ATAdConst.CURRENCY.RMB_CENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11671a[ATAdConst.CURRENCY.USD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final double getEcpm(ATAdConst.CURRENCY currency) {
        double d;
        double rmbChangeToUsdRate;
        int i = AnonymousClass1.f11671a[currency.ordinal()];
        if (i == 1) {
            return this.f11651g;
        }
        if (i == 2) {
            d = this.f11651g;
            rmbChangeToUsdRate = 100.0d;
        } else if (i == 3) {
            String str = this.f11659o;
            if (str != null && str.equalsIgnoreCase(C4559i.k.f11438b)) {
                d = this.f11650f;
                rmbChangeToUsdRate = ATSDKUtils.getRmbChangeToUsdRate();
            } else {
                return this.f11650f;
            }
        } else {
            return getEcpmWithCurrency(currency);
        }
        return d * rmbChangeToUsdRate;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getEncEcpmInfo() {
        return this.f11652h;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getRmbEncEcpmInfo() {
        return this.f11653i;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final Double getPublisherRevenue() {
        return this.f11657m;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final Double getPublisherRevenue(ATAdConst.CURRENCY currency) {
        int i = AnonymousClass1.f11671a[currency.ordinal()];
        if (i == 1) {
            return this.f11658n;
        }
        if (i == 2) {
            return Double.valueOf(this.f11658n.doubleValue() * 100.0d);
        }
        if (i == 3) {
            String str = this.f11659o;
            if (str != null && str.equalsIgnoreCase(C4559i.k.f11438b)) {
                return Double.valueOf(this.f11657m.doubleValue() * ATSDKUtils.getRmbChangeToUsdRate());
            }
            return this.f11657m;
        }
        return getPublisherRevenue();
    }

    @Override // com.anythink.core.api.ATAdInfo
    @Deprecated
    public final double getEcpmWithCurrency(ATAdConst.CURRENCY currency) {
        return C5205s.m14709a(this.f11650f, C5205s.m14710a(this.f11659o), currency);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007f  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static C4561k m8133a(C4561k c4561k, C4672n c4672n, int i) {
        String str;
        ATRewardInfo aTRewardInfoM10136F;
        ATRewardInfo aTRewardInfo;
        C4602aa c4602aaM10232as;
        c4561k.f11647c = c4672n.m10173Y();
        c4561k.f11648d = c4672n.m10150M();
        c4561k.f11649e = c4672n.m10155P();
        c4561k.f11655k = c4672n.m10144J();
        c4561k.f11650f = c4672n.m10317p();
        c4561k.f11651g = c4672n.m10321q();
        if (c4672n.m10173Y() == 2 || c4672n.m10173Y() == 1) {
            c4561k.f11646b = new Pair<>(Integer.valueOf(c4672n.m10173Y()), C5175af.m14324a(String.valueOf(c4561k.f11650f)));
        }
        if (c4672n.m10144J() == 1 && (c4602aaM10232as = c4672n.m10232as()) != null) {
            if (i == 0) {
                if (c4602aaM10232as.f12387h == 3) {
                    c4561k.f11650f = 0.0d;
                    c4561k.f11651g = 0.0d;
                }
            } else if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                            }
                        } else if (c4602aaM10232as.f12386g == 3) {
                        }
                    } else if (c4602aaM10232as.f12385f == 3) {
                    }
                } else if (c4602aaM10232as.f12384e == 3) {
                }
            } else if (c4602aaM10232as.f12383d == 3) {
            }
        }
        c4561k.f11652h = c4672n.m10325r();
        c4561k.f11653i = c4672n.m10329s();
        c4561k.f11654j = c4672n.m10333t();
        c4561k.f11635L = c4672n.m10261e();
        c4561k.f11659o = c4672n.m10341v();
        c4561k.f11656l = c4672n.m10357z();
        c4561k.f11657m = Double.valueOf(c4561k.f11650f / 1000.0d);
        c4561k.f11658n = Double.valueOf(c4561k.f11651g / 1000.0d);
        c4561k.f11660p = c4672n.m10128C();
        c4561k.f11662r = C5201o.m14639f(c4672n.m9534aQ());
        String strM9532aO = c4672n.m9532aO();
        String strM10272g = c4672n.m10272g();
        if (TextUtils.isEmpty(strM10272g) || TextUtils.equals(strM9532aO, strM10272g)) {
            str = "";
        } else {
            str = strM9532aO;
            strM9532aO = strM10272g;
        }
        c4561k.f11661q = strM9532aO;
        c4561k.f11634K = str;
        c4561k.f11663s = c4672n.m10125B();
        if (c4672n.m10173Y() == 35) {
            c4561k.f11664t = "Cross_Promotion";
        } else if (c4672n.m10173Y() == 66) {
            String strM10238ay = c4672n.m10238ay();
            strM10238ay.hashCode();
            switch (strM10238ay) {
                case "PA":
                    c4561k.f11664t = "Adx_pa";
                    break;
                case "PD":
                    c4561k.f11664t = "Adx_pd";
                    break;
                case "PDB":
                    c4561k.f11664t = "Adx_pdb";
                    break;
                default:
                    c4561k.f11664t = "Adx";
                    break;
            }
        } else {
            c4561k.f11664t = "Network";
        }
        c4561k.f11665u = c4672n.m10353y();
        c4561k.f11666v = c4672n.m10122A();
        c4561k.f11667w = c4672n.m10175Z();
        c4561k.f11668x = c4672n.f13306H;
        if (TextUtils.equals(C4559i.o.f11461b, c4561k.f11662r)) {
            Map<String, ATRewardInfo> mapM10134E = c4672n.m10134E();
            if (mapM10134E != null && mapM10134E.containsKey(c4561k.f11668x) && (aTRewardInfo = mapM10134E.get(c4561k.f11668x)) != null) {
                c4561k.f11669y = aTRewardInfo.rewardName;
                c4561k.f11670z = aTRewardInfo.rewardNumber;
            }
            if ((TextUtils.isEmpty(c4561k.f11669y) || c4561k.f11670z == 0) && (aTRewardInfoM10136F = c4672n.m10136F()) != null) {
                c4561k.f11669y = aTRewardInfoM10136F.rewardName;
                c4561k.f11670z = aTRewardInfoM10136F.rewardNumber;
            }
        }
        c4561k.f11625B = C4569s.m8182b().m8330n();
        c4561k.f11624A = C4569s.m8182b().m8332o();
        c4561k.f11626C = c4672n.m10138G();
        c4561k.f11628E = c4672n.m10312o();
        c4561k.f11629F = c4672n.m10206ae();
        c4561k.f11630G = c4672n.m9525aH();
        c4561k.f11631H = c4672n.m9530aM();
        Map<String, Object> mapM10287j = c4672n.m10287j();
        if (mapM10287j != null) {
            c4561k.f11632I = new HashMap(mapM10287j);
        }
        c4561k.f11633J = c4672n.m10282i();
        Map<String, String> mapM10226ao = c4672n.m10226ao();
        if (mapM10226ao != null) {
            c4561k.f11639P = new HashMap(mapM10226ao);
        }
        c4561k.f11640Q = c4672n.m9529aL();
        c4561k.f11641R = c4672n.m10224an();
        c4561k.f11642S = c4672n.m9533aP();
        c4561k.f11644U = c4672n.m10234au();
        c4561k.f11643T = C5201o.m14637e(c4672n.m10292k());
        return c4561k;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final int isHeaderBiddingAdsource() {
        return this.f11655k;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getShowId() {
        return this.f11656l;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getCurrency() {
        return this.f11659o;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getCountry() {
        return this.f11660p;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getTopOnPlacementId() {
        return this.f11661q;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getTopOnAdFormat() {
        return this.f11662r;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getPlacementId() {
        return this.f11661q;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getFormat() {
        return this.f11662r;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getEcpmPrecision() {
        return this.f11663s;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getAdNetworkType() {
        return this.f11664t;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getNetworkPlacementId() {
        return this.f11665u;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final int getEcpmLevel() {
        return this.f11666v;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final int getSegmentId() {
        return this.f11667w;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getScenarioId() {
        return this.f11668x;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getScenarioRewardName() {
        return this.f11669y;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final int getScenarioRewardNumber() {
        return this.f11670z;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getSubChannel() {
        return this.f11624A;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getChannel() {
        return this.f11625B;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getCustomRule() {
        if (this.f11626C != null) {
            return new JSONObject((Map<?, ?>) this.f11626C).toString();
        }
        return "";
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final Map<String, Object> getExtInfoMap() {
        return this.f11627D;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getRewardUserCustomData() {
        ATBaseAdAdapter aTBaseAdAdapter = this.f11645a;
        if (aTBaseAdAdapter != null) {
            return aTBaseAdAdapter.getUserCustomData();
        }
        return "";
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final Map<String, Object> getLocalExtra() {
        return this.f11632I;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getTpBidId() {
        return this.f11628E;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final int getABTestId() {
        return this.f11631H;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final int getDismissType() {
        return this.f11629F;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final int getPlacementType() {
        return this.f11633J;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getSharedPlacementId() {
        return this.f11634K;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final double getBidFloor() {
        return this.f11635L;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getWaterfallId() {
        return this.f11630G;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final IATAdxHandler getAdxHandler() {
        return this.f11636M;
    }

    /* JADX INFO: renamed from: a */
    public static C4561k m8128a(BaseAd baseAd, ATBaseAdAdapter aTBaseAdAdapter) {
        return m8129a(baseAd, aTBaseAdAdapter, 0);
    }

    /* JADX INFO: renamed from: a */
    public static C4561k m8129a(BaseAd baseAd, ATBaseAdAdapter aTBaseAdAdapter, int i) {
        if (baseAd != null) {
            C4561k c4561kM8132a = m8132a(m8134a(baseAd.getDetail(), i), aTBaseAdAdapter);
            c4561kM8132a.f11627D = baseAd.getNetworkInfoMap();
            return c4561kM8132a;
        }
        return new C4561k();
    }

    /* JADX INFO: renamed from: a */
    private static C4561k m8132a(C4561k c4561k, ATBaseAdAdapter aTBaseAdAdapter) {
        if (aTBaseAdAdapter != null) {
            c4561k.f11645a = aTBaseAdAdapter;
            c4561k.f11627D = aTBaseAdAdapter.getInternalNetworkInfoMap();
            c4561k.f11637N = c4561k.f11645a.getTrackingInfo().m10204ad();
            c4561k.f11638O = aTBaseAdAdapter.getAdCustomExt();
            try {
                if (c4561k.f11645a.getTrackingInfo().m10219ak()) {
                    c4561k.f11636M = c4561k.f11645a.getUnitGroupInfo().m9612Y().m8868i();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return c4561k;
    }

    /* JADX INFO: renamed from: a */
    public static C4561k m8130a(ATBaseAdAdapter aTBaseAdAdapter) {
        return m8131a(aTBaseAdAdapter, 0);
    }

    /* JADX INFO: renamed from: a */
    public static C4561k m8131a(ATBaseAdAdapter aTBaseAdAdapter, int i) {
        if (aTBaseAdAdapter != null) {
            return m8132a(m8134a(aTBaseAdAdapter.getTrackingInfo(), i), aTBaseAdAdapter);
        }
        return new C4561k();
    }

    /* JADX INFO: renamed from: a */
    public static C4561k m8136a(C4672n c4672n, ATBaseAdAdapter aTBaseAdAdapter, int i) {
        return m8132a(m8134a(c4672n, i), aTBaseAdAdapter);
    }

    /* JADX INFO: renamed from: a */
    public static C4561k m8135a(C4672n c4672n, ATBaseAdAdapter aTBaseAdAdapter) {
        return m8136a(c4672n, aTBaseAdAdapter, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m8137b(C4561k c4561k, C4672n c4672n, int i) {
        C4602aa c4602aaM10232as;
        c4561k.f11650f = c4672n.m10317p();
        c4561k.f11651g = c4672n.m10321q();
        if (c4672n.m10173Y() == 2 || c4672n.m10173Y() == 1) {
            c4561k.f11646b = new Pair<>(Integer.valueOf(c4672n.m10173Y()), C5175af.m14324a(String.valueOf(c4561k.f11650f)));
        }
        if (c4672n.m10144J() == 1 && (c4602aaM10232as = c4672n.m10232as()) != null) {
            if (i == 0) {
                if (c4602aaM10232as.f12387h != 3) {
                    return;
                }
            } else if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            if (c4602aaM10232as.f12386g != 3) {
                                return;
                            }
                        } else {
                            if (i != 5) {
                                return;
                            }
                            if (c4602aaM10232as.f12387h != 3) {
                            }
                        }
                    } else if (c4602aaM10232as.f12385f != 3) {
                        return;
                    }
                } else if (c4602aaM10232as.f12384e != 3) {
                    return;
                }
            } else if (c4602aaM10232as.f12383d != 3) {
                return;
            }
            c4561k.f11650f = 0.0d;
            c4561k.f11651g = 0.0d;
        }
    }

    /* JADX INFO: renamed from: a */
    private static C4561k m8134a(C4672n c4672n, int i) {
        C4561k c4561k = new C4561k();
        return c4672n != null ? m8133a(c4561k, c4672n, i) : c4561k;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final int getAdSourceAdType() {
        return this.f11637N;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getAdSourceCustomExt() {
        return this.f11638O;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getNetworkName() {
        return this.f11640Q;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getShowCustomExt() {
        return this.f11641R;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final Map<String, String> getUrlTagParams() {
        return this.f11639P;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final int getSecretId() {
        return this.f11654j;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final String getRequestId() {
        return this.f11642S;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final int getBidType() {
        return this.f11643T;
    }

    @Override // com.anythink.core.api.ATAdInfo
    public final ATCustomContentResult getCustomContentResult() {
        return this.f11644U;
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m8138a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.f11656l);
            jSONObject.put("publisher_revenue", this.f11657m);
            jSONObject.put("publisher_revenue_cny", this.f11658n);
            jSONObject.put("currency", this.f11659o);
            jSONObject.put(DistrictSearchQuery.KEYWORDS_COUNTRY, this.f11660p);
            jSONObject.put("adunit_id", this.f11661q);
            jSONObject.put("adunit_format", this.f11662r);
            jSONObject.put(C4813k.f14638T, this.f11663s);
            jSONObject.put("network_type", this.f11664t);
            jSONObject.put("network_placement_id", this.f11665u);
            jSONObject.put(C4813k.f14637S, this.f11666v);
            jSONObject.put("segment_id", this.f11667w);
            if (!TextUtils.isEmpty(this.f11668x)) {
                jSONObject.put("scenario_id", this.f11668x);
            }
            if (!TextUtils.isEmpty(this.f11669y) && this.f11670z != 0) {
                jSONObject.put("scenario_reward_name", this.f11669y);
                jSONObject.put("scenario_reward_number", this.f11670z);
            }
            if (!TextUtils.isEmpty(this.f11625B)) {
                jSONObject.put("channel", this.f11625B);
            }
            if (!TextUtils.isEmpty(this.f11624A)) {
                jSONObject.put("sub_channel", this.f11624A);
            }
            Map<String, Object> map = this.f11626C;
            if (map != null && map.size() > 0) {
                jSONObject.put("custom_rule", new JSONObject((Map<?, ?>) this.f11626C));
            }
            jSONObject.put("network_firm_id", this.f11647c);
            jSONObject.put("adsource_id", this.f11648d);
            jSONObject.put("adsource_index", this.f11649e);
            jSONObject.put("adsource_price", this.f11650f);
            jSONObject.put("adsource_price_cny", this.f11651g);
            jSONObject.put("adsource_isheaderbidding", this.f11655k);
            Map<String, Object> map2 = this.f11627D;
            if (map2 != null && map2.size() > 0) {
                jSONObject.put("ext_info", new JSONObject((Map<?, ?>) this.f11627D));
            }
            ATBaseAdAdapter aTBaseAdAdapter = this.f11645a;
            if (aTBaseAdAdapter != null) {
                jSONObject.put(MediationConstant.REWARD_CUSTOM_DATA, aTBaseAdAdapter.getUserCustomData());
            }
            if (!TextUtils.isEmpty(this.f11628E)) {
                jSONObject.put("tp_bid_id", this.f11628E);
            }
            int i = this.f11629F;
            if (i != 0) {
                jSONObject.put("dismiss_type", i);
            }
            if (!TextUtils.isEmpty(this.f11630G)) {
                jSONObject.put(C5273l.a.f18651T, this.f11630G);
            }
            jSONObject.put(C4902f.f15107J, this.f11631H);
            Map<String, Object> map3 = this.f11632I;
            if (map3 != null && map3.size() > 0) {
                jSONObject.put("user_load_extra_data", new JSONObject((Map<?, ?>) this.f11632I));
            }
            jSONObject.put("placement_type", this.f11633J);
            if (!TextUtils.isEmpty(this.f11634K)) {
                jSONObject.put("shared_placement_id", this.f11634K);
            }
            jSONObject.put("bid_floor", this.f11635L);
            jSONObject.put("ad_source_type", this.f11637N);
            jSONObject.put("ad_source_custom_ext", this.f11638O);
            jSONObject.put("url_tag_params", (Object) this.f11639P);
            jSONObject.put("network_name", this.f11640Q);
            jSONObject.put("show_custom_ext", this.f11641R);
            if (!TextUtils.isEmpty(this.f11652h)) {
                jSONObject.put(C4813k.f14665aT, this.f11652h);
            }
            if (!TextUtils.isEmpty(this.f11653i)) {
                jSONObject.put(C4813k.f14666aU, this.f11653i);
            }
            jSONObject.put(C5273l.a.f18662aD, this.f11654j);
            jSONObject.put("req_id", this.f11642S);
            jSONObject.put("bid_type", this.f11643T);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    public final String toString() {
        return m8138a().toString();
    }

    /* JADX INFO: renamed from: a */
    public final void m8139a(double d) {
        this.f11650f = d;
        this.f11657m = Double.valueOf(d / 1000.0d);
    }

    /* JADX INFO: renamed from: b */
    public final void m8140b(double d) {
        this.f11651g = d;
        this.f11658n = Double.valueOf(d / 1000.0d);
    }
}
