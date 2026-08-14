package com.kwad.sdk.core.response.helper;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.response.model.AdStyleInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.core.response.helper.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C15135d {
    /* JADX INFO: renamed from: eA */
    public static long m69149eA(@Nullable AdTemplate adTemplate) {
        if (adTemplate == null) {
            return 0L;
        }
        return m69153eE(adTemplate).playDetailInfo.detailTopToolBarInfo.callButtonShowTime;
    }

    /* JADX INFO: renamed from: eB */
    public static String m69150eB(@Nullable AdTemplate adTemplate) {
        if (adTemplate == null) {
            return "";
        }
        return m69153eE(adTemplate).playDetailInfo.detailTopToolBarInfo.callButtonDescription;
    }

    /* JADX INFO: renamed from: eC */
    public static String m69151eC(@Nullable AdTemplate adTemplate) {
        if (adTemplate == null) {
            return "";
        }
        return m69153eE(adTemplate).playEndInfo.endTopToolBarInfo.callButtonDescription;
    }

    /* JADX INFO: renamed from: eD */
    public static boolean m69152eD(@Nullable AdTemplate adTemplate) {
        if (adTemplate != null && C15136e.m69160eG(adTemplate)) {
            return m69153eE(adTemplate).slideClick;
        }
        return false;
    }

    @NonNull
    /* JADX INFO: renamed from: eE */
    private static AdStyleInfo m69153eE(@NonNull AdTemplate adTemplate) {
        return C15136e.m69168eO(adTemplate).adStyleInfo;
    }

    /* JADX INFO: renamed from: eF */
    public static List<String> m69154eF(@NonNull AdTemplate adTemplate) {
        AdStyleInfo adStyleInfoM69153eE = m69153eE(adTemplate);
        ArrayList arrayList = new ArrayList();
        try {
            Iterator<AdStyleInfo.ExposeTagInfo> it = adStyleInfoM69153eE.extraDisplayInfo.exposeTagInfoList.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().text);
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }
}
