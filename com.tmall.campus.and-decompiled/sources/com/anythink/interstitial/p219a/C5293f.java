package com.anythink.interstitial.p219a;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.anythink.core.api.ATAdStatusInfo;
import com.anythink.core.api.ATNetworkConfirmInfo;
import com.anythink.core.api.AdError;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.common.C4575f;
import com.anythink.core.common.C5125t;
import com.anythink.core.common.p114a.C4522b;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4561k;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4619ar;
import com.anythink.core.common.p121h.C4667i;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p191u.C5159e;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p191u.C5161g;
import com.anythink.core.common.p202v.C5170aa;
import com.anythink.core.common.p202v.C5177ah;
import com.anythink.core.common.p202v.C5189c;
import com.anythink.core.common.p202v.C5190d;
import com.anythink.interstitial.api.ATInterstitialExListener;
import com.anythink.interstitial.api.ATInterstitialListener;
import com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter;
import com.anythink.interstitial.unitgroup.api.CustomInterstitialEventListener;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.interstitial.a.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5293f implements CustomInterstitialEventListener {

    /* JADX INFO: renamed from: a */
    ATInterstitialListener f18967a;

    /* JADX INFO: renamed from: b */
    CustomInterstitialAdapter f18968b;

    /* JADX INFO: renamed from: c */
    long f18969c;

    /* JADX INFO: renamed from: d */
    long f18970d;

    /* JADX INFO: renamed from: e */
    int f18971e = 0;

    /* JADX INFO: renamed from: f */
    boolean f18972f = true;

    /* JADX INFO: renamed from: g */
    boolean f18973g;

    /* JADX INFO: renamed from: h */
    private final C5288a f18974h;

    public C5293f(CustomInterstitialAdapter customInterstitialAdapter, ATInterstitialListener aTInterstitialListener, C5288a c5288a) {
        this.f18967a = aTInterstitialListener;
        this.f18968b = customInterstitialAdapter;
        this.f18974h = c5288a;
        if (c5288a != null) {
            c5288a.m15849a(customInterstitialAdapter, this);
        }
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialEventListener
    public final void onInterstitialAdVideoStart() {
        CustomInterstitialAdapter customInterstitialAdapter = this.f18968b;
        if (customInterstitialAdapter != null) {
            C4672n trackingInfo = customInterstitialAdapter.getTrackingInfo();
            if (this.f18972f) {
                C5159e.m14054a(C4569s.m8182b().m8317g());
                C5159e.m14055a(8, trackingInfo);
                ATInterstitialListener aTInterstitialListener = this.f18967a;
                if (aTInterstitialListener != null) {
                    aTInterstitialListener.onInterstitialAdVideoStart(C4561k.m8130a(this.f18968b));
                }
            }
        }
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialEventListener
    public final void onInterstitialAdVideoEnd() {
        CustomInterstitialAdapter customInterstitialAdapter = this.f18968b;
        if (customInterstitialAdapter != null) {
            if (customInterstitialAdapter.getDismissType() == 0) {
                this.f18971e = 3;
            }
            C4672n trackingInfo = this.f18968b.getTrackingInfo();
            C5159e.m14054a(C4569s.m8182b().m8317g());
            C5159e.m14055a(9, trackingInfo);
            ATInterstitialListener aTInterstitialListener = this.f18967a;
            if (aTInterstitialListener != null) {
                aTInterstitialListener.onInterstitialAdVideoEnd(C4561k.m8130a(this.f18968b));
            }
            C5170aa.m14274a(trackingInfo, C4559i.s.f11490g, C4559i.s.f11496m, "");
        }
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialEventListener
    public final void onInterstitialAdVideoError(String str, String str2) {
        this.f18971e = 99;
        AdError errorCode = ErrorCode.getErrorCode(ErrorCode.adShowError, str, str2);
        CustomInterstitialAdapter customInterstitialAdapter = this.f18968b;
        if (customInterstitialAdapter != null) {
            C4672n trackingInfo = customInterstitialAdapter.getTrackingInfo();
            if (trackingInfo.m10173Y() == 66) {
                this.f18972f = false;
            }
            C5160f.m14083a(trackingInfo, errorCode, this.f18968b.getInternalNetworkInfoMap());
            String strM9532aO = trackingInfo.m9532aO();
            m15899a(trackingInfo.m9532aO());
            m15900a(strM9532aO, 7);
            C5170aa.m14274a(trackingInfo, C4559i.s.f11491h, C4559i.s.f11497n, str2);
        }
        ATInterstitialListener aTInterstitialListener = this.f18967a;
        if (aTInterstitialListener != null) {
            aTInterstitialListener.onInterstitialAdVideoError(errorCode);
        }
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialEventListener
    public final void onInterstitialAdClose() {
        CustomInterstitialAdapter customInterstitialAdapter = this.f18968b;
        if (customInterstitialAdapter != null) {
            C5288a c5288a = this.f18974h;
            if (c5288a != null) {
                c5288a.m15853c(customInterstitialAdapter);
            }
            C4672n trackingInfo = this.f18968b.getTrackingInfo();
            int dismissType = this.f18971e;
            if (dismissType == 0) {
                dismissType = this.f18968b.getDismissType();
            }
            if (dismissType == 0) {
                dismissType = 1;
            }
            trackingInfo.m10146K(dismissType);
            C5288a c5288a2 = this.f18974h;
            if (c5288a2 != null) {
                trackingInfo.m10217aj(c5288a2.m15852c());
                trackingInfo.m10213ah(this.f18974h.m15856f());
                trackingInfo.m10215ai(this.f18974h.m15855e());
            }
            C5170aa.m14274a(trackingInfo, C4559i.s.f11488e, C4559i.s.f11496m, "");
            long j = this.f18969c;
            if (j != 0) {
                C5160f.m14096a(trackingInfo, false, j, System.currentTimeMillis(), SystemClock.elapsedRealtime() - this.f18970d);
            }
            Map<String, Object> adExtraInfoMap = this.f18968b.getAdExtraInfoMap();
            if (adExtraInfoMap != null) {
                Object obj = adExtraInfoMap.get(C4522b.b.f10979a);
                if (obj instanceof Integer) {
                    trackingInfo.m10162S(((Integer) obj).intValue());
                }
            }
            C5189c.m14421a().m14430c(this.f18968b);
            C5160f.m14095a(trackingInfo, false);
            try {
                C5190d.m14431a().m14447d(this.f18968b);
                this.f18968b.clearImpressionListener();
                this.f18968b.internalDestroy();
            } catch (Throwable unused) {
            }
            C5288a c5288a3 = this.f18974h;
            if (c5288a3 != null) {
                if (c5288a3.m15850b() != 1) {
                    this.f18974h.m15846a();
                    ATInterstitialListener aTInterstitialListener = this.f18967a;
                    if (aTInterstitialListener != null) {
                        aTInterstitialListener.onInterstitialAdClose(C4561k.m8135a(trackingInfo, this.f18968b));
                    }
                }
            } else {
                ATInterstitialListener aTInterstitialListener2 = this.f18967a;
                if (aTInterstitialListener2 != null) {
                    aTInterstitialListener2.onInterstitialAdClose(C4561k.m8135a(trackingInfo, this.f18968b));
                }
            }
            m15899a(trackingInfo.m9532aO());
            m15900a(trackingInfo.m9532aO(), 18);
        }
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialEventListener
    public final void onInterstitialAdClicked() {
        C5288a c5288a;
        if (this.f18968b != null) {
            C4672n c4672nM15898a = m15898a();
            C5177ah.m14346c(c4672nM15898a, this.f18968b);
            C5159e.m14054a(C4569s.m8182b().m8317g());
            C5159e.m14055a(6, c4672nM15898a);
            if (c4672nM15898a != null && c4672nM15898a.m10195aA()) {
                return;
            } else {
                C5170aa.m14274a(c4672nM15898a, C4559i.s.f11487d, C4559i.s.f11496m, "");
            }
        }
        C5189c.m14421a().m14428b(this.f18968b);
        ATInterstitialListener aTInterstitialListener = this.f18967a;
        if (aTInterstitialListener != null) {
            aTInterstitialListener.onInterstitialAdClicked(C4561k.m8130a(this.f18968b));
        }
        CustomInterstitialAdapter customInterstitialAdapter = this.f18968b;
        if (customInterstitialAdapter == null || (c5288a = this.f18974h) == null) {
            return;
        }
        c5288a.m15851b(customInterstitialAdapter);
    }

    /* JADX INFO: renamed from: a */
    private C4672n m15898a() {
        C5288a c5288a;
        C4672n trackingInfo = this.f18968b.getTrackingInfo();
        if (trackingInfo != null && (c5288a = this.f18974h) != null) {
            if (c5288a.m15850b() == 0) {
                trackingInfo.m10217aj(0);
                trackingInfo.m10218ak(-1);
            } else {
                trackingInfo.m10217aj(this.f18974h.m15852c());
                trackingInfo.m10218ak(this.f18974h.m15854d());
            }
        }
        return trackingInfo;
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialEventListener
    public final void onInterstitialAdShow() {
        C5288a c5288a;
        CustomInterstitialAdapter customInterstitialAdapter = this.f18968b;
        if (customInterstitialAdapter != null && (c5288a = this.f18974h) != null) {
            c5288a.m15847a(customInterstitialAdapter);
        }
        if ((this.f18968b == null || (C5190d.m14431a().m14443a(this.f18968b) && C5190d.m14431a().m14445b(this.f18968b))) && !this.f18973g) {
            this.f18973g = true;
            C5189c.m14421a().m14424a(this.f18968b);
            this.f18969c = System.currentTimeMillis();
            this.f18970d = SystemClock.elapsedRealtime();
            C4561k c4561kM8130a = C4561k.m8130a(this.f18968b);
            if (this.f18968b != null) {
                final C4672n c4672nM15898a = m15898a();
                c4672nM15898a.m10193a(this.f18968b.getInternalNetworkInfoMap());
                String ilrd = this.f18968b.getILRD();
                if (!TextUtils.isEmpty(ilrd)) {
                    c4672nM15898a.m10258d(ilrd);
                }
                C5190d.m14431a().m14441a(c4672nM15898a, this.f18968b.getUnitGroupInfo(), 6);
                C5170aa.m14274a(c4672nM15898a, C4559i.s.f11486c, C4559i.s.f11496m, "");
                C5190d.m14431a().m14440a(this.f18968b, new C5190d.a() { // from class: com.anythink.interstitial.a.f.1
                    @Override // com.anythink.core.common.p202v.C5190d.a
                    /* JADX INFO: renamed from: b */
                    public final void mo14449b() {
                    }

                    @Override // com.anythink.core.common.p202v.C5190d.a
                    /* JADX INFO: renamed from: a */
                    public final void mo14448a() {
                        C5177ah.m14344b(c4672nM15898a, C5293f.this.f18968b);
                        C5159e.m14054a(C4569s.m8182b().m8317g());
                        C5159e.m14056a(4, c4672nM15898a, C5293f.this.f18968b.getUnitGroupInfo());
                    }
                });
                String strM9532aO = c4672nM15898a.m9532aO();
                C5125t.m13864a().m13871a(strM9532aO, c4561kM8130a);
                m15900a(strM9532aO, 6);
            }
            if (this.f18967a != null) {
                if (c4561kM8130a.getNetworkFirmId() == -1) {
                    C5161g.m14186a("Interstitial", this.f18968b, null);
                }
                this.f18967a.onInterstitialAdShow(c4561kM8130a);
            }
        }
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialEventListener
    public final void onDeeplinkCallback(boolean z) {
        ATInterstitialListener aTInterstitialListener = this.f18967a;
        if (aTInterstitialListener != null && (aTInterstitialListener instanceof ATInterstitialExListener)) {
            ((ATInterstitialExListener) aTInterstitialListener).onDeeplinkCallback(C4561k.m8130a(this.f18968b), z);
        }
        CustomInterstitialAdapter customInterstitialAdapter = this.f18968b;
        if (customInterstitialAdapter != null) {
            C5170aa.m14274a(customInterstitialAdapter.getTrackingInfo(), C4559i.s.f11493j, z ? C4559i.s.f11496m : C4559i.s.f11497n, "");
        }
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialEventListener
    public final void onDownloadConfirm(Context context, ATNetworkConfirmInfo aTNetworkConfirmInfo) {
        ATInterstitialListener aTInterstitialListener = this.f18967a;
        if (aTInterstitialListener != null && (aTInterstitialListener instanceof ATInterstitialExListener)) {
            ((ATInterstitialExListener) aTInterstitialListener).onDownloadConfirm(context, C4561k.m8130a(this.f18968b), aTNetworkConfirmInfo);
        }
        CustomInterstitialAdapter customInterstitialAdapter = this.f18968b;
        if (customInterstitialAdapter != null) {
            C5170aa.m14274a(customInterstitialAdapter.getTrackingInfo(), C4559i.s.f11494k, C4559i.s.f11496m, "");
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m15899a(String str) {
        C4667i c4667iM13882c;
        if (TextUtils.isEmpty(str) || (c4667iM13882c = C5125t.m13864a().m13882c(str)) == null) {
            return;
        }
        C5125t.m13864a().m13883d(str);
        C4575f.m8382a(C4569s.m8182b().m8317g(), str, "3").m8453c(C5125t.m13864a().m13879b(str, c4667iM13882c.m10035a()));
    }

    /* JADX INFO: renamed from: a */
    private static void m15900a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C4575f c4575fM8382a = C4575f.m8382a(C4569s.m8182b().m8237O(), str, "3");
        if (c4575fM8382a.m8445a((ATAdStatusInfo) null, i)) {
            C4619ar c4619ar = new C4619ar();
            c4619ar.m9076a(C4569s.m8182b().m8237O());
            c4619ar.f12584c = i;
            if (c4575fM8382a.m8459i() != null) {
                c4619ar.m9077a(c4575fM8382a.m8459i());
            }
            c4575fM8382a.m8450b(C4569s.m8182b().m8237O(), "3", str, c4619ar, null);
        }
    }
}
