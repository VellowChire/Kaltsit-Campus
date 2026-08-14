package com.byazt.p575oy;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.amap.api.services.core.AMapException;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.oy.ju */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9401ju extends IInterface {
    /* JADX INFO: renamed from: a */
    void mo33268a() throws RemoteException;

    /* JADX INFO: renamed from: dt */
    void mo33269dt() throws RemoteException;

    /* JADX INFO: renamed from: i */
    void mo33270i() throws RemoteException;

    /* JADX INFO: renamed from: t */
    void mo33271t() throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo33272vf() throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo33273vf(Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.oy.ju$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SWITCH_CACHE_TIME})
    public static abstract class vf extends Binder implements InterfaceC9401ju {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.bytedance.sdk.openadsdk.core.IFullScreenVideoAdInteractionListener");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9401ju m44675vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bytedance.sdk.openadsdk.core.IFullScreenVideoAdInteractionListener");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9401ju)) {
                return (InterfaceC9401ju) iInterfaceQueryLocalInterface;
            }
            return new C26038vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.bytedance.sdk.openadsdk.core.IFullScreenVideoAdInteractionListener");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IFullScreenVideoAdInteractionListener");
                    mo33272vf();
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IFullScreenVideoAdInteractionListener");
                    mo33273vf(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IFullScreenVideoAdInteractionListener");
                    mo33268a();
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IFullScreenVideoAdInteractionListener");
                    mo33271t();
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IFullScreenVideoAdInteractionListener");
                    mo33269dt();
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IFullScreenVideoAdInteractionListener");
                    mo33270i();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.byazt.oy.ju$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 37, AMapException.CODE_AMAP_CLIENT_NETWORK_EXCEPTION})
        public static class C26038vf implements InterfaceC9401ju {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9401ju f41848vf;

            /* JADX INFO: renamed from: a */
            public IBinder f41849a;

            public C26038vf(IBinder iBinder) {
                this.f41849a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f41849a;
            }

            @Override // com.byazt.p575oy.InterfaceC9401ju
            /* JADX INFO: renamed from: vf */
            public void mo33272vf() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IFullScreenVideoAdInteractionListener");
                    if (!this.f41849a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m44676w() != null) {
                        vf.m44676w().mo33272vf();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p575oy.InterfaceC9401ju
            /* JADX INFO: renamed from: vf */
            public void mo33273vf(Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IFullScreenVideoAdInteractionListener");
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f41849a.transact(2, parcelObtain, parcelObtain2, 0) && vf.m44676w() != null) {
                        vf.m44676w().mo33273vf(bundle);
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

            @Override // com.byazt.p575oy.InterfaceC9401ju
            /* JADX INFO: renamed from: a */
            public void mo33268a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IFullScreenVideoAdInteractionListener");
                    if (!this.f41849a.transact(3, parcelObtain, parcelObtain2, 0) && vf.m44676w() != null) {
                        vf.m44676w().mo33268a();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p575oy.InterfaceC9401ju
            /* JADX INFO: renamed from: t */
            public void mo33271t() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IFullScreenVideoAdInteractionListener");
                    if (!this.f41849a.transact(4, parcelObtain, parcelObtain2, 0) && vf.m44676w() != null) {
                        vf.m44676w().mo33271t();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p575oy.InterfaceC9401ju
            /* JADX INFO: renamed from: dt */
            public void mo33269dt() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IFullScreenVideoAdInteractionListener");
                    if (!this.f41849a.transact(5, parcelObtain, parcelObtain2, 0) && vf.m44676w() != null) {
                        vf.m44676w().mo33269dt();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p575oy.InterfaceC9401ju
            /* JADX INFO: renamed from: i */
            public void mo33270i() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IFullScreenVideoAdInteractionListener");
                    if (!this.f41849a.transact(6, parcelObtain, parcelObtain2, 0) && vf.m44676w() != null) {
                        vf.m44676w().mo33270i();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: w */
        public static InterfaceC9401ju m44676w() {
            return C26038vf.f41848vf;
        }
    }
}
