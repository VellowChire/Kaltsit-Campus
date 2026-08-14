package com.meishu.sdk.core.utils;

import com.meishu.sdk.core.utils.PackageBean;
import java.util.Comparator;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.e */
/* JADX INFO: compiled from: CheckAppInstallHelper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16075e implements Comparator<PackageBean.AppBean.PackBean> {
    public C16075e(C16072d c16072d) {
    }

    @Override // java.util.Comparator
    public int compare(PackageBean.AppBean.PackBean packBean, PackageBean.AppBean.PackBean packBean2) {
        PackageBean.AppBean.PackBean packBean3 = packBean;
        PackageBean.AppBean.PackBean packBean4 = packBean2;
        if (packBean3.getExpirationTime() == packBean4.getExpirationTime()) {
            return 0;
        }
        return packBean3.getExpirationTime() > packBean4.getExpirationTime() ? 1 : -1;
    }
}
