package com.byazt.p344ef;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.init.IMediationPrivacyConfig;
import java.util.List;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.ef.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 748, 63})
public class C7625a {
    /* JADX INFO: renamed from: vf */
    public static final SparseArray<Object> m33010vf(final IMediationPrivacyConfig iMediationPrivacyConfig) {
        C7714t c7714tM33658vf = C7714t.m33658vf();
        if (iMediationPrivacyConfig == null) {
            return null;
        }
        c7714tM33658vf.m33666vf(262114, new Supplier<List<String>>() { // from class: com.byazt.ef.a.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public List<String> get() {
                return iMediationPrivacyConfig.getCustomAppList();
            }
        });
        c7714tM33658vf.m33666vf(262115, new Supplier<List<String>>() { // from class: com.byazt.ef.a.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public List<String> get() {
                return iMediationPrivacyConfig.getCustomDevImeis();
            }
        });
        c7714tM33658vf.m33666vf(262116, new Supplier<Boolean>() { // from class: com.byazt.ef.a.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(iMediationPrivacyConfig.isCanUseOaid());
            }
        });
        c7714tM33658vf.m33666vf(262117, new Supplier<Boolean>() { // from class: com.byazt.ef.a.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(iMediationPrivacyConfig.isLimitPersonalAds());
            }
        });
        c7714tM33658vf.m33666vf(262118, new Supplier<Boolean>() { // from class: com.byazt.ef.a.5
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(iMediationPrivacyConfig.isProgrammaticRecommend());
            }
        });
        return c7714tM33658vf.m33661a().sparseArray();
    }
}
