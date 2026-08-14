package com.kwad.components.p890ad.reward.presenter;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.fastjson.asm.Opcodes;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.C13330l;
import com.kwad.components.p890ad.reward.DialogFragmentC13294h;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.components.p890ad.reward.p945h.C13295a;
import com.kwad.components.p890ad.reward.p947j.C13302b;
import com.kwad.components.p890ad.reward.p948k.InterfaceC13304a;
import com.kwad.components.p890ad.reward.p953m.C13342e;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.download.p1111a.C15005b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15618f;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13403f {

    /* JADX INFO: renamed from: wA */
    private static long f57230wA;

    /* JADX INFO: renamed from: o */
    private static void m61687o(final C13290g c13290g) {
        if (C15132a.m68929cc(C15136e.m69168eO(c13290g.mAdTemplate))) {
            m61688p(c13290g);
            return;
        }
        if (c13290g.f56621sQ) {
            m61690r(c13290g);
            return;
        }
        c13290g.f56624sT = true;
        C13290g.m61023a(c13290g.f56611sG, new InterfaceC15341a<InterfaceC13304a>() { // from class: com.kwad.components.ad.reward.presenter.f.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC13304a interfaceC13304a) {
                interfaceC13304a.mo61182kh();
            }
        });
        c13290g.f56632sy.onVideoSkipToEnd(0L);
        C14552c.m67177i(c13290g.mAdTemplate, c13290g.mReportExtData);
        C13342e c13342e = c13290g.f56633sz;
        if (c13342e != null) {
            c13342e.release();
        }
        c13290g.m61086gW();
        m61693u(c13290g);
    }

    /* JADX INFO: renamed from: a */
    public static void m61681a(final C13290g c13290g, boolean z) {
        AdTemplate adTemplate = c13290g.mAdTemplate;
        final AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if (!c13290g.f56619sO) {
            m61687o(c13290g);
            return;
        }
        m61689q(c13290g);
        boolean z2 = !c13290g.m61097hi() && m61679Z(c13290g.mAdTemplate);
        if (m61677R(adTemplate) || m61678S(adTemplate) || c13290g.f56647tn < C15132a.m68827ak(adInfoM69168eO)) {
            if (z2) {
                m61680a(c13290g, new DialogFragmentC13294h.b() { // from class: com.kwad.components.ad.reward.presenter.f.2
                    @Override // com.kwad.components.p890ad.reward.DialogFragmentC13294h.b, com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c
                    /* JADX INFO: renamed from: H */
                    public final void mo61135H(boolean z3) {
                        super.mo61135H(z3);
                        if (C13256b.m60913l(adInfoM69168eO)) {
                            c13290g.m63964iM();
                        } else if (C15132a.m68930cd(adInfoM69168eO)) {
                            C13403f.m61688p(c13290g);
                        } else {
                            C13403f.m61690r(c13290g);
                            C13330l.m61229j(c13290g);
                        }
                    }
                });
                return;
            } else if (C15132a.m68930cd(adInfoM69168eO)) {
                m61688p(c13290g);
                return;
            } else {
                m61690r(c13290g);
                C13330l.m61229j(c13290g);
                return;
            }
        }
        if (c13290g.f56641th) {
            c13290g.m63964iM();
            return;
        }
        if (!c13290g.f56648to && c13290g.f56647tn < C15132a.m68827ak(adInfoM69168eO)) {
            if (z) {
                c13290g.m63964iM();
                return;
            }
            return;
        }
        if (c13290g.f56648to) {
            c13290g.m61064aj(2);
        } else {
            c13290g.m61064aj(1);
        }
        m61697y(c13290g);
        if (C15132a.m68930cd(adInfoM69168eO)) {
            m61688p(c13290g);
        } else {
            m61690r(c13290g);
            C13330l.m61229j(c13290g);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static void m61688p(final C13290g c13290g) {
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.presenter.f.3
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                c13290g.m61098hj();
                C13290g c13290g2 = c13290g;
                c13290g2.f56632sy.onVideoSkipToEnd(c13290g2.f56647tn);
                c13290g.release();
                c13290g.m63964iM();
            }
        });
    }

    /* JADX INFO: renamed from: Z */
    private static boolean m61679Z(AdTemplate adTemplate) {
        return C15132a.m68831ao(C15136e.m69168eO(adTemplate));
    }

    /* JADX INFO: renamed from: q */
    private static void m61689q(C13290g c13290g) {
        long j = c13290g.f56646tm;
        int i = j != 0 ? (int) (j / 1000) : 0;
        long j2 = c13290g.f56647tn;
        C14552c.m67173e(c13290g.mAdTemplate, c13290g.mReportExtData, new C14554b().m67229ee(69).m67234eh(i).m67235ei(j2 != 0 ? (int) (j2 / 1000) : 0));
    }

    /* JADX INFO: renamed from: r */
    public static void m61690r(final C13290g c13290g) {
        c13290g.f56624sT = true;
        c13290g.m61098hj();
        if (C13417i.m61878z(c13290g)) {
            C15599by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.components.ad.reward.presenter.f.4
                @Override // java.lang.Runnable
                public final void run() {
                    C13403f.m61691s(c13290g);
                }
            }, 200L);
        } else {
            m61691s(c13290g);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static void m61691s(final C13290g c13290g) {
        C13290g.m61023a(c13290g.f56611sG, new InterfaceC15341a<InterfaceC13304a>() { // from class: com.kwad.components.ad.reward.presenter.f.5
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC13304a interfaceC13304a) {
                interfaceC13304a.mo61182kh();
            }
        });
        C13342e c13342e = c13290g.f56633sz;
        if (c13342e != null) {
            c13342e.skipToEnd();
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m61692t(C13290g c13290g) {
        m61696x(c13290g);
        c13290g.m63964iM();
    }

    /* JADX INFO: renamed from: u */
    public static void m61693u(C13290g c13290g) {
        C14994c.m68247d("openAppMarket", "tryOpenAppMarket");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - f57230wA < 300) {
            C14994c.m68247d("openAppMarket", "连续点击");
            return;
        }
        f57230wA = jElapsedRealtime;
        AdTemplate adTemplate = c13290g.mAdTemplate;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if (m61682a(adInfoM69168eO, "openAppMarket")) {
            return;
        }
        Context context = c13290g.mContext;
        if (m61683a("openAppMarket", adTemplate, adInfoM69168eO)) {
            return;
        }
        C14554b c14554bM67241eo = new C14554b().m67225ec(182).m67241eo(8);
        boolean z = C15005b.m68358I(context, C15132a.m68961da(adInfoM69168eO)) == 1;
        C14994c.m68254i("openAppMarket", "handleDeepLink dpSuccess: " + z);
        if (z) {
            C13302b.m61171a(adTemplate, "native_id", "autoLaunchMarket", c14554bM67241eo, (JSONObject) null);
            C13295a.m61157J(context);
            return;
        }
        String strM68964dd = C15132a.m68964dd(adInfoM69168eO);
        C14994c.m68254i("openAppMarket", "tryOpenMiAppStore url：" + strM68964dd);
        if (C15618f.m71336a(context, strM68964dd, adTemplate)) {
            C13302b.m61171a(adTemplate, "native_id", "autoLaunchMarket", c14554bM67241eo, (JSONObject) null);
            C14552c.m67190n(adTemplate, 1, 8);
            C13295a.m61157J(context);
        } else {
            if (C15618f.m71338l(context, adTemplate)) {
                C13302b.m61171a(adTemplate, "native_id", "autoLaunchMarket", c14554bM67241eo, (JSONObject) null);
                C14552c.m67190n(adTemplate, 0, 8);
                C13295a.m61157J(context);
                return;
            }
            C14994c.m68254i("openAppMarket", "tryOpenMiAppStore failed");
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m61683a(String str, AdTemplate adTemplate, AdInfo adInfo) {
        if (C15132a.m68861bQ(adInfo)) {
            C14994c.m68254i(str, "is playable return");
            return true;
        }
        if (!C15132a.m68802aL(adInfo)) {
            C14994c.m68254i(str, "is not Download type");
            return true;
        }
        if (C15136e.m69193n(adTemplate, C13256b.m60913l(adInfo))) {
            C14994c.m68254i(str, "isRewardLaunchAppTask");
            return true;
        }
        if (!C13290g.m61032g(adInfo)) {
            return false;
        }
        C14994c.m68254i(str, "is Aggregation return");
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m61682a(AdInfo adInfo, String str) {
        if (!C13256b.m60907hX()) {
            C14994c.m68249e(str, "isEnable false");
            return true;
        }
        if (TextUtils.isEmpty(C15132a.m68964dd(adInfo))) {
            return true;
        }
        int iM60906hW = C13256b.m60906hW();
        C14994c.m68247d(str, "JumpDirectMaxCount " + iM60906hW);
        return iM60906hW <= 0 || C13295a.m61158dV() >= iM60906hW;
    }

    /* JADX INFO: renamed from: v */
    public static void m61694v(C13290g c13290g) {
        AdTemplate adTemplate = c13290g.mAdTemplate;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if (!c13290g.f56619sO) {
            m61696x(c13290g);
            c13290g.m63964iM();
            return;
        }
        if (m61677R(adTemplate) || m61678S(adTemplate)) {
            m61689q(c13290g);
            if (!c13290g.m61097hi() && m61679Z(c13290g.mAdTemplate) && !c13290g.f56624sT) {
                m61695w(c13290g);
                return;
            } else {
                m61696x(c13290g);
                c13290g.m63964iM();
                return;
            }
        }
        long jM68827ak = C15132a.m68827ak(adInfoM69168eO);
        if (c13290g.f56648to || c13290g.f56647tn >= jM68827ak) {
            m61697y(c13290g);
        }
        m61696x(c13290g);
        c13290g.m63964iM();
    }

    /* JADX INFO: renamed from: R */
    private static boolean m61677R(AdTemplate adTemplate) {
        return C15136e.m69193n(adTemplate, C13256b.m60913l(C15136e.m69168eO(adTemplate)));
    }

    /* JADX INFO: renamed from: S */
    private static boolean m61678S(AdTemplate adTemplate) {
        return C15136e.m69156S(adTemplate);
    }

    /* JADX INFO: renamed from: w */
    private static void m61695w(final C13290g c13290g) {
        final AdTemplate adTemplate = c13290g.mAdTemplate;
        C13290g.m61022a(c13290g, DialogFragmentC13294h.m61126a(c13290g, (String) null), new DialogFragmentC13294h.b() { // from class: com.kwad.components.ad.reward.presenter.f.6
            @Override // com.kwad.components.p890ad.reward.DialogFragmentC13294h.b, com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c
            /* JADX INFO: renamed from: hm */
            public final void mo61105hm() {
                c13290g.m61044F(true);
                C14552c.m67139b(adTemplate, Opcodes.FCMPL, c13290g.mReportExtData);
            }

            @Override // com.kwad.components.p890ad.reward.DialogFragmentC13294h.b, com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c
            /* JADX INFO: renamed from: H */
            public final void mo61135H(boolean z) {
                c13290g.m61044F(false);
                if (!z) {
                    C14552c.m67200t(adTemplate, 151);
                }
                C13403f.m61696x(c13290g);
                c13290g.m63964iM();
            }

            @Override // com.kwad.components.p890ad.reward.DialogFragmentC13294h.b, com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c
            /* JADX INFO: renamed from: hv */
            public final void mo61137hv() {
                c13290g.m61044F(false);
                C14552c.m67200t(adTemplate, 150);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static void m61696x(C13290g c13290g) {
        c13290g.f56632sy.mo59969i(false);
    }

    /* JADX INFO: renamed from: y */
    private static void m61697y(C13290g c13290g) {
        c13290g.f56632sy.onRewardVerify();
    }

    /* JADX INFO: renamed from: a */
    private static void m61680a(final C13290g c13290g, @NonNull final DialogFragmentC13294h.b bVar) {
        String str;
        final AdTemplate adTemplate = c13290g.mAdTemplate;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        final JSONObject jSONObject = c13290g.mReportExtData;
        long jM68823ag = C15132a.m68823ag(adInfoM69168eO);
        if (jM68823ag > 0 && C15132a.m68776N(adInfoM69168eO) > jM68823ag) {
            str = "观看视频" + jM68823ag + "s即可获取奖励";
        } else {
            str = "观看完整视频即可获取奖励";
        }
        final DialogFragmentC13294h.c cVarM61126a = DialogFragmentC13294h.m61126a(c13290g, str);
        C13290g.m61022a(c13290g, cVarM61126a, new DialogFragmentC13294h.b() { // from class: com.kwad.components.ad.reward.presenter.f.7
            @Override // com.kwad.components.p890ad.reward.DialogFragmentC13294h.b, com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c
            /* JADX INFO: renamed from: hm */
            public final void mo61105hm() {
                C13342e c13342e = c13290g.f56633sz;
                if (c13342e != null) {
                    c13342e.pause();
                }
                c13290g.m61044F(true);
                if (cVarM61126a.getStyle() == 0) {
                    C14552c.m67179j(adTemplate, jSONObject);
                } else {
                    C14552c.m67139b(adTemplate, Opcodes.FCMPL, jSONObject);
                }
            }

            @Override // com.kwad.components.p890ad.reward.DialogFragmentC13294h.b, com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c
            /* JADX INFO: renamed from: hu */
            public final void mo61136hu() {
                super.mo61136hu();
                c13290g.m61044F(false);
            }

            @Override // com.kwad.components.p890ad.reward.DialogFragmentC13294h.b, com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c
            /* JADX INFO: renamed from: H */
            public final void mo61135H(boolean z) {
                c13290g.m61044F(false);
                if (!z) {
                    C14552c.m67200t(adTemplate, 151);
                }
                DialogFragmentC13294h.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.mo61135H(z);
                }
            }

            @Override // com.kwad.components.p890ad.reward.DialogFragmentC13294h.b, com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c
            /* JADX INFO: renamed from: hv */
            public final void mo61137hv() {
                c13290g.m61044F(false);
                C13342e c13342e = c13290g.f56633sz;
                if (c13342e != null) {
                    c13342e.resume();
                }
                if (cVarM61126a.getStyle() == 1 || cVarM61126a.getStyle() == 2 || cVarM61126a.getStyle() == 5 || cVarM61126a.getStyle() == 8) {
                    C14552c.m67200t(adTemplate, 150);
                } else {
                    C14552c.m67181k(adTemplate, jSONObject);
                }
            }

            @Override // com.kwad.components.p890ad.reward.DialogFragmentC13294h.b, com.kwad.components.p890ad.reward.DialogFragmentC13294h.a
            /* JADX INFO: renamed from: ht */
            public final void mo61134ht() {
                super.mo61134ht();
                C14552c.m67200t(adTemplate, 150);
                C13290g c13290g2 = c13290g;
                c13290g2.m61046a(1, c13290g2.mContext, 156, 1);
            }

            @Override // com.kwad.components.p890ad.reward.DialogFragmentC13294h.b, com.kwad.components.p890ad.reward.DialogFragmentC13294h.a
            /* JADX INFO: renamed from: h */
            public final void mo61133h(int i, int i2) {
                super.mo61133h(i, i2);
                C13290g c13290g2 = c13290g;
                c13290g2.m61046a(1, c13290g2.mContext, i, i2);
            }
        });
    }
}
