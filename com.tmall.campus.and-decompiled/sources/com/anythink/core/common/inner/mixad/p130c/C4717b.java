package com.anythink.core.common.inner.mixad.p130c;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.anythink.core.api.ATNativeAdCustomRender;
import com.anythink.core.api.ATNativeAdInfo;
import com.anythink.core.api.ATNetworkConfirmInfo;
import com.anythink.core.api.BaseAd;
import com.anythink.core.basead.p105b.C4472c;
import com.anythink.core.common.inner.mixad.C4706a;
import com.anythink.core.common.inner.mixad.p130c.p131a.C4716a;
import com.anythink.core.common.inner.mixad.p134e.C4723a;
import com.anythink.core.common.inner.mixad.p134e.C4724b;
import com.anythink.core.common.inner.mixad.p134e.C4725c;
import com.anythink.core.common.inner.mixad.p135f.C4727b;
import com.anythink.core.common.inner.mixad.shake.C4728a;
import com.anythink.core.common.inner.p124b.C4690a;
import com.anythink.core.common.inner.p127e.AbstractC4703c;
import com.anythink.core.common.inner.p127e.C4702b;
import com.anythink.core.common.inner.p127e.C4705e;
import com.anythink.core.common.inner.p136ui.BaseATActivity;
import com.anythink.core.common.inner.p136ui.BaseMediaATView;
import com.anythink.core.common.inner.p136ui.CloseShadeView;
import com.anythink.core.common.inner.p136ui.thirdparty.ThirdPartyBannerATView;
import com.anythink.core.common.inner.p136ui.thirdparty.ThirdPartyFullScreenATView;
import com.anythink.core.common.inner.p136ui.thirdparty.ThirdPartyHalfScreenATView;
import com.anythink.core.common.inner.p136ui.thirdparty.ThirdPartyNativeTemplateView;
import com.anythink.core.common.inner.p136ui.thirdparty.ThirdPartySelfRenderScreenATView;
import com.anythink.core.common.inner.p136ui.thirdparty.ThirdPartySplashATView;
import com.anythink.core.common.p117d.AbstractC4558h;
import com.anythink.core.common.p117d.C4561k;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p145l.InterfaceC4821a;
import com.anythink.core.common.p145l.p151d.C4834a;
import com.anythink.core.common.p145l.p152e.AbstractC4836a;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4837a;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4839c;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4843g;
import com.anythink.core.common.p145l.p156g.C4848d;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5202p;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.c.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4717b implements InterfaceC4837a {

    /* JADX INFO: renamed from: a */
    private static final String f13985a = "b";

    /* JADX INFO: renamed from: b */
    private C4716a f13986b;

    public C4717b(C4716a c4716a) {
        this.f13986b = c4716a;
    }

    public C4717b(C4834a c4834a) {
        if (c4834a == null) {
            return;
        }
        BaseAd baseAdM11467b = c4834a.m11467b();
        if (baseAdM11467b instanceof C4848d) {
            Context contextM11465a = c4834a.m11465a();
            ATNativeAdCustomRender aTNativeAdCustomRenderM11468c = c4834a.m11468c();
            C4848d c4848d = (C4848d) baseAdM11467b;
            C4723a c4723a = new C4723a(c4848d);
            C4724b c4724b = new C4724b(c4848d, c4834a.m11472g(), c4834a.m11470e());
            C4716a.a aVarM10975a = new C4716a.a().m10975a(contextM11465a);
            C4720c c4720c = new C4720c(baseAdM11467b);
            c4720c.mo10999a(new C4715a(baseAdM11467b));
            c4720c.mo10998a(aTNativeAdCustomRenderM11468c);
            this.f13986b = aVarM10975a.m10976a(c4720c).m10977a(c4723a).m10978a(c4724b).m10985b(c4834a.m11473h()).m10980a(c4834a.m11469d()).m10984b(c4834a.m11475j()).m10986c(c4834a.m11476k()).m10983a();
        }
    }

    /* JADX INFO: renamed from: a */
    private static ATNativeAdInfo m10988a(ATNativeAdCustomRender aTNativeAdCustomRender, BaseAd baseAd) {
        C4720c c4720c = new C4720c(baseAd);
        c4720c.mo10999a(new C4715a(baseAd));
        c4720c.mo10998a(aTNativeAdCustomRender);
        return c4720c;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0163  */
    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4837a
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC4839c mo10993a() {
        int i;
        C4725c c4725c;
        int iM11007ag;
        boolean zM11005ae;
        int iM11006af;
        InterfaceC4821a interfaceC4821aMo11026a;
        byte b;
        InterfaceC4839c thirdPartyHalfScreenATView;
        byte b2;
        int iM14640a;
        C4728a c4728a;
        View mediationViewFromNativeAd;
        C4716a c4716a = this.f13986b;
        if (c4716a == null) {
            return null;
        }
        try {
            C4682x c4682xM10961b = c4716a.m10961b();
            AbstractC4681w<?> abstractC4681wM10962c = this.f13986b.m10962c();
            Context contextM10969j = this.f13986b.m10969j();
            int iM10965f = this.f13986b.m10965f();
            String strM10964e = this.f13986b.m10964e();
            if (contextM10969j == null || c4682xM10961b == null || abstractC4681wM10962c == null) {
                return null;
            }
            if (contextM10969j instanceof Activity) {
                try {
                    contextM10969j = (Context) new WeakReference(contextM10969j).get();
                } catch (Throwable th) {
                    th = th;
                    i = -1;
                }
            }
            Context context = contextM10969j;
            AbstractC4683y abstractC4683y = c4682xM10961b.f13661t;
            if (abstractC4683y instanceof C4725c) {
                c4725c = (C4725c) abstractC4683y;
                zM11005ae = c4725c.m11005ae();
                iM11006af = c4725c.m11006af();
                iM11007ag = c4725c.m11007ag();
            } else {
                c4725c = null;
                iM11007ag = 2;
                zM11005ae = true;
                iM11006af = 1;
            }
            int i2 = c4682xM10961b.f13643b;
            try {
                InterfaceC4843g interfaceC4843g = (InterfaceC4843g) this.f13986b.m10959a();
                BaseAd baseAdMo10997a = interfaceC4843g.mo10997a();
                C4728a c4728a2 = new C4728a(context, baseAdMo10997a, c4725c);
                interfaceC4843g.mo11000a(c4728a2);
                ATNativeAdCustomRender aTNativeAdCustomRenderMo11003d = interfaceC4843g.mo11003d();
                try {
                    if (aTNativeAdCustomRenderMo11003d != null && !zM11005ae) {
                        View viewM10968i = this.f13986b.m10968i();
                        if (viewM10968i == null) {
                            try {
                                mediationViewFromNativeAd = aTNativeAdCustomRenderMo11003d.getMediationViewFromNativeAd(interfaceC4843g, C4561k.m8128a(baseAdMo10997a, interfaceC4843g.mo11001b()));
                            } catch (Throwable th2) {
                                th = th2;
                                i = i2;
                            }
                        } else {
                            mediationViewFromNativeAd = viewM10968i;
                        }
                        if (mediationViewFromNativeAd != null) {
                            ThirdPartySelfRenderScreenATView thirdPartySelfRenderScreenATView = new ThirdPartySelfRenderScreenATView(context, c4682xM10961b, abstractC4681wM10962c, strM10964e, i2, iM10965f, baseAdMo10997a, mediationViewFromNativeAd, interfaceC4843g.mo11002c());
                            if (String.valueOf(i2).equals("2") || String.valueOf(i2).equals("4")) {
                                thirdPartySelfRenderScreenATView.setMixNativeAdEventListener(this.f13986b.m10967h());
                                thirdPartySelfRenderScreenATView.init();
                            }
                            return thirdPartySelfRenderScreenATView;
                        }
                    }
                    String strValueOf = String.valueOf(i2);
                    if (iM11007ag == 1) {
                        switch (strValueOf.hashCode()) {
                            case 50:
                                b2 = !strValueOf.equals("2") ? (byte) -1 : (byte) 2;
                                break;
                            case 51:
                                if (strValueOf.equals("3")) {
                                    b2 = 0;
                                    break;
                                }
                                break;
                            case 52:
                                if (strValueOf.equals("4")) {
                                    b2 = 1;
                                    break;
                                }
                                break;
                            default:
                                break;
                        }
                        if (b2 == 0 || b2 == 1) {
                            iM14640a = C5202p.m14640a(context, 148.0f);
                        } else if (b2 != 2) {
                            c4728a = c4728a2;
                            iM14640a = 0;
                            interfaceC4821aMo11026a = c4728a.mo11026a(iM14640a, iM14640a, null);
                        } else {
                            iM14640a = C5202p.m14640a(context, 50.0f);
                        }
                        c4728a = c4728a2;
                        interfaceC4821aMo11026a = c4728a.mo11026a(iM14640a, iM14640a, null);
                    } else {
                        interfaceC4821aMo11026a = null;
                    }
                    switch (strValueOf.hashCode()) {
                        case 48:
                            b = !strValueOf.equals("0") ? (byte) -1 : (byte) 3;
                            break;
                        case 49:
                            if (strValueOf.equals("1")) {
                                b = 4;
                                break;
                            }
                            break;
                        case 50:
                            if (strValueOf.equals("2")) {
                                b = 2;
                                break;
                            }
                            break;
                        case 51:
                            if (strValueOf.equals("3")) {
                                b = 0;
                                break;
                            }
                            break;
                        case 52:
                            if (strValueOf.equals("4")) {
                                b = 1;
                                break;
                            }
                            break;
                        default:
                            break;
                    }
                    if (b != 0) {
                        if (b == 1) {
                            C4716a c4716a2 = this.f13986b;
                            if (c4716a2 != null) {
                                InterfaceC4838b interfaceC4838bM10967h = c4716a2.m10967h();
                                ThirdPartySplashATView thirdPartySplashATView = new ThirdPartySplashATView(context, c4682xM10961b, abstractC4681wM10962c, new AnonymousClass2(interfaceC4838bM10967h), "", baseAdMo10997a, interfaceC4821aMo11026a);
                                baseAdMo10997a.setNativeEventListener(new AnonymousClass3(new boolean[]{false}, interfaceC4838bM10967h, thirdPartySplashATView));
                                thirdPartySplashATView.setDontCountDown(c4716a2.m10966g());
                                return thirdPartySplashATView;
                            }
                        } else if (b == 2) {
                            C4716a c4716a3 = this.f13986b;
                            if (c4716a3 != null) {
                                InterfaceC4838b interfaceC4838bM10967h2 = c4716a3.m10967h();
                                ThirdPartyBannerATView thirdPartyBannerATView = new ThirdPartyBannerATView(context, baseAdMo10997a, c4682xM10961b, abstractC4681wM10962c, new AnonymousClass4(interfaceC4838bM10967h2));
                                baseAdMo10997a.setNativeEventListener(new AnonymousClass5(new boolean[]{false}, interfaceC4838bM10967h2, thirdPartyBannerATView));
                                return thirdPartyBannerATView;
                            }
                        } else if (b == 3) {
                            C4716a c4716a4 = this.f13986b;
                            if (c4716a4 != null) {
                                ThirdPartyNativeTemplateView thirdPartyNativeTemplateView = new ThirdPartyNativeTemplateView(context, abstractC4681wM10962c, c4682xM10961b, true, new AnonymousClass6(c4716a4.m10967h()), baseAdMo10997a);
                                thirdPartyNativeTemplateView.init(c4716a4.m10970k(), c4716a4.m10971l(), c4682xM10961b.f13661t.m10656M());
                                int mediaViewWidth = thirdPartyNativeTemplateView.getMediaViewWidth();
                                int mediaViewHeight = thirdPartyNativeTemplateView.getMediaViewHeight();
                                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
                                if (mediaViewWidth > 0) {
                                    layoutParams.width = mediaViewWidth;
                                }
                                if (mediaViewHeight > 0) {
                                    layoutParams.height = mediaViewHeight;
                                }
                                thirdPartyNativeTemplateView.setLayoutParams(layoutParams);
                                return thirdPartyNativeTemplateView;
                            }
                        } else if (b == 4) {
                            thirdPartyHalfScreenATView = new ThirdPartyFullScreenATView(context, c4682xM10961b, abstractC4681wM10962c, strM10964e, i2, iM10965f, baseAdMo10997a, interfaceC4821aMo11026a);
                        }
                        return null;
                    }
                    if (iM11006af == 1) {
                        thirdPartyHalfScreenATView = new ThirdPartyFullScreenATView(context, c4682xM10961b, abstractC4681wM10962c, strM10964e, i2, iM10965f, baseAdMo10997a, interfaceC4821aMo11026a);
                    } else {
                        thirdPartyHalfScreenATView = new ThirdPartyHalfScreenATView(context, c4682xM10961b, abstractC4681wM10962c, strM10964e, i2, iM10965f, baseAdMo10997a, interfaceC4821aMo11026a);
                    }
                    return thirdPartyHalfScreenATView;
                } catch (Throwable th3) {
                    th = th3;
                    i = i2;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            i = -1;
        }
        C5160f.m14180b("createView error:".concat(String.valueOf(i)), th.getMessage() + ", " + C5202p.m14647a(th.getStackTrace()), C4569s.m8182b().m8338r());
        return null;
    }

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4837a
    /* JADX INFO: renamed from: a */
    public final void mo10994a(Activity activity, C4472c c4472c, InterfaceC4837a.a aVar) {
        C4716a c4716a;
        View mediationViewFromNativeAd;
        if (activity == null || c4472c == null || (c4716a = this.f13986b) == null) {
            return;
        }
        c4472c.f10443c = c4716a.m10962c();
        c4472c.f10448h = this.f13986b.m10961b();
        final String str = c4472c.f10444d;
        final InterfaceC4838b interfaceC4838bM10967h = this.f13986b.m10967h();
        C4702b.m10890a().m10892a(str, new C4702b.b() { // from class: com.anythink.core.common.inner.mixad.c.b.1
            @Override // com.anythink.core.common.inner.p127e.C4702b.b
            /* JADX INFO: renamed from: c */
            public final void mo10903c() {
            }

            @Override // com.anythink.core.common.inner.p127e.C4702b.b
            /* JADX INFO: renamed from: a */
            public final void mo10899a(C4705e c4705e) {
                InterfaceC4838b interfaceC4838b = interfaceC4838bM10967h;
                if (interfaceC4838b != null) {
                    interfaceC4838b.onAdImpressed();
                }
            }

            @Override // com.anythink.core.common.inner.p127e.C4702b.b
            /* JADX INFO: renamed from: a */
            public final void mo10898a(C4690a c4690a) {
                InterfaceC4838b interfaceC4838b = interfaceC4838bM10967h;
                if (interfaceC4838b != null) {
                    if (c4690a != null) {
                        interfaceC4838b.onVideoError(c4690a.m10861a(), c4690a.m10862b());
                    } else {
                        interfaceC4838b.onVideoError("", "");
                    }
                }
            }

            @Override // com.anythink.core.common.inner.p127e.C4702b.b
            /* JADX INFO: renamed from: a */
            public final void mo10896a() {
                InterfaceC4838b interfaceC4838b = interfaceC4838bM10967h;
                if (interfaceC4838b != null) {
                    interfaceC4838b.onAdVideoStart();
                }
            }

            @Override // com.anythink.core.common.inner.p127e.C4702b.b
            /* JADX INFO: renamed from: b */
            public final void mo10901b() {
                InterfaceC4838b interfaceC4838b = interfaceC4838bM10967h;
                if (interfaceC4838b != null) {
                    interfaceC4838b.onAdVideoEnd();
                }
            }

            @Override // com.anythink.core.common.inner.p127e.C4702b.b
            /* JADX INFO: renamed from: d */
            public final void mo10904d() {
                C4702b.m10890a().m10893b(str);
                InterfaceC4838b interfaceC4838b = interfaceC4838bM10967h;
                if (interfaceC4838b != null) {
                    interfaceC4838b.onClose();
                }
            }

            @Override // com.anythink.core.common.inner.p127e.C4702b.b
            /* JADX INFO: renamed from: b */
            public final void mo10902b(C4705e c4705e) {
                InterfaceC4838b interfaceC4838b = interfaceC4838bM10967h;
                if ((interfaceC4838b instanceof AbstractC4836a) && c4705e != null) {
                    ((AbstractC4836a) interfaceC4838b).setClickedArea(c4705e.f13938b);
                    ((AbstractC4836a) interfaceC4838bM10967h).setClickType(c4705e.f13937a);
                }
                InterfaceC4838b interfaceC4838b2 = interfaceC4838bM10967h;
                if (interfaceC4838b2 != null) {
                    interfaceC4838b2.onAdClicked(null);
                }
            }

            @Override // com.anythink.core.common.inner.p127e.C4702b.b
            /* JADX INFO: renamed from: a */
            public final void mo10900a(boolean z) {
                InterfaceC4838b interfaceC4838b = interfaceC4838bM10967h;
                if (interfaceC4838b != null) {
                    interfaceC4838b.onDeeplinkCallback(z);
                }
            }
        });
        C4706a.m10917a().m10920a(str, aVar);
        C4706a.m10917a().m10919a(str, this.f13986b);
        C4716a c4716a2 = this.f13986b;
        if (c4716a2 != null) {
            AbstractC4683y abstractC4683y = c4716a2.m10961b().f13661t;
            if ((abstractC4683y instanceof C4725c) && !((C4725c) abstractC4683y).m11005ae()) {
                ATNativeAdInfo aTNativeAdInfoM10959a = c4716a2.m10959a();
                if (aTNativeAdInfoM10959a instanceof InterfaceC4843g) {
                    InterfaceC4843g interfaceC4843g = (InterfaceC4843g) aTNativeAdInfoM10959a;
                    BaseAd baseAdMo10997a = interfaceC4843g.mo10997a();
                    ATNativeAdCustomRender aTNativeAdCustomRenderMo11003d = interfaceC4843g.mo11003d();
                    if (aTNativeAdCustomRenderMo11003d != null && (mediationViewFromNativeAd = aTNativeAdCustomRenderMo11003d.getMediationViewFromNativeAd(aTNativeAdInfoM10959a, C4561k.m8128a(baseAdMo10997a, interfaceC4843g.mo11001b()))) != null) {
                        c4716a2.m10960a(mediationViewFromNativeAd);
                        c4472c.f10450j = true;
                    }
                }
            }
        }
        BaseATActivity.m11036a(activity, c4472c);
    }

    /* JADX INFO: renamed from: a */
    private static int m10987a(Context context, String str) {
        str.hashCode();
        switch (str) {
            case "2":
                return C5202p.m14640a(context, 50.0f);
            case "3":
            case "4":
                return C5202p.m14640a(context, 148.0f);
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC4839c m10990a(C4716a c4716a, BaseAd baseAd, Context context, C4682x c4682x, AbstractC4681w abstractC4681w, InterfaceC4821a interfaceC4821a) {
        if (c4716a == null) {
            return null;
        }
        InterfaceC4838b interfaceC4838bM10967h = c4716a.m10967h();
        ThirdPartySplashATView thirdPartySplashATView = new ThirdPartySplashATView(context, c4682x, abstractC4681w, new AnonymousClass2(interfaceC4838bM10967h), "", baseAd, interfaceC4821a);
        baseAd.setNativeEventListener(new AnonymousClass3(new boolean[]{false}, interfaceC4838bM10967h, thirdPartySplashATView));
        thirdPartySplashATView.setDontCountDown(c4716a.m10966g());
        return thirdPartySplashATView;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.c.b$2, reason: invalid class name */
    public class AnonymousClass2 extends AbstractC4703c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC4838b f13990a;

        public AnonymousClass2(InterfaceC4838b interfaceC4838b) {
            this.f13990a = interfaceC4838b;
        }

        @Override // com.anythink.core.common.inner.p127e.AbstractC4703c, com.anythink.core.common.inner.p127e.InterfaceC4701a
        /* JADX INFO: renamed from: b */
        public final void mo10887b() {
            InterfaceC4838b interfaceC4838b = this.f13990a;
            if (interfaceC4838b != null) {
                interfaceC4838b.onClose();
            }
        }

        @Override // com.anythink.core.common.inner.p127e.AbstractC4703c, com.anythink.core.common.inner.p127e.InterfaceC4701a
        /* JADX INFO: renamed from: a */
        public final void mo10886a(C4690a c4690a) {
            InterfaceC4838b interfaceC4838b = this.f13990a;
            if (interfaceC4838b != null) {
                if (c4690a != null) {
                    interfaceC4838b.onVideoError(c4690a.m10861a(), c4690a.m10862b());
                } else {
                    interfaceC4838b.onVideoError("", "");
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.c.b$3, reason: invalid class name */
    public class AnonymousClass3 extends AbstractC4558h {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean[] f13992a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC4838b f13993b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ThirdPartySplashATView f13994c;

        @Override // com.anythink.core.common.p117d.AbstractC4558h, com.anythink.core.common.p117d.InterfaceC4564n
        public final void onAdVideoStart() {
        }

        public AnonymousClass3(boolean[] zArr, InterfaceC4838b interfaceC4838b, ThirdPartySplashATView thirdPartySplashATView) {
            this.f13992a = zArr;
            this.f13993b = interfaceC4838b;
            this.f13994c = thirdPartySplashATView;
        }

        @Override // com.anythink.core.common.p117d.AbstractC4558h, com.anythink.core.common.p117d.InterfaceC4564n
        public final void onAdImpressed() {
            boolean[] zArr = this.f13992a;
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            InterfaceC4838b interfaceC4838b = this.f13993b;
            if (interfaceC4838b != null) {
                interfaceC4838b.onAdImpressed();
            }
        }

        @Override // com.anythink.core.common.p117d.AbstractC4558h, com.anythink.core.common.p117d.InterfaceC4564n
        public final void onAdClicked(View view) {
            if (this.f13993b != null) {
                CloseShadeView closeShadeView = this.f13994c.getCloseShadeView();
                if (closeShadeView != null) {
                    if (closeShadeView.isTouch()) {
                        InterfaceC4838b interfaceC4838b = this.f13993b;
                        if (interfaceC4838b instanceof AbstractC4836a) {
                            ((AbstractC4836a) interfaceC4838b).setClickType(C4727b.f14025h);
                        }
                    }
                    closeShadeView.setVisibility(8);
                }
                this.f13993b.onAdClicked(null);
            }
        }

        @Override // com.anythink.core.common.p117d.AbstractC4558h, com.anythink.core.common.p117d.InterfaceC4564n
        public final void onDeeplinkCallback(boolean z) {
            InterfaceC4838b interfaceC4838b = this.f13993b;
            if (interfaceC4838b != null) {
                interfaceC4838b.onDeeplinkCallback(z);
            }
        }

        @Override // com.anythink.core.common.p117d.AbstractC4558h, com.anythink.core.common.p117d.InterfaceC4564n
        public final void onDownloadConfirmCallback(Context context, View view, ATNetworkConfirmInfo aTNetworkConfirmInfo) {
            InterfaceC4838b interfaceC4838b = this.f13993b;
            if (interfaceC4838b != null) {
                interfaceC4838b.onDownloadConfirmCallback(context, view, aTNetworkConfirmInfo);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC4839c m10989a(C4716a c4716a, BaseAd baseAd, Context context, C4682x c4682x, AbstractC4681w<?> abstractC4681w) {
        if (c4716a == null) {
            return null;
        }
        InterfaceC4838b interfaceC4838bM10967h = c4716a.m10967h();
        ThirdPartyBannerATView thirdPartyBannerATView = new ThirdPartyBannerATView(context, baseAd, c4682x, abstractC4681w, new AnonymousClass4(interfaceC4838bM10967h));
        baseAd.setNativeEventListener(new AnonymousClass5(new boolean[]{false}, interfaceC4838bM10967h, thirdPartyBannerATView));
        return thirdPartyBannerATView;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.c.b$4, reason: invalid class name */
    public class AnonymousClass4 extends AbstractC4703c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC4838b f13996a;

        public AnonymousClass4(InterfaceC4838b interfaceC4838b) {
            this.f13996a = interfaceC4838b;
        }

        @Override // com.anythink.core.common.inner.p127e.AbstractC4703c, com.anythink.core.common.inner.p127e.InterfaceC4701a
        /* JADX INFO: renamed from: b */
        public final void mo10887b() {
            InterfaceC4838b interfaceC4838b = this.f13996a;
            if (interfaceC4838b != null) {
                interfaceC4838b.onClose();
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.c.b$5, reason: invalid class name */
    public class AnonymousClass5 extends AbstractC4558h {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean[] f13998a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC4838b f13999b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ThirdPartyBannerATView f14000c;

        public AnonymousClass5(boolean[] zArr, InterfaceC4838b interfaceC4838b, ThirdPartyBannerATView thirdPartyBannerATView) {
            this.f13998a = zArr;
            this.f13999b = interfaceC4838b;
            this.f14000c = thirdPartyBannerATView;
        }

        @Override // com.anythink.core.common.p117d.AbstractC4558h, com.anythink.core.common.p117d.InterfaceC4564n
        public final void onAdImpressed() {
            boolean[] zArr = this.f13998a;
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            InterfaceC4838b interfaceC4838b = this.f13999b;
            if (interfaceC4838b != null) {
                interfaceC4838b.onAdImpressed();
            }
        }

        @Override // com.anythink.core.common.p117d.AbstractC4558h, com.anythink.core.common.p117d.InterfaceC4564n
        public final void onAdClicked(View view) {
            InterfaceC4838b interfaceC4838b = this.f13999b;
            if (interfaceC4838b != null) {
                if (interfaceC4838b instanceof AbstractC4836a) {
                    ((AbstractC4836a) interfaceC4838b).setClickedArea(this.f14000c.getClickedArea());
                }
                this.f13999b.onAdClicked(null);
            }
        }

        @Override // com.anythink.core.common.p117d.AbstractC4558h, com.anythink.core.common.p117d.InterfaceC4564n
        public final void onDeeplinkCallback(boolean z) {
            InterfaceC4838b interfaceC4838b = this.f13999b;
            if (interfaceC4838b != null) {
                interfaceC4838b.onDeeplinkCallback(z);
            }
        }

        @Override // com.anythink.core.common.p117d.AbstractC4558h, com.anythink.core.common.p117d.InterfaceC4564n
        public final void onDownloadConfirmCallback(Context context, View view, ATNetworkConfirmInfo aTNetworkConfirmInfo) {
            InterfaceC4838b interfaceC4838b = this.f13999b;
            if (interfaceC4838b != null) {
                interfaceC4838b.onDownloadConfirmCallback(context, view, aTNetworkConfirmInfo);
            }
        }

        @Override // com.anythink.core.common.p117d.AbstractC4558h, com.anythink.core.common.p117d.InterfaceC4564n
        public final void onAdDislikeButtonClick() {
            super.onAdDislikeButtonClick();
            InterfaceC4838b interfaceC4838b = this.f13999b;
            if (interfaceC4838b != null) {
                interfaceC4838b.onClose();
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.c.b$6, reason: invalid class name */
    public class AnonymousClass6 implements BaseMediaATView.InterfaceC4737a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC4838b f14002a;

        public AnonymousClass6(InterfaceC4838b interfaceC4838b) {
            this.f14002a = interfaceC4838b;
        }

        @Override // com.anythink.core.common.inner.p136ui.BaseMediaATView.InterfaceC4737a
        /* JADX INFO: renamed from: a */
        public final void mo10995a() {
            InterfaceC4838b interfaceC4838b = this.f14002a;
            if (interfaceC4838b != null) {
                interfaceC4838b.onAdDislikeButtonClick();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private InterfaceC4839c m10992b(C4716a c4716a, BaseAd baseAd, Context context, C4682x c4682x, AbstractC4681w<?> abstractC4681w) {
        if (c4716a == null) {
            return null;
        }
        ThirdPartyNativeTemplateView thirdPartyNativeTemplateView = new ThirdPartyNativeTemplateView(context, abstractC4681w, c4682x, true, new AnonymousClass6(c4716a.m10967h()), baseAd);
        thirdPartyNativeTemplateView.init(c4716a.m10970k(), c4716a.m10971l(), c4682x.f13661t.m10656M());
        int mediaViewWidth = thirdPartyNativeTemplateView.getMediaViewWidth();
        int mediaViewHeight = thirdPartyNativeTemplateView.getMediaViewHeight();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        if (mediaViewWidth > 0) {
            layoutParams.width = mediaViewWidth;
        }
        if (mediaViewHeight > 0) {
            layoutParams.height = mediaViewHeight;
        }
        thirdPartyNativeTemplateView.setLayoutParams(layoutParams);
        return thirdPartyNativeTemplateView;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m10991a(C4716a c4716a) {
        View mediationViewFromNativeAd;
        if (c4716a == null) {
            return false;
        }
        AbstractC4683y abstractC4683y = c4716a.m10961b().f13661t;
        if ((abstractC4683y instanceof C4725c) && !((C4725c) abstractC4683y).m11005ae()) {
            ATNativeAdInfo aTNativeAdInfoM10959a = c4716a.m10959a();
            if (aTNativeAdInfoM10959a instanceof InterfaceC4843g) {
                InterfaceC4843g interfaceC4843g = (InterfaceC4843g) aTNativeAdInfoM10959a;
                BaseAd baseAdMo10997a = interfaceC4843g.mo10997a();
                ATNativeAdCustomRender aTNativeAdCustomRenderMo11003d = interfaceC4843g.mo11003d();
                if (aTNativeAdCustomRenderMo11003d != null && (mediationViewFromNativeAd = aTNativeAdCustomRenderMo11003d.getMediationViewFromNativeAd(aTNativeAdInfoM10959a, C4561k.m8128a(baseAdMo10997a, interfaceC4843g.mo11001b()))) != null) {
                    c4716a.m10960a(mediationViewFromNativeAd);
                    return true;
                }
            }
        }
        return false;
    }
}
