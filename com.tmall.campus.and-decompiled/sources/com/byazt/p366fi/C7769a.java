package com.byazt.p366fi;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p652sh.C9925lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p715vc.C10315vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdLoadType;
import com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationAdSlot;
import com.taobao.android.dinamicx.DXError;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.fi.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 987, 63})
public class C7769a {
    /* JADX INFO: renamed from: vf */
    public static final SparseArray<Object> m34233vf(final AdSlot adSlot) {
        if (adSlot == null) {
            return new SparseArray<>();
        }
        C7714t c7714tM33658vf = C7714t.m33658vf();
        c7714tM33658vf.m33667vf(DXError.DX_LOW_MEMORY_MONITOR, adSlot.getAdId());
        c7714tM33658vf.m33667vf(260002, adSlot.getCreativeId());
        c7714tM33658vf.m33667vf(260003, adSlot.getExt());
        c7714tM33658vf.m33667vf(260004, adSlot.getCodeId());
        c7714tM33658vf.m33668vf(260005, adSlot.isAutoPlay());
        c7714tM33658vf.m33664vf(260006, adSlot.getImgAcceptedWidth());
        c7714tM33658vf.m33664vf(260007, adSlot.getImgAcceptedHeight());
        c7714tM33658vf.m33663vf(260008, adSlot.getExpressViewAcceptedWidth());
        c7714tM33658vf.m33663vf(260009, adSlot.getExpressViewAcceptedHeight());
        c7714tM33658vf.m33668vf(260010, adSlot.isSupportDeepLink());
        c7714tM33658vf.m33668vf(260011, adSlot.isSupportRenderConrol());
        c7714tM33658vf.m33664vf(2600012, adSlot.getAdCount());
        c7714tM33658vf.m33667vf(260013, adSlot.getMediaExtra());
        c7714tM33658vf.m33667vf(260014, adSlot.getUserID());
        c7714tM33658vf.m33664vf(260015, adSlot.getOrientation());
        c7714tM33658vf.m33664vf(260016, adSlot.getNativeAdType());
        c7714tM33658vf.m33666vf(260017, adSlot.getExternalABVid());
        c7714tM33658vf.m33664vf(260018, adSlot.getAdloadSeq());
        c7714tM33658vf.m33667vf(260019, adSlot.getPrimeRit());
        c7714tM33658vf.m33664vf(260020, adSlot.getAdType());
        c7714tM33658vf.m33667vf(260021, adSlot.getBidAdm());
        c7714tM33658vf.m33667vf(260022, adSlot.getUserData());
        c7714tM33658vf.m33666vf(260023, m34236vf(adSlot.getAdLoadType()));
        c7714tM33658vf.m33666vf(260024, new Supplier<String>() { // from class: com.byazt.fi.a.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return adSlot.getRewardName();
            }
        });
        c7714tM33658vf.m33666vf(260025, new Supplier<Integer>() { // from class: com.byazt.fi.a.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(adSlot.getRewardAmount());
            }
        });
        c7714tM33658vf.m33666vf(260026, new Supplier<Boolean>() { // from class: com.byazt.fi.a.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(adSlot.isSupportIconStyle());
            }
        });
        if (adSlot.getMediationAdSlot() != null) {
            c7714tM33658vf.m33666vf(8260028, new C10315vf(adSlot.getMediationAdSlot()));
        }
        return c7714tM33658vf.m33661a().sparseArray();
    }

    /* JADX INFO: renamed from: vf */
    public static AdSlot m34234vf(SparseArray<Object> sparseArray) {
        AdSlot.Builder builder = new AdSlot.Builder();
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        if (valueSetM33661a != null) {
            builder.setAdId(valueSetM33661a.stringValue(DXError.DX_LOW_MEMORY_MONITOR)).setCreativeId(valueSetM33661a.stringValue(260002)).setExt(valueSetM33661a.stringValue(260003)).setCodeId(valueSetM33661a.stringValue(260004)).setIsAutoPlay(valueSetM33661a.booleanValue(260005)).setImageAcceptedSize(valueSetM33661a.intValue(260006), valueSetM33661a.intValue(260007)).setExpressViewAcceptedSize(valueSetM33661a.floatValue(260008), valueSetM33661a.floatValue(260009)).setSupportDeepLink(valueSetM33661a.booleanValue(260010)).setAdCount(valueSetM33661a.intValue(2600012)).setMediaExtra(valueSetM33661a.stringValue(260013)).setUserID(valueSetM33661a.stringValue(260014)).setExternalABVid((int[]) valueSetM33661a.objectValue(260017, int[].class)).setAdloadSeq(valueSetM33661a.intValue(260018)).setPrimeRit(valueSetM33661a.stringValue(260019)).setAdType(valueSetM33661a.intValue(260020)).withBid(valueSetM33661a.stringValue(260021)).setUserData(valueSetM33661a.stringValue(260022)).setAdLoadType(m34235vf(valueSetM33661a.intValue(260023))).setMediationAdSlot(new vf(C9925lg.m47917vf(valueSetM33661a.objectValue(8260028, Object.class))).m34240vf()).setOrientation(valueSetM33661a.intValue(260015)).setRewardName((String) valueSetM33661a.objectValue(260024, String.class)).setRewardAmount(valueSetM33661a.intValue(260025));
            if (valueSetM33661a.booleanValue(260011)) {
                builder.supportRenderControl();
            }
        }
        return builder.build();
    }

    /* JADX INFO: renamed from: vf */
    private static Integer m34236vf(TTAdLoadType tTAdLoadType) {
        if (tTAdLoadType == null) {
            return null;
        }
        if (tTAdLoadType == TTAdLoadType.UNKNOWN) {
            return -1;
        }
        if (tTAdLoadType == TTAdLoadType.LOAD) {
            return 3;
        }
        return tTAdLoadType == TTAdLoadType.PRELOAD ? 1 : null;
    }

    /* JADX INFO: renamed from: vf */
    private static TTAdLoadType m34235vf(int i) {
        if (i == 3) {
            return TTAdLoadType.LOAD;
        }
        if (i == 1) {
            return TTAdLoadType.PRELOAD;
        }
        return TTAdLoadType.UNKNOWN;
    }

    /* JADX INFO: renamed from: com.byazt.fi.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 987, 108})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public Function<SparseArray<Object>, Object> f33231vf;

        public vf(Function<SparseArray<Object>, Object> function) {
            this.f33231vf = function;
        }

        /* JADX INFO: renamed from: vf */
        public IMediationAdSlot m34240vf() {
            SparseArray<Object> sparseArray = new SparseArray<>();
            sparseArray.put(-99999987, 8260031);
            Object objApply = this.f33231vf.apply(sparseArray);
            if (objApply instanceof IMediationAdSlot) {
                return (IMediationAdSlot) objApply;
            }
            return null;
        }
    }
}
