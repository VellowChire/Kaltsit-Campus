package com.meishu.sdk.core.oaid.impl;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3658b;
import com.huawei.hms.common.PackageConstants;
import com.meishu.sdk.core.oaid.InterfaceC15995a;
import com.meishu.sdk.core.oaid.InterfaceC15996b;
import com.meishu.sdk.core.oaid.OAIDException;
import com.meishu.sdk.core.oaid.impl.ServiceConnectionC16012m;
import com.meishu.sdk.core.utils.C16096l;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.g */
/* JADX INFO: compiled from: HuaweiImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16006g implements InterfaceC15996b {

    /* JADX INFO: renamed from: a */
    public final Context f59991a;

    /* JADX INFO: renamed from: b */
    public String f59992b;

    /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.g$a */
    /* JADX INFO: compiled from: HuaweiImpl.java */
    public class a implements ServiceConnectionC16012m.a {
        public a(C16006g c16006g) {
        }

        @Override // com.meishu.sdk.core.oaid.impl.ServiceConnectionC16012m.a
        /* JADX INFO: renamed from: a */
        public String mo71763a(IBinder iBinder) throws OAIDException, RemoteException {
            String string;
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken(C3658b.f4934a);
                iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                string = parcelObtain2.readString();
            } catch (Throwable th) {
                parcelObtain.recycle();
                parcelObtain2.recycle();
                th.printStackTrace();
                string = null;
            }
            parcelObtain.recycle();
            parcelObtain2.recycle();
            return string;
        }
    }

    public C16006g(Context context) {
        this.f59991a = context;
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public boolean mo71759a() {
        Context context = this.f59991a;
        if (context == null) {
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager.getPackageInfo("com.huawei.hwid", 0) != null) {
                this.f59992b = "com.huawei.hwid";
            } else if (packageManager.getPackageInfo("com.huawei.hwid.tv", 0) != null) {
                this.f59992b = "com.huawei.hwid.tv";
            } else {
                this.f59992b = PackageConstants.SERVICES_PACKAGE_ALL_SCENE;
                if (packageManager.getPackageInfo(PackageConstants.SERVICES_PACKAGE_ALL_SCENE, 0) == null) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public void mo71758a(InterfaceC15995a interfaceC15995a) {
        if (this.f59991a == null || interfaceC15995a == null) {
            return;
        }
        if (TextUtils.isEmpty(this.f59992b) && !mo71759a()) {
            ((C16096l) interfaceC15995a).m71925a(new OAIDException("Huawei Advertising ID not available"));
        } else {
            Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
            intent.setPackage(this.f59992b);
            ServiceConnectionC16012m.m71764a(this.f59991a, intent, interfaceC15995a, new a(this));
        }
    }
}
