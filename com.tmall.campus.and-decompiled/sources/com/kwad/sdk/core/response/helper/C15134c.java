package com.kwad.sdk.core.response.helper;

import android.text.TextUtils;
import com.kwad.sdk.core.response.model.AdGlobalConfigInfo;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.kwad.sdk.core.response.helper.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15134c {
    /* JADX INFO: renamed from: r */
    public static <R extends AdResultData, T extends AdTemplate> T m69145r(R r) {
        if (r == null) {
            return null;
        }
        return (T) r.getFirstAdTemplate();
    }

    /* JADX INFO: renamed from: a */
    public static <R extends AdResultData, T extends AdTemplate> T m69143a(R r, String str) {
        if (r == null) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            Iterator<AdTemplate> it = r.getAdTemplateList().iterator();
            while (it.hasNext()) {
                T t = (T) it.next();
                if (String.valueOf(C15136e.m69168eO(t).adBaseInfo.creativeId).equals(str)) {
                    return t;
                }
            }
        }
        return (T) r.getFirstAdTemplate();
    }

    /* JADX INFO: renamed from: s */
    public static AdInfo m69146s(AdResultData adResultData) {
        AdTemplate firstAdTemplate = adResultData.getFirstAdTemplate();
        if (firstAdTemplate == null) {
            return null;
        }
        return C15136e.m69168eO(firstAdTemplate);
    }

    /* JADX INFO: renamed from: ez */
    public static AdResultData m69144ez(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return null;
        }
        return adTemplate.createAdResultData();
    }

    /* JADX INFO: renamed from: t */
    public static AdGlobalConfigInfo.CycleAggregationInfo m69147t(AdResultData adResultData) {
        AdGlobalConfigInfo adGlobalConfigInfo;
        if (adResultData == null || (adGlobalConfigInfo = adResultData.adGlobalConfigInfo) == null) {
            return null;
        }
        return adGlobalConfigInfo.cycleAggregationInfo;
    }

    /* JADX INFO: renamed from: a */
    public static <T extends AdResultData> AdResultData m69142a(AdResultData adResultData, AdTemplate adTemplate) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(adTemplate);
        AdResultData adResultDataM87129clone = adResultData.m87129clone();
        adResultDataM87129clone.setAdTemplateList(arrayList);
        return adResultDataM87129clone;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m69148u(AdResultData adResultData) {
        AdGlobalConfigInfo.CycleAggregationInfo cycleAggregationInfoM69147t;
        if (adResultData == null || adResultData.getAdTemplateList() == null || adResultData.getAdTemplateList().size() <= 1 || (cycleAggregationInfoM69147t = m69147t(adResultData)) == null) {
            return false;
        }
        return cycleAggregationInfoM69147t.cycleAggregationSwitch;
    }
}
