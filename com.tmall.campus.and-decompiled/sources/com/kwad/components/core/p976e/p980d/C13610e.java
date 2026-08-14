package com.kwad.components.core.p976e.p980d;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.kwad.components.core.p976e.p978b.C13598a;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p981e.DialogFragmentC13616e;
import com.kwad.components.core.proxy.launchdialog.C13927e;
import com.kwad.sdk.commercial.p1092e.C14485a;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14553a;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.download.p1111a.C15005b;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1106c.InterfaceC14963c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15566au;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.wrapper.C15668m;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.e.d.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13610e {

    /* JADX INFO: renamed from: Rv */
    private static boolean f58726Rv = false;

    /* JADX INFO: renamed from: Rw */
    private static final C13607b f58727Rw = new C13607b() { // from class: com.kwad.components.core.e.d.e.4

        /* JADX INFO: renamed from: RD */
        long f58740RD;

        @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
        public final void onBackToForeground() {
            super.onBackToForeground();
            if (this.f58740RD != 0) {
                C14552c.m67191n(getAdTemplate(), System.currentTimeMillis() - this.f58740RD);
            }
            C14962b.m68046LW();
            C14962b.m68050b((InterfaceC14963c) C13610e.f58727Rw);
            setAdTemplate(null);
            this.f58740RD = 0L;
        }

        @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
        public final void onBackToBackground() {
            super.onBackToBackground();
            this.f58740RD = System.currentTimeMillis();
        }
    };

    /* JADX INFO: renamed from: aD */
    public static void m63334aD(boolean z) {
        C14552c.aLK = z;
    }

    /* JADX INFO: renamed from: a */
    public static int m63328a(final C13606a.a aVar, int i) {
        Context context = aVar.getContext();
        final AdTemplate adTemplate = aVar.getAdTemplate();
        String strM63340b = m63340b(aVar, adTemplate);
        if (TextUtils.isEmpty(strM63340b)) {
            return 0;
        }
        final AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        Activity activityFromContext = C15668m.getActivityFromContext(context);
        if (activityFromContext != null && C15132a.m68786W(adInfoM69168eO) && !aVar.m63238pP()) {
            aVar.m63207aK(1);
            DialogFragmentC13616e.m63359a(activityFromContext, aVar);
            return 2;
        }
        final String strM63332a = m63332a(strM63340b, aVar, adInfoM69168eO);
        final int i2 = 1;
        return C15005b.m68359a(context, strM63332a, new C15005b.a() { // from class: com.kwad.components.core.e.d.e.1
            @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
            /* JADX INFO: renamed from: aT */
            public final void mo63345aT(int i3) {
                C13606a.a aVar2 = aVar;
                if (aVar2.f58690QZ == null) {
                    aVar2.f58690QZ = new C14543a.a();
                }
                C13606a.a aVar3 = aVar;
                aVar3.f58690QZ.aLG = aVar3.m63238pP() ? 2 : 1;
                C14553a c14553aM63249qa = aVar.m63249qa();
                if (mo63347qH()) {
                    if (c14553aM63249qa.f59590QZ == null) {
                        c14553aM63249qa.f59590QZ = new C14543a.a();
                    }
                    c14553aM63249qa.f59590QZ.aLr = true;
                }
                c14553aM63249qa.aMv = i3;
                C14552c.m67134a(adTemplate, "", i2, c14553aM63249qa);
            }

            @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
            public final void onPreStart() {
                C13606a.a aVar2 = aVar;
                if (aVar2.f58690QZ == null) {
                    aVar2.f58690QZ = new C14543a.a();
                }
                C13606a.a aVar3 = aVar;
                aVar3.f58690QZ.aLG = aVar3.m63238pP() ? 2 : 1;
                C14553a c14553aM63249qa = aVar.m63249qa();
                if (mo63347qH()) {
                    if (c14553aM63249qa.f59590QZ == null) {
                        c14553aM63249qa.f59590QZ = new C14543a.a();
                    }
                    c14553aM63249qa.f59590QZ.aLr = true;
                }
                C14552c.m67144b(adTemplate, "", i2, c14553aM63249qa);
                C14485a.m66918o(adTemplate, strM63332a);
            }

            @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
            public final void onStart() {
                C13927e.m64580vJ().m64583ba(adTemplate);
                C13610e.f58727Rw.setAdTemplate(adTemplate);
                C14962b.m68046LW();
                C14962b.m68049a(C13610e.f58727Rw);
                C14552c.aLJ = C13610e.m63337ar(strM63332a);
                C14485a.m66920q(adTemplate, strM63332a);
            }

            @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
            public final void onSuccess() {
                C13606a.a aVar2 = aVar;
                if (aVar2.f58690QZ == null) {
                    aVar2.f58690QZ = new C14543a.a();
                }
                C13606a.a aVar3 = aVar;
                aVar3.f58690QZ.aLG = aVar3.m63238pP() ? 2 : 1;
                C14553a c14553aM63249qa = aVar.m63249qa();
                if (mo63347qH()) {
                    if (c14553aM63249qa.f59590QZ == null) {
                        c14553aM63249qa.f59590QZ = new C14543a.a();
                    }
                    c14553aM63249qa.f59590QZ.aLr = true;
                }
                C14485a.m66921r(adTemplate, strM63332a);
                C14552c.m67148c(adTemplate, "", i2, c14553aM63249qa);
                C13610e.m63333a(adTemplate, strM63332a, i2, aVar.f58690QZ.aLG);
            }

            @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
            /* JADX INFO: renamed from: qG */
            public final void mo63346qG() {
                C14485a.m66919p(adTemplate, strM63332a);
            }

            @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
            public final void onError(Throwable th) {
                C14553a c14553a = new C14553a();
                c14553a.f59590QZ = new C14543a.a();
                if (mo63347qH()) {
                    c14553a.f59590QZ.aLr = true;
                }
                c14553a.f59590QZ.aLG = aVar.m63238pP() ? 2 : 1;
                C14552c.m67169d(adTemplate, "", i2, c14553a);
                C14485a.m66917d(adTemplate, strM63332a, C15599by.m71284y(th));
            }

            @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
            /* JADX INFO: renamed from: qH */
            public final boolean mo63347qH() {
                return C15132a.m68944cr(adInfoM69168eO);
            }
        });
    }

    /* JADX INFO: renamed from: F */
    public static int m63327F(C13606a.a aVar) {
        Context context = aVar.getContext();
        final AdTemplate adTemplate = aVar.getAdTemplate();
        String strM63340b = m63340b(aVar, adTemplate);
        if (TextUtils.isEmpty(strM63340b)) {
            return 0;
        }
        final AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        final String strM63332a = m63332a(strM63340b, aVar, adInfoM69168eO);
        return C15005b.m68359a(context, strM63332a, new C15005b.a() { // from class: com.kwad.components.core.e.d.e.2
            @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
            /* JADX INFO: renamed from: aT */
            public final void mo63345aT(int i) {
            }

            @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
            public final void onPreStart() {
                C14485a.m66918o(adTemplate, strM63332a);
            }

            @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
            public final void onStart() {
                C14485a.m66920q(adTemplate, strM63332a);
            }

            @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
            public final void onSuccess() {
                C14485a.m66921r(adTemplate, strM63332a);
            }

            @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
            /* JADX INFO: renamed from: qG */
            public final void mo63346qG() {
                C14485a.m66919p(adTemplate, strM63332a);
            }

            @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
            public final void onError(Throwable th) {
                C14485a.m66917d(adTemplate, strM63332a, C15599by.m71284y(th));
            }

            @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
            /* JADX INFO: renamed from: qH */
            public final boolean mo63347qH() {
                return C15132a.m68944cr(adInfoM69168eO);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private static String m63332a(String str, C13606a.a aVar, AdInfo adInfo) {
        AdTemplate adTemplate = aVar.getAdTemplate();
        if (C15132a.m68889bs(adInfo)) {
            str = m63339b(aVar, adInfo, str);
        }
        if (C15132a.m68925cY(adInfo)) {
            str = m63329a(aVar, adInfo, str);
        }
        return ((C15132a.m68917cQ(adInfo) || C15132a.m68923cW(adInfo)) && adTemplate.mAdScene != null) ? m63331a(str, aVar.getContext(), adTemplate.mAdScene) : str;
    }

    /* JADX INFO: renamed from: b */
    private static String m63340b(C13606a.a aVar, AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        for (AdInfo.AdConversionInfo.DeeplinkItemInfo deeplinkItemInfo : adInfoM69168eO.adConversionInfo.deeplinkConf) {
            boolean zContains = deeplinkItemInfo.areaConf.contains(Integer.valueOf(aVar.m63233eg()));
            boolean zContains2 = deeplinkItemInfo.sceneConf.contains(Integer.valueOf(aVar.m63242pT()));
            if ((zContains && zContains2) || ((zContains && deeplinkItemInfo.sceneConf.size() == 0) || (zContains2 && deeplinkItemInfo.areaConf.size() == 0))) {
                if (!TextUtils.isEmpty(deeplinkItemInfo.url)) {
                    return deeplinkItemInfo.url + adInfoM69168eO.adConversionInfo.deeplinkExtra;
                }
            }
        }
        return C15132a.m68961da(adInfoM69168eO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ar */
    public static JSONObject m63337ar(String str) {
        try {
            return new JSONObject(Uri.parse(str).getQueryParameter("universeClientInfo"));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m63333a(final AdTemplate adTemplate, final String str, final int i, final int i2) {
        if (m63343qE()) {
            return;
        }
        m63335aE(true);
        int iM68116JK = C14969e.m68116JK();
        C14969e.m68117JL();
        int iAbs = Math.abs(iM68116JK);
        if (iAbs > 0) {
            C15599by.m71276a(new Runnable() { // from class: com.kwad.components.core.e.d.e.3
                @Override // java.lang.Runnable
                public final void run() {
                    C13610e.m63335aE(false);
                    C14962b.m68046LW();
                    if (C14962b.isAppOnForeground()) {
                        return;
                    }
                    C14552c.m67168d(adTemplate, "", i, i2);
                    C14485a.m66922s(adTemplate, str);
                }
            }, null, ((long) iAbs) * 1000);
        } else {
            m63335aE(false);
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m63329a(C13606a.a aVar, AdInfo adInfo, String str) {
        String strCall;
        String strValueOf;
        if (!C15132a.m68886bp(adInfo)) {
            return str;
        }
        Callable<String> callableM63237pO = aVar.m63237pO();
        if (callableM63237pO != null) {
            try {
                strCall = callableM63237pO.call();
            } catch (Exception unused) {
                strCall = null;
            }
        } else {
            strCall = null;
        }
        if (TextUtils.isEmpty(strCall)) {
            strCall = aVar.m63236pN();
        }
        if (TextUtils.isEmpty(strCall)) {
            return (str.contains("__itemId__") || str.contains("__simpleItemId__")) ? C15132a.m68961da(adInfo) : str;
        }
        try {
            strValueOf = String.valueOf(C13598a.m63124am(strCall));
        } catch (Throwable unused2) {
            strValueOf = strCall;
        }
        return str.replaceAll("__itemId__", strCall).replaceAll("__simpleItemId__", strValueOf);
    }

    /* JADX INFO: renamed from: qE */
    private static boolean m63343qE() {
        return f58726Rv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aE */
    public static void m63335aE(boolean z) {
        f58726Rv = z;
    }

    /* JADX INFO: renamed from: a */
    private static String m63331a(String str, Context context, SceneImpl sceneImpl) {
        if (sceneImpl == null) {
            return "";
        }
        int i = 0;
        if (!C15566au.m71035aw(context, "com.smile.gifmaker") && C15566au.m71035aw(context, "com.kuaishou.nebula")) {
            i = 3;
        }
        String backUrl = sceneImpl.getBackUrl();
        return m63330a(str, i, TextUtils.isEmpty(backUrl) ? "" : backUrl);
    }

    /* JADX INFO: renamed from: a */
    private static String m63330a(String str, int i, String str2) {
        return TextUtils.isEmpty(str2) ? str : (i == 0 || i == 3) ? m63342l(str, str2) : str;
    }

    /* JADX INFO: renamed from: b */
    private static String m63339b(C13606a.a aVar, AdInfo adInfo, String str) {
        long jMax = aVar.getAdTemplate().getmCurPlayTime();
        if (jMax > 0) {
            jMax = Math.max(jMax - C15132a.m68890bt(adInfo), 0L);
        }
        return Uri.parse(str).buildUpon().appendQueryParameter("playStartTime", String.valueOf(jMax)).toString();
    }

    /* JADX INFO: renamed from: l */
    private static String m63342l(String str, String str2) {
        Uri.Builder builderAppendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("returnBack", "liveunion_" + ServiceProvider.getAppId());
        if (TextUtils.isEmpty(str2)) {
            str2 = "0";
        }
        return builderAppendQueryParameter.appendQueryParameter("back_url", str2).toString();
    }
}
