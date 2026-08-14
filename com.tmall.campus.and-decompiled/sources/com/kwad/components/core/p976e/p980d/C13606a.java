package com.kwad.components.core.p976e.p980d;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.innerEc.C13637f;
import com.kwad.components.core.innerEc.live.C13659b;
import com.kwad.components.core.innerEc.logger.C13753a;
import com.kwad.components.core.innerEc.logger.InnerEcError;
import com.kwad.components.core.innerEc.logger.InnerEcEvent;
import com.kwad.components.core.innerEc.qcpx.C13755b;
import com.kwad.components.core.p976e.p981e.DialogFragmentC13616e;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.AdWebViewVideoActivityProxy;
import com.kwad.components.core.webview.tachikoma.p1043b.C14115k;
import com.kwad.components.p888a.p889a.InterfaceC13016a;
import com.kwad.sdk.commercial.convert.C14475a;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14553a;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.track.AdTrackLog;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15557al;
import com.kwad.sdk.utils.C15618f;
import com.kwad.sdk.wrapper.C15668m;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.e.d.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13606a {

    /* JADX INFO: renamed from: QH */
    private static List<WeakReference<C14115k.b>> f58672QH;

    /* JADX INFO: renamed from: QI */
    public static InnerEcEvent f58673QI;

    /* JADX INFO: renamed from: QJ */
    public static InnerEcError f58674QJ;

    /* JADX INFO: renamed from: com.kwad.components.core.e.d.a$b */
    public interface b {
        void onAdClicked();
    }

    /* JADX INFO: renamed from: a */
    public static int m63177a(@NonNull Context context, @NonNull AdTemplate adTemplate, @NonNull b bVar, @Nullable C13609d c13609d, boolean z, boolean z2, boolean z3, boolean z4) {
        C14475a.m66863h(adTemplate, true);
        adTemplate.converted = true;
        C13610e.m63334aD(false);
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        C14513d.m67002f(InterfaceC13016a.class);
        a aVarM63224av = new a(context).m63206aJ(adTemplate).m63200a(bVar).m63229b(c13609d).m63221as(z).m63222at(z2).m63217ap(z4).m63224av(false);
        int iM68836at = C15132a.m68836at(adInfoM69168eO);
        if (!z3 && aVarM63224av.m63256qh() != 2 && aVarM63224av.m63256qh() != 1 && !TextUtils.isEmpty(C15132a.m68815aY(adInfoM69168eO)) && !aVarM63224av.m63252qd()) {
            if (iM68836at == 1) {
                if (C15132a.m68885bo(adInfoM69168eO)) {
                    return m63192k(aVarM63224av);
                }
                return m63193l(aVarM63224av);
            }
            if (iM68836at == 2) {
                int iM63189h = m63189h(aVarM63224av);
                if (iM63189h == 1) {
                    return 13;
                }
                if (iM63189h == 2) {
                    return 16;
                }
                if (C15132a.m68885bo(adInfoM69168eO)) {
                    return m63192k(aVarM63224av);
                }
                return m63193l(aVarM63224av);
            }
        }
        int iM63189h2 = m63189h(aVarM63224av);
        if (iM63189h2 == 1) {
            return 13;
        }
        if (iM63189h2 == 2) {
            return 16;
        }
        if (!C15132a.m68802aL(adInfoM69168eO)) {
            if (m63191j(aVarM63224av)) {
                return 11;
            }
            return m63193l(aVarM63224av);
        }
        int iM63194m = m63194m(aVarM63224av);
        int i = adInfoM69168eO.status;
        if (i != 2 && i != 3) {
            m63185e(aVarM63224av);
        }
        return iM63194m;
    }

    /* JADX INFO: renamed from: a */
    public static int m63178a(a aVar) {
        Context context = aVar.getContext();
        AdTemplate adTemplate = aVar.getAdTemplate();
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        C13610e.m63334aD(false);
        if (aVar.m63244pV()) {
            return m63181b(aVar);
        }
        if (aVar.m63253qe()) {
            return m63177a(context, adTemplate, aVar.m63240pR(), aVar.m63235iv(), aVar.f58684QT, aVar.m63247pY(), false, aVar.m63243pU());
        }
        C14475a.m66863h(adTemplate, false);
        if (m63183c(aVar)) {
            m63187f(adTemplate, 1);
            return 1;
        }
        adTemplate.converted = true;
        C14513d.m67002f(InterfaceC13016a.class);
        boolean zM63455aK = C13637f.m63455aK(adTemplate);
        if (C15132a.m68959dG(adInfoM69168eO)) {
            C13753a.m63916d(adTemplate, aVar.m63259qk());
        }
        if (zM63455aK && !adTemplate.hasInnerEcFailed() && !aVar.m63259qk()) {
            f58674QJ = InnerEcError.createEmptyError(adTemplate);
            f58673QI = InnerEcEvent.createEmptyEvent(adTemplate);
            m63185e(aVar);
            aVar.m63204aB(true);
            int iM63447a = C13637f.m63447a(context, adTemplate, aVar);
            if (iM63447a == 1) {
                return 14;
            }
            if (iM63447a == 2) {
                C13755b.m63930h(context, adTemplate);
                if (C15136e.m69192fm(adTemplate)) {
                    C13659b.m63495c(C14962b.m68046LW().getApplication());
                    C13659b.m63494b(context, adTemplate, aVar);
                    return 14;
                }
                C13637f.m63461g(context, adTemplate);
                return 14;
            }
            if (iM63447a == 3) {
                return C13637f.m63446G(aVar);
            }
        }
        int iM68836at = C15132a.m68836at(adInfoM69168eO);
        if (aVar.m63256qh() != 2 && aVar.m63256qh() != 1 && !TextUtils.isEmpty(C15132a.m68815aY(adInfoM69168eO)) && !aVar.m63252qd()) {
            if (iM68836at == 1) {
                if (C15132a.m68885bo(adInfoM69168eO)) {
                    return m63192k(aVar);
                }
                return m63193l(aVar);
            }
            if (iM68836at == 2) {
                int iM63189h = m63189h(aVar);
                if (iM63189h == 1) {
                    return 13;
                }
                if (iM63189h == 2) {
                    return 16;
                }
                if (C15132a.m68885bo(adInfoM69168eO)) {
                    return m63192k(aVar);
                }
                return m63193l(aVar);
            }
        }
        int iM63189h2 = m63189h(aVar);
        if (iM63189h2 == 1) {
            return 13;
        }
        if (iM63189h2 == 2) {
            return 16;
        }
        int iM63190i = m63190i(aVar);
        if (iM63190i == 1) {
            return 12;
        }
        if (iM63190i == 2) {
            return 17;
        }
        if (aVar.m63251qc() && !C15132a.m68802aL(adInfoM69168eO)) {
            return m63195n(aVar);
        }
        if (!C15132a.m68802aL(adInfoM69168eO)) {
            if (adTemplate.isWebViewDownload) {
                int iM63194m = m63194m(aVar);
                adTemplate.isWebViewDownload = false;
                return iM63194m;
            }
            if (m63191j(aVar)) {
                return 11;
            }
            return m63193l(aVar);
        }
        if (aVar.m63256qh() == 2 || aVar.m63256qh() == 1) {
            aVar.m63224av(false);
            m63185e(aVar);
            return m63194m(aVar);
        }
        if (aVar.m63251qc() && C15132a.m68844b(adInfoM69168eO, C14969e.m68115JJ()) && !TextUtils.isEmpty(C15132a.m68815aY(adInfoM69168eO)) && !AdWebViewVideoActivityProxy.showingAdWebViewVideoActivity) {
            int iM63322u = aVar.m63235iv().m63322u(aVar);
            if (iM63322u == 0) {
                return m63192k(aVar);
            }
            m63185e(aVar);
            m63187f(adTemplate, iM63322u);
            return iM63322u;
        }
        m63185e(aVar);
        aVar.m63224av(true);
        return m63194m(aVar);
    }

    /* JADX INFO: renamed from: b */
    private static int m63181b(a aVar) {
        Context context = aVar.getContext();
        AdTemplate adTemplate = aVar.getAdTemplate();
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        Activity activityFromContext = C15668m.getActivityFromContext(context);
        if (activityFromContext != null && C15132a.m68788Y(adInfoM69168eO) && !aVar.m63238pP() && !aVar.m63243pU()) {
            aVar.m63207aK(2);
            DialogFragmentC13616e.m63359a(activityFromContext, aVar);
            m63187f(adTemplate, 19);
            return 19;
        }
        AdWebViewActivityProxy.launch(context, new AdWebViewActivityProxy.C13832a.a().m64180aZ(C15133b.m69059dm(adTemplate)).m64178aY(adTemplate).m64176aR(true).m64184ua());
        m63187f(adTemplate, 20);
        return 20;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m63183c(a aVar) {
        return C15132a.m68802aL(C15136e.m69168eO(aVar.getAdTemplate())) ? !aVar.m63254qf() && C13609d.m63275E(aVar) == 3 : m63184d(aVar) == 1;
    }

    /* JADX INFO: renamed from: d */
    private static int m63184d(a aVar) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(aVar.getAdTemplate());
        if (adInfoM69168eO.unDownloadConf.unDownloadRegionConf == null) {
            return 0;
        }
        int iM63232ed = aVar.m63232ed();
        if (iM63232ed == 2) {
            return adInfoM69168eO.unDownloadConf.unDownloadRegionConf.describeBarType;
        }
        if (iM63232ed == 3) {
            return adInfoM69168eO.unDownloadConf.unDownloadRegionConf.materialJumpType;
        }
        return adInfoM69168eO.unDownloadConf.unDownloadRegionConf.actionBarType;
    }

    /* JADX INFO: renamed from: e */
    private static void m63185e(a aVar) {
        if (aVar.m63238pP() || aVar.m63258qj()) {
            return;
        }
        m63188g(aVar);
        m63186f(aVar);
        if (aVar.m63240pR() != null) {
            try {
                aVar.m63240pR().onAdClicked();
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
        C14475a.m66841bK(aVar.getAdTemplate());
        m63180aI(aVar.getAdTemplate());
    }

    /* JADX INFO: renamed from: aI */
    private static void m63180aI(AdTemplate adTemplate) {
        AdInfo adInfoM69168eO;
        if (adTemplate == null || (adInfoM69168eO = C15136e.m69168eO(adTemplate)) == null) {
            return;
        }
        adInfoM69168eO.convertCount++;
    }

    /* JADX INFO: renamed from: f */
    private static void m63186f(a aVar) {
        if (aVar.m63248pZ()) {
            C14552c.m67130a(aVar.adTemplate, aVar.m63249qa(), aVar.m63234iK());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m63179a(C14115k.b bVar) {
        if (f58672QH == null) {
            f58672QH = new CopyOnWriteArrayList();
        }
        f58672QH.add(new WeakReference<>(bVar));
    }

    /* JADX INFO: renamed from: b */
    public static void m63182b(C14115k.b bVar) {
        if (f58672QH == null) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= f58672QH.size()) {
                i = -1;
                break;
            }
            WeakReference<C14115k.b> weakReference = f58672QH.get(i);
            if (weakReference != null && weakReference.get() != null && bVar == weakReference.get()) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            f58672QH.remove(i);
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m63188g(a aVar) {
        C14115k.b bVar;
        List<WeakReference<C14115k.b>> list = f58672QH;
        if (list == null || list.isEmpty() || aVar.adTemplate == null) {
            return;
        }
        for (WeakReference<C14115k.b> weakReference : f58672QH) {
            if (weakReference != null && (bVar = weakReference.get()) != null) {
                bVar.mo65177Y(C15136e.m69178eY(aVar.adTemplate));
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private static int m63189h(a aVar) {
        AdTemplate adTemplate = aVar.getAdTemplate();
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        int iM63328a = C13610e.m63328a(aVar, 1);
        if (iM63328a == 1) {
            C13610e.m63334aD(true);
            m63185e(aVar);
            if ((C15132a.m68924cX(adInfoM69168eO) || C15132a.m68925cY(adInfoM69168eO)) && !aVar.m63257qi()) {
                C14552c.m67196q(aVar.getAdTemplate(), (int) Math.ceil(aVar.m63246pX() / 1000.0f));
            }
            m63187f(adTemplate, 13);
        } else if (iM63328a == 2) {
            m63185e(aVar);
            m63187f(adTemplate, 16);
        }
        return iM63328a;
    }

    /* JADX INFO: renamed from: i */
    private static int m63190i(a aVar) {
        Context context = aVar.getContext();
        AdTemplate adTemplate = aVar.getAdTemplate();
        AdInfo adInfoM69168eO = C15136e.m69168eO(aVar.getAdTemplate());
        Activity activityFromContext = C15668m.getActivityFromContext(aVar.getContext());
        if (activityFromContext != null && C15132a.m68786W(adInfoM69168eO) && !aVar.m63238pP() && C13611f.m63348G(adInfoM69168eO) && !aVar.m63243pU()) {
            aVar.m63207aK(1);
            DialogFragmentC13616e.m63359a(activityFromContext, aVar);
            m63185e(aVar);
            m63187f(adTemplate, 17);
            return 2;
        }
        int iM63354e = C13611f.m63354e(context, adTemplate);
        if (iM63354e == 1) {
            m63185e(aVar);
            m63187f(adTemplate, 12);
        }
        return iM63354e;
    }

    /* JADX INFO: renamed from: j */
    private static boolean m63191j(a aVar) {
        AdTemplate adTemplate = aVar.getAdTemplate();
        boolean zM71338l = C15618f.m71338l(aVar.getContext(), adTemplate);
        if (zM71338l) {
            m63185e(aVar);
            C14552c.m67192o(adTemplate, 0);
            m63187f(adTemplate, 11);
        }
        return zM71338l;
    }

    /* JADX INFO: renamed from: k */
    private static int m63192k(a aVar) {
        m63185e(aVar);
        AdTemplate adTemplate = aVar.getAdTemplate();
        AdInfo adInfoM69168eO = C15136e.m69168eO(aVar.getAdTemplate());
        Activity activityFromContext = C15668m.getActivityFromContext(aVar.getContext());
        if (activityFromContext != null && C15132a.m68788Y(adInfoM69168eO) && !aVar.m63238pP() && !aVar.m63243pU()) {
            aVar.m63207aK(2);
            DialogFragmentC13616e.m63359a(activityFromContext, aVar);
            m63187f(adTemplate, 19);
            return 19;
        }
        AdWebViewVideoActivityProxy.launch(aVar.getContext(), adTemplate);
        m63187f(adTemplate, 15);
        return 15;
    }

    /* JADX INFO: renamed from: l */
    private static int m63193l(a aVar) {
        m63185e(aVar);
        Context context = aVar.getContext();
        AdTemplate adTemplate = aVar.getAdTemplate();
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        Activity activityFromContext = C15668m.getActivityFromContext(context);
        if (activityFromContext != null && C15132a.m68788Y(adInfoM69168eO) && !aVar.m63238pP() && !aVar.m63243pU()) {
            aVar.m63207aK(2);
            DialogFragmentC13616e.m63359a(activityFromContext, aVar);
            m63187f(adTemplate, 19);
            return 19;
        }
        AdWebViewActivityProxy.launch(context, new AdWebViewActivityProxy.C13832a.a().m64180aZ(C15133b.m69059dm(adTemplate)).m64178aY(adTemplate).m64177aS(aVar.m63241pS()).m64182bv(C13637f.m63455aK(adTemplate) ? 2 : 1).m64184ua());
        m63187f(adTemplate, 14);
        return 14;
    }

    /* JADX INFO: renamed from: m */
    private static int m63194m(a aVar) {
        C13609d c13609dM63235iv = aVar.m63235iv();
        if (c13609dM63235iv == null) {
            c13609dM63235iv = new C13609d(aVar.adTemplate);
            aVar.m63229b(c13609dM63235iv);
        }
        int iM63323v = c13609dM63235iv.m63323v(aVar);
        m63187f(aVar.getAdTemplate(), iM63323v);
        return iM63323v;
    }

    /* JADX INFO: renamed from: f */
    public static void m63187f(AdTemplate adTemplate, int i) {
        switch (i) {
            case 0:
                C14475a.m66857ca(adTemplate);
                break;
            case 1:
                C14475a.m66846bP(adTemplate);
                break;
            case 2:
                C14475a.m66856bZ(adTemplate);
                break;
            case 3:
                C14475a.m66848bR(adTemplate);
                break;
            case 4:
                C14475a.m66854bX(adTemplate);
                break;
            case 5:
                C14475a.m66855bY(adTemplate);
                break;
            case 6:
                C14475a.m66849bS(adTemplate);
                break;
            case 7:
                C14475a.m66850bT(adTemplate);
                break;
            case 8:
                C14475a.m66851bU(adTemplate);
                break;
            case 9:
                C14475a.m66853bW(adTemplate);
                break;
            case 10:
                C14475a.m66852bV(adTemplate);
                break;
            case 11:
                C14475a.m66845bO(adTemplate);
                break;
            case 12:
                C14475a.m66844bN(adTemplate);
                break;
            case 13:
                C14475a.m66843bM(adTemplate);
                break;
            case 14:
                C14475a.m66842bL(adTemplate);
                break;
            case 15:
                C14475a.m66847bQ(adTemplate);
                break;
            case 16:
                C14475a.m66859cc(adTemplate);
                break;
            case 17:
                C14475a.m66862cf(adTemplate);
                break;
            case 18:
                C14475a.m66858cb(adTemplate);
                break;
            case 19:
                C14475a.m66860cd(adTemplate);
                break;
            case 20:
                C14475a.m66861ce(adTemplate);
                break;
        }
    }

    /* JADX INFO: renamed from: n */
    private static int m63195n(a aVar) {
        AdTemplate adTemplate = aVar.getAdTemplate();
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if (m63191j(aVar)) {
            return 11;
        }
        if (C15132a.m68844b(adInfoM69168eO, C14969e.m68115JJ()) && !adTemplate.mAdWebVideoPageShowing) {
            return m63192k(aVar);
        }
        return m63193l(aVar);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.e.d.a$a */
    public static class a {

        /* JADX INFO: renamed from: QK */
        private boolean f58675QK;

        /* JADX INFO: renamed from: QL */
        private boolean f58676QL;

        /* JADX INFO: renamed from: QM */
        private boolean f58677QM;

        /* JADX INFO: renamed from: QN */
        private boolean f58678QN;

        /* JADX INFO: renamed from: QO */
        private boolean f58679QO;

        /* JADX INFO: renamed from: QP */
        private boolean f58680QP;

        /* JADX INFO: renamed from: QQ */
        private boolean f58681QQ;

        /* JADX INFO: renamed from: QR */
        private b f58682QR;

        /* JADX INFO: renamed from: QS */
        private C13609d f58683QS;

        /* JADX INFO: renamed from: QT */
        private boolean f58684QT;

        /* JADX INFO: renamed from: QU */
        private boolean f58685QU;

        /* JADX INFO: renamed from: QV */
        private long f58686QV;

        /* JADX INFO: renamed from: QW */
        private boolean f58687QW;

        /* JADX INFO: renamed from: QY */
        public String f58689QY;

        /* JADX INFO: renamed from: QZ */
        public C14543a.a f58690QZ;

        /* JADX INFO: renamed from: Rc */
        private JSONObject f58693Rc;

        /* JADX INFO: renamed from: Re */
        private boolean f58695Re;

        /* JADX INFO: renamed from: Rf */
        private int f58696Rf;

        /* JADX INFO: renamed from: Rg */
        private int f58697Rg;

        /* JADX INFO: renamed from: Rh */
        private int f58698Rh;

        /* JADX INFO: renamed from: Ri */
        private int f58699Ri;

        /* JADX INFO: renamed from: Rj */
        private Callable<String> f58700Rj;

        /* JADX INFO: renamed from: Rk */
        private String f58701Rk;

        /* JADX INFO: renamed from: Rl */
        private boolean f58702Rl;

        /* JADX INFO: renamed from: Rm */
        private boolean f58703Rm;
        private AdTemplate adTemplate;
        private final Context context;
        private boolean needReport;

        /* JADX INFO: renamed from: nk */
        private int f58704nk;

        /* JADX INFO: renamed from: nm */
        private int f58705nm;

        /* JADX INFO: renamed from: no */
        public C15557al.a f58706no;

        /* JADX INFO: renamed from: zV */
        public long f58707zV;

        /* JADX INFO: renamed from: QX */
        public int f58688QX = -1;

        /* JADX INFO: renamed from: Ra */
        public int f58691Ra = 0;

        /* JADX INFO: renamed from: Rb */
        public int f58692Rb = -1;

        /* JADX INFO: renamed from: Rd */
        private boolean f58694Rd = false;

        public a(Context context) {
            this.context = context;
        }

        /* JADX INFO: renamed from: pN */
        public final String m63236pN() {
            return this.f58701Rk;
        }

        /* JADX INFO: renamed from: ap */
        public final a m63216ap(String str) {
            this.f58701Rk = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m63202a(@Nullable Callable<String> callable) {
            this.f58700Rj = callable;
            return this;
        }

        /* JADX INFO: renamed from: pO */
        public final Callable<String> m63237pO() {
            return this.f58700Rj;
        }

        public final Context getContext() {
            return this.context;
        }

        /* JADX INFO: renamed from: ao */
        public final void m63215ao(boolean z) {
            this.f58685QU = true;
        }

        /* JADX INFO: renamed from: pP */
        public final boolean m63238pP() {
            return this.f58685QU;
        }

        /* JADX INFO: renamed from: aK */
        public final void m63207aK(int i) {
            this.f58697Rg = i;
        }

        /* JADX INFO: renamed from: pQ */
        public final int m63239pQ() {
            return this.f58697Rg;
        }

        public final AdTemplate getAdTemplate() {
            return this.adTemplate;
        }

        /* JADX INFO: renamed from: aJ */
        public final a m63206aJ(AdTemplate adTemplate) {
            this.adTemplate = adTemplate;
            return this;
        }

        /* JADX INFO: renamed from: pR */
        public final b m63240pR() {
            return this.f58682QR;
        }

        /* JADX INFO: renamed from: pS */
        public final boolean m63241pS() {
            return this.f58679QO;
        }

        /* JADX INFO: renamed from: a */
        public final a m63200a(b bVar) {
            this.f58682QR = bVar;
            return this;
        }

        /* JADX INFO: renamed from: pT */
        public final int m63242pT() {
            return this.f58699Ri;
        }

        /* JADX INFO: renamed from: aL */
        public final a m63208aL(int i) {
            this.f58699Ri = i;
            return this;
        }

        /* JADX INFO: renamed from: aM */
        public final a m63209aM(int i) {
            this.f58705nm = i;
            return this;
        }

        /* JADX INFO: renamed from: eg */
        public final int m63233eg() {
            return this.f58705nm;
        }

        /* JADX INFO: renamed from: ap */
        public final a m63217ap(boolean z) {
            this.f58680QP = z;
            return this;
        }

        /* JADX INFO: renamed from: pU */
        public final boolean m63243pU() {
            return this.f58680QP;
        }

        /* JADX INFO: renamed from: iv */
        public final C13609d m63235iv() {
            return this.f58683QS;
        }

        /* JADX INFO: renamed from: b */
        public final a m63229b(C13609d c13609d) {
            this.f58683QS = c13609d;
            return this;
        }

        /* JADX INFO: renamed from: aq */
        public final a m63219aq(boolean z) {
            this.f58681QQ = true;
            return this;
        }

        /* JADX INFO: renamed from: pV */
        public final boolean m63244pV() {
            return this.f58681QQ;
        }

        /* JADX INFO: renamed from: ar */
        public final a m63220ar(boolean z) {
            this.f58679QO = true;
            return this;
        }

        /* JADX INFO: renamed from: pW */
        public final boolean m63245pW() {
            return this.f58684QT;
        }

        /* JADX INFO: renamed from: as */
        public final a m63221as(boolean z) {
            this.f58684QT = z;
            return this;
        }

        /* JADX INFO: renamed from: pX */
        public final long m63246pX() {
            return this.f58686QV;
        }

        /* JADX INFO: renamed from: D */
        public final a m63198D(long j) {
            this.f58686QV = j;
            return this;
        }

        /* JADX INFO: renamed from: pY */
        public final boolean m63247pY() {
            return this.f58687QW;
        }

        /* JADX INFO: renamed from: at */
        public final a m63222at(boolean z) {
            this.f58687QW = z;
            return this;
        }

        /* JADX INFO: renamed from: ed */
        public final int m63232ed() {
            return this.f58704nk;
        }

        /* JADX INFO: renamed from: aN */
        public final a m63210aN(int i) {
            this.f58704nk = i;
            return this;
        }

        /* JADX INFO: renamed from: pZ */
        public final boolean m63248pZ() {
            return this.needReport;
        }

        /* JADX INFO: renamed from: au */
        public final a m63223au(boolean z) {
            this.needReport = z;
            return this;
        }

        /* JADX INFO: renamed from: qa */
        public final C14553a m63249qa() {
            return C14553a.m67204Jf().m67212dW(this.f58705nm).m67220eb(this.f58689QY).m67216e(this.f58706no).m67213dX(this.f58691Ra).m67214dY(this.f58692Rb).m67208aA(this.f58707zV).m67206a(this.f58690QZ).m67215dZ(this.f58688QX);
        }

        /* JADX INFO: renamed from: aq */
        public final a m63218aq(String str) {
            this.f58689QY = str;
            return this;
        }

        /* JADX INFO: renamed from: aO */
        public final a m63211aO(int i) {
            this.f58691Ra = i;
            return this;
        }

        /* JADX INFO: renamed from: aP */
        public final a m63212aP(int i) {
            this.f58692Rb = i;
            return this;
        }

        /* JADX INFO: renamed from: E */
        public final a m63199E(long j) {
            this.f58707zV = j;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final a m63230d(C15557al.a aVar) {
            this.f58706no = aVar;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m63201a(String str, String str2, InterfaceC15341a<AdTrackLog> interfaceC15341a) {
            if (this.f58690QZ == null) {
                this.f58690QZ = new C14543a.a();
            }
            this.f58690QZ.m67057a(this.adTemplate, null, null, null);
            return this;
        }

        /* JADX INFO: renamed from: qb */
        public final boolean m63250qb() {
            return this.f58694Rd;
        }

        /* JADX INFO: renamed from: av */
        public final a m63224av(boolean z) {
            this.f58694Rd = z;
            return this;
        }

        /* JADX INFO: renamed from: iK */
        public final JSONObject m63234iK() {
            return this.f58693Rc;
        }

        /* JADX INFO: renamed from: d */
        public final a m63231d(JSONObject jSONObject) {
            this.f58693Rc = jSONObject;
            return this;
        }

        /* JADX INFO: renamed from: qc */
        public final boolean m63251qc() {
            return this.f58676QL;
        }

        /* JADX INFO: renamed from: aw */
        public final a m63225aw(boolean z) {
            this.f58676QL = z;
            return this;
        }

        /* JADX INFO: renamed from: qd */
        public final boolean m63252qd() {
            return this.f58678QN;
        }

        /* JADX INFO: renamed from: ax */
        public final a m63226ax(boolean z) {
            this.f58678QN = true;
            return this;
        }

        /* JADX INFO: renamed from: qe */
        public final boolean m63253qe() {
            return this.f58675QK;
        }

        /* JADX INFO: renamed from: ay */
        public final a m63227ay(boolean z) {
            this.f58675QK = z;
            return this;
        }

        /* JADX INFO: renamed from: qf */
        public final boolean m63254qf() {
            return this.f58695Re;
        }

        /* JADX INFO: renamed from: az */
        public final a m63228az(boolean z) {
            this.f58695Re = z;
            return this;
        }

        /* JADX INFO: renamed from: qg */
        public final int m63255qg() {
            return this.f58696Rf;
        }

        /* JADX INFO: renamed from: aQ */
        public final a m63213aQ(int i) {
            this.f58696Rf = i;
            return this;
        }

        /* JADX INFO: renamed from: qh */
        public final int m63256qh() {
            return this.f58698Rh;
        }

        /* JADX INFO: renamed from: aR */
        public final a m63214aR(int i) {
            this.f58698Rh = i;
            return this;
        }

        /* JADX INFO: renamed from: qi */
        public final boolean m63257qi() {
            return this.f58677QM;
        }

        /* JADX INFO: renamed from: aA */
        public final a m63203aA(boolean z) {
            this.f58677QM = true;
            return this;
        }

        /* JADX INFO: renamed from: qj */
        public final boolean m63258qj() {
            return this.f58702Rl;
        }

        /* JADX INFO: renamed from: aB */
        public final void m63204aB(boolean z) {
            this.f58702Rl = true;
        }

        /* JADX INFO: renamed from: qk */
        public final boolean m63259qk() {
            return this.f58703Rm;
        }

        /* JADX INFO: renamed from: aC */
        public final void m63205aC(boolean z) {
            this.f58703Rm = true;
        }
    }
}
