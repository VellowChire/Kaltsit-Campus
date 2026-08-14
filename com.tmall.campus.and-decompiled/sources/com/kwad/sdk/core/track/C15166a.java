package com.kwad.sdk.core.track;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.sdk.C15349h;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.kwad.sdk.commercial.C14484e;
import com.kwad.sdk.commercial.p1096i.C14492a;
import com.kwad.sdk.core.adlog.p1103c.C14553a;
import com.kwad.sdk.core.network.C15081c;
import com.kwad.sdk.core.network.p1123c.C15082a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1119i.C15046a;
import com.kwad.sdk.core.p1119i.InterfaceC15048c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.export.proxy.AdHttpProxy;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15556ak;
import com.kwad.sdk.utils.C15563ar;
import com.kwad.sdk.utils.C15599by;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.track.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15166a {
    /* JADX INFO: renamed from: eK */
    private static boolean m69258eK(int i) {
        return i >= 200 && i < 300;
    }

    /* JADX INFO: renamed from: e */
    public static void m69257e(@NonNull C14553a c14553a) {
        AdTemplate adTemplate = c14553a.adTemplate;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        int i = c14553a.aKI;
        List<String> listM69256a = m69256a(adTemplate, i, c14553a);
        if (C15563ar.m71001R(listM69256a)) {
            return;
        }
        boolean zM68957dE = C15132a.m68957dE(adInfoM69168eO);
        boolean zM68958dF = C15132a.m68958dF(adInfoM69168eO);
        for (String str : listM69256a) {
            C14492a.m66962p(adTemplate, i, str);
            if (adTemplate.isCheatingFlow()) {
                C14492a.m66961o(adTemplate, i, str);
                return;
            }
            if (C15599by.m71281ir(str)) {
                C14492a.m66956a(adTemplate, i, str, "", 100001, "", 0);
                return;
            }
            HashMap map = null;
            String strM70959a = C15556ak.m70959a(ServiceProvider.getContext(), str, i == 2 ? c14553a.f59595no : null, C15132a.m68798aH(C15136e.m69168eO(adTemplate)));
            C15556ak.m70960f(adTemplate, str, strM70959a);
            AdHttpProxy adHttpProxyM69943EG = C15349h.m69943EG();
            int i2 = adHttpProxyM69943EG instanceof C15082a ? 2 : 1;
            C14994c.m68247d("AdTrackUtil", "handleTrackUrl useKwaiUA: " + zM68957dE);
            if (zM68957dE) {
                InterfaceC15048c interfaceC15048cM68528k = C15046a.m68528k(zM68957dE, zM68958dF);
                C14994c.m68247d("AdTrackUtil", "handleTrackUrl uaGetter: " + interfaceC15048cM68528k);
                if (interfaceC15048cM68528k != null) {
                    map = new HashMap();
                    map.put(RequestParamsUtils.USER_AGENT_KEY, interfaceC15048cM68528k.mo68539OC());
                }
            }
            C15081c c15081cDoGetWithoutResponse = adHttpProxyM69943EG.doGetWithoutResponse(strM70959a, map, !zM68957dE);
            if (m69258eK(c15081cDoGetWithoutResponse.code)) {
                C14994c.m68247d("AdTrackUtil", "trackUrl request success actionType: " + i);
                C14492a.m66955a(adTemplate, i, str, c15081cDoGetWithoutResponse.code, i2);
            } else {
                C14492a.m66956a(adTemplate, i, str, strM70959a, C14484e.m66913dt(c15081cDoGetWithoutResponse.code), c15081cDoGetWithoutResponse.aSY, i2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static List<String> m69256a(AdTemplate adTemplate, int i, @NonNull C14553a c14553a) {
        List<String> list;
        ArrayList arrayList = new ArrayList();
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        List<AdInfo.AdTrackInfo> list2 = adInfoM69168eO.adTrackInfoList;
        if (C15563ar.m71001R(list2)) {
            return arrayList;
        }
        List<String> listM69255a = m69255a(i, c14553a, arrayList, adInfoM69168eO, list2);
        if (listM69255a != null) {
            return listM69255a;
        }
        Iterator<AdInfo.AdTrackInfo> it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AdInfo.AdTrackInfo next = it.next();
            if (next.type == i && (list = next.urls) != null) {
                arrayList.addAll(list);
                break;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
    
        r4.addAll(r6);
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static List<String> m69255a(int i, C14553a c14553a, List<String> list, AdInfo adInfo, List<AdInfo.AdTrackInfo> list2) {
        int iOptInt;
        if (i != 402 || !C15132a.m68891bu(adInfo)) {
            return null;
        }
        try {
            if (!TextUtils.isEmpty(c14553a.f59589QY)) {
                iOptInt = new JSONObject(c14553a.f59589QY).optInt("photoPlaySecond");
            } else {
                iOptInt = c14553a.aMf;
            }
            JSONObject jSONObject = new JSONObject(adInfo.adBaseInfo.videoPlayedNSConfig);
            Iterator<AdInfo.AdTrackInfo> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AdInfo.AdTrackInfo next = it.next();
                if (next.type == jSONObject.optInt(String.valueOf(iOptInt)) && (r6 = next.urls) != null) {
                    break;
                }
            }
        } catch (Throwable unused) {
        }
        return list;
    }
}
