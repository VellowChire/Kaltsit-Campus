package com.unionpay.tsmservice.p1579mi.mini;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.unionpay.tsmservice.p1579mi.mini.ITsmCallback;
import com.unionpay.tsmservice.p1579mi.mini.ITsmProgressCallback;

/* JADX INFO: loaded from: classes8.dex */
public interface ITsmServiceMini extends IInterface {

    public abstract class Stub extends Binder implements ITsmServiceMini {

        /* JADX INFO: renamed from: com.unionpay.tsmservice.mi.mini.ITsmServiceMini$Stub$a */
        final class C23876a implements ITsmServiceMini {

            /* JADX INFO: renamed from: a */
            public static ITsmServiceMini f75438a;

            /* JADX INFO: renamed from: b */
            private IBinder f75439b;

            public C23876a(IBinder iBinder) {
                this.f75439b = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f75439b;
            }

            @Override // com.unionpay.tsmservice.p1579mi.mini.ITsmServiceMini
            public final int commonInterface(String str, String str2, ITsmCallback iTsmCallback, ITsmProgressCallback iTsmProgressCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.unionpay.tsmservice.mi.mini.ITsmServiceMini");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStrongBinder(iTsmCallback != null ? iTsmCallback.asBinder() : null);
                    parcelObtain.writeStrongBinder(iTsmProgressCallback != null ? iTsmProgressCallback.asBinder() : null);
                    if (!this.f75439b.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        int iCommonInterface = Stub.getDefaultImpl().commonInterface(str, str2, iTsmCallback, iTsmProgressCallback);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return iCommonInterface;
                    }
                    parcelObtain2.readException();
                    int i = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.unionpay.tsmservice.mi.mini.ITsmServiceMini");
        }

        public static ITsmServiceMini asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.unionpay.tsmservice.mi.mini.ITsmServiceMini");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ITsmServiceMini)) ? new C23876a(iBinder) : (ITsmServiceMini) iInterfaceQueryLocalInterface;
        }

        public static ITsmServiceMini getDefaultImpl() {
            return C23876a.f75438a;
        }

        public static boolean setDefaultImpl(ITsmServiceMini iTsmServiceMini) {
            if (C23876a.f75438a != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iTsmServiceMini == null) {
                return false;
            }
            C23876a.f75438a = iTsmServiceMini;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.unionpay.tsmservice.mi.mini.ITsmServiceMini");
                return true;
            }
            parcel.enforceInterface("com.unionpay.tsmservice.mi.mini.ITsmServiceMini");
            int iCommonInterface = commonInterface(parcel.readString(), parcel.readString(), ITsmCallback.Stub.asInterface(parcel.readStrongBinder()), ITsmProgressCallback.Stub.asInterface(parcel.readStrongBinder()));
            parcel2.writeNoException();
            parcel2.writeInt(iCommonInterface);
            return true;
        }
    }

    int commonInterface(String str, String str2, ITsmCallback iTsmCallback, ITsmProgressCallback iTsmProgressCallback);
}
