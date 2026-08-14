package p007cj.mobile;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public interface _hn extends IInterface {

    /* JADX INFO: renamed from: cj.mobile._hn$_a */
    public static class C1584_a implements _hn {

        /* JADX INFO: renamed from: _a */
        public IBinder f1326_a;

        public C1584_a(IBinder iBinder) {
            this.f1326_a = iBinder;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.f1326_a;
        }
    }

    /* JADX INFO: renamed from: cj.mobile._hn$_b */
    public static abstract class AbstractBinderC1585_b extends Binder implements _hn {

        /* JADX INFO: renamed from: _a */
        public static final /* synthetic */ int f1327_a = 0;
    }
}
