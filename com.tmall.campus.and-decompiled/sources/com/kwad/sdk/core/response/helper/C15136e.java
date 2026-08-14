package com.kwad.sdk.core.response.helper;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.api.model.KsLiveInfo;
import com.kwad.sdk.api.model.liveModel.KsCouponInfo;
import com.kwad.sdk.api.model.liveModel.KsLiveBaseInfo;
import com.kwad.sdk.api.model.liveModel.KsLiveShopInfo;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.AdVideoPreCacheConfig;
import com.kwad.sdk.core.response.model.CouponInfo;
import com.kwad.sdk.core.response.model.LiveInfo;
import com.kwad.sdk.core.response.model.PhotoInfo;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.core.response.helper.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C15136e {
    @Nullable
    /* JADX INFO: renamed from: Ny */
    private static InterfaceC15138g m69155Ny() {
        InterfaceC15528f interfaceC15528f = (InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class);
        if (interfaceC15528f != null) {
            return interfaceC15528f.mo70108Ai();
        }
        return null;
    }

    /* JADX INFO: renamed from: eG */
    public static boolean m69160eG(@NonNull AdTemplate adTemplate) {
        return (adTemplate.realShowType != 2 || adTemplate.adInfoList.isEmpty() || adTemplate.adInfoList.get(0) == null) ? false : true;
    }

    /* JADX INFO: renamed from: eH */
    public static long m69161eH(@NonNull AdTemplate adTemplate) {
        return adTemplate.posId;
    }

    /* JADX INFO: renamed from: eI */
    public static int m69162eI(@NonNull AdTemplate adTemplate) {
        return adTemplate.adStyle;
    }

    @Deprecated
    /* JADX INFO: renamed from: eJ */
    public static int m69163eJ(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return 0;
        }
        SceneImpl sceneImpl = adTemplate.mAdScene;
        return (sceneImpl == null || sceneImpl.adStyle == 0) ? m69162eI(adTemplate) : sceneImpl.getAdStyle();
    }

    /* JADX INFO: renamed from: eK */
    public static int m69164eK(@NonNull AdTemplate adTemplate) {
        return adTemplate.contentType;
    }

    /* JADX INFO: renamed from: eL */
    public static long m69165eL(@NonNull AdTemplate adTemplate) {
        return adTemplate.llsid;
    }

    /* JADX INFO: renamed from: eM */
    public static String m69166eM(@NonNull AdTemplate adTemplate) {
        return adTemplate.extra;
    }

    /* JADX INFO: renamed from: eN */
    public static String m69167eN(@NonNull AdTemplate adTemplate) {
        return adTemplate.impAdExtra;
    }

    @NonNull
    /* JADX INFO: renamed from: eO */
    public static AdInfo m69168eO(@NonNull AdTemplate adTemplate) {
        AdInfo adInfo = adTemplate.adInfoList.size() > 0 ? adTemplate.adInfoList.get(0) : null;
        if (adInfo != null) {
            return adInfo;
        }
        C14994c.m68249e("AdTemplateHelper", "adInfo in null");
        return new AdInfo();
    }

    @NonNull
    /* JADX INFO: renamed from: eP */
    public static PhotoInfo m69169eP(@NonNull AdTemplate adTemplate) {
        return adTemplate.photoInfo;
    }

    /* JADX INFO: renamed from: eQ */
    public static String m69170eQ(@NonNull AdTemplate adTemplate) {
        if (m69160eG(adTemplate)) {
            return C15132a.m68775M(m69168eO(adTemplate));
        }
        return C15139h.m69205a(m69169eP(adTemplate));
    }

    /* JADX INFO: renamed from: eR */
    public static String m69171eR(@NonNull AdTemplate adTemplate) {
        return m69168eO(adTemplate).adConversionInfo.appDownloadUrl;
    }

    /* JADX INFO: renamed from: eS */
    public static String m69172eS(@NonNull AdTemplate adTemplate) {
        InterfaceC15138g interfaceC15138gM69155Ny = m69155Ny();
        String strM69201ND = interfaceC15138gM69155Ny == null ? "" : interfaceC15138gM69155Ny.m69201ND();
        return TextUtils.isEmpty(strM69201ND) ? strM69201ND : C15132a.m68818ab(m69168eO(adTemplate));
    }

    /* JADX INFO: renamed from: eT */
    public static String m69173eT(@NonNull AdTemplate adTemplate) {
        if (m69160eG(adTemplate)) {
            return C15132a.m68948cv(m69168eO(adTemplate));
        }
        InterfaceC15138g interfaceC15138gM69155Ny = m69155Ny();
        return interfaceC15138gM69155Ny == null ? "" : interfaceC15138gM69155Ny.m69202NE();
    }

    /* JADX INFO: renamed from: eU */
    public static long m69174eU(@NonNull AdTemplate adTemplate) {
        if (m69160eG(adTemplate)) {
            return C15132a.m68821ae(m69168eO(adTemplate));
        }
        InterfaceC15138g interfaceC15138gM69155Ny = m69155Ny();
        return interfaceC15138gM69155Ny == null ? adTemplate.hashCode() : interfaceC15138gM69155Ny.m69203NF();
    }

    /* JADX INFO: renamed from: eV */
    public static int m69175eV(@NonNull AdTemplate adTemplate) {
        InterfaceC15138g interfaceC15138gM69155Ny = m69155Ny();
        if (interfaceC15138gM69155Ny == null) {
            return 0;
        }
        return interfaceC15138gM69155Ny.m69204NG();
    }

    /* JADX INFO: renamed from: n */
    public static boolean m69193n(AdTemplate adTemplate, boolean z) {
        if (adTemplate == null) {
            return false;
        }
        AdInfo adInfoM69168eO = m69168eO(adTemplate);
        return C15132a.m68802aL(adInfoM69168eO) && !C15132a.m68965de(adInfoM69168eO) && !z && m69176eW(adTemplate) == 2;
    }

    /* JADX INFO: renamed from: S */
    public static boolean m69156S(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return false;
        }
        AdInfo adInfoM69168eO = m69168eO(adTemplate);
        return (C15132a.m68802aL(adInfoM69168eO) || C15132a.m68965de(adInfoM69168eO) || m69176eW(adTemplate) != 3) ? false : true;
    }

    /* JADX INFO: renamed from: eW */
    public static int m69176eW(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return -1;
        }
        return m69168eO(adTemplate).adBaseInfo.taskType;
    }

    /* JADX INFO: renamed from: eX */
    public static String m69177eX(@NonNull AdTemplate adTemplate) {
        if (m69160eG(adTemplate)) {
            return C15132a.m68916cP(m69168eO(adTemplate));
        }
        return C15139h.m69208c(m69169eP(adTemplate));
    }

    /* JADX INFO: renamed from: eY */
    public static long m69178eY(@Nullable AdTemplate adTemplate) {
        if (adTemplate == null) {
            return 0L;
        }
        return m69168eO(adTemplate).adBaseInfo.creativeId;
    }

    /* JADX INFO: renamed from: eZ */
    public static boolean m69179eZ(AdTemplate adTemplate) {
        return m69168eO(adTemplate).adConversionInfo.blockCallbackIfSpam && adTemplate.mCheatingFlow;
    }

    /* JADX INFO: renamed from: fa */
    public static boolean m69180fa(@NonNull AdTemplate adTemplate) {
        int iM69194o = m69194o(adTemplate, true);
        return iM69194o == 1 || iM69194o == 2;
    }

    /* JADX INFO: renamed from: fb */
    public static boolean m69181fb(@NonNull AdTemplate adTemplate) {
        int iM69194o = m69194o(adTemplate, false);
        return iM69194o == 1 || iM69194o == 2;
    }

    /* JADX INFO: renamed from: o */
    public static int m69194o(@NonNull AdTemplate adTemplate, boolean z) {
        int i;
        AdInfo adInfoM69168eO = m69168eO(adTemplate);
        if (!m69188fi(adTemplate)) {
            return adInfoM69168eO.adBaseInfo.mABParams.playableStyle;
        }
        if (z) {
            i = adInfoM69168eO.adMatrixInfo.adDataV2.actionBarInfo.cardType;
        } else {
            i = adInfoM69168eO.adMatrixInfo.adDataV2.endCardInfo.cardType;
        }
        if (i == 5) {
            return 1;
        }
        return i == 6 ? 2 : -1;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static AdTemplate m69157a(List<AdTemplate> list, long j, int i) {
        if (j >= 0 && list != null) {
            for (AdTemplate adTemplate : list) {
                if (m69158b(adTemplate, j, i)) {
                    return adTemplate;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m69159b(List<AdTemplate> list, long j, int i) {
        AdTemplate adTemplateM69157a = m69157a(list, j, i);
        if (adTemplateM69157a == null) {
            return false;
        }
        long jM69178eY = m69178eY(adTemplateM69157a);
        int iM69162eI = m69162eI(adTemplateM69157a);
        if (i > 0) {
            if (jM69178eY != j || iM69162eI != i) {
                return false;
            }
        } else if (jM69178eY != j) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m69158b(AdTemplate adTemplate, long j, int i) {
        long jM69178eY = m69178eY(adTemplate);
        int iM69162eI = m69162eI(adTemplate);
        if (i > 0) {
            if (jM69178eY != j || iM69162eI != i) {
                return false;
            }
        } else if (jM69178eY != j) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: fc */
    public static int m69182fc(@NonNull AdTemplate adTemplate) {
        return m69168eO(adTemplate).adBaseInfo.ecpm;
    }

    /* JADX INFO: renamed from: fd */
    public static boolean m69183fd(@NonNull AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = m69168eO(adTemplate);
        return adInfoM69168eO.adStyleConfInfo.adPushDownloadJumpType == 0 && m69162eI(adTemplate) == 17 && C15132a.m68802aL(adInfoM69168eO);
    }

    /* JADX INFO: renamed from: fe */
    public static int m69184fe(@NonNull AdTemplate adTemplate) {
        AdVideoPreCacheConfig adVideoPreCacheConfig = adTemplate.adVideoPreCacheConfig;
        if (adVideoPreCacheConfig == null) {
            InterfaceC15530h interfaceC15530h = (InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class);
            if (interfaceC15530h != null) {
                return interfaceC15530h.mo70148Ga();
            }
            return 800;
        }
        return adVideoPreCacheConfig.adVideoPreCacheSize;
    }

    /* JADX INFO: renamed from: ff */
    public static KsLiveInfo m69185ff(AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = m69168eO(adTemplate);
        if (adInfoM69168eO.adBaseInfo.roiType == 0) {
            return null;
        }
        KsLiveInfo ksLiveInfo = new KsLiveInfo();
        ksLiveInfo.setRoiType(adInfoM69168eO.adBaseInfo.roiType);
        KsLiveBaseInfo ksLiveBaseInfo = ksLiveInfo.getKsLiveBaseInfo();
        String str = adInfoM69168eO.advertiserInfo.userName;
        if (str != null) {
            ksLiveBaseInfo.setUserName(str);
        }
        String str2 = adInfoM69168eO.advertiserInfo.portraitUrl;
        if (str2 != null) {
            ksLiveBaseInfo.setPortraitUrl(str2);
        }
        long j = adInfoM69168eO.adBaseInfo.liveDisplayWatchingCount;
        if (j > 0) {
            ksLiveBaseInfo.setLiveDisplayWatchingCount(j);
        }
        KsLiveShopInfo ksLiveShopInfo = new KsLiveShopInfo();
        AdProductInfo adProductInfo = adInfoM69168eO.adProductInfo;
        ksLiveShopInfo.setIcon(adProductInfo.icon);
        ksLiveShopInfo.setName(adProductInfo.name);
        ksLiveShopInfo.setPrice(adProductInfo.price);
        ksLiveShopInfo.setOriginPrice(adProductInfo.originPrice);
        ksLiveShopInfo.setVolume(adProductInfo.volume);
        List<CouponInfo> list = adProductInfo.couponList;
        if (list != null && list.size() > 0) {
            ksLiveShopInfo.setHaveCoupon(true);
        }
        ksLiveInfo.getKsLiveShopInfo().add(ksLiveShopInfo);
        KsCouponInfo ksCouponInfo = new KsCouponInfo();
        CouponInfo firstCouponList = adProductInfo.getFirstCouponList();
        if (firstCouponList != null) {
            ksCouponInfo.setDisplayBase(firstCouponList.displayBase);
            ksCouponInfo.setDisplayType(firstCouponList.displayType);
            ksCouponInfo.setDisplayValue(firstCouponList.displayValue);
            ksCouponInfo.setEndFetchTime(firstCouponList.endFetchTime);
            ksCouponInfo.setStartFetchTime(firstCouponList.startFetchTime);
            ksLiveInfo.getKsCouponInfo().add(ksCouponInfo);
        }
        return ksLiveInfo;
    }

    /* JADX INFO: renamed from: fg */
    public static int m69186fg(@NonNull AdTemplate adTemplate) {
        return m69168eO(adTemplate).adBaseInfo.adRolloutSize;
    }

    /* JADX INFO: renamed from: fh */
    public static boolean m69187fh(@NonNull AdTemplate adTemplate) {
        int iM69162eI = m69162eI(adTemplate);
        if (iM69162eI == 13) {
            return true;
        }
        return iM69162eI == 23 && m69186fg(adTemplate) == 2;
    }

    /* JADX INFO: renamed from: fi */
    public static boolean m69188fi(@NonNull AdTemplate adTemplate) {
        int iM69162eI = m69162eI(adTemplate);
        if (iM69162eI == 3) {
            return true;
        }
        return iM69162eI == 23 && m69186fg(adTemplate) == 1;
    }

    /* JADX INFO: renamed from: fj */
    public static int m69189fj(@NonNull AdTemplate adTemplate) {
        return adTemplate.type;
    }

    /* JADX INFO: renamed from: fk */
    public static int m69190fk(@NonNull AdTemplate adTemplate) {
        return adTemplate.defaultType;
    }

    /* JADX INFO: renamed from: fl */
    public static long m69191fl(@NonNull AdTemplate adTemplate) {
        return m69168eO(adTemplate).adProductInfo.itemId;
    }

    /* JADX INFO: renamed from: fm */
    public static boolean m69192fm(AdTemplate adTemplate) {
        LiveInfo liveInfo;
        return (adTemplate == null || (liveInfo = adTemplate.liveInfo) == null || liveInfo.playInfo == null) ? false : true;
    }
}
