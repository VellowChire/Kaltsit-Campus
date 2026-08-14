package p007cj.mobile;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface _er extends IInterface {

    /* JADX INFO: renamed from: cj.mobile._er$_a */
    public static abstract class AbstractBinderC1518_a extends Binder implements _er {

        /* JADX INFO: renamed from: _a */
        public static final /* synthetic */ int f845_a = 0;

        /* JADX INFO: renamed from: cj.mobile._er$_a$_a */
        public static class _a implements _er {

            /* JADX INFO: renamed from: _a */
            public IBinder f846_a;

            public _a(IBinder iBinder) {
                this.f846_a = iBinder;
            }

            @Override // p007cj.mobile._er
            /* JADX INFO: renamed from: _a */
            public final String mo630_a() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.android.creator.IdsSupplier");
                    if (!this.f846_a.transact(3, parcelObtain, parcelObtain2, 0)) {
                        int i = AbstractBinderC1518_a.f845_a;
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
                return this.f846_a;
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    String mo630_a();
}
