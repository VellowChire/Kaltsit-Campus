package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.byazt.p505ln.C8826qa;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.volcengine.mobsecBiz.matrix.pgla;
import kotlin.p1590io.encoding.Base64;

/* JADX INFO: loaded from: classes8.dex */
public final class pbla implements IInterface {

    /* JADX INFO: renamed from: vf */
    private final IBinder f78347vf;

    public pbla(IBinder iBinder) {
        this.f78347vf = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f78347vf;
    }

    /* JADX INFO: renamed from: vf */
    public final String m86507vf() {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken((String) pgla.m83695a(16777217, 0, 0L, "90fe61", new byte[]{43, Base64.padSymbol, 24, 95, 28, 41, 62, 24, 36, 123, 39, 34, 16, 31, 13, 35, 44, 24, 52, 48, 102, DXNanoExpressionOPCode.MAX_COUNT, 28, 21, 5, 104, 21, 1, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 59, 12, 55, 3, 24, 10, 35, 19, 21, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 59, 60, 59, 19, 24, 12, 52, 9, 20, 37, 35, 33, DXNanoExpressionOPCode.OP_LOAD, 16}));
            this.f78347vf.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            string = parcelObtain2.readString();
        } catch (Throwable th) {
            parcelObtain.recycle();
            parcelObtain2.recycle();
            C8826qa.m41139vf(th);
            string = null;
        }
        parcelObtain.recycle();
        parcelObtain2.recycle();
        return string;
    }
}
