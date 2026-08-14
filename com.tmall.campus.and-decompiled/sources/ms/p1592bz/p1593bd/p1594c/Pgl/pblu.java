package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.byazt.p505ln.C8826qa;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.volcengine.mobsecBiz.matrix.pgla;

/* JADX INFO: loaded from: classes8.dex */
public final class pblu implements IInterface {

    /* JADX INFO: renamed from: vf */
    private final IBinder f78381vf;

    public pblu(IBinder iBinder) {
        this.f78381vf = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public final String m86550vf() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            try {
                parcelObtain.writeInterfaceToken((String) pgla.m83695a(16777217, 0, 0L, "88ccbe", new byte[]{42, 53, 29, 89, 71, 103, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 87, 54, 54, InterfaceC5106c.f17082c, DXNanoExpressionOPCode.MAX_COUNT, 19, 18, 84, 118, 40, 28, 32, 37, 32, 57, 21, 89, 116, 86, 62, 15, 59, 48, 44, DXNanoExpressionOPCode.MAX_COUNT, 20, 62, 83, 102, 62, 11, 52, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 42, InterfaceC5106c.f17082c}));
                this.f78381vf.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                parcelObtain2.recycle();
                parcelObtain.recycle();
                return null;
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
