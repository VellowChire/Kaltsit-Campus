package com.kwad.components.p890ad.splashscreen.monitor;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.offline.api.p1051tk.model.StyleTemplate;
import com.kwad.components.p890ad.splashscreen.C13501h;
import com.kwad.components.p890ad.splashscreen.p967b.C13488a;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.diskcache.p1110b.C15000a;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.monitor.b */
/* JADX INFO: loaded from: classes5.dex */
public class C13505b {

    /* JADX INFO: renamed from: Hq */
    private static volatile C13505b f57919Hq;

    /* JADX INFO: renamed from: mv */
    public static C13505b m62406mv() {
        if (f57919Hq == null) {
            synchronized (C13505b.class) {
                try {
                    if (f57919Hq == null) {
                        f57919Hq = new C13505b();
                    }
                } finally {
                }
            }
        }
        return f57919Hq;
    }

    /* JADX INFO: renamed from: x */
    public static void m62407x(long j) {
        C14471c.m66812j(new SplashMonitorInfo().setStatus(1).setLoadProcessType(C14969e.m68210a(C13488a.f57855Hn) ? 1L : 2L).setBuriedPointOptimizeType(C14969e.m68205a(C14967c.aQo)).setVisibleCheckDelayTime(C14969e.m68160KL()).setPosId(j));
    }

    /* JADX INFO: renamed from: f */
    public static void m62401f(long j, long j2) {
        C14471c.m66812j(new SplashMonitorInfo().setStatus(11).setBeforeLoadDataTime(j2).setLoadProcessType(C14969e.m68210a(C13488a.f57855Hn) ? 1L : 2L).setBuriedPointOptimizeType(C14969e.m68205a(C14967c.aQo)).setVisibleCheckDelayTime(C14969e.m68160KL()).setPosId(j));
    }

    /* JADX INFO: renamed from: e */
    public static void m62400e(@NonNull AdTemplate adTemplate, long j) {
        C14471c.m66812j(new SplashMonitorInfo().setType(adTemplate.notNetworkRequest ? 2 : 1).setStatus(2).setBeforeLoadDataTime(j).setLoadDataTime(adTemplate.loadDataTime).setLoadProcessType(C14969e.m68210a(C13488a.f57855Hn) ? 1L : 2L).setBuriedPointOptimizeType(C14969e.m68205a(C14967c.aQo)).setVisibleCheckDelayTime(C14969e.m68160KL()).setPreloadId(C15132a.m68876bf(C15136e.m69168eO(adTemplate))).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: a */
    public static void m62372a(@NonNull AdTemplate adTemplate, int i, long j, long j2) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        C14471c.m66812j(new SplashMonitorInfo().setType(adTemplate.notNetworkRequest ? 2 : 1).setStatus(3).setLoadDataTime(adTemplate.loadDataTime).setCheckStatus(i).setCheckDataTime(jElapsedRealtime).setBeforeLoadDataTime(j2).setLoadProcessType(C14969e.m68210a(C13488a.f57855Hn) ? 1L : 2L).setLoadAndCheckDataTime(adTemplate.loadDataTime + jElapsedRealtime).setBuriedPointOptimizeType(C14969e.m68205a(C14967c.aQo)).setVisibleCheckDelayTime(C14969e.m68160KL()).setPreloadId(C15132a.m68876bf(C15136e.m69168eO(adTemplate))).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: b */
    public static void m62391b(@NonNull AdTemplate adTemplate, int i, long j, long j2) {
        String strM68775M;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if (C15132a.m68879bi(adInfoM69168eO)) {
            strM68775M = C15132a.m68775M(adInfoM69168eO);
        } else {
            strM68775M = C15132a.m68871ba(adInfoM69168eO).materialUrl;
        }
        C14471c.m66812j(new SplashMonitorInfo().setType(adTemplate.notNetworkRequest ? 2 : 1).setStatus(5).setCheckStatus(i).setLoadDataTime(adTemplate.loadDataTime).setCheckDataTime(jElapsedRealtime).setBeforeLoadDataTime(j2).setLoadAndCheckDataTime(adTemplate.loadDataTime + jElapsedRealtime).setPreloadId(C15132a.m68876bf(adInfoM69168eO)).setUrl(strM68775M).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: y */
    public static void m62408y(long j) {
        C14471c.m66813k(new SplashMonitorInfo().setStatus(1).setPosId(j));
    }

    /* JADX INFO: renamed from: a */
    public static void m62380a(@NonNull List<AdTemplate> list, long j, long j2) {
        ArrayList arrayList = new ArrayList();
        Iterator<AdTemplate> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C15132a.m68876bf(C15136e.m69168eO(it.next())));
        }
        C14471c.m66813k(new SplashMonitorInfo().setStatus(2).setIds(arrayList).setLoadDataTime(j).setCount(list.size()).setPosId(j2));
    }

    /* JADX INFO: renamed from: b */
    public static void m62389b(int i, String str, long j) {
        C14471c.m66813k(new SplashMonitorInfo().setStatus(3).setErrorCode(i).setErrorMsg(str).setPosId(j));
    }

    /* JADX INFO: renamed from: b */
    public static void m62392b(@NonNull AdTemplate adTemplate, long j, int i, int i2) {
        String strM68775M;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if (C15132a.m68879bi(adInfoM69168eO)) {
            strM68775M = C15132a.m68775M(adInfoM69168eO);
        } else {
            strM68775M = C15132a.m68871ba(adInfoM69168eO).materialUrl;
        }
        File fileM68332cO = C15000a.m68327Lx().m68332cO(C15132a.m68876bf(adInfoM69168eO));
        C14471c.m66808g(false, new SplashMonitorInfo().setStatus(1).setPreloadId(C15132a.m68876bf(adInfoM69168eO)).setCostTime(j).setCacheValidTime(((long) adInfoM69168eO.adPreloadInfo.validityPeriod) * 1000).setSize((fileM68332cO == null || !fileM68332cO.exists()) ? 0L : fileM68332cO.length()).setUrl(strM68775M).setMaterialType(C15132a.m68879bi(adInfoM69168eO) ? 1 : 2).setType(i).setRequestType(i2).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: d */
    public static void m62398d(@NonNull AdTemplate adTemplate, int i, String str) {
        String strM68775M;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if (C15132a.m68879bi(adInfoM69168eO)) {
            strM68775M = C15132a.m68775M(adInfoM69168eO);
        } else {
            strM68775M = C15132a.m68871ba(adInfoM69168eO).materialUrl;
        }
        C14471c.m66808g(true, new SplashMonitorInfo().setStatus(2).setPreloadId(C15132a.m68876bf(adInfoM69168eO)).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setUrl(strM68775M).setErrorCode(i).setErrorMsg(str).setMaterialType(C15132a.m68879bi(adInfoM69168eO) ? 1 : 2).setType(1).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: k */
    public static void m62404k(@NonNull AdResultData adResultData) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<AdTemplate> it = adResultData.getAdTemplateList().iterator();
        while (true) {
            int i = 1;
            if (it.hasNext()) {
                AdTemplate next = it.next();
                arrayList.add(String.valueOf(C15132a.m68774L(C15136e.m69168eO(next))));
                arrayList2.add(C15132a.m68876bf(C15136e.m69168eO(next)));
                if (C15132a.m68879bi(C15136e.m69168eO(next))) {
                    i = 2;
                }
                arrayList3.add(Integer.valueOf(i));
            } else {
                C14471c.m66814l(new SplashMonitorInfo().setTotalCount(adResultData.getAdTemplateList().size()).setCreativeIds(arrayList).setPreloadIds(arrayList2).setMaterialTypes(arrayList3).setStatus(1).setPosId(adResultData.getPosId()));
                return;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m62369a(long j, List<String> list, List<Integer> list2) {
        C14471c.m66814l(new SplashMonitorInfo().setTotalCount(list == null ? 0 : list.size()).setPreloadIds(list).setMaterialTypes(list2).setStatus(2).setPosId(j));
    }

    /* JADX INFO: renamed from: a */
    public static void m62370a(long j, List<String> list, List<Integer> list2, int i, int i2, int i3, int i4) {
        C14471c.m66814l(new SplashMonitorInfo().setTotalCount(list == null ? 0 : list.size()).setPreloadIds(list).setMaterialTypes(list2).setUpdateType(i).setClearCount(i2).setClearImageCount(i3).setClearVideoCount(i4).setStatus(3).setPosId(j));
    }

    /* JADX INFO: renamed from: f */
    public static void m62402f(@NonNull AdTemplate adTemplate, long j) {
        C14471c.m66815m(new SplashMonitorInfo().setLoadType(adTemplate.splashAdLoadType).setStatus(1).setBuriedPointOptimizeType(C14969e.m68205a(C14967c.aQo)).setVisibleCheckDelayTime(C14969e.m68160KL()).setType(C15132a.m68880bj(C15136e.m69168eO(adTemplate)) ? 2 : 1).setCostTime(j).setLoadProcessType(C14969e.m68210a(C13488a.f57855Hn) ? 1L : 2L).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: g */
    public static void m62403g(@NonNull AdTemplate adTemplate, long j) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        C14471c.m66815m(new SplashMonitorInfo().setStatus(5).setType(C15132a.m68880bj(adInfoM69168eO) ? 2 : 1).setCostTime(j).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setPreloadId(C15132a.m68876bf(adInfoM69168eO)).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: a */
    public static void m62373a(@NonNull AdTemplate adTemplate, long j, long j2, long j3) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        C14471c.m66815m(new SplashMonitorInfo().setLoadType(adTemplate.splashAdLoadType).setStatus(2).setType(C15132a.m68880bj(adInfoM69168eO) ? 2 : 1).setCostTime(j).setAddLoadTime(j2).setRequestLoadTime(j3).setBuriedPointOptimizeType(C14969e.m68205a(C14967c.aQo)).setVisibleCheckDelayTime(C14969e.m68160KL()).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setPreloadId(C15132a.m68876bf(adInfoM69168eO)).setLoadProcessType(C14969e.m68210a(C13488a.f57855Hn) ? 1L : 2L).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: e */
    public static void m62399e(@NonNull AdTemplate adTemplate, int i, String str) {
        String strM68775M;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        boolean zM68880bj = C15132a.m68880bj(adInfoM69168eO);
        SplashMonitorInfo type = new SplashMonitorInfo().setLoadType(adTemplate.splashAdLoadType).setStatus(3).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setPreloadId(C15132a.m68876bf(adInfoM69168eO)).setType(zM68880bj ? 2 : 1);
        if (zM68880bj) {
            strM68775M = C15132a.m68871ba(adInfoM69168eO).materialUrl;
        } else {
            strM68775M = C15132a.m68775M(adInfoM69168eO);
        }
        C14471c.m66815m(type.setUrl(strM68775M).setErrorCode(i).setErrorMsg(str).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: ap */
    public static void m62381ap(@NonNull AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        C14471c.m66815m(new SplashMonitorInfo().setLoadType(adTemplate.splashAdLoadType).setStatus(4).setBuriedPointOptimizeType(C14969e.m68205a(C14967c.aQo)).setVisibleCheckDelayTime(C14969e.m68160KL()).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setType(C15132a.m68880bj(adInfoM69168eO) ? 2 : 1).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: a */
    public static void m62374a(@NonNull AdTemplate adTemplate, long j, boolean z) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        C14471c.m66815m(new SplashMonitorInfo().setLoadType(adTemplate.splashAdLoadType).setStatus(6).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setViewSource(z ? 1 : 2).setLoadDataTime(jElapsedRealtime).setType(C15132a.m68880bj(adInfoM69168eO) ? 2 : 1).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: aq */
    public static void m62382aq(@NonNull AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        C14471c.m66815m(new SplashMonitorInfo().setStatus(200).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setType(C15132a.m68880bj(adInfoM69168eO) ? 2 : 1).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: ar */
    public static void m62383ar(@NonNull AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        C14471c.m66815m(new SplashMonitorInfo().setStatus(201).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setType(C15132a.m68880bj(adInfoM69168eO) ? 2 : 1).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: a */
    public static void m62379a(@NonNull AdTemplate adTemplate, boolean z, boolean z2, boolean z3) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        C14471c.m66815m(new SplashMonitorInfo().setStatus(202).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setType(C15132a.m68880bj(adInfoM69168eO) ? 2 : 1).setRootVisible(z).setParentVisible(z2).setHasUnbind(z3).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: as */
    public static void m62384as(@NonNull AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        C14471c.m66815m(new SplashMonitorInfo().setStatus(204).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setType(C15132a.m68880bj(adInfoM69168eO) ? 2 : 1).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: at */
    public static void m62385at(@NonNull AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        C14471c.m66815m(new SplashMonitorInfo().setStatus(205).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setType(C15132a.m68880bj(adInfoM69168eO) ? 2 : 1).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: a */
    public static void m62375a(@NonNull AdTemplate adTemplate, long j, boolean z, boolean z2) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        C14471c.m66815m(new SplashMonitorInfo().setStatus(203).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setLoadDataTime(SystemClock.elapsedRealtime() - j).setRootVisible(z).setParentVisible(z2).setType(C15132a.m68880bj(adInfoM69168eO) ? 2 : 1).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: au */
    public static void m62386au(@NonNull AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        C14471c.m66815m(new SplashMonitorInfo().setStatus(206).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setType(C15132a.m68880bj(adInfoM69168eO) ? 2 : 1).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: av */
    public static void m62387av(@NonNull AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        C14471c.m66815m(new SplashMonitorInfo().setStatus(207).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setType(C15132a.m68880bj(adInfoM69168eO) ? 2 : 1).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: a */
    public static void m62378a(@Nullable AdTemplate adTemplate, String str, boolean z) {
        if (adTemplate == null) {
            C14471c.m66816n(new SplashMonitorInfo().setErrorMsg(str).setViewSource(z ? 1 : 2));
        } else {
            C14471c.m66816n(new SplashMonitorInfo().setCreativeId(C15132a.m68774L(C15136e.m69168eO(adTemplate))).setErrorMsg(str).setViewSource(z ? 1 : 2).setAdTemplate(adTemplate));
        }
    }

    /* JADX INFO: renamed from: aw */
    public static void m62388aw(@Nullable AdTemplate adTemplate) {
        String str;
        boolean z;
        int i;
        AdMatrixInfo.SplashPlayCardTKInfo splashPlayCardTKInfoM69039dW = C15133b.m69039dW(adTemplate);
        boolean z2 = true;
        if (!TextUtils.isEmpty(splashPlayCardTKInfoM69039dW.templateId)) {
            str = "";
            z = false;
        } else {
            str = SplashMonitorInfo.TEMPLATE_ID_EMPTY;
            z = true;
        }
        if (splashPlayCardTKInfoM69039dW.renderType != 1) {
            str = str + SplashMonitorInfo.TEMPLATE_RENER_TYPE_ERROR;
            i = splashPlayCardTKInfoM69039dW.renderType;
        } else {
            i = -1;
            z2 = z;
        }
        if (z2) {
            C14471c.m66817o(new SplashMonitorInfo().setErrorMsg(str).setErrorCode(i).setAdTemplate(adTemplate));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m62394b(boolean z, int i, String str, long j) {
        C14471c.m66818p(new SplashMonitorInfo().setStatus(4).setType(z ? 2 : 1).setErrorCode(i).setErrorMsg(str).setPosId(j));
    }

    /* JADX INFO: renamed from: c */
    public static void m62397c(boolean z, int i, String str, long j) {
        C14471c.m66812j(new SplashMonitorInfo().setStatus(4).setType(z ? 2 : 1).setErrorCode(i).setErrorMsg(str).setPosId(j));
    }

    /* JADX INFO: renamed from: a */
    public static void m62376a(AdTemplate adTemplate, StyleTemplate styleTemplate) {
        long jM69033dT;
        SplashMonitorInfo tkRenderType = new SplashMonitorInfo().setStatus(101).setTemplateId(styleTemplate.templateId).setTemplateVersionCode(styleTemplate.templateVersionCode).setTkRenderType(C15133b.m69043dY(adTemplate));
        C15136e.m69168eO(adTemplate);
        if (C13501h.m62321aj(adTemplate)) {
            jM69033dT = C15133b.m69041dX(adTemplate);
        } else {
            jM69033dT = C15133b.m69033dT(C15136e.m69168eO(adTemplate));
        }
        C14471c.m66815m(tkRenderType.setTkDefaultTimeout(jM69033dT).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: b */
    public static void m62393b(AdTemplate adTemplate, StyleTemplate styleTemplate) {
        long jM69033dT;
        SplashMonitorInfo templateVersionCode = new SplashMonitorInfo().setStatus(102).setTemplateId(styleTemplate.templateId).setTkRenderType(C15133b.m69043dY(adTemplate)).setTemplateVersionCode(styleTemplate.templateVersionCode);
        C15136e.m69168eO(adTemplate);
        if (C13501h.m62321aj(adTemplate)) {
            jM69033dT = C15133b.m69041dX(adTemplate);
        } else {
            jM69033dT = C15133b.m69033dT(C15136e.m69168eO(adTemplate));
        }
        C14471c.m66815m(templateVersionCode.setTkDefaultTimeout(jM69033dT).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: c */
    public final void m62409c(AdTemplate adTemplate, String str) {
        long jM69033dT;
        StyleTemplate styleTemplateM62395c = m62395c(adTemplate);
        SplashMonitorInfo templateVersionCode = new SplashMonitorInfo().setStatus(103).setTkRenderType(C15133b.m69043dY(adTemplate)).setTemplateId(styleTemplateM62395c.templateId).setTemplateVersionCode(styleTemplateM62395c.templateVersionCode);
        C15136e.m69168eO(adTemplate);
        if (C13501h.m62321aj(adTemplate)) {
            jM69033dT = C15133b.m69041dX(adTemplate);
        } else {
            jM69033dT = C15133b.m69033dT(C15136e.m69168eO(adTemplate));
        }
        C14471c.m66815m(templateVersionCode.setTkDefaultTimeout(jM69033dT).setErrorMsg(str).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: a */
    public static void m62377a(AdTemplate adTemplate, StyleTemplate styleTemplate, int i, long j, int i2, long j2, long j3, long j4, long j5, long j6) {
        long jM69033dT;
        SplashMonitorInfo templateVersionCode = new SplashMonitorInfo().setStatus(104).setTemplateId(styleTemplate.templateId).setTkRenderType(C15133b.m69043dY(adTemplate)).setTemplateVersionCode(styleTemplate.templateVersionCode);
        C15136e.m69168eO(adTemplate);
        if (C13501h.m62321aj(adTemplate)) {
            jM69033dT = C15133b.m69041dX(adTemplate);
        } else {
            jM69033dT = C15133b.m69033dT(C15136e.m69168eO(adTemplate));
        }
        C14471c.m66815m(templateVersionCode.setTkDefaultTimeout(jM69033dT).setSoSource(i).setSoLoadTime(j).setOfflineSource(i2).setOfflineLoadTime(j2).setTkFileLoadTime(j3).setTkInitTime(j4).setTkRenderTime(j5).setTkTotalTime(j6).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: c */
    public static void m62396c(AdTemplate adTemplate, StyleTemplate styleTemplate) {
        long jM69033dT;
        SplashMonitorInfo templateVersionCode = new SplashMonitorInfo().setStatus(106).setTkRenderType(C15133b.m69043dY(adTemplate)).setTemplateId(styleTemplate.templateId).setTemplateVersionCode(styleTemplate.templateVersionCode);
        C15136e.m69168eO(adTemplate);
        if (C13501h.m62321aj(adTemplate)) {
            jM69033dT = C15133b.m69041dX(adTemplate);
        } else {
            jM69033dT = C15133b.m69033dT(C15136e.m69168eO(adTemplate));
        }
        C14471c.m66815m(templateVersionCode.setTkDefaultTimeout(jM69033dT).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: d */
    public final void m62410d(AdTemplate adTemplate, String str) {
        long jM69033dT;
        StyleTemplate styleTemplateM62395c = m62395c(adTemplate);
        SplashMonitorInfo errorMsg = new SplashMonitorInfo().setStatus(105).setTemplateId(styleTemplateM62395c.templateId).setTemplateVersionCode(styleTemplateM62395c.templateVersionCode).setTkRenderType(C15133b.m69043dY(adTemplate)).setErrorMsg(str);
        C15136e.m69168eO(adTemplate);
        if (C13501h.m62321aj(adTemplate)) {
            jM69033dT = C15133b.m69041dX(adTemplate);
        } else {
            jM69033dT = C15133b.m69033dT(C15136e.m69168eO(adTemplate));
        }
        C14471c.m66815m(errorMsg.setTkDefaultTimeout(jM69033dT).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: c */
    private static StyleTemplate m62395c(AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate matrixTemplateM69139t = C15133b.m69139t(adTemplate, C15133b.m69110em(adTemplate));
        StyleTemplate styleTemplate = new StyleTemplate();
        if (matrixTemplateM69139t != null) {
            styleTemplate.templateId = matrixTemplateM69139t.templateId;
            styleTemplate.templateMd5 = matrixTemplateM69139t.templateMd5;
            styleTemplate.templateUrl = matrixTemplateM69139t.templateUrl;
            styleTemplate.templateVersionCode = (int) matrixTemplateM69139t.templateVersionCode;
        }
        return styleTemplate;
    }

    /* JADX INFO: renamed from: k */
    public static void m62405k(AdTemplate adTemplate, int i, int i2) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        C14471c.m66815m(new SplashMonitorInfo().setStatus(3001).setMaterialType(i).setPreloadId(C15132a.m68876bf(adInfoM69168eO)).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setUrl(C15132a.m68871ba(adInfoM69168eO).materialUrl).setShowType(i2).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: a */
    public static void m62371a(AdTemplate adTemplate, int i, int i2, int i3, long j, long j2) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        C14471c.m66815m(new SplashMonitorInfo().setStatus(3002).setMaterialType(i).setPreloadId(C15132a.m68876bf(adInfoM69168eO)).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setUrl(C15132a.m68871ba(adInfoM69168eO).materialUrl).setShowType(i2).setLoadType(i3).setCostTime(j).setShowDurationMs(j2).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: b */
    public static void m62390b(AdTemplate adTemplate, int i, int i2, int i3, long j, long j2) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        C14471c.m66815m(new SplashMonitorInfo().setStatus(3003).setMaterialType(i).setPreloadId(C15132a.m68876bf(adInfoM69168eO)).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setUrl(C15132a.m68871ba(adInfoM69168eO).materialUrl).setShowType(i2).setLoadType(i3).setCostTime(j).setShowDurationMs(j2).setAdTemplate(adTemplate));
    }
}
