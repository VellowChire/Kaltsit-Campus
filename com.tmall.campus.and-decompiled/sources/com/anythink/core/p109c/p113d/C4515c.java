package com.anythink.core.p109c.p113d;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.anythink.core.api.ATAdMixBidInfo;
import com.anythink.core.api.ATBiddingNotice;
import com.anythink.core.api.ATIBiddingResultListener;
import com.anythink.core.api.AdError;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.AnyThinkBaseAdapter;
import com.anythink.core.basead.p104a.C4465b;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.p114a.C4521a;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4603ab;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4625ax;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4661cf;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p157m.AbstractC4877c;
import com.anythink.core.common.p157m.C4906j;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p191u.C5159e;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5178ai;
import com.anythink.core.common.p202v.C5190d;
import com.anythink.core.common.p202v.C5198l;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.common.res.image.C5098c;
import com.anythink.core.p109c.C4517f;
import com.anythink.core.p109c.p112c.C4511c;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.anythink.core.p217mg.api.MgAdInfo;
import com.anythink.core.p217mg.api.MgComparedResult;
import com.anythink.network.baidu.BaiduATConst;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.anythink.core.c.d.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4515c {

    /* JADX INFO: renamed from: A */
    public static final int f10808A = 7;

    /* JADX INFO: renamed from: B */
    public static final int f10809B = 8;

    /* JADX INFO: renamed from: C */
    public static final int f10810C = 9;

    /* JADX INFO: renamed from: D */
    public static final int f10811D = 10;

    /* JADX INFO: renamed from: E */
    public static final int f10812E = 11;

    /* JADX INFO: renamed from: F */
    public static final String f10813F = "100";

    /* JADX INFO: renamed from: G */
    public static final String f10814G = "102";

    /* JADX INFO: renamed from: H */
    public static final String f10815H = "103";

    /* JADX INFO: renamed from: I */
    public static final String f10816I = "103";

    /* JADX INFO: renamed from: J */
    public static final String f10817J = "2";

    /* JADX INFO: renamed from: K */
    public static final String f10818K = "1";

    /* JADX INFO: renamed from: a */
    static final String f10819a = "c";

    /* JADX INFO: renamed from: b */
    public static final String f10820b = "${AUCTION_PRICE}";

    /* JADX INFO: renamed from: c */
    public static final String f10821c = "${AUCTION_PRICE_INT}";

    /* JADX INFO: renamed from: d */
    public static final String f10822d = "${AUCTION_LOSS}";

    /* JADX INFO: renamed from: e */
    public static final String f10823e = "${AUCTION_SEAT_ID}";

    /* JADX INFO: renamed from: f */
    public static final String f10824f = "${AUCTION_BID_TO_WIN}";

    /* JADX INFO: renamed from: g */
    public static final String f10825g = "${AUCTION_CURRENCY}";

    /* JADX INFO: renamed from: h */
    public static final String f10826h = "${SECOND_PRICE}";

    /* JADX INFO: renamed from: i */
    public static final String f10827i = "{__BIDDER__}";

    /* JADX INFO: renamed from: j */
    public static final String f10828j = "${AUCTION_LOSS_BD}";

    /* JADX INFO: renamed from: k */
    public static final String f10829k = "{__TS__}";

    /* JADX INFO: renamed from: l */
    public static final String f10830l = "__ADN_TYPE__";

    /* JADX INFO: renamed from: m */
    public static final String f10831m = "__ADN_NAME__";

    /* JADX INFO: renamed from: n */
    public static final String f10832n = "__AD_N__";

    /* JADX INFO: renamed from: o */
    public static final String f10833o = "__AD_TI__";

    /* JADX INFO: renamed from: p */
    public static final String f10834p = "__AD_REQID__";

    /* JADX INFO: renamed from: q */
    public static final String f10835q = "__IS_S__";

    /* JADX INFO: renamed from: r */
    public static final String f10836r = "__IS_C__";

    /* JADX INFO: renamed from: s */
    public static final String f10837s = "__AD_ECPM__";

    /* JADX INFO: renamed from: t */
    public static final String f10838t = "${WIN_PRICE}";

    /* JADX INFO: renamed from: u */
    public static final int f10839u = 1;

    /* JADX INFO: renamed from: v */
    public static final int f10840v = 2;

    /* JADX INFO: renamed from: w */
    public static final int f10841w = 3;

    /* JADX INFO: renamed from: x */
    public static final int f10842x = 4;

    /* JADX INFO: renamed from: y */
    public static final int f10843y = 5;

    /* JADX INFO: renamed from: z */
    public static final int f10844z = 6;

    /* JADX INFO: renamed from: com.anythink.core.c.d.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final int f10867a = 1;

        /* JADX INFO: renamed from: b */
        public static final int f10868b = 2;
    }

    /* JADX INFO: renamed from: com.anythink.core.c.d.c$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final int f10869a = 1;

        /* JADX INFO: renamed from: b */
        public static final int f10870b = 2;

        /* JADX INFO: renamed from: c */
        public static final int f10871c = 3;

        /* JADX INFO: renamed from: d */
        public static final int f10872d = 4;

        /* JADX INFO: renamed from: e */
        public static final int f10873e = 21;

        /* JADX INFO: renamed from: f */
        public static final int f10874f = 22;

        /* JADX INFO: renamed from: g */
        public static final int f10875g = 23;

        /* JADX INFO: renamed from: h */
        public static final int f10876h = 24;

        /* JADX INFO: renamed from: i */
        public static final int f10877i = 25;

        /* JADX INFO: renamed from: j */
        public static final int f10878j = 26;

        /* JADX INFO: renamed from: k */
        public static final int f10879k = 27;

        /* JADX INFO: renamed from: l */
        public static final int f10880l = 28;

        /* JADX INFO: renamed from: m */
        public static final int f10881m = 29;

        /* JADX INFO: renamed from: n */
        public static final int f10882n = 30;

        /* JADX INFO: renamed from: o */
        public static final int f10883o = 31;

        /* JADX INFO: renamed from: p */
        public static final int f10884p = 32;

        /* JADX INFO: renamed from: q */
        public static final int f10885q = 33;

        /* JADX INFO: renamed from: r */
        public static final int f10886r = 34;

        /* JADX INFO: renamed from: s */
        public static final int f10887s = 35;

        /* JADX INFO: renamed from: t */
        public static final int f10888t = 36;

        /* JADX INFO: renamed from: u */
        public static final int f10889u = 37;

        /* JADX INFO: renamed from: a */
        public static boolean m7704a(int i) {
            return i == 34 || i == 35;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m7695a(C4655c c4655c, boolean z, int i) {
        try {
            C4652bx unitGroupInfo = c4655c.m9859e().getUnitGroupInfo();
            C4672n c4672nM9863i = c4655c.m9863i();
            C4605ad c4605adM9612Y = unitGroupInfo.m9612Y();
            if (c4605adM9612Y != null) {
                m7690a(c4605adM9612Y, new C4625ax(z ? 2 : 1, unitGroupInfo, c4672nM9863i), true, i);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m7693a(C4655c c4655c) {
        m7695a(c4655c, false, 25);
    }

    /* JADX INFO: renamed from: b */
    private static void m7701b(C4655c c4655c, int i) {
        try {
            C4652bx unitGroupInfo = c4655c.m9859e().getUnitGroupInfo();
            C4672n c4672nM9863i = c4655c.m9863i();
            C4605ad c4605adM9612Y = unitGroupInfo.m9612Y();
            if (c4605adM9612Y != null) {
                m7690a(c4605adM9612Y, new C4625ax(i, unitGroupInfo, c4672nM9863i), true, i == 2 ? 34 : i == 11 ? 36 : 30);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m7697a(final C4672n c4672n, final List<C4652bx> list, final long j, final long j2, final int i, final int i2) {
        C5185d.m14395a().m14404a(new Runnable() { // from class: com.anythink.core.c.d.c.1
            @Override // java.lang.Runnable
            public final void run() {
                Object obj;
                if (c4672n == null) {
                    C5160f.m14180b("BiddingUtil#sendFinishHBTracking", "placementTrackingInfo is null.", C4569s.m8182b().m8338r());
                    return;
                }
                JSONArray jSONArray = new JSONArray();
                c4672n.m10339u(j);
                c4672n.m10347w(j2);
                c4672n.m10343v(System.currentTimeMillis());
                c4672n.m10351x(SystemClock.elapsedRealtime());
                c4672n.f13469t = i;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    C4652bx c4652bx = (C4652bx) list.get(i3);
                    if (i3 == 0) {
                        c4672n.m10335t(c4652bx.m9705bD());
                    }
                    if (c4652bx.m9830y() != 7 && c4652bx.m9827w()) {
                        try {
                            int iM9566B = c4652bx.m9566B();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("sorttype", iM9566B);
                            jSONObject.put("unit_id", c4652bx.m9576G());
                            jSONObject.put("bidresult", c4652bx.m9663ab());
                            jSONObject.put("bid_token_succ_t", c4652bx.m9616a());
                            jSONObject.put("bid_token_succ_ts", c4652bx.m9696b());
                            jSONObject.put("bid_start_t", c4652bx.m9739c());
                            jSONObject.put("bidprice", c4652bx.m9611X() ? String.valueOf(c4652bx.m9584K()) : "0");
                            jSONObject.put("bidprice_cny", c4652bx.m9611X() ? String.valueOf(c4652bx.m9778j()) : "0");
                            jSONObject.put(C4813k.f14687ap, c4652bx.m9611X() ? String.valueOf(c4652bx.m9636aB()) : "0");
                            jSONObject.put("nw_firm_id", String.valueOf(c4652bx.m9795n()));
                            jSONObject.put("tp_bid_id", c4652bx.m9612Y() != null ? c4652bx.m9612Y().f12457g : null);
                            jSONObject.put("rl_bid_status", c4652bx.m9661aa());
                            jSONObject.put("errormsg", c4652bx.m9588M());
                            int iM9680ak = c4652bx.m9680ak();
                            String strValueOf = String.valueOf(i2);
                            if (!strValueOf.equals("0")) {
                                if (iM9680ak == -1) {
                                    try {
                                        iM9680ak = Integer.parseInt(strValueOf);
                                    } catch (Exception unused) {
                                    }
                                }
                                jSONObject.put("ad_type", iM9680ak);
                            }
                            jSONObject.put("ads_list_type", c4652bx.m9783k());
                            jSONObject.put("unit_type", c4652bx.m9655aU());
                            C4605ad c4605adM9612Y = c4652bx.m9612Y();
                            jSONObject.put("dd_ori_price", c4605adM9612Y != null ? String.valueOf(c4605adM9612Y.originPrice) : "0");
                            jSONObject.put(C4813k.f14660aO, c4652bx.m9659aY());
                            jSONObject.put(C4813k.f14663aR, c4652bx.m9713ba());
                            jSONObject.put("bid_floor", c4652bx.m9695az());
                            jSONObject.put(BaiduATConst.EN_P_KEY, c4605adM9612Y != null ? c4605adM9612Y.getExtra() : "");
                            if (c4605adM9612Y != null && c4605adM9612Y.m8878s() != 0) {
                                jSONObject.put("deal_id", c4605adM9612Y.m8880u());
                                jSONObject.put("deal_type", c4605adM9612Y.m8879t());
                                c4672n.m10127B(c4605adM9612Y.m8879t());
                                c4672n.m10130C(c4605adM9612Y.m8880u());
                            }
                            jSONObject.put(C4813k.f14712bj, c4652bx.m9737by());
                            jSONObject.put(C4813k.f14713bk, c4652bx.m9736bx());
                            jSONObject.put("network_pl_id", C5178ai.m14347a(c4652bx, (ATBaseAdAdapter) null));
                            jSONObject.put("nw_ver", c4652bx.f12970B);
                            jSONObject.put(C4813k.f14700bB, c4652bx.m9710bI());
                            jSONObject.put("adapter_bridge_ver", c4652bx.f12971C);
                            Map mapM7703d = C4515c.m7703d(c4605adM9612Y);
                            if (mapM7703d != null && (obj = mapM7703d.get("nw_extra_info")) != null) {
                                jSONObject.put("nw_extra_info", obj);
                            }
                            jSONArray.put(jSONObject);
                        } catch (Exception unused2) {
                        }
                        try {
                            C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
                            if (c5263bM15374b != null && c5263bM15374b.m15257c() != null) {
                                String strValueOf2 = String.valueOf(c4652bx.m9795n());
                                if (c5263bM15374b.m15257c().contains(Integer.valueOf(c4652bx.m9795n()))) {
                                    C5160f.m14091a(c4672n, strValueOf2, C5198l.m14515a(strValueOf2), c4652bx.m9576G());
                                }
                            }
                        } catch (Throwable unused3) {
                        }
                    }
                }
                c4672n.m9516L(String.valueOf(i2));
                c4672n.m10352x(jSONArray.toString());
                C5159e.m14054a(C4569s.m8182b().m8317g());
                C5159e.m14055a(11, c4672n);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m7692a(C4605ad c4605ad, boolean z, double d, boolean z2, boolean z3, C4652bx c4652bx) {
        double sortPrice;
        if (c4605ad == null) {
            return;
        }
        double d2 = c4605ad.f12462l;
        String str = c4605ad.f12460j;
        int i = c4605ad.f12454d;
        double d3 = d2 > 0.0d ? d * d2 : d;
        if (z) {
            Pair<Double, Double> pairM7687a = m7687a(c4605ad, c4652bx);
            double dDoubleValue = pairM7687a != null ? ((Double) pairM7687a.first).doubleValue() : 0.0d;
            if (TextUtils.isEmpty(str)) {
                str = c4605ad.displayNoticeUrl;
            }
            if (!TextUtils.isEmpty(str)) {
                if (d2 > 0.0d) {
                    dDoubleValue *= d2;
                }
                m7699a(str.replace(f10824f, String.valueOf(dDoubleValue)).replace(f10820b, C4513a.m7665a(c4605ad, d3)), (InterfaceC4915s) null);
            }
        } else {
            if (i == 28) {
                sortPrice = c4605ad.originPrice;
            } else {
                sortPrice = c4605ad.getSortPrice();
            }
            if (d2 > 0.0d) {
                sortPrice *= d2;
            }
            C4652bx c4652bxM7688a = m7688a(c4605ad);
            if (c4652bxM7688a != null) {
                double dM14603a = C5201o.m14603a(c4652bxM7688a);
                if (d2 > 0.0d) {
                    dM14603a *= d2;
                }
                sortPrice = Math.max(sortPrice, dM14603a);
            } else if (c4652bx != null && c4652bx.m9695az() > 0.0d) {
                double dM9695az = c4652bx.m9695az();
                if (d2 > 0.0d) {
                    dM9695az *= d2;
                }
                sortPrice = Math.max(sortPrice, dM9695az);
            }
            if (sortPrice != 0.0d) {
                double d4 = 0.01d + sortPrice;
                if (d4 < d3) {
                    sortPrice = d4;
                }
            }
            String str2 = c4605ad.displayNoticeUrl;
            if (!TextUtils.isEmpty(str2)) {
                m7699a(str2.replace(f10824f, String.valueOf(sortPrice)).replace(f10820b, C4513a.m7665a(c4605ad, d3)).replace(f10822d, C4513a.m7672a(z2, 2, i, z3)), (InterfaceC4915s) null);
            }
        }
        synchronized (c4605ad) {
            try {
                ATBiddingNotice aTBiddingNotice = c4605ad.biddingNotice;
                if (aTBiddingNotice != null) {
                    aTBiddingNotice.notifyBidDisplay(z, d3);
                    if (z) {
                        c4605ad.m8864e();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static C4652bx m7702c(C4605ad c4605ad) {
        if (c4605ad != null) {
            return c4605ad.m8865f();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static C4652bx m7688a(C4605ad c4605ad) {
        if (c4605ad != null) {
            return c4605ad.m8866g();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0164  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m7690a(final C4605ad c4605ad, final C4625ax c4625ax, boolean z, int i) {
        boolean zM9827w;
        boolean z2;
        boolean z3;
        int i2;
        double sortPrice;
        double d;
        int i3;
        final String str;
        Map<String, Object> map;
        boolean z4;
        int i4;
        int i5;
        double d2;
        final double d3;
        boolean z5;
        double d4;
        Map<String, Object> mapM9718bf;
        if (c4605ad == null) {
            return;
        }
        if (z) {
            C4517f.m7755a().m7764a(c4625ax.m9151k(), c4605ad);
            if (c4625ax.m9147g()) {
                C4521a.m7805a().m7815a(C4569s.m8182b().m8317g(), c4605ad.token);
            }
        }
        if ((c4625ax.m9149i() == 8 || !c4605ad.m8863d()) && c4605ad.useType != 2) {
            c4625ax.m9138b(i);
            double sortPrice2 = c4605ad.getSortPrice();
            double rmbPrice = c4605ad.getRmbPrice();
            int i6 = c4605ad.f12454d;
            C4652bx c4652bxM8865f = c4605ad.m8865f();
            if (c4652bxM8865f != null) {
                boolean z6 = C5178ai.m14351b(c4652bxM8865f) && c4652bxM8865f.m9612Y() != null && c4652bxM8865f.m9612Y().m8877r();
                double dM14603a = C5201o.m14603a(c4652bxM8865f);
                double dM14620b = C5201o.m14620b(c4652bxM8865f);
                int iM9795n = c4652bxM8865f.m9795n();
                zM9827w = c4652bxM8865f.m9827w();
                try {
                    if (c4625ax.m9149i() != 8 && (mapM9718bf = c4652bxM8865f.m9718bf()) != null) {
                        ATAdMixBidInfo.BidEntity bidEntity = new ATAdMixBidInfo.BidEntity();
                        Object obj = mapM9718bf.get("native_material_tittle");
                        Object obj2 = mapM9718bf.get("native_material_publisher_name");
                        Object obj3 = mapM9718bf.get("native_material_package_name");
                        if (obj != null) {
                            bidEntity.setAdTittle((String) obj);
                        }
                        if (obj2 != null) {
                            bidEntity.setAdUserName((String) obj2);
                        }
                        if (obj3 != null) {
                            bidEntity.setAdPackageName((String) obj3);
                        }
                        c4625ax.m9132a(bidEntity);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                z2 = z6;
                sortPrice2 = dM14603a;
                i6 = iM9795n;
                rmbPrice = dM14620b;
            } else {
                zM9827w = true;
                z2 = false;
            }
            if (c4625ax.m9148h() > 0.0d && c4625ax.m9148h() > sortPrice2) {
                sortPrice2 = c4625ax.m9148h();
                i6 = c4605ad.f12454d;
                zM9827w = true;
            }
            C4652bx c4652bxM9118B = c4625ax.m9118B();
            double dM9126J = c4625ax.m9126J();
            if (sortPrice2 < dM9126J) {
                if (c4652bxM9118B == null || c4652bxM9118B.m9773i() != 1) {
                    sortPrice2 = c4605ad.getSortPrice() + 0.01d;
                } else if (dM9126J > 0.0d) {
                    sortPrice2 = dM9126J;
                }
            }
            double dM9140c = c4625ax.m9140c();
            String strM9145e = c4625ax.m9145e();
            if (dM9140c > 0.0d) {
                z3 = TextUtils.equals("102", strM9145e) || TextUtils.equals("100", strM9145e);
                i2 = -1;
                sortPrice2 = dM9140c;
            } else {
                z3 = zM9827w;
                i2 = i6;
            }
            int iM9149i = c4625ax.m9149i();
            if (c4605ad.f12454d == 28) {
                sortPrice = c4605ad.originPrice;
            } else {
                sortPrice = c4605ad.getSortPrice();
            }
            int i7 = c4605ad.f12454d;
            double d5 = rmbPrice;
            double rmbPrice2 = c4605ad.getRmbPrice();
            C4652bx c4652bxM7688a = m7688a(c4605ad);
            if (sortPrice2 <= sortPrice) {
                c4625ax.m9133a(Double.valueOf(sortPrice2));
                if (!z2) {
                    sortPrice2 = sortPrice + 0.01d;
                } else if (c4652bxM7688a != null) {
                    double dM14603a2 = C5201o.m14603a(c4652bxM7688a);
                    if (sortPrice >= dM14603a2) {
                        dM14603a2 = sortPrice;
                    }
                    int iM9121E = c4625ax.m9121E();
                    double d6 = sortPrice2;
                    if (iM9121E == 2) {
                        sortPrice2 = dM14603a2 + 0.01d;
                    } else if (iM9121E == 3) {
                        sortPrice2 = d6;
                    } else if (iM9121E == 4) {
                        sortPrice2 = 0.0d;
                    } else if (iM9121E != 5) {
                        double d7 = dM14603a2 + 0.01d;
                        sortPrice2 = d7 + (((dM14603a2 * 1.3d) - d7) * new Random(System.currentTimeMillis()).nextDouble());
                    } else {
                        sortPrice2 = -1.0d;
                    }
                }
            }
            String strM7672a = C4513a.m7672a(z3, iM9149i, i7, z2);
            if (strM9145e != null) {
                strM7672a = strM9145e;
            }
            if (b.m7704a(i)) {
                double dM7686a = m7686a(c4625ax.m9123G());
                if (dM7686a > 0.0d && dM7686a > sortPrice2) {
                    sortPrice2 = dM7686a;
                }
            }
            c4625ax.m9129a(sortPrice2);
            c4625ax.m9134a(strM7672a);
            c4625ax.m9142c(i2);
            double d8 = sortPrice;
            c4625ax.m9137b(d5);
            c4625ax.m9141c(rmbPrice2);
            C4672n c4672nM9117A = c4625ax.m9117A();
            c4672nM9117A.m10186a(C4603ab.m8822a(c4625ax));
            Map<String, Object> mapM7703d = m7703d(c4605ad);
            if (mapM7703d != null) {
                c4672nM9117A.m10193a(mapM7703d);
            }
            C5159e.m14054a(C4569s.m8182b().m8317g());
            C5159e.m14055a(24, c4672nM9117A);
            c4625ax.m9135a(c4605ad.biddingNotice == null);
            if (c4625ax.m9162v() || !strM7672a.equals(BiddingConst.ADN_ID.OTHER)) {
                d = d8;
            } else {
                d = d8;
                C5160f.m14070a(c4625ax, sortPrice2, strM7672a, 0.0d, sortPrice2, c4605ad.getSortPrice(), c4605ad.m8869j(), BasicPushStatus.SUCCESS_CODE, "", z2);
            }
            double dM7685a = m7685a(c4605ad, sortPrice2);
            double dM7685a2 = m7685a(c4605ad, d);
            double d9 = sortPrice2;
            C5190d.m14431a().m14442a(c4625ax.m9117A(), c4625ax.m9118B(), C5190d.f17647d, "2");
            if (c4625ax.m9146f()) {
                C4521a.m7805a().m7816a(c4605ad);
            }
            if (c4625ax.m9162v()) {
                if (strM7672a.equals(BiddingConst.ADN_ID.OTHER)) {
                    i3 = i7;
                } else {
                    Map<String, Object> mapM7676a = C4513a.m7676a(z3, i2, i7, c4652bxM8865f, c4605ad);
                    if (c4625ax.m9149i() == 8) {
                        mapM7676a.put(ATBiddingNotice.ADN_REQUEST_IS_SHOW, 1);
                        if (c4625ax.m9136b() == 1) {
                            mapM7676a.put(ATBiddingNotice.ADN_REQUEST_IS_CLICK, 1);
                        } else {
                            mapM7676a.put(ATBiddingNotice.ADN_REQUEST_IS_CLICK, 0);
                        }
                        if (c4625ax.m9128a() != null) {
                            Map<String, Object> mapM9718bf2 = c4652bxM8865f != null ? c4652bxM8865f.m9718bf() : null;
                            if (mapM9718bf2 == null) {
                                mapM9718bf2 = new HashMap<>();
                            }
                            ATAdMixBidInfo.BidEntity bidEntityM9128a = c4625ax.m9128a();
                            mapM9718bf2.put("native_material_tittle", bidEntityM9128a.getAdTittle());
                            mapM9718bf2.put("native_material_publisher_name", bidEntityM9128a.getAdUserName());
                            mapM7676a.put(ATBiddingNotice.ADN_EXTRA_NATIVE_MATERIAL_INFO, mapM9718bf2);
                        }
                    }
                    synchronized (c4605ad) {
                        try {
                            ATBiddingNotice aTBiddingNotice = c4605ad.biddingNotice;
                            if (aTBiddingNotice != null) {
                                try {
                                    String strM7671a = C4513a.m7671a(z3, iM9149i);
                                    if (c4652bxM7688a != null) {
                                        mapM7676a.put(ATBiddingNotice.ADN_BID_SECOND_PRICE, Double.valueOf(m7685a(c4605ad, C5201o.m14603a(c4652bxM7688a))));
                                    }
                                    str = strM7672a;
                                    i5 = i7;
                                    d3 = d9;
                                    z5 = true;
                                    map = mapM7676a;
                                    z4 = z3;
                                    i4 = i2;
                                    final boolean z7 = z2;
                                    try {
                                        ATIBiddingResultListener aTIBiddingResultListener = new ATIBiddingResultListener() { // from class: com.anythink.core.c.d.c.2

                                            /* JADX INFO: renamed from: d */
                                            final /* synthetic */ double f10854d = 0.0d;

                                            @Override // com.anythink.core.api.ATIBiddingResultListener
                                            public final void reportSuccess(Map<String, Object> map2) {
                                                if (isNeedWait()) {
                                                    C5160f.m14070a(c4625ax, d3, str, this.f10854d, d3, c4605ad.getSortPrice(), c4605ad.m8869j(), BasicPushStatus.SUCCESS_CODE, "", z7);
                                                }
                                            }

                                            @Override // com.anythink.core.api.ATIBiddingResultListener
                                            public final void reportFailed(int i8, String str2, Map<String, Object> map2) {
                                                if (isNeedWait()) {
                                                    C5160f.m14070a(c4625ax, d3, str, this.f10854d, d3, c4605ad.getSortPrice(), c4605ad.m8869j(), String.valueOf(i8), str2, z7);
                                                }
                                            }
                                        };
                                        map.put(ATBiddingNotice.ADN_BID_LISTENER_OBJECT, aTIBiddingResultListener);
                                        try {
                                            aTBiddingNotice.notifyBidLoss(strM7671a, dM7685a, map);
                                        } catch (Throwable unused) {
                                        }
                                        if (aTIBiddingResultListener.isNeedWait()) {
                                            d2 = dM7685a;
                                        } else {
                                            d2 = dM7685a;
                                            try {
                                                C5160f.m14070a(c4625ax, d3, str, 0.0d, d3, c4605ad.getSortPrice(), c4605ad.m8869j(), BasicPushStatus.SUCCESS_CODE, "", z2);
                                            } catch (Throwable th) {
                                                th = th;
                                                th.printStackTrace();
                                                Log.e("anythink", "notifyBidLoss: error: " + th.getMessage());
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        d2 = dM7685a;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    str = strM7672a;
                                    map = mapM7676a;
                                    z4 = z3;
                                    i4 = i2;
                                    i5 = i7;
                                    d2 = dM7685a;
                                    d3 = d9;
                                    z5 = true;
                                }
                            } else {
                                str = strM7672a;
                                map = mapM7676a;
                                z4 = z3;
                                i4 = i2;
                                i5 = i7;
                                d2 = dM7685a;
                                d3 = d9;
                                z5 = false;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    final double d10 = d2;
                    int i8 = i5;
                    String strM7666a = C4513a.m7666a(c4605ad, c4625ax, i4, z4, d2, dM7685a2, str, map);
                    if (!TextUtils.isEmpty(strM7666a)) {
                        final boolean z8 = z5;
                        final double d11 = d3;
                        final String str2 = str;
                        final double d12 = d3;
                        final boolean z9 = z2;
                        m7699a(strM7666a, new AbstractC4877c() { // from class: com.anythink.core.c.d.c.3

                            /* JADX INFO: renamed from: f */
                            final /* synthetic */ double f10863f = 0.0d;

                            @Override // com.anythink.core.common.p157m.InterfaceC4915s
                            public final void onLoadFinish(int i9, Object obj4) {
                                C4605ad c4605ad2 = c4605ad;
                                if (c4605ad2.biddingNotice != null || z8) {
                                    return;
                                }
                                C5160f.m14071a(c4625ax, d11, str2, this.f10863f, d12, c4605ad2.getSortPrice(), c4605ad.m8869j(), BasicPushStatus.SUCCESS_CODE, "", z9, d10);
                            }

                            @Override // com.anythink.core.common.p157m.InterfaceC4915s
                            public final void onLoadError(int i9, String str3, AdError adError) {
                                String platformCode;
                                String string;
                                if (c4605ad.biddingNotice != null || z8) {
                                    return;
                                }
                                if (adError == null) {
                                    platformCode = C5098c.f16999a;
                                    string = "";
                                } else {
                                    platformCode = adError.getPlatformCode();
                                    if (!TextUtils.isEmpty(adError.getPlatformMSG())) {
                                        string = adError.getPlatformMSG();
                                    } else {
                                        string = adError.toString();
                                    }
                                }
                                C5160f.m14071a(c4625ax, d11, str2, this.f10863f, d12, c4605ad.getSortPrice(), c4605ad.m8869j(), platformCode, string, z9, d10);
                            }
                        });
                    } else {
                        if (c4605ad.biddingNotice == null && !z5) {
                            d4 = d10;
                            C5160f.m14071a(c4625ax, d3, str, 0.0d, d3, c4605ad.getSortPrice(), c4605ad.m8869j(), BasicPushStatus.SUCCESS_CODE, "", z2, d4);
                        }
                        i3 = i8;
                        if (i3 == 66) {
                            AnyThinkBaseAdapter anyThinkBaseAdapterM9745d = c4652bxM9118B != null ? c4652bxM9118B.m9745d() : null;
                            if (anyThinkBaseAdapterM9745d instanceof ATBaseAdAdapter) {
                                ((ATBaseAdAdapter) anyThinkBaseAdapterM9745d).notifyWLInfo(2, C4513a.m7674a(c4605ad, c4625ax, d4, str));
                            }
                            if (c4652bxM9118B != null) {
                                c4652bxM9118B.m9623a((AnyThinkBaseAdapter) null);
                            }
                        }
                    }
                    d4 = d10;
                    i3 = i8;
                    if (i3 == 66) {
                    }
                }
                int i9 = c4605ad.f12454d;
                if (i9 == 25 || i9 == 91 || i9 == 12) {
                    c4605ad.m8883x();
                }
            } else {
                i3 = i7;
            }
            if (i3 != 28) {
                c4605ad.m8864e();
                c4605ad.m8867h();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m7699a(String str, InterfaceC4915s interfaceC4915s) {
        C4906j.m11785b(str).mo7194a(0, interfaceC4915s);
    }

    /* JADX INFO: renamed from: a */
    private static void m7698a(String str, C4661cf c4661cf) {
        if (c4661cf == null) {
            return;
        }
        C4906j.m11784a(str, c4661cf).mo7194a(0, (InterfaceC4915s) null);
    }

    /* JADX INFO: renamed from: a */
    public static void m7696a(C4661cf c4661cf) {
        C4672n c4672nM9970y = c4661cf.m9970y();
        c4672nM9970y.m10186a(C4603ab.m8823a(c4661cf));
        C5159e.m14054a(C4569s.m8182b().m8317g());
        C5159e.m14055a(24, c4672nM9970y);
        C5160f.m14073a(c4661cf);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019 A[Catch: Exception -> 0x001e, TRY_LEAVE, TryCatch #0 {Exception -> 0x001e, blocks: (B:7:0x000c, B:9:0x000f, B:11:0x0014, B:12:0x0019), top: B:25:0x000c }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m7689a(ATBaseAdAdapter aTBaseAdAdapter, C4652bx c4652bx, C4672n c4672n, BaseAd... baseAdArr) {
        C4605ad c4605adM9612Y;
        BaseAd baseAd;
        Map<String, Object> networkInfoMap;
        if (aTBaseAdAdapter == null || c4652bx == null || (c4605adM9612Y = c4652bx.m9612Y()) == null) {
            return;
        }
        if (baseAdArr != null) {
            try {
                if (baseAdArr.length > 0 && (baseAd = baseAdArr[0]) != null) {
                    networkInfoMap = baseAd.getNetworkInfoMap();
                } else {
                    networkInfoMap = aTBaseAdAdapter.getInternalNetworkInfoMap();
                }
            } catch (Exception unused) {
                networkInfoMap = null;
            }
        }
        C4661cf c4661cf = new C4661cf();
        C4672n c4672nM10210ag = c4672n.m10210ag();
        c4672nM10210ag.m10193a(networkInfoMap);
        c4661cf.m9936a(c4672nM10210ag);
        c4661cf.m9940a(networkInfoMap);
        c4661cf.m9935a(c4652bx);
        if (c4661cf.m9948d() != 0) {
            c4652bx.m9583J(c4661cf.m9948d());
        }
        c4605adM9612Y.f12472v = c4661cf;
        if (c4672n.m10173Y() == 66 && c4672nM10210ag.m10219ak()) {
            c4605adM9612Y.m8855a(new C4465b(c4605adM9612Y, c4652bx, c4672nM10210ag));
        }
    }

    /* JADX INFO: renamed from: a */
    private static double m7685a(C4605ad c4605ad, double d) {
        double d2 = c4605ad.f12462l;
        return d2 > 0.0d ? d * d2 : d;
    }

    /* JADX INFO: renamed from: a */
    private static double m7684a(int i, double d, double d2) {
        if (i == 2) {
            return d2 + 0.01d;
        }
        if (i == 3) {
            return d;
        }
        if (i == 4) {
            return 0.0d;
        }
        if (i == 5) {
            return -1.0d;
        }
        double d3 = 0.01d + d2;
        return d3 + (((d2 * 1.3d) - d3) * new Random(System.currentTimeMillis()).nextDouble());
    }

    /* JADX INFO: renamed from: a */
    private static double m7686a(MgComparedResult mgComparedResult) {
        MgAdInfo mgAdInfo = mgComparedResult != null ? mgComparedResult.getMgAdInfo() : null;
        if (mgAdInfo != null) {
            return mgAdInfo.getUSDEcpm();
        }
        return 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static Map<String, Object> m7703d(C4605ad c4605ad) {
        Map<String, Object> internalNetworkInfoMap = null;
        if (c4605ad != null) {
            try {
                C4511c c4511c = c4605ad.f12469s;
                if (c4511c != null) {
                    if (c4511c.m7642b() != null) {
                        internalNetworkInfoMap = c4605ad.f12469s.m7642b().getNetworkInfoMap();
                    } else {
                        internalNetworkInfoMap = c4605ad.f12469s.m7641a().getInternalNetworkInfoMap();
                    }
                }
            } catch (Exception unused) {
            }
        }
        return internalNetworkInfoMap;
    }

    /* JADX INFO: renamed from: a */
    public static void m7694a(C4655c c4655c, int i) {
        int i2 = i != 1 ? i != 2 ? i != 3 ? 2 : 11 : 10 : 7;
        try {
            C4652bx unitGroupInfo = c4655c.m9859e().getUnitGroupInfo();
            C4672n c4672nM9863i = c4655c.m9863i();
            C4605ad c4605adM9612Y = unitGroupInfo.m9612Y();
            if (c4605adM9612Y != null) {
                m7690a(c4605adM9612Y, new C4625ax(i2, unitGroupInfo, c4672nM9863i), true, i2 == 2 ? 34 : i2 == 11 ? 36 : 30);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static Pair<Double, Double> m7687a(C4605ad c4605ad, C4652bx c4652bx) {
        double d;
        C4661cf c4661cf;
        Double dValueOf = null;
        if (c4605ad == null || c4652bx == null) {
            return null;
        }
        double d2 = 0.0d;
        try {
            c4661cf = c4605ad.f12472v;
        } catch (Exception e) {
            e = e;
        }
        if (c4661cf == null) {
            return null;
        }
        double dM14603a = C5201o.m14603a(c4652bx);
        C5201o.m14620b(c4652bx);
        d = c4605ad.f12468r;
        Double dM9932a = c4661cf.m9932a();
        double dDoubleValue = dM9932a != null ? dM9932a.doubleValue() : d;
        if (c4605ad.m8877r() || (dDoubleValue <= dM14603a && dDoubleValue > 0.0d)) {
            d = dDoubleValue;
        } else if (d != 0.0d) {
            dValueOf = Double.valueOf(dDoubleValue);
            c4661cf.m9937a(dValueOf);
            d = dM14603a - 0.01d;
            if (d < 0.0d) {
                d = 0.0d;
            }
        }
        try {
            if (c4652bx.m9795n() == 8) {
                double dM9695az = c4652bx.m9695az();
                if (dM9695az > 0.0d && dM9695az > d) {
                    d = dM9695az;
                }
            }
        } catch (Exception e2) {
            e = e2;
            d2 = d;
            e.printStackTrace();
            d = d2;
        }
        return new Pair<>(Double.valueOf(d), dValueOf);
        e.printStackTrace();
        d = d2;
        return new Pair<>(Double.valueOf(d), dValueOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0073  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m7691a(C4605ad c4605ad, C4652bx c4652bx, int i) {
        C4661cf c4661cf;
        double dDoubleValue;
        if (c4605ad == null || c4652bx == null || (c4661cf = c4605ad.f12472v) == null || c4605ad.m8863d()) {
            return;
        }
        c4661cf.m9934a(i);
        double dM14603a = C5201o.m14603a(c4652bx);
        double dM14620b = C5201o.m14620b(c4652bx);
        c4661cf.m9932a();
        Pair<Double, Double> pairM7687a = m7687a(c4605ad, c4652bx);
        if (pairM7687a != null) {
            dDoubleValue = ((Double) pairM7687a.first).doubleValue();
            c4661cf.m9937a((Double) pairM7687a.second);
        } else {
            dDoubleValue = 0.0d;
        }
        if (b.m7704a(i)) {
            double dM7686a = m7686a(c4661cf.m9931C());
            if (dM7686a > 0.0d) {
                if (dM7686a > dDoubleValue) {
                    dDoubleValue = dM7686a;
                } else {
                    String strM9576G = c4652bx.m9576G();
                    C4652bx c4652bxM8870k = c4605ad.m8870k();
                    String strM9576G2 = c4652bxM8870k != null ? c4652bxM8870k.m9576G() : "";
                    if (!TextUtils.isEmpty(strM9576G) && strM9576G.equals(strM9576G2)) {
                    }
                }
            }
        }
        c4661cf.m9933a(dM14603a);
        c4661cf.m9943b(dDoubleValue);
        c4661cf.m9947c(dM14620b);
        c4661cf.m9964s();
        c4661cf.m9949d(dDoubleValue);
        c4661cf.m9944b(Double.valueOf(c4605ad.m8869j()));
        double dM7685a = m7685a(c4605ad, dM14603a);
        double dM7685a2 = m7685a(c4605ad, dDoubleValue);
        boolean zM9967v = c4661cf.m9967v();
        Map<String, Object> mapM7703d = m7703d(c4605ad);
        if (mapM7703d != null && c4661cf.m9970y() != null) {
            c4661cf.m9970y().m10193a(mapM7703d);
        }
        C5190d.m14431a().m14442a(c4661cf.m9970y(), c4652bx, C5190d.f17647d, "1");
        if (c4652bx.m9688as()) {
            C4521a.m7805a().m7816a(c4605ad);
        }
        c4661cf.m9941a(c4605ad.biddingNotice == null);
        if (zM9967v) {
            String strM7667a = C4513a.m7667a(c4605ad, c4661cf, dM7685a, dM7685a2);
            if (TextUtils.isEmpty(strM7667a)) {
                m7696a(c4661cf);
            } else {
                C4906j.m11784a(strM7667a, c4661cf).mo7194a(0, (InterfaceC4915s) null);
            }
            ATBiddingNotice aTBiddingNotice = c4605ad.biddingNotice;
            if (aTBiddingNotice != null) {
                try {
                    aTBiddingNotice.notifyBidWin(dM7685a, dM7685a2, C4513a.m7673a(c4652bx.m9795n(), c4605ad.m8870k()));
                } catch (Throwable th) {
                    th.printStackTrace();
                    Log.e("anythink", "notifyBidWin: error: " + th.getMessage());
                }
            }
            if (c4652bx.m9795n() == 66) {
                AnyThinkBaseAdapter anyThinkBaseAdapterM9745d = c4652bx.m9745d();
                if (anyThinkBaseAdapterM9745d instanceof ATBaseAdAdapter) {
                    ((ATBaseAdAdapter) anyThinkBaseAdapterM9745d).notifyWLInfo(1, C4513a.m7675a(c4605ad, c4661cf, dM7685a2));
                    c4652bx.m9623a((AnyThinkBaseAdapter) null);
                }
            }
        } else {
            m7696a(c4661cf);
        }
        c4605ad.m8867h();
    }
}
