package com.byazt.xml;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xml.InterfaceC10775y;

/* JADX INFO: renamed from: com.byazt.xml.i */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC10768i extends IInterface {
    boolean bindService(Intent intent, InterfaceC10775y interfaceC10775y, int i, String str) throws RemoteException;

    ComponentName startService(Intent intent, String str) throws RemoteException;

    boolean stopService(Intent intent, String str) throws RemoteException;

    void unbindService(InterfaceC10775y interfaceC10775y) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.xml.i$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1066, 304})
    public static abstract class vf extends Binder implements InterfaceC10768i {
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.bytedance.pangle.IServiceManager");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC10768i m52831vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bytedance.pangle.IServiceManager");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC10768i)) {
                return (InterfaceC10768i) iInterfaceQueryLocalInterface;
            }
            return new C26067vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.bytedance.pangle.IServiceManager");
                ComponentName componentNameStartService = startService(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readString());
                parcel2.writeNoException();
                if (componentNameStartService != null) {
                    parcel2.writeInt(1);
                    componentNameStartService.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.bytedance.pangle.IServiceManager");
                boolean zStopService = stopService(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(zStopService ? 1 : 0);
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface("com.bytedance.pangle.IServiceManager");
                boolean zBindService = bindService(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, InterfaceC10775y.vf.m52842vf(parcel.readStrongBinder()), parcel.readInt(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(zBindService ? 1 : 0);
                return true;
            }
            if (i != 4) {
                if (i == 1598968902) {
                    parcel2.writeString("com.bytedance.pangle.IServiceManager");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.bytedance.pangle.IServiceManager");
            unbindService(InterfaceC10775y.vf.m52842vf(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.xml.i$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 1066, 130})
        public static class C26067vf implements InterfaceC10768i {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC10768i f49242vf;

            /* JADX INFO: renamed from: a */
            public IBinder f49243a;

            public C26067vf(IBinder iBinder) {
                this.f49243a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f49243a;
            }

            @Override // com.byazt.xml.InterfaceC10768i
            public ComponentName startService(Intent intent, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.pangle.IServiceManager");
                    if (intent != null) {
                        parcelObtain.writeInt(1);
                        intent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str);
                    if (!this.f49243a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m52830vf() != null) {
                        ComponentName componentNameStartService = vf.m52830vf().startService(intent, str);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return componentNameStartService;
                    }
                    parcelObtain2.readException();
                    ComponentName componentName = parcelObtain2.readInt() != 0 ? (ComponentName) ComponentName.CREATOR.createFromParcel(parcelObtain2) : null;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return componentName;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.byazt.xml.InterfaceC10768i
            public boolean stopService(Intent intent, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.pangle.IServiceManager");
                    if (intent != null) {
                        parcelObtain.writeInt(1);
                        intent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str);
                    if (!this.f49243a.transact(2, parcelObtain, parcelObtain2, 0) && vf.m52830vf() != null) {
                        boolean zStopService = vf.m52830vf().stopService(intent, str);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zStopService;
                    }
                    parcelObtain2.readException();
                    boolean z = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.byazt.xml.InterfaceC10768i
            public boolean bindService(Intent intent, InterfaceC10775y interfaceC10775y, int i, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.pangle.IServiceManager");
                    if (intent != null) {
                        parcelObtain.writeInt(1);
                        intent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(interfaceC10775y != null ? interfaceC10775y.asBinder() : null);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    if (!this.f49243a.transact(3, parcelObtain, parcelObtain2, 0) && vf.m52830vf() != null) {
                        boolean zBindService = vf.m52830vf().bindService(intent, interfaceC10775y, i, str);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zBindService;
                    }
                    parcelObtain2.readException();
                    boolean z = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.byazt.xml.InterfaceC10768i
            public void unbindService(InterfaceC10775y interfaceC10775y) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.pangle.IServiceManager");
                    parcelObtain.writeStrongBinder(interfaceC10775y != null ? interfaceC10775y.asBinder() : null);
                    if (!this.f49243a.transact(4, parcelObtain, parcelObtain2, 0) && vf.m52830vf() != null) {
                        vf.m52830vf().unbindService(interfaceC10775y);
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
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC10768i m52830vf() {
            return C26067vf.f49242vf;
        }
    }
}
