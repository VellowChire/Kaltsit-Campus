package com.kwad.framework.filedownloader.p1065c;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.kwad.framework.filedownloader.p1065c.InterfaceC14267a;
import com.kwad.framework.filedownloader.p1066d.C14271b;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.c.b */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC14268b extends IInterface {
    /* JADX INFO: renamed from: CH */
    void mo65677CH();

    /* JADX INFO: renamed from: a */
    void mo65678a(InterfaceC14267a interfaceC14267a);

    /* JADX INFO: renamed from: b */
    void mo65679b(InterfaceC14267a interfaceC14267a);

    /* JADX INFO: renamed from: b */
    void mo65680b(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, C14271b c14271b, boolean z3);

    /* JADX INFO: renamed from: cP */
    boolean mo65681cP(int i);

    /* JADX INFO: renamed from: cQ */
    long mo65682cQ(int i);

    /* JADX INFO: renamed from: cR */
    long mo65683cR(int i);

    /* JADX INFO: renamed from: cv */
    boolean mo65684cv(int i);

    /* JADX INFO: renamed from: cw */
    byte mo65685cw(int i);

    /* JADX INFO: renamed from: cx */
    boolean mo65686cx(int i);

    boolean isIdle();

    void pauseAllTasks();

    void startForeground(int i, Notification notification);

    void stopForeground(boolean z);

    /* JADX INFO: renamed from: z */
    boolean mo65687z(String str, String str2);

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.c.b$a */
    public static abstract class a extends Binder implements InterfaceC14268b {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public a() {
            attachInterface(this, "com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC14268b m65689a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC14268b)) {
                return (InterfaceC14268b) iInterfaceQueryLocalInterface;
            }
            return new C26158a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    mo65678a(InterfaceC14267a.a.m65676c(parcel.readStrongBinder()));
                    return true;
                case 2:
                    parcel.enforceInterface("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    mo65679b(InterfaceC14267a.a.m65676c(parcel.readStrongBinder()));
                    return true;
                case 3:
                    parcel.enforceInterface("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    boolean zMo65687z = mo65687z(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo65687z ? 1 : 0);
                    return true;
                case 4:
                    parcel.enforceInterface("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    mo65680b(parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0 ? C14271b.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    boolean zMo65684cv = mo65684cv(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo65684cv ? 1 : 0);
                    return true;
                case 6:
                    parcel.enforceInterface("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    pauseAllTasks();
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    boolean zMo65681cP = mo65681cP(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo65681cP ? 1 : 0);
                    return true;
                case 8:
                    parcel.enforceInterface("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    long jMo65682cQ = mo65682cQ(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeLong(jMo65682cQ);
                    return true;
                case 9:
                    parcel.enforceInterface("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    long jMo65683cR = mo65683cR(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeLong(jMo65683cR);
                    return true;
                case 10:
                    parcel.enforceInterface("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    byte bMo65685cw = mo65685cw(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeByte(bMo65685cw);
                    return true;
                case 11:
                    parcel.enforceInterface("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    boolean zIsIdle = isIdle();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsIdle ? 1 : 0);
                    return true;
                case 12:
                    parcel.enforceInterface("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    startForeground(parcel.readInt(), parcel.readInt() != 0 ? (Notification) Notification.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 13:
                    parcel.enforceInterface("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    stopForeground(parcel.readInt() != 0);
                    return true;
                case 14:
                    parcel.enforceInterface("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    boolean zMo65686cx = mo65686cx(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo65686cx ? 1 : 0);
                    return true;
                case 15:
                    parcel.enforceInterface("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    mo65677CH();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.kwad.framework.filedownloader.c.b$a$a, reason: collision with other inner class name */
        public static class C26158a implements InterfaceC14268b {
            public static InterfaceC14268b aCr;
            private IBinder mRemote;

            public C26158a(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
            /* JADX INFO: renamed from: a */
            public final void mo65678a(InterfaceC14267a interfaceC14267a) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    parcelObtain.writeStrongBinder(interfaceC14267a != null ? interfaceC14267a.asBinder() : null);
                    if (this.mRemote.transact(1, parcelObtain, null, 1) || a.m65688CI() == null) {
                        parcelObtain.recycle();
                    } else {
                        a.m65688CI().mo65678a(interfaceC14267a);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
            /* JADX INFO: renamed from: b */
            public final void mo65679b(InterfaceC14267a interfaceC14267a) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    parcelObtain.writeStrongBinder(interfaceC14267a != null ? interfaceC14267a.asBinder() : null);
                    if (this.mRemote.transact(2, parcelObtain, null, 1) || a.m65688CI() == null) {
                        parcelObtain.recycle();
                    } else {
                        a.m65688CI().mo65679b(interfaceC14267a);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
            /* JADX INFO: renamed from: z */
            public final boolean mo65687z(String str, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && a.m65688CI() != null) {
                        return a.m65688CI().mo65687z(str, str2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
            /* JADX INFO: renamed from: b */
            public final void mo65680b(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, C14271b c14271b, boolean z3) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(z2 ? 1 : 0);
                    if (c14271b != null) {
                        parcelObtain.writeInt(1);
                        c14271b.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(z3 ? 1 : 0);
                    try {
                        if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && a.m65688CI() != null) {
                            a.m65688CI().mo65680b(str, str2, z, i, i2, i3, z2, c14271b, z3);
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

            @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
            /* JADX INFO: renamed from: cv */
            public final boolean mo65684cv(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && a.m65688CI() != null) {
                        return a.m65688CI().mo65684cv(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
            public final void pauseAllTasks() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) && a.m65688CI() != null) {
                        a.m65688CI().pauseAllTasks();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
            /* JADX INFO: renamed from: cP */
            public final boolean mo65681cP(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) && a.m65688CI() != null) {
                        return a.m65688CI().mo65681cP(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
            /* JADX INFO: renamed from: cQ */
            public final long mo65682cQ(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(8, parcelObtain, parcelObtain2, 0) && a.m65688CI() != null) {
                        return a.m65688CI().mo65682cQ(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readLong();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
            /* JADX INFO: renamed from: cR */
            public final long mo65683cR(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(9, parcelObtain, parcelObtain2, 0) && a.m65688CI() != null) {
                        return a.m65688CI().mo65683cR(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readLong();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
            /* JADX INFO: renamed from: cw */
            public final byte mo65685cw(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(10, parcelObtain, parcelObtain2, 0) && a.m65688CI() != null) {
                        return a.m65688CI().mo65685cw(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readByte();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
            public final boolean isIdle() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    if (!this.mRemote.transact(11, parcelObtain, parcelObtain2, 0) && a.m65688CI() != null) {
                        return a.m65688CI().isIdle();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
            public final void startForeground(int i, Notification notification) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    parcelObtain.writeInt(i);
                    if (notification != null) {
                        parcelObtain.writeInt(1);
                        notification.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(12, parcelObtain, null, 1) || a.m65688CI() == null) {
                        parcelObtain.recycle();
                    } else {
                        a.m65688CI().startForeground(i, notification);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
            public final void stopForeground(boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (this.mRemote.transact(13, parcelObtain, null, 1) || a.m65688CI() == null) {
                        return;
                    }
                    a.m65688CI().stopForeground(z);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
            /* JADX INFO: renamed from: cx */
            public final boolean mo65686cx(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(14, parcelObtain, parcelObtain2, 0) && a.m65688CI() != null) {
                        return a.m65688CI().mo65686cx(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
            /* JADX INFO: renamed from: CH */
            public final void mo65677CH() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.kwad.framework.filedownloader.i.IFileDownloadIPCService");
                    if (!this.mRemote.transact(15, parcelObtain, parcelObtain2, 0) && a.m65688CI() != null) {
                        a.m65688CI().mo65677CH();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: CI */
        public static InterfaceC14268b m65688CI() {
            return C26158a.aCr;
        }
    }
}
