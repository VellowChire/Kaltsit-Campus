package com.byazt.xml;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.xml.dt */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC10764dt extends IInterface {
    /* JADX INFO: renamed from: vf */
    void mo52827vf(String str, int i, String str2) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.xml.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1066, 111})
    public static abstract class vf extends Binder implements InterfaceC10764dt {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.bytedance.pangle.IPluginInstallListener");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC10764dt m52829vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bytedance.pangle.IPluginInstallListener");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC10764dt)) {
                return (InterfaceC10764dt) iInterfaceQueryLocalInterface;
            }
            return new C26066vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString("com.bytedance.pangle.IPluginInstallListener");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.bytedance.pangle.IPluginInstallListener");
            mo52827vf(parcel.readString(), parcel.readInt(), parcel.readString());
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.xml.dt$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 1066, 1320})
        public static class C26066vf implements InterfaceC10764dt {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC10764dt f49235vf;

            /* JADX INFO: renamed from: a */
            public IBinder f49236a;

            public C26066vf(IBinder iBinder) {
                this.f49236a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f49236a;
            }

            @Override // com.byazt.xml.InterfaceC10764dt
            /* JADX INFO: renamed from: vf */
            public void mo52827vf(String str, int i, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.pangle.IPluginInstallListener");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str2);
                    if (!this.f49236a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m52828vf() != null) {
                        vf.m52828vf().mo52827vf(str, i, str2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC10764dt m52828vf() {
            return C26066vf.f49235vf;
        }
    }
}
