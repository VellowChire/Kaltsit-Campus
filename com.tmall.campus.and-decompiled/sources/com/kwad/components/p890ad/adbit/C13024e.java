package com.kwad.components.p890ad.adbit;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.request.C13938a;
import com.kwad.components.core.request.C13941d;
import com.kwad.components.core.request.model.C13951a;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.components.p890ad.p891a.C13018a;
import com.kwad.components.p890ad.p891a.C13019b;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.commercial.convert.C14479e;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.p1151g.InterfaceC15343c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.adbit.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13024e {
    /* JADX INFO: renamed from: a */
    private static <T extends C13938a> T m59018a(InterfaceC15343c<T> interfaceC15343c) {
        return interfaceC15343c.get();
    }

    /* JADX INFO: renamed from: a */
    public static String m59020a(SceneImpl sceneImpl) {
        final C13951a c13951aM64653wd = new C13951a.a().m64652e(new ImpInfo(SceneImpl.covert(sceneImpl))).m64648a(new C13941d()).m64653wd();
        C13021b c13021b = (C13021b) m59018a(new InterfaceC15343c<C13021b>() { // from class: com.kwad.components.ad.adbit.e.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15343c
            /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
            public C13021b get() {
                return new C13021b(c13951aM64653wd);
            }
        });
        return new C13020a(c13021b.getBody(), c13021b.getHeader()).m59012Q();
    }

    public static String getBidRequestTokenV2(KsScene ksScene) {
        final C13951a c13951aM64653wd = new C13951a.a().m64652e(new ImpInfo(SceneImpl.covert(ksScene))).m64648a(new C13941d()).m64653wd();
        C13018a c13018a = (C13018a) m59018a(new InterfaceC15343c<C13018a>() { // from class: com.kwad.components.ad.adbit.e.2
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15343c
            /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
            public C13018a get() {
                return new C13018a(c13951aM64653wd);
            }
        });
        return new C13020a(c13018a.getBody(), c13018a.getHeader()).m59012Q();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m59029c(@NonNull final C13951a c13951a) {
        String bidResponseV2 = c13951a.abn.adScene.getBidResponseV2();
        if (!TextUtils.isEmpty(bidResponseV2)) {
            m59023a(bidResponseV2, c13951a);
            return true;
        }
        C14513d.m67002f(DevelopMangerComponents.class);
        final String bidResponse = c13951a.abn.adScene.getBidResponse();
        if (TextUtils.isEmpty(bidResponse)) {
            return false;
        }
        GlobalThreadPools.m69221Od().submit(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.adbit.e.3
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                try {
                    c13951a.m64645bi("server_bid_one");
                    C13951a c13951a2 = c13951a;
                    C14479e.m66882c(c13951a2.abn.adScene, c13951a2.m64647wc());
                    JSONObject jSONObject = new JSONObject(bidResponse);
                    AdBitResultData adBitResultData = new AdBitResultData(c13951a.abn.adScene);
                    adBitResultData.parseJson(jSONObject);
                    adBitResultData.setAdTemplateList(C13024e.m59026b(adBitResultData));
                    adBitResultData.setAdSource("server_bid_one");
                    if (adBitResultData.isAdResultDataEmpty()) {
                        C13951a.m64644a(c13951a, adBitResultData, true);
                        return;
                    }
                    AdTemplate adTemplate = adBitResultData.getAdTemplateList().get(0);
                    int adStyle = c13951a.abn.adScene.getAdStyle();
                    if (adStyle != 10000 && !C13024e.m59025a(adStyle, adTemplate)) {
                        C13951a c13951a3 = c13951a;
                        C15085e c15085e = C15085e.aTi;
                        C13951a.m64643a(c13951a3, c15085e.errorCode, c15085e.msg, true);
                        return;
                    }
                    C13951a.m64644a(c13951a, adBitResultData, true);
                } catch (Exception e) {
                    C13951a c13951a4 = c13951a;
                    C15085e c15085e2 = C15085e.aTd;
                    C13951a.m64643a(c13951a4, c15085e2.errorCode, c15085e2.msg, true);
                    C14994c.printStackTraceOnly(e);
                }
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static boolean m59025a(int i, AdTemplate adTemplate) {
        int i2 = adTemplate.adStyle;
        return i == 23 ? i2 == 13 || i2 == 23 : i == i2;
    }

    /* JADX INFO: renamed from: a */
    private static void m59023a(String str, @NonNull C13951a c13951a) {
        try {
            c13951a.m64645bi("server_bid_two");
            C14479e.m66882c(c13951a.abn.adScene, c13951a.m64647wc());
            JSONObject jSONObject = new JSONObject(str);
            AdBitResultData adBitResultData = new AdBitResultData(c13951a.abn.adScene);
            adBitResultData.parseJson(jSONObject);
            List<String> listM59021a = m59021a(adBitResultData);
            if (listM59021a.isEmpty()) {
                C13951a.m64643a(c13951a, C15085e.aTe.errorCode, TextUtils.isEmpty(adBitResultData.testErrorMsg) ? C15085e.aTe.msg : adBitResultData.testErrorMsg, false);
            } else {
                m59024a(listM59021a, adBitResultData, c13951a);
            }
        } catch (Exception e) {
            C15085e c15085e = C15085e.aTd;
            C13951a.m64643a(c13951a, c15085e.errorCode, c15085e.msg, false);
            C14994c.printStackTraceOnly(e);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m59024a(final List<String> list, final AdBitResultData adBitResultData, final C13951a c13951a) {
        new AbstractC15096l<C13019b, AdBitResultData>() { // from class: com.kwad.components.ad.adbit.e.4
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public AdBitResultData parseData(String str) {
                JSONObject jSONObject = new JSONObject(str);
                AdBitResultData adBitResultData2 = new AdBitResultData(c13951a.abn.adScene);
                adBitResultData2.parseJson(jSONObject);
                return adBitResultData2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
            public C13019b createRequest() {
                return new C13019b(adBitResultData.adxId, list);
            }
        }.request(new AbstractC15099o<C13019b, AdBitResultData>() { // from class: com.kwad.components.ad.adbit.e.5
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onError(@NonNull InterfaceC15086f interfaceC15086f, int i, String str) {
                m59034b(i, str);
            }

            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onSuccess(@NonNull InterfaceC15086f interfaceC15086f, @NonNull BaseResultData baseResultData) {
                m59035c((AdBitResultData) baseResultData);
            }

            /* JADX INFO: renamed from: c */
            private void m59035c(@NonNull AdBitResultData adBitResultData2) {
                adBitResultData2.setAdTemplateList(C13024e.m59022a(adBitResultData, adBitResultData2));
                adBitResultData2.setAdSource("server_bid_two");
                if (adBitResultData2.isAdResultDataEmpty()) {
                    C13951a.m64644a(c13951a, adBitResultData2, false);
                    return;
                }
                AdTemplate adTemplate = adBitResultData2.getAdTemplateList().get(0);
                int i = c13951a.abn.adScene.adStyle;
                if (i != 10000 && !C13024e.m59025a(i, adTemplate)) {
                    C13951a c13951a2 = c13951a;
                    C15085e c15085e = C15085e.aTi;
                    C13951a.m64643a(c13951a2, c15085e.errorCode, c15085e.msg, false);
                    return;
                }
                C13951a.m64644a(c13951a, adBitResultData2, false);
            }

            /* JADX INFO: renamed from: b */
            private void m59034b(int i, String str) {
                C13951a.m64643a(c13951a, i, str, false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static List<AdTemplate> m59022a(AdBitResultData adBitResultData, AdBitResultData adBitResultData2) {
        AdTemplate adTemplateM59019a;
        ArrayList arrayList = new ArrayList();
        for (AdBid adBid : adBitResultData.adBidList) {
            if (adBid != null && adBid.bidEcpm > 0) {
                long j = adBid.creativeId;
                if (j > 0 && (adTemplateM59019a = m59019a(adBitResultData2, j)) != null) {
                    adTemplateM59019a.mBidEcpm = adBid.bidEcpm;
                    arrayList.add(adTemplateM59019a);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static List<String> m59021a(AdBitResultData adBitResultData) {
        ArrayList arrayList = new ArrayList();
        for (AdBid adBid : adBitResultData.adBidList) {
            if (adBid != null && adBid.bidEcpm > 0 && adBid.creativeId > 0) {
                arrayList.add(adBid.materialId);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static List<AdTemplate> m59026b(AdBitResultData adBitResultData) {
        AdTemplate adTemplateM59019a;
        ArrayList arrayList = new ArrayList();
        for (AdBid adBid : adBitResultData.adBidList) {
            if (adBid != null && adBid.bidEcpm > 0) {
                long j = adBid.creativeId;
                if (j > 0 && (adTemplateM59019a = m59019a(adBitResultData, j)) != null) {
                    adTemplateM59019a.mBidEcpm = adBid.bidEcpm;
                    arrayList.add(adTemplateM59019a);
                }
            }
        }
        return arrayList;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static AdTemplate m59019a(AdBitResultData adBitResultData, long j) {
        for (AdTemplate adTemplate : adBitResultData.getAdTemplateList()) {
            if (adTemplate != null && j == C15136e.m69178eY(adTemplate)) {
                return adTemplate;
            }
        }
        return null;
    }
}
