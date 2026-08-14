package com.byazt.p366fi;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.LocationProvider;

/* JADX INFO: renamed from: com.byazt.fi.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 987, 15})
public class C7771t implements LocationProvider {

    /* JADX INFO: renamed from: vf */
    public ValueSet f33247vf;

    /* JADX INFO: renamed from: vf */
    public static SparseArray<Object> m34257vf(LocationProvider locationProvider) {
        if (locationProvider == null) {
            return null;
        }
        C7714t c7714tM33658vf = C7714t.m33658vf();
        c7714tM33658vf.m33662vf(262001, locationProvider.getLatitude());
        c7714tM33658vf.m33662vf(262002, locationProvider.getLongitude());
        return c7714tM33658vf.m33661a().sparseArray();
    }

    public C7771t(ValueSet valueSet) {
        this.f33247vf = valueSet == null ? C7714t.f32900vf : valueSet;
    }

    @Override // com.bytedance.sdk.openadsdk.LocationProvider
    public double getLatitude() {
        return this.f33247vf.doubleValue(262001);
    }

    @Override // com.bytedance.sdk.openadsdk.LocationProvider
    public double getLongitude() {
        return this.f33247vf.doubleValue(262002);
    }
}
