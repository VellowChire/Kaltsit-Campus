package com.byazt.p575oy;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.oy.z */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9422z extends IInterface {
    /* JADX INFO: renamed from: a */
    void mo33276a() throws RemoteException;

    /* JADX INFO: renamed from: t */
    void mo33277t() throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo33278vf() throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.oy.z$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FFMPEG_LOG_LEVEL})
    public static abstract class vf extends Binder implements InterfaceC9422z {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.bytedance.sdk.openadsdk.core.ICommonDialogListener");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9422z m44983vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bytedance.sdk.openadsdk.core.ICommonDialogListener");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9422z)) {
                return (InterfaceC9422z) iInterfaceQueryLocalInterface;
            }
            return new C26042vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.ICommonDialogListener");
                mo33278vf();
                parcel2.writeNoException();
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.ICommonDialogListener");
                mo33276a();
                parcel2.writeNoException();
                return true;
            }
            if (i != 3) {
                if (i == 1598968902) {
                    parcel2.writeString("com.bytedance.sdk.openadsdk.core.ICommonDialogListener");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.ICommonDialogListener");
            mo33277t();
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.oy.z$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 37, 1603})
        public static class C26042vf implements InterfaceC9422z {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9422z f42066vf;

            /* JADX INFO: renamed from: a */
            public IBinder f42067a;

            public C26042vf(IBinder iBinder) {
                this.f42067a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f42067a;
            }

            @Override // com.byazt.p575oy.InterfaceC9422z
            /* JADX INFO: renamed from: vf */
            public void mo33278vf() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.ICommonDialogListener");
                    if (!this.f42067a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m44982dt() != null) {
                        vf.m44982dt().mo33278vf();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p575oy.InterfaceC9422z
            /* JADX INFO: renamed from: a */
            public void mo33276a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.ICommonDialogListener");
                    if (!this.f42067a.transact(2, parcelObtain, parcelObtain2, 0) && vf.m44982dt() != null) {
                        vf.m44982dt().mo33276a();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p575oy.InterfaceC9422z
            /* JADX INFO: renamed from: t */
            public void mo33277t() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.ICommonDialogListener");
                    if (!this.f42067a.transact(3, parcelObtain, parcelObtain2, 0) && vf.m44982dt() != null) {
                        vf.m44982dt().mo33277t();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: dt */
        public static InterfaceC9422z m44982dt() {
            return C26042vf.f42066vf;
        }
    }
}
