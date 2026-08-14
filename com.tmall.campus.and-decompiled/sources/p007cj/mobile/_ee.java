package p007cj.mobile;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface _ee extends IInterface {

    /* JADX INFO: renamed from: cj.mobile._ee$_a */
    public static abstract class AbstractBinderC1515_a extends Binder implements _ee {

        /* JADX INFO: renamed from: _a */
        public static final /* synthetic */ int f839_a = 0;

        /* JADX INFO: renamed from: cj.mobile._ee$_a$_a */
        public static class _a implements _ee {

            /* JADX INFO: renamed from: _a */
            public IBinder f840_a;

            public _a(IBinder iBinder) {
                this.f840_a = iBinder;
            }

            @Override // p007cj.mobile._ee
            /* JADX INFO: renamed from: _b */
            public final String mo609_b() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    if (!this.f840_a.transact(1, parcelObtain, parcelObtain2, 0)) {
                        int i = AbstractBinderC1515_a.f839_a;
                    }
                    parcelObtain2.readException();
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return string;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f840_a;
            }
        }
    }

    /* JADX INFO: renamed from: _b */
    String mo609_b();
}
