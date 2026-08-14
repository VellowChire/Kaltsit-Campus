package com.byazt.p816zm;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.p831ad.MediationNativeAdAppInfo;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.zm.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1135, 15})
public class C11099t extends MediationNativeAdAppInfo {

    /* JADX INFO: renamed from: vf */
    private final Function<SparseArray<Object>, Object> f50878vf;

    public C11099t(Function<SparseArray<Object>, Object> function) {
        this.f50878vf = function == null ? C7714t.f32899t : function;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.MediationNativeAdAppInfo
    public String getAppName() {
        SparseArray<Object> sparseArray = new SparseArray<>(1);
        sparseArray.put(-99999987, 271035);
        sparseArray.put(-99999985, String.class);
        return (String) this.f50878vf.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.MediationNativeAdAppInfo
    public String getAuthorName() {
        SparseArray<Object> sparseArray = new SparseArray<>(1);
        sparseArray.put(-99999987, 271036);
        sparseArray.put(-99999985, String.class);
        return (String) this.f50878vf.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.MediationNativeAdAppInfo
    public long getPackageSizeBytes() {
        SparseArray<Object> sparseArray = new SparseArray<>(1);
        sparseArray.put(-99999987, 271037);
        sparseArray.put(-99999985, Long.TYPE);
        return ((Long) this.f50878vf.apply(sparseArray)).longValue();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.MediationNativeAdAppInfo
    public String getPermissionsUrl() {
        SparseArray<Object> sparseArray = new SparseArray<>(1);
        sparseArray.put(-99999987, 271038);
        sparseArray.put(-99999985, String.class);
        return (String) this.f50878vf.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.MediationNativeAdAppInfo
    public Map<String, String> getPermissionsMap() {
        SparseArray<Object> sparseArray = new SparseArray<>(1);
        sparseArray.put(-99999987, 271039);
        sparseArray.put(-99999985, Map.class);
        return (Map) this.f50878vf.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.MediationNativeAdAppInfo
    public String getPrivacyAgreement() {
        SparseArray<Object> sparseArray = new SparseArray<>(1);
        sparseArray.put(-99999987, 271040);
        sparseArray.put(-99999985, String.class);
        return (String) this.f50878vf.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.MediationNativeAdAppInfo
    public String getVersionName() {
        SparseArray<Object> sparseArray = new SparseArray<>(1);
        sparseArray.put(-99999987, 271041);
        sparseArray.put(-99999985, String.class);
        return (String) this.f50878vf.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.MediationNativeAdAppInfo
    public String getFunctionDescUrl() {
        SparseArray<Object> sparseArray = new SparseArray<>(1);
        sparseArray.put(-99999987, 271047);
        sparseArray.put(-99999985, String.class);
        return (String) this.f50878vf.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.MediationNativeAdAppInfo
    public String getRegUrl() {
        SparseArray<Object> sparseArray = new SparseArray<>(1);
        sparseArray.put(-99999987, 271051);
        sparseArray.put(-99999985, String.class);
        return (String) this.f50878vf.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.MediationNativeAdAppInfo
    public Map<String, Object> getAppInfoExtra() {
        SparseArray<Object> sparseArray = new SparseArray<>(1);
        sparseArray.put(-99999987, 271042);
        sparseArray.put(-99999985, Map.class);
        return (Map) this.f50878vf.apply(sparseArray);
    }
}
