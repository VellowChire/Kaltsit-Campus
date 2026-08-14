package com.byazt.p575oy;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.oy.l */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9402l extends IInterface {
    /* JADX INFO: renamed from: vf */
    void mo33250vf() throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo33251vf(String str) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.oy.l$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, 846})
    public static abstract class vf extends Binder implements InterfaceC9402l {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.bytedance.sdk.openadsdk.core.ICommonPermissionListener");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9402l m44678vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bytedance.sdk.openadsdk.core.ICommonPermissionListener");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9402l)) {
                return (InterfaceC9402l) iInterfaceQueryLocalInterface;
            }
            return new C26039vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.ICommonPermissionListener");
                mo33250vf();
                parcel2.writeNoException();
                return true;
            }
            if (i != 2) {
                if (i == 1598968902) {
                    parcel2.writeString("com.bytedance.sdk.openadsdk.core.ICommonPermissionListener");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.ICommonPermissionListener");
            mo33251vf(parcel.readString());
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.oy.l$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 37, 1687})
        public static class C26039vf implements InterfaceC9402l {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9402l f41850vf;

            /* JADX INFO: renamed from: a */
            public IBinder f41851a;

            public C26039vf(IBinder iBinder) {
                this.f41851a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f41851a;
            }

            @Override // com.byazt.p575oy.InterfaceC9402l
            /* JADX INFO: renamed from: vf */
            public void mo33250vf() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.ICommonPermissionListener");
                    if (!this.f41851a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m44677a() != null) {
                        vf.m44677a().mo33250vf();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p575oy.InterfaceC9402l
            /* JADX INFO: renamed from: vf */
            public void mo33251vf(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.ICommonPermissionListener");
                    parcelObtain.writeString(str);
                    if (!this.f41851a.transact(2, parcelObtain, parcelObtain2, 0) && vf.m44677a() != null) {
                        vf.m44677a().mo33251vf(str);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC9402l m44677a() {
            return C26039vf.f41850vf;
        }
    }
}
