package p007cj.mobile;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface _eh extends IInterface {

    /* JADX INFO: renamed from: cj.mobile._eh$_a */
    public static abstract class AbstractBinderC1516_a extends Binder implements _eh {

        /* JADX INFO: renamed from: _a */
        public static final /* synthetic */ int f841_a = 0;

        /* JADX INFO: renamed from: cj.mobile._eh$_a$_a */
        public static class _a implements _eh {

            /* JADX INFO: renamed from: _a */
            public IBinder f842_a;

            public _a(IBinder iBinder) {
                this.f842_a = iBinder;
            }

            @Override // p007cj.mobile._eh
            /* JADX INFO: renamed from: _a */
            public final String mo611_a(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    parcelObtain.writeString(str);
                    if (!this.f842_a.transact(2, parcelObtain, parcelObtain2, 0)) {
                        int i = AbstractBinderC1516_a.f841_a;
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
                return this.f842_a;
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    String mo611_a(String str);
}
