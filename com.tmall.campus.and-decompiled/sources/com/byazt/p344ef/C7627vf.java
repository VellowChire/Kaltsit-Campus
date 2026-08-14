package com.byazt.p344ef;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig;
import java.util.Map;
import java.util.function.Supplier;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ef.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 748, 16})
public class C7627vf {
    /* JADX INFO: renamed from: vf */
    public static final SparseArray<Object> m33017vf(final IMediationConfig iMediationConfig) {
        C7714t c7714tM33658vf = C7714t.m33658vf();
        if (iMediationConfig == null) {
            return null;
        }
        c7714tM33658vf.m33666vf(264101, new Supplier<String>() { // from class: com.byazt.ef.vf.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return iMediationConfig.getPublisherDid();
            }
        });
        c7714tM33658vf.m33666vf(264102, new Supplier<Boolean>() { // from class: com.byazt.ef.vf.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(iMediationConfig.isOpenAdnTest());
            }
        });
        c7714tM33658vf.m33666vf(264103, iMediationConfig.getMediationConfigUserInfoForSegment() != null ? C7626t.m33016vf(iMediationConfig.getMediationConfigUserInfoForSegment()) : null);
        c7714tM33658vf.m33666vf(264104, new Supplier<Map<String, Object>>() { // from class: com.byazt.ef.vf.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> get() {
                return iMediationConfig.getLocalExtra();
            }
        });
        c7714tM33658vf.m33666vf(264105, new Supplier<Boolean>() { // from class: com.byazt.ef.vf.5
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(iMediationConfig.getHttps());
            }
        });
        c7714tM33658vf.m33666vf(264106, new Supplier<JSONObject>() { // from class: com.byazt.ef.vf.6
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public JSONObject get() {
                return iMediationConfig.getCustomLocalConfig();
            }
        });
        c7714tM33658vf.m33666vf(264107, new Supplier<String>() { // from class: com.byazt.ef.vf.7
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return iMediationConfig.getOpensdkVer();
            }
        });
        c7714tM33658vf.m33666vf(264108, new Supplier<Boolean>() { // from class: com.byazt.ef.vf.8
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(iMediationConfig.isWxInstalled());
            }
        });
        c7714tM33658vf.m33666vf(264109, new Supplier<Boolean>() { // from class: com.byazt.ef.vf.9
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(iMediationConfig.isSupportH265());
            }
        });
        c7714tM33658vf.m33666vf(264110, new Supplier<Boolean>() { // from class: com.byazt.ef.vf.10
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(iMediationConfig.isSupportSplashZoomout());
            }
        });
        c7714tM33658vf.m33666vf(264111, new Supplier<String>() { // from class: com.byazt.ef.vf.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return iMediationConfig.wxAppId();
            }
        });
        return c7714tM33658vf.m33661a().sparseArray();
    }
}
