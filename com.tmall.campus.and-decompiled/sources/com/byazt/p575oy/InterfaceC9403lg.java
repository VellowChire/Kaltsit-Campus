package com.byazt.p575oy;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.oy.lg */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9403lg extends IInterface {
    /* JADX INFO: renamed from: vf */
    Bundle mo33252vf(int i) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.oy.lg$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, MediaPlayer.MEDIA_PLAYER_OPTION_SET_RADIO_MODE})
    public static abstract class vf extends Binder implements InterfaceC9403lg {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.bytedance.sdk.openadsdk.core.IRewardAdCustomPlayAgainListener");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9403lg m44680vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bytedance.sdk.openadsdk.core.IRewardAdCustomPlayAgainListener");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9403lg)) {
                return (InterfaceC9403lg) iInterfaceQueryLocalInterface;
            }
            return new C26040vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString("com.bytedance.sdk.openadsdk.core.IRewardAdCustomPlayAgainListener");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IRewardAdCustomPlayAgainListener");
            Bundle bundleMo33252vf = mo33252vf(parcel.readInt());
            parcel2.writeNoException();
            if (bundleMo33252vf != null) {
                parcel2.writeInt(1);
                bundleMo33252vf.writeToParcel(parcel2, 1);
            } else {
                parcel2.writeInt(0);
            }
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.oy.lg$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 37, 902})
        public static class C26040vf implements InterfaceC9403lg {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9403lg f41852vf;

            /* JADX INFO: renamed from: a */
            public IBinder f41853a;

            public C26040vf(IBinder iBinder) {
                this.f41853a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f41853a;
            }

            @Override // com.byazt.p575oy.InterfaceC9403lg
            /* JADX INFO: renamed from: vf */
            public Bundle mo33252vf(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IRewardAdCustomPlayAgainListener");
                    parcelObtain.writeInt(i);
                    if (!this.f41853a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m44679vf() != null) {
                        return vf.m44679vf().mo33252vf(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9403lg m44679vf() {
            return C26040vf.f41852vf;
        }
    }
}
