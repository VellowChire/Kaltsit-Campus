package com.byazt.xml;

import android.content.ComponentName;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.xml.y */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC10775y extends IInterface {
    /* JADX INFO: renamed from: vf */
    int mo52839vf() throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo52840vf(ComponentName componentName, IBinder iBinder) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.xml.y$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1066, MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN})
    public static abstract class vf extends Binder implements InterfaceC10775y {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.bytedance.pangle.ServiceConnection");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC10775y m52842vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bytedance.pangle.ServiceConnection");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC10775y)) {
                return (InterfaceC10775y) iInterfaceQueryLocalInterface;
            }
            return new C26069vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.bytedance.pangle.ServiceConnection");
                mo52840vf(parcel.readInt() != 0 ? (ComponentName) ComponentName.CREATOR.createFromParcel(parcel) : null, parcel.readStrongBinder());
                parcel2.writeNoException();
                return true;
            }
            if (i != 2) {
                if (i == 1598968902) {
                    parcel2.writeString("com.bytedance.pangle.ServiceConnection");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.bytedance.pangle.ServiceConnection");
            int iMo52839vf = mo52839vf();
            parcel2.writeNoException();
            parcel2.writeInt(iMo52839vf);
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.xml.y$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 1066, 2000})
        public static class C26069vf implements InterfaceC10775y {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC10775y f49246vf;

            /* JADX INFO: renamed from: a */
            public IBinder f49247a;

            public C26069vf(IBinder iBinder) {
                this.f49247a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f49247a;
            }

            @Override // com.byazt.xml.InterfaceC10775y
            /* JADX INFO: renamed from: vf */
            public void mo52840vf(ComponentName componentName, IBinder iBinder) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.pangle.ServiceConnection");
                    if (componentName != null) {
                        parcelObtain.writeInt(1);
                        componentName.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iBinder);
                    if (!this.f49247a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m52841a() != null) {
                        vf.m52841a().mo52840vf(componentName, iBinder);
                    } else {
                        parcelObtain2.readException();
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.byazt.xml.InterfaceC10775y
            /* JADX INFO: renamed from: vf */
            public int mo52839vf() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.pangle.ServiceConnection");
                    if (!this.f49247a.transact(2, parcelObtain, parcelObtain2, 0) && vf.m52841a() != null) {
                        return vf.m52841a().mo52839vf();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC10775y m52841a() {
            return C26069vf.f49246vf;
        }
    }
}
