package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.volcengine.mobsecBiz.matrix.pgla;

/* JADX INFO: loaded from: classes8.dex */
public final class pblb implements IInterface {

    /* JADX INFO: renamed from: vf */
    private final IBinder f78348vf;

    public pblb(IBinder iBinder) {
        this.f78348vf = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f78348vf;
    }

    /* JADX INFO: renamed from: vf */
    public final String m86508vf() {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken((String) pgla.m83695a(16777217, 0, 0L, "7b1f8e", new byte[]{37, 111, 79, 92, 6, 97, 33, 80, 46, 59, 53, 97, 12, 33, 18, 98, 36, 79, 101, 59, 35, 110, 86, 19, 21, 107, 16, 106, 68, 120, 15, 68, 75, 22, 38, 123, 48, 79, 73, 56, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 101, 80, 20, 6, 113, DXNanoExpressionOPCode.OP_LOAD}));
            this.f78348vf.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            string = parcelObtain2.readString();
        } catch (Throwable unused) {
            parcelObtain.recycle();
            parcelObtain2.recycle();
            string = null;
        }
        parcelObtain.recycle();
        parcelObtain2.recycle();
        return string;
    }
}
