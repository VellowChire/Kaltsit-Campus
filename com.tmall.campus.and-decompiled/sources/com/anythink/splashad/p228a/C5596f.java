package com.anythink.splashad.p228a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.Toast;
import com.anythink.core.api.ATAdStatusInfo;
import com.anythink.core.api.ATNetworkConfirmInfo;
import com.anythink.core.api.AdError;
import com.anythink.core.common.C4575f;
import com.anythink.core.common.C5125t;
import com.anythink.core.common.p114a.C4522b;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4561k;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4619ar;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4667i;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p191u.C5159e;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p191u.C5161g;
import com.anythink.core.common.p202v.C5170aa;
import com.anythink.core.common.p202v.C5177ah;
import com.anythink.core.common.p202v.C5180ak;
import com.anythink.core.common.p202v.C5189c;
import com.anythink.core.common.p202v.C5190d;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.p202v.p203a.C5169f;
import com.anythink.splashad.api.ATSplashAdExtraInfo;
import com.anythink.splashad.api.ATSplashSkipAdListener;
import com.anythink.splashad.api.ATSplashSkipInfo;
import com.anythink.splashad.api.IATSplashEyeAd;
import com.anythink.splashad.unitgroup.api.CustomSplashAdapter;
import com.anythink.splashad.unitgroup.api.CustomSplashEventListener;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.anythink.splashad.a.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5596f implements CustomSplashEventListener {

    /* JADX INFO: renamed from: f */
    private static final String f20446f = "anythink_s_m_i";

    /* JADX INFO: renamed from: j */
    private static final int f20447j = 1;

    /* JADX INFO: renamed from: k */
    private static final int f20448k = 2;

    /* JADX INFO: renamed from: a */
    CustomSplashAdapter f20449a;

    /* JADX INFO: renamed from: b */
    AbstractC5591a f20450b;

    /* JADX INFO: renamed from: c */
    boolean f20451c;

    /* JADX INFO: renamed from: d */
    long f20452d;

    /* JADX INFO: renamed from: e */
    private Timer f20453e;

    /* JADX INFO: renamed from: g */
    private boolean f20454g = false;

    /* JADX INFO: renamed from: h */
    private int f20455h = 0;

    /* JADX INFO: renamed from: i */
    private final List<Integer> f20456i = Arrays.asList(8, 15, 22, 28);

    /* JADX INFO: renamed from: l */
    private Handler f20457l = null;

    /* JADX INFO: renamed from: a */
    private C4652bx m17225a() {
        CustomSplashAdapter customSplashAdapter = this.f20449a;
        if (customSplashAdapter == null) {
            return null;
        }
        boolean zIsMixInterstitial = customSplashAdapter.isMixInterstitial();
        C5170aa.m14284b(f20446f, "onSplashAdShow:mixInterstitial:".concat(String.valueOf(zIsMixInterstitial)));
        C4652bx unitGroupInfo = this.f20449a.getUnitGroupInfo();
        if (!zIsMixInterstitial || unitGroupInfo == null) {
            return null;
        }
        int iM9763g = unitGroupInfo.m9763g();
        int iM9795n = unitGroupInfo.m9795n();
        C5170aa.m14284b(f20446f, "onSplashAdShow:networkFirmId:" + iM9795n + SymbolExpUtil.SYMBOL_COLON + iM9763g);
        if (iM9763g == 1 && this.f20456i.contains(Integer.valueOf(iM9795n))) {
            return unitGroupInfo;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m17226a(int i, long j) {
        if (this.f20457l == null) {
            this.f20457l = new Handler(Looper.getMainLooper()) { // from class: com.anythink.splashad.a.f.1
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    if (message != null) {
                        try {
                            CustomSplashAdapter customSplashAdapter = C5596f.this.f20449a;
                            if (customSplashAdapter != null) {
                                String strInternalCloseAd = customSplashAdapter.internalCloseAd();
                                if (TextUtils.isEmpty(strInternalCloseAd)) {
                                    C5170aa.m14284b(C5596f.f20446f, "onSplashAdShow:0x001:close:success");
                                } else {
                                    C5170aa.m14284b(C5596f.f20446f, "onSplashAdShow:0x001:close is exception:".concat(String.valueOf(strInternalCloseAd)));
                                    C5160f.m14138a(String.valueOf(message.arg1), C5596f.this.f20449a.getTrackingInfo(), C4569s.m8182b().m8247Y(), strInternalCloseAd);
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
            };
        }
        if (i != 1) {
            if (i == 2) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 2;
                messageObtain.arg1 = 2;
                this.f20457l.sendMessage(messageObtain);
                return;
            }
            return;
        }
        Message messageObtain2 = Message.obtain();
        messageObtain2.what = 1;
        messageObtain2.arg1 = 1;
        this.f20457l.sendMessageDelayed(messageObtain2, j);
        Context contextM8317g = C4569s.m8182b().m8317g();
        if (contextM8317g != null) {
            try {
                String string = contextM8317g.getString(C5202p.m14641a(contextM8317g, "splash_mix_inter_will_close", "string"));
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                Toast.makeText(contextM8317g, string.replace("_SEC_", String.valueOf(j / 1000)), 0).show();
            } catch (Throwable unused) {
            }
        }
    }

    public C5596f(CustomSplashAdapter customSplashAdapter, AbstractC5591a abstractC5591a) {
        this.f20449a = customSplashAdapter;
        this.f20450b = abstractC5591a;
    }

    @Override // com.anythink.splashad.unitgroup.api.CustomSplashEventListener
    public final void onSplashAdShow() {
        if ((this.f20449a == null || (C5190d.m14431a().m14443a(this.f20449a) && C5190d.m14431a().m14445b(this.f20449a))) && !this.f20451c) {
            this.f20451c = true;
            C5189c.m14421a().m14424a(this.f20449a);
            C4561k c4561kM8130a = C4561k.m8130a(this.f20449a);
            CustomSplashAdapter customSplashAdapter = this.f20449a;
            if (customSplashAdapter != null) {
                final C4672n trackingInfo = customSplashAdapter.getTrackingInfo();
                trackingInfo.m10193a(this.f20449a.getInternalNetworkInfoMap());
                C5190d.m14431a().m14441a(trackingInfo, this.f20449a.getUnitGroupInfo(), 6);
                C5190d.m14431a().m14440a(this.f20449a, new C5190d.a() { // from class: com.anythink.splashad.a.f.2
                    @Override // com.anythink.core.common.p202v.C5190d.a
                    /* JADX INFO: renamed from: b */
                    public final void mo14449b() {
                    }

                    @Override // com.anythink.core.common.p202v.C5190d.a
                    /* JADX INFO: renamed from: a */
                    public final void mo14448a() {
                        C5177ah.m14344b(trackingInfo, C5596f.this.f20449a);
                        C5159e.m14054a(C4569s.m8182b().m8317g());
                        C5159e.m14056a(4, trackingInfo, C5596f.this.f20449a.getUnitGroupInfo());
                    }
                });
                C5170aa.m14274a(trackingInfo, C4559i.s.f11486c, C4559i.s.f11496m, "");
                ATSplashSkipInfo splashSkipInfo = this.f20449a.getSplashSkipInfo();
                if (splashSkipInfo != null && splashSkipInfo.canUseCustomSkipView() && this.f20449a.isSupportCustomSkipView() && this.f20453e == null) {
                    long callbackInterval = splashSkipInfo.getCallbackInterval();
                    long countDownDuration = splashSkipInfo.getCountDownDuration();
                    ViewGroup container = splashSkipInfo.getContainer();
                    C5169f.b bVar = new C5169f.b(1);
                    ATSplashSkipAdListener aTSplashSkipAdListener = splashSkipInfo.getATSplashSkipAdListener();
                    this.f20452d = countDownDuration;
                    Timer timer = new Timer();
                    this.f20453e = timer;
                    timer.schedule(new AnonymousClass3(container, bVar, aTSplashSkipAdListener, countDownDuration, callbackInterval), callbackInterval, callbackInterval);
                    C4569s.m8182b().m8293b(new AnonymousClass4(aTSplashSkipAdListener, countDownDuration, callbackInterval));
                }
                C5125t.m13864a().m13871a(trackingInfo.m9532aO(), c4561kM8130a);
                m17229a(trackingInfo.m9532aO(), 6);
            }
            if (this.f20450b != null) {
                if (c4561kM8130a.getNetworkFirmId() == -1) {
                    C5161g.m14186a("Splash", this.f20449a, null);
                }
                this.f20450b.onAdShow(c4561kM8130a);
            }
            C4652bx c4652bxM17225a = m17225a();
            if (c4652bxM17225a == null || c4652bxM17225a.m9768h() <= 0) {
                return;
            }
            m17226a(1, c4652bxM17225a.m9768h());
        }
    }

    @Override // com.anythink.splashad.unitgroup.api.CustomSplashEventListener
    public final void onSplashAdClicked() {
        CustomSplashAdapter customSplashAdapter = this.f20449a;
        if (customSplashAdapter != null) {
            C4672n trackingInfo = customSplashAdapter.getTrackingInfo();
            C5177ah.m14346c(trackingInfo, this.f20449a);
            C5159e.m14054a(C4569s.m8182b().m8317g());
            C5159e.m14055a(6, trackingInfo);
            if (trackingInfo != null && trackingInfo.m10195aA()) {
                return;
            } else {
                C5170aa.m14274a(trackingInfo, C4559i.s.f11487d, C4559i.s.f11496m, "");
            }
        }
        C5189c.m14421a().m14428b(this.f20449a);
        AbstractC5591a abstractC5591a = this.f20450b;
        if (abstractC5591a != null) {
            abstractC5591a.onAdClick(C4561k.m8130a(this.f20449a));
        }
        C4652bx c4652bxM17225a = m17225a();
        if (c4652bxM17225a == null || c4652bxM17225a.m9757f() != 1) {
            return;
        }
        m17226a(2, 0L);
    }

    @Override // com.anythink.splashad.unitgroup.api.CustomSplashEventListener
    public final void onSplashAdDismiss() {
        boolean zBooleanValue;
        C5170aa.m14284b(f20446f, "onSplashAdDismiss");
        Timer timer = this.f20453e;
        if (timer != null) {
            timer.cancel();
        }
        Handler handler = this.f20457l;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f20457l = null;
        }
        CustomSplashAdapter customSplashAdapter = this.f20449a;
        if (customSplashAdapter != null) {
            C4672n trackingInfo = customSplashAdapter.getTrackingInfo();
            int dismissType = this.f20455h;
            if (dismissType != 0) {
                trackingInfo.m10146K(dismissType);
            } else {
                dismissType = this.f20449a.getDismissType();
                if (dismissType == 0) {
                    dismissType = 1;
                }
                trackingInfo.m10146K(dismissType);
            }
            Map<String, Object> adExtraInfoMap = this.f20449a.getAdExtraInfoMap();
            if (adExtraInfoMap != null) {
                Object objRemove = adExtraInfoMap.remove(C4522b.b.f10979a);
                Object objRemove2 = adExtraInfoMap.remove(C4522b.b.f10980b);
                if (objRemove instanceof Integer) {
                    trackingInfo.m10162S(((Integer) objRemove).intValue());
                }
                zBooleanValue = objRemove2 instanceof Boolean ? ((Boolean) objRemove2).booleanValue() : true;
                Object objRemove3 = adExtraInfoMap.remove(C4522b.b.f10981c);
                Object objRemove4 = adExtraInfoMap.remove(C4522b.b.f10982d);
                if (objRemove3 instanceof Integer) {
                    trackingInfo.m10164T(((Integer) objRemove3).intValue());
                } else {
                    trackingInfo.m10164T(2);
                }
                if (objRemove4 instanceof Integer) {
                    trackingInfo.m10166U(((Integer) objRemove4).intValue());
                } else {
                    trackingInfo.m10166U(2);
                }
            } else {
                zBooleanValue = true;
            }
            C5189c.m14421a().m14430c(this.f20449a);
            C5160f.m14095a(trackingInfo, false);
            ATSplashSkipInfo splashSkipInfo = this.f20449a.getSplashSkipInfo();
            if (splashSkipInfo != null && splashSkipInfo.canUseCustomSkipView()) {
                this.f20449a.startSplashCustomSkipViewClickEye();
                Timer timer2 = this.f20453e;
                if (timer2 != null) {
                    timer2.cancel();
                    this.f20453e = null;
                }
                splashSkipInfo.destroy();
                this.f20449a.setSplashSkipInfo(null);
            }
            C5170aa.m14274a(trackingInfo, C4559i.s.f11488e, C4559i.s.f11496m, "");
            m17228a(trackingInfo.m9532aO());
            CustomSplashAdapter customSplashAdapter2 = this.f20449a;
            IATSplashEyeAd splashEyeAd = customSplashAdapter2 instanceof CustomSplashAdapter ? customSplashAdapter2.getSplashEyeAd() : null;
            if (this.f20450b != null && !this.f20454g) {
                this.f20454g = true;
                if (trackingInfo.m10173Y() != 66 || zBooleanValue) {
                    this.f20450b.onCallbackAdDismiss(C4561k.m8135a(trackingInfo, this.f20449a), new ATSplashAdExtraInfo(dismissType, splashEyeAd));
                }
            }
            if (splashEyeAd == null) {
                CustomSplashAdapter customSplashAdapter3 = this.f20449a;
                if (customSplashAdapter3 != null) {
                    customSplashAdapter3.cleanImpressionListener();
                }
                if (this.f20449a != null) {
                    C5190d.m14431a().m14447d(this.f20449a);
                    this.f20449a.internalDestroy();
                }
            }
            m17229a(trackingInfo.m9532aO(), 18);
        }
    }

    @Override // com.anythink.splashad.unitgroup.api.CustomSplashEventListener
    public final void onDeeplinkCallback(boolean z) {
        AbstractC5591a abstractC5591a = this.f20450b;
        if (abstractC5591a != null) {
            abstractC5591a.onDeeplinkCallback(C4561k.m8130a(this.f20449a), z);
        }
        CustomSplashAdapter customSplashAdapter = this.f20449a;
        if (customSplashAdapter != null) {
            C5170aa.m14274a(customSplashAdapter.getTrackingInfo(), C4559i.s.f11493j, z ? C4559i.s.f11496m : C4559i.s.f11497n, "");
        }
    }

    @Override // com.anythink.splashad.unitgroup.api.CustomSplashEventListener
    public final void onDownloadConfirm(Context context, ATNetworkConfirmInfo aTNetworkConfirmInfo) {
        AbstractC5591a abstractC5591a = this.f20450b;
        if (abstractC5591a != null) {
            abstractC5591a.onDownloadConfirm(context, C4561k.m8130a(this.f20449a), aTNetworkConfirmInfo);
        }
        CustomSplashAdapter customSplashAdapter = this.f20449a;
        if (customSplashAdapter != null) {
            C5170aa.m14274a(customSplashAdapter.getTrackingInfo(), C4559i.s.f11494k, C4559i.s.f11496m, "");
        }
    }

    @Override // com.anythink.splashad.unitgroup.api.CustomSplashEventListener
    public final void onSplashAdShowFail(AdError adError) {
        String strM9532aO;
        CustomSplashAdapter customSplashAdapter = this.f20449a;
        if (customSplashAdapter != null) {
            C4672n trackingInfo = customSplashAdapter.getTrackingInfo();
            C5160f.m14083a(trackingInfo, adError, this.f20449a.getInternalNetworkInfoMap());
            String fullErrorInfo = "";
            if (trackingInfo == null) {
                strM9532aO = "";
            } else {
                strM9532aO = trackingInfo.m9532aO();
                m17228a(trackingInfo.m9532aO());
            }
            m17229a(strM9532aO, 7);
            if (adError != null) {
                fullErrorInfo = adError.getFullErrorInfo();
            }
            C5170aa.m14274a(trackingInfo, C4559i.s.f11495l, C4559i.s.f11497n, fullErrorInfo);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m17227a(ATSplashSkipInfo aTSplashSkipInfo) {
        if (this.f20453e == null) {
            long callbackInterval = aTSplashSkipInfo.getCallbackInterval();
            long countDownDuration = aTSplashSkipInfo.getCountDownDuration();
            ViewGroup container = aTSplashSkipInfo.getContainer();
            C5169f.b bVar = new C5169f.b(1);
            ATSplashSkipAdListener aTSplashSkipAdListener = aTSplashSkipInfo.getATSplashSkipAdListener();
            this.f20452d = countDownDuration;
            Timer timer = new Timer();
            this.f20453e = timer;
            timer.schedule(new AnonymousClass3(container, bVar, aTSplashSkipAdListener, countDownDuration, callbackInterval), callbackInterval, callbackInterval);
            C4569s.m8182b().m8293b(new AnonymousClass4(aTSplashSkipAdListener, countDownDuration, callbackInterval));
        }
    }

    /* JADX INFO: renamed from: com.anythink.splashad.a.f$3, reason: invalid class name */
    public class AnonymousClass3 extends TimerTask {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewGroup f20461a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C5169f.b f20462b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ATSplashSkipAdListener f20463c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ long f20464d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ long f20465e;

        public AnonymousClass3(ViewGroup viewGroup, C5169f.b bVar, ATSplashSkipAdListener aTSplashSkipAdListener, long j, long j2) {
            this.f20461a = viewGroup;
            this.f20462b = bVar;
            this.f20463c = aTSplashSkipAdListener;
            this.f20464d = j;
            this.f20465e = j2;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            ViewGroup viewGroup = this.f20461a;
            if (viewGroup == null || C5180ak.m14365a(viewGroup, this.f20462b)) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.splashad.a.f.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                        C5596f c5596f = C5596f.this;
                        long j = c5596f.f20452d;
                        if (j <= 0) {
                            c5596f.m17231a(3);
                            C5596f.this.onSplashAdDismiss();
                        } else {
                            ATSplashSkipAdListener aTSplashSkipAdListener = anonymousClass3.f20463c;
                            if (aTSplashSkipAdListener != null) {
                                aTSplashSkipAdListener.onAdTick(anonymousClass3.f20464d, j);
                            }
                        }
                        AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                        C5596f.this.f20452d -= anonymousClass32.f20465e;
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.splashad.a.f$4, reason: invalid class name */
    public class AnonymousClass4 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ATSplashSkipAdListener f20468a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ long f20469b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ long f20470c;

        public AnonymousClass4(ATSplashSkipAdListener aTSplashSkipAdListener, long j, long j2) {
            this.f20468a = aTSplashSkipAdListener;
            this.f20469b = j;
            this.f20470c = j2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ATSplashSkipAdListener aTSplashSkipAdListener = this.f20468a;
            if (aTSplashSkipAdListener != null) {
                aTSplashSkipAdListener.onAdTick(this.f20469b, C5596f.this.f20452d);
                C5596f.this.f20452d -= this.f20470c;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m17230b() {
        Timer timer = this.f20453e;
        if (timer != null) {
            timer.cancel();
            this.f20453e = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17231a(int i) {
        this.f20455h = i;
    }

    /* JADX INFO: renamed from: a */
    private static void m17228a(String str) {
        C4667i c4667iM13882c;
        if (TextUtils.isEmpty(str) || (c4667iM13882c = C5125t.m13864a().m13882c(str)) == null) {
            return;
        }
        C5125t.m13864a().m13883d(str);
        C4575f.m8382a(C4569s.m8182b().m8317g(), str, "4").m8453c(C5125t.m13864a().m13879b(str, c4667iM13882c.m10035a()));
    }

    /* JADX INFO: renamed from: a */
    private static void m17229a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C4575f c4575fM8382a = C4575f.m8382a(C4569s.m8182b().m8237O(), str, "4");
        if (c4575fM8382a.m8445a((ATAdStatusInfo) null, i)) {
            C4619ar c4619ar = new C4619ar();
            c4619ar.m9076a(C4569s.m8182b().m8237O());
            c4619ar.f12584c = i;
            c4575fM8382a.m8450b(C4569s.m8182b().m8237O(), "4", str, c4619ar, null);
        }
    }
}
