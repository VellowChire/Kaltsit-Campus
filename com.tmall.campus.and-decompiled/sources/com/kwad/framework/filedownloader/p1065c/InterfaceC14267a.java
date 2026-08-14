package com.kwad.framework.filedownloader.p1065c;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.kwad.framework.filedownloader.message.MessageSnapshot;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.c.a */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC14267a extends IInterface {
    /* JADX INFO: renamed from: q */
    void mo65674q(MessageSnapshot messageSnapshot);

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.c.a$a */
    public static abstract class a extends Binder implements InterfaceC14267a {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public a() {
            attachInterface(this, "com.kwad.framework.filedownloader.i.IFileDownloadIPCCallback");
        }

        /* JADX INFO: renamed from: c */
        public static InterfaceC14267a m65676c(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.kwad.framework.filedownloader.i.IFileDownloadIPCCallback");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC14267a)) {
                return (InterfaceC14267a) iInterfaceQueryLocalInterface;
            }
            return new C26157a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface("com.kwad.framework.filedownloader.i.IFileDownloadIPCCallback");
                mo65674q(parcel.readInt() != 0 ? MessageSnapshot.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (i == 1598968902) {
                parcel2.writeString("com.kwad.framework.filedownloader.i.IFileDownloadIPCCallback");
                return true;
            }
            return super.onTransact(i, parcel, parcel2, i2);
        }

        /* JADX INFO: renamed from: com.kwad.framework.filedownloader.c.a$a$a, reason: collision with other inner class name */
        public static class C26157a implements InterfaceC14267a {
            public static InterfaceC14267a aCq;
            private IBinder mRemote;

            public C26157a(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14267a
            /* JADX INFO: renamed from: q */
            public final void mo65674q(MessageSnapshot messageSnapshot) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.kwad.framework.filedownloader.i.IFileDownloadIPCCallback");
                    if (messageSnapshot != null) {
                        parcelObtain.writeInt(1);
                        messageSnapshot.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(1, parcelObtain, null, 1) || a.m65675CG() == null) {
                        parcelObtain.recycle();
                    } else {
                        a.m65675CG().mo65674q(messageSnapshot);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: CG */
        public static InterfaceC14267a m65675CG() {
            return C26157a.aCq;
        }
    }
}
