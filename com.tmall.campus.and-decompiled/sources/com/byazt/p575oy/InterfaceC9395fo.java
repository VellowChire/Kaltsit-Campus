package com.byazt.p575oy;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.oy.fo */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9395fo extends IInterface {
    /* JADX INFO: renamed from: vf */
    IBinder mo38935vf(int i) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.oy.fo$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, MediaPlayer.MEDIA_PLAYER_OPTION_OPEN_VOICE_IN_PREPARE})
    public static abstract class vf extends Binder implements InterfaceC9395fo {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.bytedance.sdk.openadsdk.core.IBinderPool");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9395fo m44474vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bytedance.sdk.openadsdk.core.IBinderPool");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9395fo)) {
                return (InterfaceC9395fo) iInterfaceQueryLocalInterface;
            }
            return new C26036vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString("com.bytedance.sdk.openadsdk.core.IBinderPool");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IBinderPool");
            IBinder iBinderMo38935vf = mo38935vf(parcel.readInt());
            parcel2.writeNoException();
            parcel2.writeStrongBinder(iBinderMo38935vf);
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.oy.fo$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 37, 1536})
        public static class C26036vf implements InterfaceC9395fo {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9395fo f41743vf;

            /* JADX INFO: renamed from: a */
            public IBinder f41744a;

            public C26036vf(IBinder iBinder) {
                this.f41744a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f41744a;
            }

            @Override // com.byazt.p575oy.InterfaceC9395fo
            /* JADX INFO: renamed from: vf */
            public IBinder mo38935vf(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IBinderPool");
                    parcelObtain.writeInt(i);
                    if (!this.f41744a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m44473vf() != null) {
                        return vf.m44473vf().mo38935vf(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readStrongBinder();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9395fo m44473vf() {
            return C26036vf.f41743vf;
        }
    }
}
