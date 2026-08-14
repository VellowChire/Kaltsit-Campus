package p007cj.mobile;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.anythink.odopt.p222a.p223a.InterfaceC5561j;
import p007cj.mobile._e5;

/* JADX INFO: loaded from: classes.dex */
public final class _el implements IInterface {

    /* JADX INFO: renamed from: _a */
    public IBinder f844_a;

    public _el(IBinder iBinder) {
        this.f844_a = iBinder;
    }

    /* JADX INFO: renamed from: _a */
    public final void m614_a(_e5.BinderC1509_a binderC1509_a) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC5561j.f20235a);
            if (binderC1509_a == null) {
                binderC1509_a = null;
            }
            parcelObtain.writeStrongBinder(binderC1509_a);
            this.f844_a.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } catch (Exception unused) {
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th;
        }
        parcelObtain2.recycle();
        parcelObtain.recycle();
    }

    /* JADX INFO: renamed from: _a */
    public final void m615_a(_e5.BinderC1510_b binderC1510_b) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC5561j.f20235a);
            if (binderC1510_b == null) {
                binderC1510_b = null;
            }
            parcelObtain.writeStrongBinder(binderC1510_b);
            this.f844_a.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } catch (Exception unused) {
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th;
        }
        parcelObtain2.recycle();
        parcelObtain.recycle();
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f844_a;
    }
}
