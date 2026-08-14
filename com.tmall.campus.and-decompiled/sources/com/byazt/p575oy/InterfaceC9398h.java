package com.byazt.p575oy;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p575oy.InterfaceC9392cz;
import com.byazt.p575oy.InterfaceC9401ju;
import com.byazt.p575oy.InterfaceC9402l;
import com.byazt.p575oy.InterfaceC9403lg;
import com.byazt.p575oy.InterfaceC9410qa;
import com.byazt.p575oy.InterfaceC9422z;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.oy.h */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9398h extends IInterface {
    /* JADX INFO: renamed from: a */
    void mo44633a(String str, InterfaceC9392cz interfaceC9392cz) throws RemoteException;

    /* JADX INFO: renamed from: a */
    void mo44634a(String str, String str2, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: t */
    Bundle mo44635t(String str, String str2, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo44636vf(String str, int i) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo44637vf(String str, InterfaceC9392cz interfaceC9392cz) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo44638vf(String str, InterfaceC9401ju interfaceC9401ju) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo44639vf(String str, InterfaceC9402l interfaceC9402l) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo44640vf(String str, InterfaceC9403lg interfaceC9403lg) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo44641vf(String str, InterfaceC9410qa interfaceC9410qa) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo44642vf(String str, InterfaceC9422z interfaceC9422z) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo44643vf(String str, String str2) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo44644vf(String str, String str2, long j, long j2, String str3, String str4) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo44645vf(String str, String str2, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.oy.h$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, MediaPlayer.MEDIA_PLAYER_OPTION_FORCE_CLOSE_CODEC})
    public static abstract class vf extends Binder implements InterfaceC9398h {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.bytedance.sdk.openadsdk.core.IListenerManager");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9398h m44647vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bytedance.sdk.openadsdk.core.IListenerManager");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9398h)) {
                return (InterfaceC9398h) iInterfaceQueryLocalInterface;
            }
            return new C26037vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.bytedance.sdk.openadsdk.core.IListenerManager");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    mo44641vf(parcel.readString(), InterfaceC9410qa.vf.m44707vf(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    mo44645vf(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    mo44638vf(parcel.readString(), InterfaceC9401ju.vf.m44675vf(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    mo44634a(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    mo44637vf(parcel.readString(), InterfaceC9392cz.vf.m44371vf(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    mo44633a(parcel.readString(), InterfaceC9392cz.vf.m44371vf(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    mo44644vf(parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    mo44642vf(parcel.readString(), InterfaceC9422z.vf.m44983vf(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    mo44636vf(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 10:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    mo44639vf(parcel.readString(), InterfaceC9402l.vf.m44678vf(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    mo44643vf(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 12:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    mo44640vf(parcel.readString(), InterfaceC9403lg.vf.m44680vf(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    Bundle bundleMo44635t = mo44635t(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    if (bundleMo44635t != null) {
                        parcel2.writeInt(1);
                        bundleMo44635t.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.byazt.oy.h$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 37, 2350})
        public static class C26037vf implements InterfaceC9398h {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9398h f41836vf;

            /* JADX INFO: renamed from: a */
            public IBinder f41837a;

            public C26037vf(IBinder iBinder) {
                this.f41837a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f41837a;
            }

            @Override // com.byazt.p575oy.InterfaceC9398h
            /* JADX INFO: renamed from: vf */
            public void mo44641vf(String str, InterfaceC9410qa interfaceC9410qa) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(interfaceC9410qa != null ? interfaceC9410qa.asBinder() : null);
                    if (!this.f41837a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m44646vf() != null) {
                        vf.m44646vf().mo44641vf(str, interfaceC9410qa);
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

            @Override // com.byazt.p575oy.InterfaceC9398h
            /* JADX INFO: renamed from: vf */
            public void mo44645vf(String str, String str2, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f41837a.transact(2, parcelObtain, parcelObtain2, 0) && vf.m44646vf() != null) {
                        vf.m44646vf().mo44645vf(str, str2, bundle);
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

            @Override // com.byazt.p575oy.InterfaceC9398h
            /* JADX INFO: renamed from: vf */
            public void mo44638vf(String str, InterfaceC9401ju interfaceC9401ju) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(interfaceC9401ju != null ? interfaceC9401ju.asBinder() : null);
                    if (!this.f41837a.transact(3, parcelObtain, parcelObtain2, 0) && vf.m44646vf() != null) {
                        vf.m44646vf().mo44638vf(str, interfaceC9401ju);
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

            @Override // com.byazt.p575oy.InterfaceC9398h
            /* JADX INFO: renamed from: a */
            public void mo44634a(String str, String str2, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f41837a.transact(4, parcelObtain, parcelObtain2, 0) && vf.m44646vf() != null) {
                        vf.m44646vf().mo44634a(str, str2, bundle);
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

            @Override // com.byazt.p575oy.InterfaceC9398h
            /* JADX INFO: renamed from: vf */
            public void mo44637vf(String str, InterfaceC9392cz interfaceC9392cz) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(interfaceC9392cz != null ? interfaceC9392cz.asBinder() : null);
                    if (!this.f41837a.transact(5, parcelObtain, parcelObtain2, 0) && vf.m44646vf() != null) {
                        vf.m44646vf().mo44637vf(str, interfaceC9392cz);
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

            @Override // com.byazt.p575oy.InterfaceC9398h
            /* JADX INFO: renamed from: a */
            public void mo44633a(String str, InterfaceC9392cz interfaceC9392cz) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(interfaceC9392cz != null ? interfaceC9392cz.asBinder() : null);
                    if (!this.f41837a.transact(6, parcelObtain, parcelObtain2, 0) && vf.m44646vf() != null) {
                        vf.m44646vf().mo44633a(str, interfaceC9392cz);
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

            @Override // com.byazt.p575oy.InterfaceC9398h
            /* JADX INFO: renamed from: vf */
            public void mo44644vf(String str, String str2, long j, long j2, String str3, String str4) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    try {
                        if (!this.f41837a.transact(7, parcelObtain, parcelObtain2, 0) && vf.m44646vf() != null) {
                            vf.m44646vf().mo44644vf(str, str2, j, j2, str3, str4);
                        } else {
                            parcelObtain2.readException();
                        }
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } catch (Throwable th) {
                        th = th;
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }

            @Override // com.byazt.p575oy.InterfaceC9398h
            /* JADX INFO: renamed from: vf */
            public void mo44642vf(String str, InterfaceC9422z interfaceC9422z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(interfaceC9422z != null ? interfaceC9422z.asBinder() : null);
                    if (!this.f41837a.transact(8, parcelObtain, parcelObtain2, 0) && vf.m44646vf() != null) {
                        vf.m44646vf().mo44642vf(str, interfaceC9422z);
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

            @Override // com.byazt.p575oy.InterfaceC9398h
            /* JADX INFO: renamed from: vf */
            public void mo44636vf(String str, int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    if (!this.f41837a.transact(9, parcelObtain, parcelObtain2, 0) && vf.m44646vf() != null) {
                        vf.m44646vf().mo44636vf(str, i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p575oy.InterfaceC9398h
            /* JADX INFO: renamed from: vf */
            public void mo44639vf(String str, InterfaceC9402l interfaceC9402l) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(interfaceC9402l != null ? interfaceC9402l.asBinder() : null);
                    if (!this.f41837a.transact(10, parcelObtain, parcelObtain2, 0) && vf.m44646vf() != null) {
                        vf.m44646vf().mo44639vf(str, interfaceC9402l);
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

            @Override // com.byazt.p575oy.InterfaceC9398h
            /* JADX INFO: renamed from: vf */
            public void mo44643vf(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.f41837a.transact(11, parcelObtain, parcelObtain2, 0) && vf.m44646vf() != null) {
                        vf.m44646vf().mo44643vf(str, str2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p575oy.InterfaceC9398h
            /* JADX INFO: renamed from: vf */
            public void mo44640vf(String str, InterfaceC9403lg interfaceC9403lg) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(interfaceC9403lg != null ? interfaceC9403lg.asBinder() : null);
                    if (!this.f41837a.transact(12, parcelObtain, parcelObtain2, 0) && vf.m44646vf() != null) {
                        vf.m44646vf().mo44640vf(str, interfaceC9403lg);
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

            @Override // com.byazt.p575oy.InterfaceC9398h
            /* JADX INFO: renamed from: t */
            public Bundle mo44635t(String str, String str2, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IListenerManager");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f41837a.transact(13, parcelObtain, parcelObtain2, 0) && vf.m44646vf() != null) {
                        Bundle bundleMo44635t = vf.m44646vf().mo44635t(str, str2, bundle);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return bundleMo44635t;
                    }
                    parcelObtain2.readException();
                    Bundle bundle2 = parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return bundle2;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9398h m44646vf() {
            return C26037vf.f41836vf;
        }
    }
}
