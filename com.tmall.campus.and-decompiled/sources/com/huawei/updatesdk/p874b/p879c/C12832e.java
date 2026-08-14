package com.huawei.updatesdk.p874b.p879c;

import com.huawei.hms.common.PackageConstants;
import com.huawei.updatesdk.p860a.p861a.p866d.p867h.C12806c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.c.e */
/* JADX INFO: loaded from: classes5.dex */
public class C12832e extends AbstractC12830c {
    @Override // com.huawei.updatesdk.p874b.p879c.AbstractC12830c
    /* JADX INFO: renamed from: a */
    public String mo57810a() {
        return PackageConstants.SERVICES_PACKAGE_APPMARKET_TV;
    }

    @Override // com.huawei.updatesdk.p874b.p879c.AbstractC12830c
    /* JADX INFO: renamed from: b */
    public int mo57811b() {
        return 1;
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
        arrayList.add("CE1EF7188F820973C191227D95D54311ED3A65EC83E37009E898A1C058BBC775");
        return arrayList;
    }
}
