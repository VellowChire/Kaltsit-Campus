package com.anythink.core.p109c;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.ATBidRequestInfo;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.AdError;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4601a;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4617ap;
import com.anythink.core.common.p121h.C4619ar;
import com.anythink.core.common.p121h.C4625ax;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p121h.C4674p;
import com.anythink.core.common.p121h.C4684z;
import com.anythink.core.common.p182q.C5072a;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5170aa;
import com.anythink.core.common.p202v.C5172ac;
import com.anythink.core.common.p202v.C5177ah;
import com.anythink.core.common.p202v.C5192f;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.C5205s;
import com.anythink.core.common.p202v.C5206t;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p109c.p111b.AbstractC4507c;
import com.anythink.core.p109c.p111b.C4505a;
import com.anythink.core.p109c.p111b.InterfaceC4506b;
import com.anythink.core.p109c.p112c.C4510b;
import com.anythink.core.p109c.p112c.C4511c;
import com.anythink.core.p109c.p113d.C4514b;
import com.anythink.core.p109c.p113d.C4515c;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.c.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4501a extends AbstractC4512d {

    /* JADX INFO: renamed from: a */
    public static final String f10659a = "a";

    /* JADX INFO: renamed from: b */
    private List<C4652bx> f10660b;

    /* JADX INFO: renamed from: c */
    private InterfaceC4506b f10661c;

    /* JADX INFO: renamed from: d */
    private long f10662d;

    /* JADX INFO: renamed from: e */
    private List<ATBaseAdAdapter> f10663e;

    /* JADX INFO: renamed from: k */
    private C5273l f10664k;

    public C4501a(C4601a c4601a) {
        super(c4601a);
        this.f10660b = Collections.synchronizedList(new ArrayList(this.f10802f.f12363j));
        this.f10663e = Collections.synchronizedList(new ArrayList());
    }

    @Override // com.anythink.core.p109c.AbstractC4512d
    /* JADX INFO: renamed from: a */
    public final void mo7584a(final InterfaceC4506b interfaceC4506b) {
        this.f10661c = interfaceC4506b;
        List<C4652bx> list = this.f10802f.f12363j;
        this.f10662d = SystemClock.elapsedRealtime();
        for (int i = 0; i < list.size(); i++) {
            final C4652bx c4652bx = list.get(i);
            if (c4652bx != null) {
                long jM9737by = c4652bx.m9737by();
                if (jM9737by > 0) {
                    C5185d.m14395a().m14406a(new Runnable() { // from class: com.anythink.core.c.a.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (C4501a.this.f10804h.get()) {
                                return;
                            }
                            C4501a.this.m7575a(c4652bx, interfaceC4506b);
                        }
                    }, jM9737by);
                } else {
                    m7575a(c4652bx, interfaceC4506b);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m7575a(final C4652bx c4652bx, InterfaceC4506b interfaceC4506b) {
        C4674p c4674pM14715a = C5206t.m14715a(c4652bx);
        ATBaseAdAdapter aTBaseAdAdapter = c4674pM14715a != null ? c4674pM14715a.f13479a : null;
        if (aTBaseAdAdapter == null) {
            String strM10363b = c4652bx.m9820u() + " not exist!";
            if (c4674pM14715a != null) {
                strM10363b = c4674pM14715a.m10363b(strM10363b);
            }
            m7579a(false, ATBiddingResult.fail(strM10363b), c4652bx, -9, (C4511c) null, (C4510b) null);
            return;
        }
        this.f10663e.add(aTBaseAdAdapter);
        try {
            AbstractC4507c abstractC4507c = new AbstractC4507c(aTBaseAdAdapter) { // from class: com.anythink.core.c.a.2
                @Override // com.anythink.core.api.ATBiddingListener
                public final void onC2SBidResult(ATBiddingResult aTBiddingResult) {
                    ATBaseAdAdapter aTBaseAdAdapter2 = this.f10785c;
                    String internalNetworkSDKVersion = "";
                    if (aTBaseAdAdapter2 != null) {
                        try {
                            internalNetworkSDKVersion = aTBaseAdAdapter2.getInternalNetworkSDKVersion();
                        } catch (Throwable unused) {
                        }
                        C4501a.this.f10663e.remove(this.f10785c);
                        this.f10785c.releaseLoadResource();
                    }
                    m7586a(aTBiddingResult, null, new C4510b(internalNetworkSDKVersion));
                }

                @Override // com.anythink.core.api.ATBiddingListener
                public final void onC2SBiddingResultWithCache(ATBiddingResult aTBiddingResult, BaseAd baseAd) {
                    ATBaseAdAdapter aTBaseAdAdapter2 = this.f10785c;
                    String internalNetworkSDKVersion = "";
                    if (aTBaseAdAdapter2 != null) {
                        try {
                            internalNetworkSDKVersion = aTBaseAdAdapter2.getInternalNetworkSDKVersion();
                        } catch (Throwable unused) {
                        }
                        C4501a.this.f10663e.remove(this.f10785c);
                        this.f10785c.releaseLoadResource();
                    }
                    m7586a(aTBiddingResult, new C4511c(this.f10785c, baseAd), new C4510b(internalNetworkSDKVersion));
                }

                /* JADX INFO: renamed from: a */
                private void m7586a(final ATBiddingResult aTBiddingResult, final C4511c c4511c, final C4510b c4510b) {
                    C5185d.m14395a().m14404a(new Runnable() { // from class: com.anythink.core.c.a.2.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C4501a.this.m7579a(aTBiddingResult.isSuccessWithUseType(), aTBiddingResult, c4652bx, C4501a.m7568a(aTBiddingResult), c4511c, c4510b);
                        }
                    });
                }
            };
            this.f10664k = C5275n.m15745a(this.f10802f.f12355b).m15749a(this.f10802f.f12358e);
            C4619ar c4619ar = this.f10802f.f12356c;
            ATAdRequest aTAdRequestM9078b = c4619ar != null ? c4619ar.m9078b() : null;
            C5273l c5273l = this.f10664k;
            C4601a c4601a = this.f10802f;
            Map<String, Object> mapM15627a = c5273l.m15627a(c4601a.f12358e, c4601a.f12357d, c4652bx, aTAdRequestM9078b);
            try {
                double dM7682a = C4514b.m7682a(this.f10802f, c4652bx);
                if (dM7682a > 0.0d) {
                    mapM15627a.put("bid_floor", Double.valueOf(dM7682a * m7653a(c4652bx)));
                }
            } catch (Throwable th) {
                Log.w(C5170aa.f17553a, "C2S startBidRequest with exception:" + th.getMessage());
            }
            C4672n c4672nM10210ag = this.f10802f.f12372s.m10210ag();
            C5177ah.m14337a(c4672nM10210ag, c4652bx, 0, false);
            C5201o.m14616a(mapM15627a, c4672nM10210ag);
            if (c4652bx.m9795n() == 22) {
                C5192f.m14454a(this.f10664k, mapM15627a, c4652bx, this.f10802f.f12377x);
            }
            C4619ar c4619ar2 = this.f10802f.f12356c;
            Context contextM9075a = c4619ar2 != null ? c4619ar2.m9075a() : null;
            if (contextM9075a == null) {
                contextM9075a = this.f10802f.f12355b;
            }
            boolean zInternalStartBiddingRequest = aTBaseAdAdapter.internalStartBiddingRequest(contextM9075a, mapM15627a, this.f10802f.f12370q, new C4505a(this.f10802f.f12372s, c4652bx.m9576G(), mapM15627a, abstractC4507c));
            if (interfaceC4506b != null) {
                interfaceC4506b.mo7619a(c4652bx, aTBaseAdAdapter);
            }
            if (zInternalStartBiddingRequest) {
                return;
            }
            m7572a(ATBiddingResult.fail("This network don't support head bidding in current TopOn's version."), c4652bx);
        } catch (Throwable th2) {
            th2.printStackTrace();
            m7572a(ATBiddingResult.fail(th2.getMessage()), c4652bx);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m7580a(C4652bx c4652bx, C4684z c4684z, long j, int i, C4511c c4511c, C4510b c4510b) {
        int i2;
        final ATBaseAdAdapter aTBaseAdAdapterM7641a;
        boolean zIsSuccessWithUseType = c4684z.isSuccessWithUseType();
        C4605ad c4605adM7570a = m7570a(c4652bx, c4684z, j, c4511c, c4510b);
        double price = zIsSuccessWithUseType ? c4605adM7570a.getPrice() : 0.0d;
        boolean zM7649a = AbstractC4512d.m7649a(zIsSuccessWithUseType, c4652bx, c4605adM7570a);
        double dM9658aX = c4652bx.m9658aX();
        boolean z = dM9658aX <= 0.0d || price <= dM9658aX;
        AdError adErrorM14293a = zIsSuccessWithUseType ? C5172ac.m14293a(0, this.f10802f.f12372s, c4652bx, c4605adM7570a) : null;
        boolean z2 = adErrorM14293a != null;
        if (zIsSuccessWithUseType && !zM7649a && z && !z2) {
            m7656a(c4652bx, c4605adM7570a);
            String str = C4559i.s.f11496m;
            C4601a c4601a = this.f10802f;
            C5170aa.m14279a(str, c4601a.f12358e, C5201o.m14639f(String.valueOf(c4601a.f12359f)), c4652bx);
            return true;
        }
        if (zM7649a) {
            AbstractC4512d.m7648a(c4652bx, ATBidRequestInfo.LESS_THAN_BID_FLOOR_TYPE, j, -11);
            c4652bx.m9697b(price);
            c4652bx.m9752e(c4605adM7570a.getSortPrice());
            c4652bx.m9625a(c4605adM7570a);
        } else if (z2) {
            AbstractC4512d.m7648a(c4652bx, adErrorM14293a.getPlatformMSG(), j, -13);
            c4652bx.m9697b(price);
            c4652bx.m9752e(c4605adM7570a.getSortPrice());
            c4652bx.m9625a(c4605adM7570a);
        } else {
            if (z || c4652bx.m9795n() != 72) {
                i2 = i;
            } else {
                c4684z.errorMsg = ATBidRequestInfo.JAD_PRICE_EXCEPTION_TYPE;
                i2 = -12;
            }
            AbstractC4512d.m7648a(c4652bx, c4684z.errorMsg, j, i2);
            c4605adM7570a.errorMsg = c4684z.getErrorMsg();
            c4652bx.m9625a(c4605adM7570a);
        }
        if (c4511c != null && (aTBaseAdAdapterM7641a = c4511c.m7641a()) != null) {
            C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.core.c.a.3
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        ATBaseAdAdapter aTBaseAdAdapter = aTBaseAdAdapterM7641a;
                        if (aTBaseAdAdapter != null) {
                            aTBaseAdAdapter.internalDestroy();
                        }
                    } catch (Throwable th) {
                        Log.e("anythink", "destroy error:" + aTBaseAdAdapterM7641a, th);
                    }
                }
            });
        }
        String str2 = C4559i.s.f11497n;
        C4601a c4601a2 = this.f10802f;
        C5170aa.m14279a(str2, c4601a2.f12358e, C5201o.m14639f(String.valueOf(c4601a2.f12359f)), c4652bx);
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static void m7576a(C4652bx c4652bx, C4684z c4684z) {
        Object extra;
        if (c4652bx.m9795n() != 75 || (extra = c4684z.getExtra()) == null) {
            return;
        }
        String str = (String) extra;
        JSONObject jSONObjectM9660aZ = c4652bx.m9660aZ();
        if (jSONObjectM9660aZ == null || TextUtils.isEmpty(str)) {
            return;
        }
        double dOptDouble = jSONObjectM9660aZ.optDouble(str, 0.0d);
        if (dOptDouble > 0.0d) {
            c4684z.setSortPrice(dOptDouble);
            c4684z.setPrice(dOptDouble);
        }
    }

    /* JADX INFO: renamed from: a */
    private C4605ad m7570a(C4652bx c4652bx, C4684z c4684z, long j, C4511c c4511c, C4510b c4510b) {
        double dM14603a;
        Double dValueOf;
        double dM14603a2;
        Double dValueOf2;
        m7576a(c4652bx, c4684z);
        c4652bx.m9754e(j);
        c4652bx.m9620a(c4684z.currency);
        double dM7652a = m7652a(c4684z.getSortPrice(), c4652bx);
        boolean zIsSamePrice = c4684z.isSamePrice();
        double dM7652a2 = zIsSamePrice ? dM7652a : m7652a(c4684z.getPrice(), c4652bx);
        if (dM7652a <= 0.0d) {
            Log.w(C5170aa.f17553a, "NetworkName:" + c4652bx.m9799o() + ",AdSourceId:" + c4652bx.m9576G() + " c2s sort price return 0,please check network placement c2s config");
            dValueOf = Double.valueOf(dM7652a);
            dM14603a = C5201o.m14603a(c4652bx);
        } else {
            dM14603a = dM7652a;
            dValueOf = null;
        }
        if (dM7652a2 <= 0.0d) {
            Log.w(C5170aa.f17553a, "NetworkName:" + c4652bx.m9799o() + ",AdSourceId:" + c4652bx.m9576G() + " c2s real price return 0,please check network placement c2s config");
            dValueOf2 = Double.valueOf(dM7652a2);
            dM14603a2 = C5201o.m14603a(c4652bx);
        } else {
            dM14603a2 = dM7652a2;
            dValueOf2 = null;
        }
        if (dValueOf != null || dValueOf2 != null) {
            C4601a c4601a = this.f10802f;
            C5160f.m14145a(c4601a.f12357d, c4601a.f12358e, c4652bx, dValueOf, dValueOf2, c4510b);
        }
        C4605ad c4605ad = new C4605ad(c4684z.isSuccessWithUseType(), dM14603a, dM14603a2, c4684z.token, c4684z.winNoticeUrl, c4684z.loseNoticeUrl, c4684z.displayNoticeUrl, "");
        c4605ad.f12462l = m7653a(c4652bx);
        ATAdConst.CURRENCY currency = c4684z.currency;
        if (currency != null) {
            c4605ad.f12452b = currency.toString();
        }
        c4605ad.setExtra(c4684z.getExtra());
        c4605ad.setBiddingNotice(c4684z.biddingNotice);
        c4605ad.f12456f = c4652bx.m9564A() + System.currentTimeMillis();
        c4605ad.f12455e = c4652bx.m9564A();
        c4605ad.f12461k = c4652bx.m9576G();
        c4605ad.f12454d = c4652bx.m9795n();
        c4605ad.f12469s = c4511c;
        c4605ad.f12470t = c4511c != null;
        double dM14708a = c4684z.originPrice;
        int i = AnonymousClass4.f10676a[c4684z.currency.ordinal()];
        if (i == 1) {
            dM14708a = c4684z.originPrice;
        } else if (i == 2) {
            dM14708a = c4684z.originPrice / 100.0d;
        } else if (i == 3) {
            dM14708a = c4684z.originPrice * C5205s.m14708a();
        }
        c4605ad.rmbPrice = dM14708a;
        m7654a(c4652bx.m9795n(), c4605ad, 0.0d, zIsSamePrice);
        m7577a((C4684z) c4605ad, c4652bx);
        return c4605ad;
    }

    /* JADX INFO: renamed from: com.anythink.core.c.a$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f10676a;

        static {
            int[] iArr = new int[ATAdConst.CURRENCY.values().length];
            f10676a = iArr;
            try {
                iArr[ATAdConst.CURRENCY.RMB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10676a[ATAdConst.CURRENCY.RMB_CENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10676a[ATAdConst.CURRENCY.USD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.anythink.core.p109c.AbstractC4512d
    /* JADX INFO: renamed from: a */
    public final void mo7585a(C4652bx c4652bx, C4684z c4684z, long j) {
        m7580a(c4652bx, c4684z, j, -1, (C4511c) null, (C4510b) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m7579a(boolean z, ATBiddingResult aTBiddingResult, C4652bx c4652bx, int i, C4511c c4511c, C4510b c4510b) {
        boolean z2;
        C4617ap c4617apM9717be;
        C4617ap c4617apM15701bi;
        if (z) {
            try {
                C4517f c4517fM7755a = C4517f.m7755a();
                String strM9576G = c4652bx.m9576G();
                ConcurrentHashMap<String, Integer> concurrentHashMap = c4517fM7755a.f10935b;
                if (concurrentHashMap != null) {
                    if (concurrentHashMap.get(strM9576G + "_c2sfirstStatus") == null) {
                        z2 = true;
                        C5160f.m14135a(this.f10802f.f12358e, c4652bx, z2, SystemClock.elapsedRealtime() - this.f10662d, this.f10802f);
                    } else {
                        z2 = false;
                        C5160f.m14135a(this.f10802f.f12358e, c4652bx, z2, SystemClock.elapsedRealtime() - this.f10662d, this.f10802f);
                    }
                } else {
                    z2 = true;
                    C5160f.m14135a(this.f10802f.f12358e, c4652bx, z2, SystemClock.elapsedRealtime() - this.f10662d, this.f10802f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C4517f c4517fM7755a2 = C4517f.m7755a();
        String strM9576G2 = c4652bx.m9576G();
        if (c4517fM7755a2.f10935b == null) {
            c4517fM7755a2.f10935b = new ConcurrentHashMap<>();
        }
        c4517fM7755a2.f10935b.put(strM9576G2 + "_c2sfirstStatus", 1);
        if (!this.f10804h.get()) {
            boolean zM7580a = m7580a(c4652bx, aTBiddingResult, SystemClock.elapsedRealtime() - this.f10662d, i, c4511c, c4510b);
            List<C4652bx> listSynchronizedList = Collections.synchronizedList(new ArrayList(1));
            listSynchronizedList.add(c4652bx);
            this.f10660b.remove(c4652bx);
            if (this.f10660b.size() == 0) {
                this.f10804h.set(true);
            }
            if (this.f10661c != null) {
                if (!zM7580a) {
                    zM7580a = m7658a(c4652bx, aTBiddingResult.errorMsg, -1);
                }
                if (zM7580a) {
                    C5273l c5273l = this.f10664k;
                    if (c5273l != null && (c4617apM9717be = c4652bx.m9717be()) != null && (c4617apM15701bi = c5273l.m15701bi()) != null) {
                        String strM9062c = c4617apM15701bi.m9062c();
                        c4617apM9717be.m9063c(strM9062c);
                        if (!TextUtils.isEmpty(strM9062c)) {
                            String strM9576G3 = c4652bx.m9576G();
                            c4617apM9717be.m9061b(C5072a.m13346b(strM9062c, strM9576G3 + "_" + c4652bx.m9584K() + "_" + this.f10802f.f12357d).m13349a());
                            c4617apM9717be.m9065d(C5072a.m13346b(strM9062c, strM9576G3 + "_" + c4652bx.m9778j() + "_" + this.f10802f.f12357d).m13349a());
                        }
                    }
                    this.f10661c.mo7620a(listSynchronizedList, (List<C4652bx>) null);
                    return;
                }
                this.f10661c.mo7620a((List<C4652bx>) null, listSynchronizedList);
            }
            return;
        }
        C4605ad c4605adM7570a = m7570a(c4652bx, aTBiddingResult, SystemClock.elapsedRealtime() - this.f10662d, c4511c, c4510b);
        C4515c.m7690a(c4605adM7570a, new C4625ax(4, c4652bx, this.f10802f.f12372s, c4605adM7570a.getPrice()), true, 29);
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m7572a(ATBiddingResult aTBiddingResult, C4652bx c4652bx) {
        m7579a(false, aTBiddingResult, c4652bx, -1, (C4511c) null, (C4510b) null);
    }

    /* JADX INFO: renamed from: a */
    private static ATBiddingResult m7569a(String str) {
        return ATBiddingResult.fail(str);
    }

    @Override // com.anythink.core.p109c.AbstractC4512d
    /* JADX INFO: renamed from: a */
    public final synchronized void mo7583a() {
        try {
            if (!this.f10804h.get()) {
                this.f10804h.set(true);
                ArrayList arrayList = new ArrayList(3);
                ArrayList arrayList2 = new ArrayList(3);
                for (C4652bx c4652bx : this.f10660b) {
                    if (m7658a(c4652bx, "bid timeout", -3)) {
                        arrayList.add(c4652bx);
                    } else {
                        m7580a(c4652bx, ATBiddingResult.fail("bid timeout!"), SystemClock.elapsedRealtime() - this.f10662d, -3, (C4511c) null, (C4510b) null);
                        arrayList2.add(c4652bx);
                    }
                }
                this.f10660b.clear();
                InterfaceC4506b interfaceC4506b = this.f10661c;
                if (interfaceC4506b != null) {
                    interfaceC4506b.mo7620a(arrayList, arrayList2);
                }
                this.f10661c = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    private static int m7581b(ATBiddingResult aTBiddingResult) {
        if (aTBiddingResult.isSuccessWithUseType()) {
            return 0;
        }
        return TextUtils.equals(aTBiddingResult.errorMsg, ATBidRequestInfo.BID_TYPE_ERROR_TYPE) ? -10 : -1;
    }

    /* JADX INFO: renamed from: a */
    private static void m7577a(C4684z c4684z, C4652bx c4652bx) {
        double dM9659aY = c4652bx.m9659aY();
        if (dM9659aY > 0.0d) {
            double d = c4684z.originPrice * (1.0d - dM9659aY);
            c4684z.setPrice(d);
            c4684z.setSortPrice(d);
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m7582b(double d, C4652bx c4652bx) {
        double dM9658aX = c4652bx.m9658aX();
        return dM9658aX <= 0.0d || d <= dM9658aX;
    }

    /* JADX INFO: renamed from: a */
    private void m7578a(C5273l c5273l, C4652bx c4652bx) {
        C4617ap c4617apM9717be;
        C4617ap c4617apM15701bi;
        if (c5273l == null || c4652bx == null || (c4617apM9717be = c4652bx.m9717be()) == null || (c4617apM15701bi = c5273l.m15701bi()) == null) {
            return;
        }
        String strM9062c = c4617apM15701bi.m9062c();
        c4617apM9717be.m9063c(strM9062c);
        if (TextUtils.isEmpty(strM9062c)) {
            return;
        }
        String strM9576G = c4652bx.m9576G();
        c4617apM9717be.m9061b(C5072a.m13346b(strM9062c, strM9576G + "_" + c4652bx.m9584K() + "_" + this.f10802f.f12357d).m13349a());
        c4617apM9717be.m9065d(C5072a.m13346b(strM9062c, strM9576G + "_" + c4652bx.m9778j() + "_" + this.f10802f.f12357d).m13349a());
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m7568a(ATBiddingResult aTBiddingResult) {
        if (aTBiddingResult.isSuccessWithUseType()) {
            return 0;
        }
        return TextUtils.equals(aTBiddingResult.errorMsg, ATBidRequestInfo.BID_TYPE_ERROR_TYPE) ? -10 : -1;
    }
}
