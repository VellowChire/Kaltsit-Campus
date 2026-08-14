package com.huawei.updatesdk.p874b.p879c;

import com.huawei.hms.common.PackageConstants;
import com.huawei.updatesdk.p860a.p861a.p866d.p867h.C12806c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.c.d */
/* JADX INFO: loaded from: classes5.dex */
public class C12831d extends AbstractC12830c {
    @Override // com.huawei.updatesdk.p874b.p879c.AbstractC12830c
    /* JADX INFO: renamed from: a */
    public String mo57810a() {
        return PackageConstants.SERVICES_PACKAGE_APPMARKET;
    }

    @Override // com.huawei.updatesdk.p874b.p879c.AbstractC12830c
    /* JADX INFO: renamed from: b */
    public int mo57811b() {
        return 0;
    }

    @Override // com.huawei.updatesdk.p874b.p879c.AbstractC12830c
    /* JADX INFO: renamed from: c */
    public String mo57812c() {
        return C12806c.m57687a("ro.product.manufacturer", "");
    }

    @Override // com.huawei.updatesdk.p874b.p879c.AbstractC12830c
    /* JADX INFO: renamed from: d */
    public String mo57813d() {
        return C12806c.m57687a("ro.product.hw_model", "");
    }

    @Override // com.huawei.updatesdk.p874b.p879c.AbstractC12830c
    /* JADX INFO: renamed from: g */
    public List<String> mo57814g() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("3BAF59A2E5331C30675FAB35FF5FFF0D116142D3D4664F1C3CB804068B40614F");
        arrayList.add("FFE391E0EA186D0734ED601E4E70E3224B7309D48E2075BAC46D8C667EAE7212");
        return arrayList;
    }
}
