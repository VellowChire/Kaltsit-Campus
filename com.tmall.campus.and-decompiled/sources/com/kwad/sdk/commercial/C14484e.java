package com.kwad.sdk.commercial;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.utils.C15592br;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;
import java.util.Iterator;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C14484e {
    /* JADX INFO: renamed from: dt */
    public static int m66913dt(int i) {
        if (i == -1) {
            return 100010;
        }
        if (i == -2) {
            return 100011;
        }
        return i;
    }

    /* JADX INFO: renamed from: bA */
    public static BusinessType m66910bA(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return BusinessType.OTHER;
        }
        return m66912ds(C15136e.m69162eI(adTemplate));
    }

    /* JADX INFO: renamed from: ds */
    public static BusinessType m66912ds(int i) {
        if (i == 3) {
            return BusinessType.AD_FULLSCREEN;
        }
        if (i == 2) {
            return BusinessType.AD_REWARD;
        }
        if (i == 4) {
            return BusinessType.AD_SPLASH;
        }
        if (i == 13 || i == 23) {
            return BusinessType.AD_INTERSTITIAL;
        }
        if (i == 1) {
            return BusinessType.AD_FEED;
        }
        if (i == 10000) {
            return BusinessType.AD_NATIVE;
        }
        return BusinessType.OTHER;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
    @Nullable
    /* JADX INFO: renamed from: bB */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AdMatrixInfo.MatrixTemplate m66911bB(AdTemplate adTemplate) {
        String strM66914g;
        AdMatrixInfo.MatrixTemplate matrixTemplateM69139t = null;
        if (adTemplate.mAdScene == null) {
            return null;
        }
        AdMatrixInfo.AdDataV2 adDataV2 = C15133b.m68991cO(adTemplate).adDataV2;
        int iM69162eI = C15136e.m69162eI(adTemplate);
        if (iM69162eI == 13) {
            strM66914g = adDataV2.interstitialCardInfo.templateId;
        } else if (iM69162eI == 23) {
            int iM69186fg = C15136e.m69186fg(adTemplate);
            if (iM69186fg == 1) {
                strM66914g = m66914g(adTemplate, true);
            } else if (iM69186fg == 2) {
                strM66914g = adDataV2.interstitialCardInfo.templateId;
            }
        } else if (iM69162eI != 10000) {
            switch (iM69162eI) {
                case 1:
                    strM66914g = adDataV2.feedTKCardInfo.templateId;
                    break;
                case 2:
                    strM66914g = m66914g(adTemplate, false);
                    break;
                case 3:
                    strM66914g = m66914g(adTemplate, true);
                    break;
                case 4:
                    if (adTemplate.isEndCardPage) {
                        strM66914g = adDataV2.splashEndCardTKInfo.templateId;
                    } else {
                        strM66914g = adDataV2.splashPlayCardTKInfo.templateId;
                    }
                    break;
                case 5:
                    strM66914g = adDataV2.bannerTKInfo.templateId;
                    break;
                case 6:
                    strM66914g = adDataV2.drawTKCardInfo.templateId;
                    break;
                default:
                    strM66914g = "";
                    break;
            }
        } else {
            strM66914g = adDataV2.nativeTKCardInfo.templateId;
        }
        if (TextUtils.isEmpty(strM66914g)) {
            return null;
        }
        Iterator<AdMatrixInfo.MatrixTemplate> it = C15133b.m68992cP(adTemplate).iterator();
        while (true) {
            if (it.hasNext()) {
                AdMatrixInfo.MatrixTemplate next = it.next();
                if (C15592br.isEquals(strM66914g, next.templateId)) {
                    matrixTemplateM69139t = next;
                }
            }
        }
        if (matrixTemplateM69139t == null) {
            matrixTemplateM69139t = C15133b.m69139t(adTemplate, strM66914g);
        }
        if (matrixTemplateM69139t != null) {
            matrixTemplateM69139t.publishType = ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70165cR(m66909a(matrixTemplateM69139t));
        }
        return matrixTemplateM69139t;
    }

    /* JADX INFO: renamed from: g */
    private static String m66914g(AdTemplate adTemplate, boolean z) {
        AdMatrixInfo.AdDataV2 adDataV2 = C15133b.m68991cO(adTemplate).adDataV2;
        boolean z2 = 1 == C15132a.m68881bk(C15136e.m69168eO(adTemplate)) && !TextUtils.isEmpty(C15132a.m68775M(C15136e.m69168eO(adTemplate)));
        boolean zM68880bj = C15132a.m68880bj(C15136e.m69168eO(adTemplate));
        boolean zM68925cY = C15132a.m68925cY(C15136e.m69168eO(adTemplate));
        if (z) {
            if (z2) {
                return adDataV2.fullScreenInfo.templateId;
            }
            if (zM68925cY) {
                return adDataV2.videoLiveTKInfo.templateId;
            }
            if (zM68880bj) {
                return adDataV2.videoImageTKInfo.templateId;
            }
        } else {
            if (z2) {
                return adDataV2.neoTKInfo.templateId;
            }
            if (zM68925cY) {
                return adDataV2.videoLiveTKInfo.templateId;
            }
            if (zM68880bj) {
                return adDataV2.videoImageTKInfo.templateId;
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    private static String m66909a(@NonNull AdMatrixInfo.MatrixTemplate matrixTemplate) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(matrixTemplate.templateId);
        stringBuffer.append("#");
        stringBuffer.append(matrixTemplate.templateVersionCode);
        return stringBuffer.toString();
    }
}
