package com.byazt.p575oy;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.oy.qa */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9410qa extends IInterface {
    /* JADX INFO: renamed from: a */
    void mo33256a() throws RemoteException;

    /* JADX INFO: renamed from: dt */
    void mo33257dt() throws RemoteException;

    /* JADX INFO: renamed from: i */
    void mo33258i() throws RemoteException;

    /* JADX INFO: renamed from: t */
    void mo33259t() throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo33260vf() throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo33261vf(Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo33262vf(boolean z, int i, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo33263vf(boolean z, int i, String str, int i2, String str2) throws RemoteException;

    /* JADX INFO: renamed from: w */
    void mo33264w() throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.oy.qa$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, 660})
    public static abstract class vf extends Binder implements InterfaceC9410qa {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.bytedance.sdk.openadsdk.core.IRewardAdInteractionListener");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9410qa m44707vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bytedance.sdk.openadsdk.core.IRewardAdInteractionListener");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9410qa)) {
                return (InterfaceC9410qa) iInterfaceQueryLocalInterface;
            }
            return new C26041vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.bytedance.sdk.openadsdk.core.IRewardAdInteractionListener");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IRewardAdInteractionListener");
                    mo33260vf();
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IRewardAdInteractionListener");
                    mo33261vf(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IRewardAdInteractionListener");
                    mo33256a();
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IRewardAdInteractionListener");
                    mo33259t();
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IRewardAdInteractionListener");
                    mo33257dt();
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IRewardAdInteractionListener");
                    mo33258i();
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IRewardAdInteractionListener");
                    mo33263vf(parcel.readInt() != 0, parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IRewardAdInteractionListener");
                    mo33262vf(parcel.readInt() != 0, parcel.readInt(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IRewardAdInteractionListener");
                    mo33264w();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.byazt.oy.qa$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 37, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DOWNLOAD_BYTES})
        public static class C26041vf implements InterfaceC9410qa {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9410qa f41870vf;

            /* JADX INFO: renamed from: a */
            public IBinder f41871a;

            public C26041vf(IBinder iBinder) {
                this.f41871a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f41871a;
            }

            @Override // com.byazt.p575oy.InterfaceC9410qa
            /* JADX INFO: renamed from: vf */
            public void mo33260vf() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IRewardAdInteractionListener");
                    if (!this.f41871a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m44706mj() != null) {
                        vf.m44706mj().mo33260vf();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p575oy.InterfaceC9410qa
            /* JADX INFO: renamed from: vf */
            public void mo33261vf(Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IRewardAdInteractionListener");
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f41871a.transact(2, parcelObtain, parcelObtain2, 0) && vf.m44706mj() != null) {
                        vf.m44706mj().mo33261vf(bundle);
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

            @Override // com.byazt.p575oy.InterfaceC9410qa
            /* JADX INFO: renamed from: a */
            public void mo33256a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IRewardAdInteractionListener");
                    if (!this.f41871a.transact(3, parcelObtain, parcelObtain2, 0) && vf.m44706mj() != null) {
                        vf.m44706mj().mo33256a();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p575oy.InterfaceC9410qa
            /* JADX INFO: renamed from: t */
            public void mo33259t() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IRewardAdInteractionListener");
                    if (!this.f41871a.transact(4, parcelObtain, parcelObtain2, 0) && vf.m44706mj() != null) {
                        vf.m44706mj().mo33259t();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p575oy.InterfaceC9410qa
            /* JADX INFO: renamed from: dt */
            public void mo33257dt() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IRewardAdInteractionListener");
                    if (!this.f41871a.transact(5, parcelObtain, parcelObtain2, 0) && vf.m44706mj() != null) {
                        vf.m44706mj().mo33257dt();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p575oy.InterfaceC9410qa
            /* JADX INFO: renamed from: i */
            public void mo33258i() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IRewardAdInteractionListener");
                    if (!this.f41871a.transact(6, parcelObtain, parcelObtain2, 0) && vf.m44706mj() != null) {
                        vf.m44706mj().mo33258i();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p575oy.InterfaceC9410qa
            /* JADX INFO: renamed from: vf */
            public void mo33263vf(boolean z, int i, String str, int i2, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IRewardAdInteractionListener");
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str2);
                    if (!this.f41871a.transact(7, parcelObtain, parcelObtain2, 0) && vf.m44706mj() != null) {
                        vf.m44706mj().mo33263vf(z, i, str, i2, str2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p575oy.InterfaceC9410qa
            /* JADX INFO: renamed from: vf */
            public void mo33262vf(boolean z, int i, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IRewardAdInteractionListener");
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeInt(i);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f41871a.transact(8, parcelObtain, parcelObtain2, 0) && vf.m44706mj() != null) {
                        vf.m44706mj().mo33262vf(z, i, bundle);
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

            @Override // com.byazt.p575oy.InterfaceC9410qa
            /* JADX INFO: renamed from: w */
            public void mo33264w() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IRewardAdInteractionListener");
                    if (!this.f41871a.transact(9, parcelObtain, parcelObtain2, 0) && vf.m44706mj() != null) {
                        vf.m44706mj().mo33264w();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: mj */
        public static InterfaceC9410qa m44706mj() {
            return C26041vf.f41870vf;
        }
    }
}
