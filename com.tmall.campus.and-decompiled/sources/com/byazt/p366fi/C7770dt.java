package com.byazt.p366fi;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p344ef.C7625a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTCustomController;
import java.util.Map;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.fi.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 987, 71})
public class C7770dt {
    /* JADX INFO: renamed from: vf */
    public static final SparseArray<Object> m34241vf(final TTCustomController tTCustomController) {
        C7714t c7714tM33658vf = C7714t.m33658vf();
        c7714tM33658vf.m33666vf(262101, new Supplier<Boolean>() { // from class: com.byazt.fi.dt.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = tTCustomController;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.isCanUseLocation());
            }
        });
        c7714tM33658vf.m33666vf(262102, new Supplier<SparseArray<Object>>() { // from class: com.byazt.fi.dt.8
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public SparseArray<Object> get() {
                TTCustomController tTCustomController2 = tTCustomController;
                return C7771t.m34257vf(tTCustomController2 == null ? null : tTCustomController2.getTTLocation());
            }
        });
        c7714tM33658vf.m33666vf(262103, new Supplier<Boolean>() { // from class: com.byazt.fi.dt.9
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = tTCustomController;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.alist());
            }
        });
        c7714tM33658vf.m33666vf(262104, new Supplier<Boolean>() { // from class: com.byazt.fi.dt.10
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = tTCustomController;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.isCanUsePhoneState());
            }
        });
        c7714tM33658vf.m33666vf(262105, new Supplier<String>() { // from class: com.byazt.fi.dt.11
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                TTCustomController tTCustomController2 = tTCustomController;
                if (tTCustomController2 == null) {
                    return null;
                }
                return tTCustomController2.getDevImei();
            }
        });
        c7714tM33658vf.m33666vf(262106, new Supplier<Boolean>() { // from class: com.byazt.fi.dt.12
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = tTCustomController;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.isCanUseWifiState());
            }
        });
        c7714tM33658vf.m33666vf(262107, new Supplier<String>() { // from class: com.byazt.fi.dt.13
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                TTCustomController tTCustomController2 = tTCustomController;
                if (tTCustomController2 == null) {
                    return null;
                }
                return tTCustomController2.getMacAddress();
            }
        });
        c7714tM33658vf.m33666vf(262108, new Supplier<Boolean>() { // from class: com.byazt.fi.dt.14
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = tTCustomController;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.isCanUseWriteExternal());
            }
        });
        c7714tM33658vf.m33666vf(262109, new Supplier<String>() { // from class: com.byazt.fi.dt.15
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                TTCustomController tTCustomController2 = tTCustomController;
                if (tTCustomController2 == null) {
                    return null;
                }
                return tTCustomController2.getDevOaid();
            }
        });
        c7714tM33658vf.m33666vf(262110, new Supplier<Boolean>() { // from class: com.byazt.fi.dt.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = tTCustomController;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.isCanUseAndroidId());
            }
        });
        c7714tM33658vf.m33666vf(262113, (tTCustomController == null || tTCustomController.getMediationPrivacyConfig() == null) ? null : C7625a.m33010vf(tTCustomController.getMediationPrivacyConfig()));
        c7714tM33658vf.m33666vf(262112, new Supplier<String>() { // from class: com.byazt.fi.dt.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                TTCustomController tTCustomController2 = tTCustomController;
                if (tTCustomController2 == null) {
                    return null;
                }
                return tTCustomController2.getAndroidId();
            }
        });
        c7714tM33658vf.m33666vf(262111, new Supplier<Boolean>() { // from class: com.byazt.fi.dt.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = tTCustomController;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.isCanUsePermissionRecordAudio());
            }
        });
        c7714tM33658vf.m33666vf(262119, new Supplier<Map>() { // from class: com.byazt.fi.dt.5
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Map get() {
                TTCustomController tTCustomController2 = tTCustomController;
                if (tTCustomController2 == null) {
                    return null;
                }
                return tTCustomController2.userPrivacyConfig();
            }
        });
        c7714tM33658vf.m33666vf(262120, new Supplier<Boolean>() { // from class: com.byazt.fi.dt.6
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = tTCustomController;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.isCanUseMessage());
            }
        });
        c7714tM33658vf.m33666vf(262121, new Supplier<Boolean>() { // from class: com.byazt.fi.dt.7
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(tTCustomController == null);
            }
        });
        return c7714tM33658vf.m33661a().sparseArray();
    }
}
