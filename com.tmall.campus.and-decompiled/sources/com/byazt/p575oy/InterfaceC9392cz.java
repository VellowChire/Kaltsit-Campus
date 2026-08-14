package com.byazt.p575oy;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.oy.cz */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9392cz extends IInterface {
    /* JADX INFO: renamed from: a */
    void mo33283a(long j, long j2, String str, String str2) throws RemoteException;

    /* JADX INFO: renamed from: t */
    void mo33285t(long j, long j2, String str, String str2) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo33286vf() throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo33287vf(long j, long j2, String str, String str2) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo33288vf(long j, String str, String str2) throws RemoteException;

    /* JADX INFO: renamed from: vf */
    void mo33289vf(String str, String str2) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.oy.cz$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, 612})
    public static abstract class vf extends Binder implements InterfaceC9392cz {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public vf() {
            attachInterface(this, "com.bytedance.sdk.openadsdk.core.ITTAppDownloadListener");
        }

        /* JADX INFO: renamed from: vf */
        public static InterfaceC9392cz m44371vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bytedance.sdk.openadsdk.core.ITTAppDownloadListener");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC9392cz)) {
                return (InterfaceC9392cz) iInterfaceQueryLocalInterface;
            }
            return new C26035vf(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.bytedance.sdk.openadsdk.core.ITTAppDownloadListener");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.ITTAppDownloadListener");
                    mo33286vf();
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.ITTAppDownloadListener");
                    mo33287vf(parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.ITTAppDownloadListener");
                    mo33283a(parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.ITTAppDownloadListener");
                    mo33285t(parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.ITTAppDownloadListener");
                    mo33288vf(parcel.readLong(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.ITTAppDownloadListener");
                    mo33289vf(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.byazt.oy.cz$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 37, 1944})
        public static class C26035vf implements InterfaceC9392cz {

            /* JADX INFO: renamed from: vf */
            public static InterfaceC9392cz f41628vf;

            /* JADX INFO: renamed from: a */
            public IBinder f41629a;

            public C26035vf(IBinder iBinder) {
                this.f41629a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f41629a;
            }

            @Override // com.byazt.p575oy.InterfaceC9392cz
            /* JADX INFO: renamed from: vf */
            public void mo33286vf() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.ITTAppDownloadListener");
                    if (!this.f41629a.transact(1, parcelObtain, parcelObtain2, 0) && vf.m44370a() != null) {
                        vf.m44370a().mo33286vf();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p575oy.InterfaceC9392cz
            /* JADX INFO: renamed from: vf */
            public void mo33287vf(long j, long j2, String str, String str2) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.ITTAppDownloadListener");
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    try {
                        if (!this.f41629a.transact(2, parcelObtain, parcelObtain2, 0) && vf.m44370a() != null) {
                            vf.m44370a().mo33287vf(j, j2, str, str2);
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

            @Override // com.byazt.p575oy.InterfaceC9392cz
            /* JADX INFO: renamed from: a */
            public void mo33283a(long j, long j2, String str, String str2) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.ITTAppDownloadListener");
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    try {
                        if (!this.f41629a.transact(3, parcelObtain, parcelObtain2, 0) && vf.m44370a() != null) {
                            vf.m44370a().mo33283a(j, j2, str, str2);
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

            @Override // com.byazt.p575oy.InterfaceC9392cz
            /* JADX INFO: renamed from: t */
            public void mo33285t(long j, long j2, String str, String str2) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.ITTAppDownloadListener");
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    try {
                        if (!this.f41629a.transact(4, parcelObtain, parcelObtain2, 0) && vf.m44370a() != null) {
                            vf.m44370a().mo33285t(j, j2, str, str2);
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

            @Override // com.byazt.p575oy.InterfaceC9392cz
            /* JADX INFO: renamed from: vf */
            public void mo33288vf(long j, String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.ITTAppDownloadListener");
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.f41629a.transact(5, parcelObtain, parcelObtain2, 0) && vf.m44370a() != null) {
                        vf.m44370a().mo33288vf(j, str, str2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.byazt.p575oy.InterfaceC9392cz
            /* JADX INFO: renamed from: vf */
            public void mo33289vf(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.ITTAppDownloadListener");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.f41629a.transact(6, parcelObtain, parcelObtain2, 0) && vf.m44370a() != null) {
                        vf.m44370a().mo33289vf(str, str2);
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
        public static InterfaceC9392cz m44370a() {
            return C26035vf.f41628vf;
        }
    }
}
