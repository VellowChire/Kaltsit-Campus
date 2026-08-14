package com.anythink.rewardvideo.p227a;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.anythink.core.api.ATAdStatusInfo;
import com.anythink.core.api.ATNetworkConfirmInfo;
import com.anythink.core.api.AdError;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.common.C4575f;
import com.anythink.core.common.C4685i;
import com.anythink.core.common.C5125t;
import com.anythink.core.common.p114a.C4522b;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4561k;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4619ar;
import com.anythink.core.common.p121h.C4632bd;
import com.anythink.core.common.p121h.C4667i;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p144k.InterfaceC4818e;
import com.anythink.core.common.p191u.C5159e;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p191u.C5161g;
import com.anythink.core.common.p202v.C5170aa;
import com.anythink.core.common.p202v.C5177ah;
import com.anythink.core.common.p202v.C5189c;
import com.anythink.core.common.p202v.C5190d;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.rewardvideo.api.ATRewardVideoExListener;
import com.anythink.rewardvideo.api.ATRewardVideoListener;
import com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter;
import com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.rewardvideo.a.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5583f implements CustomRewardedVideoEventListener {

    /* JADX INFO: renamed from: b */
    long f20397b;

    /* JADX INFO: renamed from: c */
    boolean f20398c;

    /* JADX INFO: renamed from: d */
    boolean f20399d;

    /* JADX INFO: renamed from: e */
    C4672n f20400e;

    /* JADX INFO: renamed from: f */
    boolean f20401f;

    /* JADX INFO: renamed from: g */
    long f20402g;

    /* JADX INFO: renamed from: h */
    long f20403h;

    /* JADX INFO: renamed from: i */
    boolean f20404i;

    /* JADX INFO: renamed from: l */
    boolean f20407l;

    /* JADX INFO: renamed from: m */
    boolean f20408m;

    /* JADX INFO: renamed from: n */
    private ATRewardVideoListener f20409n;

    /* JADX INFO: renamed from: o */
    private CustomRewardVideoAdapter f20410o;

    /* JADX INFO: renamed from: p */
    private InterfaceC4818e f20411p;

    /* JADX INFO: renamed from: q */
    private long f20412q;

    /* JADX INFO: renamed from: r */
    private long f20413r;

    /* JADX INFO: renamed from: j */
    int f20405j = 0;

    /* JADX INFO: renamed from: a */
    long f20396a = 0;

    /* JADX INFO: renamed from: k */
    boolean f20406k = true;

    public C5583f(CustomRewardVideoAdapter customRewardVideoAdapter, InterfaceC4818e interfaceC4818e, ATRewardVideoListener aTRewardVideoListener) {
        this.f20409n = aTRewardVideoListener;
        this.f20410o = customRewardVideoAdapter;
        this.f20411p = interfaceC4818e;
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public final void onRewardedVideoAdPlayStart() {
        if ((this.f20410o == null || (C5190d.m14431a().m14443a(this.f20410o) && C5190d.m14431a().m14445b(this.f20410o))) && !this.f20407l) {
            this.f20407l = true;
            this.f20396a = System.currentTimeMillis();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f20397b = jElapsedRealtime;
            if (this.f20412q == 0) {
                this.f20412q = jElapsedRealtime;
            }
            C4561k c4561kM8130a = C4561k.m8130a(this.f20410o);
            CustomRewardVideoAdapter customRewardVideoAdapter = this.f20410o;
            if (customRewardVideoAdapter != null) {
                C4672n trackingInfo = customRewardVideoAdapter.getTrackingInfo();
                trackingInfo.m10193a(this.f20410o.getInternalNetworkInfoMap());
                C5190d.m14431a().m14441a(trackingInfo, this.f20410o.getUnitGroupInfo(), 6);
                m17198a(trackingInfo);
                InterfaceC4818e interfaceC4818e = this.f20411p;
                if (interfaceC4818e != null) {
                    interfaceC4818e.mo11422a(this.f20397b, this.f20410o, trackingInfo);
                }
                String strM9532aO = trackingInfo.m9532aO();
                C5125t.m13864a().m13871a(strM9532aO, c4561kM8130a);
                m17201a(strM9532aO, 6);
            }
            if (!this.f20406k || this.f20409n == null) {
                return;
            }
            if (c4561kM8130a.getNetworkFirmId() == -1) {
                C5161g.m14186a(C4559i.o.f11461b, this.f20410o, null);
            }
            this.f20409n.onRewardedVideoAdPlayStart(c4561kM8130a);
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public final void onRewardedVideoAdPlayEnd() {
        if (this.f20408m) {
            return;
        }
        this.f20408m = true;
        if (this.f20413r == 0) {
            this.f20413r = SystemClock.elapsedRealtime();
        }
        CustomRewardVideoAdapter customRewardVideoAdapter = this.f20410o;
        if (customRewardVideoAdapter != null) {
            if (customRewardVideoAdapter.getDismissType() == 0) {
                this.f20405j = 3;
            }
            m17202b(this.f20410o.getTrackingInfo());
        }
        ATRewardVideoListener aTRewardVideoListener = this.f20409n;
        if (aTRewardVideoListener != null) {
            aTRewardVideoListener.onRewardedVideoAdPlayEnd(C4561k.m8130a(this.f20410o));
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public final void onRewardedVideoAdPlayFailed(String str, String str2) {
        this.f20405j = 99;
        AdError errorCode = ErrorCode.getErrorCode(ErrorCode.adShowError, str, str2);
        CustomRewardVideoAdapter customRewardVideoAdapter = this.f20410o;
        if (customRewardVideoAdapter != null) {
            C4672n trackingInfo = customRewardVideoAdapter.getTrackingInfo();
            if (trackingInfo.m10173Y() == 66) {
                this.f20406k = false;
            }
            String strM9532aO = trackingInfo.m9532aO();
            m17197a(errorCode, trackingInfo);
            m17200a(trackingInfo.m9532aO());
            m17201a(strM9532aO, 7);
        }
        ATRewardVideoListener aTRewardVideoListener = this.f20409n;
        if (aTRewardVideoListener != null) {
            aTRewardVideoListener.onRewardedVideoAdPlayFailed(errorCode, C4561k.m8130a(this.f20410o));
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public final void onRewardedVideoAdClosed() {
        CustomRewardVideoAdapter customRewardVideoAdapter = this.f20410o;
        if (customRewardVideoAdapter != null) {
            C4672n trackingInfo = customRewardVideoAdapter.getTrackingInfo();
            int dismissType = this.f20405j;
            if (dismissType == 0) {
                dismissType = this.f20410o.getDismissType();
            }
            if (dismissType == 0) {
                dismissType = 1;
            }
            trackingInfo.m10146K(dismissType);
            C5170aa.m14274a(trackingInfo, C4559i.s.f11488e, C4559i.s.f11496m, this.f20398c ? "" : "onReward() is not fired");
            long j = this.f20396a;
            if (j != 0) {
                C5160f.m14096a(trackingInfo, this.f20398c, j, System.currentTimeMillis(), SystemClock.elapsedRealtime() - this.f20397b);
            }
            Map<String, Object> adExtraInfoMap = this.f20410o.getAdExtraInfoMap();
            if (adExtraInfoMap != null) {
                Object obj = adExtraInfoMap.get(C4522b.b.f10979a);
                if (obj instanceof Integer) {
                    trackingInfo.m10162S(((Integer) obj).intValue());
                }
            }
            C5189c.m14421a().m14430c(this.f20410o);
            C5160f.m14095a(trackingInfo, this.f20398c);
            if (this.f20399d) {
                try {
                    C5190d.m14431a().m14447d(this.f20410o);
                    this.f20410o.clearImpressionListener();
                    this.f20410o.internalDestroy();
                } catch (Throwable unused) {
                }
            } else {
                C4569s.m8182b().m8264a(new Runnable() { // from class: com.anythink.rewardvideo.a.f.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C5190d.m14431a().m14447d(C5583f.this.f20410o);
                            C5583f.this.f20410o.clearImpressionListener();
                            C5583f.this.f20410o.internalDestroy();
                        } catch (Throwable unused2) {
                        }
                    }
                }, 5000L);
            }
            m17200a(trackingInfo.m9532aO());
            ATRewardVideoListener aTRewardVideoListener = this.f20409n;
            if (aTRewardVideoListener != null) {
                aTRewardVideoListener.onRewardedVideoAdClosed(C4561k.m8135a(trackingInfo, this.f20410o));
            }
            m17201a(trackingInfo.m9532aO(), 18);
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public final void onRewardedVideoAdPlayClicked() {
        ATRewardVideoListener aTRewardVideoListener;
        CustomRewardVideoAdapter customRewardVideoAdapter = this.f20410o;
        if ((customRewardVideoAdapter == null || m17203c(customRewardVideoAdapter.getTrackingInfo())) && (aTRewardVideoListener = this.f20409n) != null) {
            aTRewardVideoListener.onRewardedVideoAdPlayClicked(C4561k.m8130a(this.f20410o));
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public final void onReward() {
        if ((this.f20410o == null || C5190d.m14431a().m14446c(this.f20410o)) && !this.f20399d) {
            this.f20399d = true;
            if (!this.f20398c && this.f20411p != null) {
                C4672n trackingInfo = this.f20410o.getTrackingInfo();
                m17199a(this.f20411p, trackingInfo, true, false);
                this.f20411p.mo11421a(this.f20412q, this.f20413r, this.f20410o, trackingInfo);
            }
            this.f20398c = true;
            ATRewardVideoListener aTRewardVideoListener = this.f20409n;
            if (aTRewardVideoListener != null) {
                aTRewardVideoListener.onReward(C4561k.m8130a(this.f20410o));
            }
            CustomRewardVideoAdapter customRewardVideoAdapter = this.f20410o;
            if (customRewardVideoAdapter != null) {
                C5170aa.m14274a(customRewardVideoAdapter.getTrackingInfo(), C4559i.s.f11492i, C4559i.s.f11496m, "");
            }
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public final void onRewardFailed() {
        try {
            if (this.f20399d) {
                return;
            }
            this.f20399d = true;
            C4672n trackingInfo = this.f20410o.getTrackingInfo();
            m17199a(this.f20411p, trackingInfo, false, false);
            ATRewardVideoListener aTRewardVideoListener = this.f20409n;
            if (aTRewardVideoListener != null && (aTRewardVideoListener instanceof ATRewardVideoExListener)) {
                ((ATRewardVideoExListener) aTRewardVideoListener).onRewardFailed(C4561k.m8130a(this.f20410o));
            }
            if (this.f20410o != null) {
                C5170aa.m14274a(trackingInfo, C4559i.s.f11492i, C4559i.s.f11497n, "");
            }
        } catch (Throwable th) {
            C5160f.m14180b("onRewardFailed error", th.getMessage(), C4569s.m8182b().m8338r());
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public final void onDeeplinkCallback(boolean z) {
        ATRewardVideoListener aTRewardVideoListener = this.f20409n;
        if (aTRewardVideoListener != null && (aTRewardVideoListener instanceof ATRewardVideoExListener)) {
            ((ATRewardVideoExListener) aTRewardVideoListener).onDeeplinkCallback(C4561k.m8130a(this.f20410o), z);
        }
        CustomRewardVideoAdapter customRewardVideoAdapter = this.f20410o;
        if (customRewardVideoAdapter != null) {
            C5170aa.m14274a(customRewardVideoAdapter.getTrackingInfo(), C4559i.s.f11493j, z ? C4559i.s.f11496m : C4559i.s.f11497n, "");
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public final void onDownloadConfirm(Context context, ATNetworkConfirmInfo aTNetworkConfirmInfo) {
        ATRewardVideoListener aTRewardVideoListener = this.f20409n;
        if (aTRewardVideoListener != null && (aTRewardVideoListener instanceof ATRewardVideoExListener)) {
            ((ATRewardVideoExListener) aTRewardVideoListener).onDownloadConfirm(context, C4561k.m8130a(this.f20410o), aTNetworkConfirmInfo);
        }
        CustomRewardVideoAdapter customRewardVideoAdapter = this.f20410o;
        if (customRewardVideoAdapter != null) {
            C5170aa.m14274a(customRewardVideoAdapter.getTrackingInfo(), C4559i.s.f11494k, C4559i.s.f11496m, "");
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public final void onRewardedVideoAdAgainPlayStart() {
        if (this.f20410o == null || (C5190d.m14431a().m14443a(this.f20410o) && C5190d.m14431a().m14445b(this.f20410o))) {
            this.f20405j = 0;
            if (this.f20402g == 0) {
                this.f20402g = SystemClock.elapsedRealtime();
            }
            this.f20403h = 0L;
            C4672n c4672nM17195a = m17195a();
            if (this.f20410o != null && c4672nM17195a != null) {
                C5190d.m14431a().m14441a(c4672nM17195a, this.f20410o.getUnitGroupInfo(), 6);
                C5159e.m14054a(C4569s.m8182b().m8317g());
                C5159e.m14056a(13, c4672nM17195a, this.f20410o.getUnitGroupInfo());
                C5190d.m14431a().m14441a(c4672nM17195a, this.f20410o.getUnitGroupInfo(), C5190d.f17645b);
                m17198a(c4672nM17195a);
                InterfaceC4818e interfaceC4818e = this.f20411p;
                if (interfaceC4818e != null) {
                    interfaceC4818e.mo11422a(this.f20397b, this.f20410o, c4672nM17195a);
                }
            }
            ATRewardVideoListener aTRewardVideoListener = this.f20409n;
            if (aTRewardVideoListener == null || !(aTRewardVideoListener instanceof ATRewardVideoExListener)) {
                return;
            }
            ((ATRewardVideoExListener) aTRewardVideoListener).onRewardedVideoAdAgainPlayStart(C4561k.m8135a(c4672nM17195a, this.f20410o));
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public final void onRewardedVideoAdAgainPlayEnd() {
        if (this.f20404i) {
            return;
        }
        this.f20404i = true;
        if (this.f20403h == 0) {
            this.f20403h = SystemClock.elapsedRealtime();
        }
        C4672n c4672nM17195a = m17195a();
        if (this.f20410o != null && c4672nM17195a != null) {
            m17202b(c4672nM17195a);
        }
        ATRewardVideoListener aTRewardVideoListener = this.f20409n;
        if (aTRewardVideoListener == null || !(aTRewardVideoListener instanceof ATRewardVideoExListener)) {
            return;
        }
        ((ATRewardVideoExListener) aTRewardVideoListener).onRewardedVideoAdAgainPlayEnd(C4561k.m8135a(c4672nM17195a, this.f20410o));
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public final void onRewardedVideoAdAgainPlayFailed(String str, String str2) {
        this.f20405j = 99;
        AdError errorCode = ErrorCode.getErrorCode(ErrorCode.adShowError, str, str2);
        C4672n c4672nM17195a = m17195a();
        if (this.f20410o != null && c4672nM17195a != null) {
            m17197a(errorCode, c4672nM17195a);
        }
        ATRewardVideoListener aTRewardVideoListener = this.f20409n;
        if (aTRewardVideoListener == null || !(aTRewardVideoListener instanceof ATRewardVideoExListener)) {
            return;
        }
        ((ATRewardVideoExListener) aTRewardVideoListener).onRewardedVideoAdAgainPlayFailed(errorCode, C4561k.m8135a(c4672nM17195a, this.f20410o));
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public final void onRewardedVideoAdAgainPlayClicked() {
        ATRewardVideoListener aTRewardVideoListener;
        C4672n c4672nM17195a = m17195a();
        if ((this.f20410o == null || c4672nM17195a == null || m17203c(c4672nM17195a)) && (aTRewardVideoListener = this.f20409n) != null && (aTRewardVideoListener instanceof ATRewardVideoExListener)) {
            ((ATRewardVideoExListener) aTRewardVideoListener).onRewardedVideoAdAgainPlayClicked(C4561k.m8135a(c4672nM17195a, this.f20410o));
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public final void onAgainReward() {
        InterfaceC4818e interfaceC4818e;
        if (this.f20410o == null || C5190d.m14431a().m14446c(this.f20410o)) {
            C4672n c4672nM17195a = m17195a();
            if (!this.f20401f && (interfaceC4818e = this.f20411p) != null) {
                m17199a(interfaceC4818e, c4672nM17195a, true, true);
                this.f20411p.mo11421a(this.f20402g, this.f20403h, this.f20410o, c4672nM17195a);
            }
            this.f20401f = true;
            ATRewardVideoListener aTRewardVideoListener = this.f20409n;
            if (aTRewardVideoListener != null && (aTRewardVideoListener instanceof ATRewardVideoExListener)) {
                ((ATRewardVideoExListener) aTRewardVideoListener).onAgainReward(C4561k.m8135a(c4672nM17195a, this.f20410o));
            }
            if (this.f20410o != null) {
                C5170aa.m14274a(c4672nM17195a, C4559i.s.f11492i, C4559i.s.f11496m, "");
            }
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public final void onAgainRewardFailed() {
        try {
            if (this.f20401f) {
                return;
            }
            this.f20401f = true;
            C4672n c4672nM17195a = m17195a();
            m17199a(this.f20411p, c4672nM17195a, false, true);
            ATRewardVideoListener aTRewardVideoListener = this.f20409n;
            if (aTRewardVideoListener != null && (aTRewardVideoListener instanceof ATRewardVideoExListener)) {
                ((ATRewardVideoExListener) aTRewardVideoListener).onAgainRewardFailed(C4561k.m8135a(c4672nM17195a, this.f20410o));
            }
            if (this.f20410o != null) {
                C5170aa.m14274a(c4672nM17195a, C4559i.s.f11492i, C4559i.s.f11497n, "");
            }
        } catch (Throwable th) {
            C5160f.m14180b("onAgainRewardFailed error", th.getMessage(), C4569s.m8182b().m8338r());
        }
    }

    /* JADX INFO: renamed from: a */
    private C4672n m17195a() {
        CustomRewardVideoAdapter customRewardVideoAdapter;
        if (this.f20400e == null && (customRewardVideoAdapter = this.f20410o) != null) {
            C4672n c4672nM10210ag = customRewardVideoAdapter.getTrackingInfo().m10210ag();
            this.f20400e = c4672nM10210ag;
            c4672nM10210ag.f13469t = 6;
            this.f20400e.m10311n(C5201o.m14622b(c4672nM10210ag.m9533aP(), this.f20400e.m10150M(), System.currentTimeMillis()));
        }
        return this.f20400e;
    }

    /* JADX INFO: renamed from: a */
    private void m17198a(final C4672n c4672n) {
        C5189c.m14421a().m14424a(this.f20410o);
        String ilrd = this.f20410o.getILRD();
        if (!TextUtils.isEmpty(ilrd)) {
            c4672n.m10258d(ilrd);
        }
        C5190d.m14431a().m14440a(this.f20410o, new C5190d.a() { // from class: com.anythink.rewardvideo.a.f.2
            @Override // com.anythink.core.common.p202v.C5190d.a
            /* JADX INFO: renamed from: b */
            public final void mo14449b() {
            }

            @Override // com.anythink.core.common.p202v.C5190d.a
            /* JADX INFO: renamed from: a */
            public final void mo14448a() {
                C5177ah.m14344b(c4672n, C5583f.this.f20410o);
                C5159e.m14054a(C4569s.m8182b().m8317g());
                C5159e.m14056a(4, c4672n, C5583f.this.f20410o.getUnitGroupInfo());
            }
        });
        if (this.f20406k) {
            C5159e.m14054a(C4569s.m8182b().m8317g());
            C5159e.m14055a(8, c4672n);
        }
        C5170aa.m14274a(c4672n, C4559i.s.f11486c, C4559i.s.f11496m, "");
    }

    /* JADX INFO: renamed from: a */
    private void m17197a(AdError adError, C4672n c4672n) {
        C5170aa.m14274a(c4672n, C4559i.s.f11486c, C4559i.s.f11497n, adError.printStackTrace());
        CustomRewardVideoAdapter customRewardVideoAdapter = this.f20410o;
        C5160f.m14083a(c4672n, adError, customRewardVideoAdapter != null ? customRewardVideoAdapter.getInternalNetworkInfoMap() : null);
    }

    /* JADX INFO: renamed from: b */
    private static void m17202b(C4672n c4672n) {
        C5170aa.m14274a(c4672n, C4559i.s.f11490g, C4559i.s.f11496m, "");
        C5159e.m14054a(C4569s.m8182b().m8317g());
        C5159e.m14055a(9, c4672n);
    }

    /* JADX INFO: renamed from: c */
    private boolean m17203c(C4672n c4672n) {
        C5177ah.m14346c(c4672n, this.f20410o);
        C5159e.m14054a(C4569s.m8182b().m8317g());
        C5159e.m14055a(6, c4672n);
        if (c4672n != null && c4672n.m10195aA()) {
            return false;
        }
        C5189c.m14421a().m14428b(this.f20410o);
        C5170aa.m14274a(c4672n, C4559i.s.f11487d, C4559i.s.f11496m, "");
        return true;
    }

    /* JADX INFO: renamed from: d */
    private void m17204d(C4672n c4672n) {
        C5159e.m14054a(C4569s.m8182b().m8317g());
        C5159e.m14056a(13, c4672n, this.f20410o.getUnitGroupInfo());
        C5190d.m14431a().m14441a(c4672n, this.f20410o.getUnitGroupInfo(), C5190d.f17645b);
        m17198a(c4672n);
    }

    /* JADX INFO: renamed from: a */
    private void m17199a(InterfaceC4818e interfaceC4818e, C4672n c4672n, boolean z, boolean z2) {
        long jElapsedRealtime;
        long j;
        boolean z3 = z2 ? this.f20404i : this.f20408m;
        C4685i.m10824a();
        String strM10833c = C4685i.m10833c();
        c4672n.m10187a(C4632bd.m9220a(z3, strM10833c, z, this.f20410o.getNetworkInfoMap()));
        C5159e.m14054a(C4569s.m8182b().m8317g());
        C5159e.m14055a(25, c4672n);
        if (z2) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
            j = this.f20402g;
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime();
            j = this.f20412q;
        }
        C5160f.m14129a(interfaceC4818e, z, c4672n, jElapsedRealtime - j, z3, strM10833c, this.f20410o);
    }

    /* JADX INFO: renamed from: a */
    private static void m17200a(String str) {
        C4667i c4667iM13882c;
        if (TextUtils.isEmpty(str) || (c4667iM13882c = C5125t.m13864a().m13882c(str)) == null) {
            return;
        }
        C5125t.m13864a().m13883d(str);
        C4575f.m8382a(C4569s.m8182b().m8317g(), str, "1").m8453c(C5125t.m13864a().m13879b(str, c4667iM13882c.m10035a()));
    }

    /* JADX INFO: renamed from: a */
    private static void m17201a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C4575f c4575fM8382a = C4575f.m8382a(C4569s.m8182b().m8237O(), str, "1");
        if (c4575fM8382a.m8445a((ATAdStatusInfo) null, i)) {
            C4619ar c4619ar = new C4619ar();
            c4619ar.m9076a(C4569s.m8182b().m8237O());
            c4619ar.f12584c = i;
            if (c4575fM8382a.m8459i() != null) {
                c4619ar.m9077a(c4575fM8382a.m8459i());
            }
            c4575fM8382a.m8450b(C4569s.m8182b().m8237O(), "1", str, c4619ar, null);
        }
    }
}
