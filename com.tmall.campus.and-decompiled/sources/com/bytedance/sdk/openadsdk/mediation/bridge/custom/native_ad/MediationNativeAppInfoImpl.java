package com.bytedance.sdk.openadsdk.mediation.bridge.custom.native_ad;

import android.util.SparseArray;
import com.byazt.p394gp.AbstractC8036vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.mediation.p831ad.MediationNativeAdAppInfo;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 97, 309, 310, 1446, 1589})
public class MediationNativeAppInfoImpl extends AbstractC8036vf {

    /* JADX INFO: renamed from: a */
    private SparseArray<Object> f52378a = new SparseArray<>();

    /* JADX INFO: renamed from: vf */
    private MediationNativeAdAppInfo f52379vf;

    public MediationNativeAppInfoImpl(MediationNativeAdAppInfo mediationNativeAdAppInfo) {
        this.f52379vf = mediationNativeAdAppInfo;
    }

    public SparseArray<Object> values() {
        MediationNativeAdAppInfo mediationNativeAdAppInfo = this.f52379vf;
        if (mediationNativeAdAppInfo != null) {
            this.f52378a.put(8505, mediationNativeAdAppInfo.getAppName());
            this.f52378a.put(8506, this.f52379vf.getAuthorName());
            this.f52378a.put(8507, Long.valueOf(this.f52379vf.getPackageSizeBytes()));
            this.f52378a.put(8508, this.f52379vf.getPermissionsUrl());
            this.f52378a.put(8509, this.f52379vf.getPermissionsMap());
            this.f52378a.put(8510, this.f52379vf.getPrivacyAgreement());
            this.f52378a.put(8511, this.f52379vf.getVersionName());
            this.f52378a.put(8512, this.f52379vf.getAppInfoExtra());
            this.f52378a.put(8551, this.f52379vf.getFunctionDescUrl());
            this.f52378a.put(8559, this.f52379vf.getRegUrl());
        }
        return this.f52378a;
    }

    @Override // com.byazt.p394gp.AbstractC8036vf
    public <T> T applyFunction(int i, ValueSet valueSet, Class<T> cls) {
        if (i == -99999986) {
            return (T) values();
        }
        return null;
    }

    @Override // com.byazt.p394gp.AbstractC8036vf
    public SparseArray<Object> get() {
        SparseArray<Object> sparseArrayValues = values();
        if (sparseArrayValues != null) {
            return sparseArrayValues;
        }
        return null;
    }
}
