package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.Signature;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import java.security.MessageDigest;
import kotlin.p1590io.encoding.Base64;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblk;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.e1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25388e1 {

    /* JADX INFO: renamed from: a */
    private final Context f78321a;

    /* JADX INFO: renamed from: dt */
    private C25391f1 f78322dt;

    /* JADX INFO: renamed from: t */
    private String f78323t;

    /* JADX INFO: renamed from: vf */
    ServiceConnection f78324vf;

    /* JADX INFO: renamed from: ms.bz.bd.c.Pgl.e1$pgla */
    public class pgla implements ServiceConnection {
        public pgla() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C25388e1.this.f78322dt = new C25391f1(iBinder);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            C25388e1.this.f78322dt = null;
        }
    }

    public C25388e1(Context context) {
        com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "8ea24d", new byte[]{6, 82, 59, 98});
        this.f78324vf = new pgla();
        this.f78321a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0069  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m86482vf(C25391f1 c25391f1, String str) {
        Signature[] signatureArr;
        String string;
        String packageName = this.f78321a.getPackageName();
        String string2 = null;
        if (this.f78323t == null) {
            try {
                signatureArr = this.f78321a.getPackageManager().getPackageInfo(packageName, 64).signatures;
            } catch (Exception unused) {
                signatureArr = null;
            }
            if (signatureArr == null || signatureArr.length <= 0) {
                string = null;
                this.f78323t = string;
            } else {
                byte[] byteArray = signatureArr[0].toByteArray();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "f67ad6", new byte[]{68, 28, 101, 68}));
                    if (messageDigest != null) {
                        byte[] bArrDigest = messageDigest.digest(byteArray);
                        StringBuilder sb = new StringBuilder();
                        for (byte b : bArrDigest) {
                            sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
                        }
                        string = sb.toString();
                    }
                } catch (Exception unused2) {
                }
                this.f78323t = string;
            }
        }
        String str2 = this.f78323t;
        c25391f1.getClass();
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            try {
                parcelObtain.writeInterfaceToken((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "4e77bc", new byte[]{38, 104, 73, 13, 85, 113, 46, 80, 103, 119, 107, 104, 84, 70, 83, 125, DXNanoExpressionOPCode.MAX_COUNT, 10, 79, 72, 53, 98, 74, 106, 121}));
                parcelObtain.writeString(packageName);
                parcelObtain.writeString(str2);
                parcelObtain.writeString(str);
                c25391f1.f78326vf.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                string2 = parcelObtain2.readString();
            } catch (Exception unused3) {
                com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "d4e50b", new byte[]{122, 38, 31});
            }
            return string2;
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }

    /* JADX INFO: renamed from: vf */
    public final void m86484vf(pblk.pblb pblbVar) {
        boolean z = false;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "c79b4c", new byte[]{81, 52, 68, 24, 4, 96, 32, 4, 125, 60, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 58, 68, 86, 38, 117, 105, 24, 92, 58, 96, 48, 75, 18}));
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "d01b79", new byte[]{118, Base64.padSymbol, 79, 88, 0, 43, 126, 5, 97, 34, 59, Base64.padSymbol, 82, 19, 6, 39, 99}), (String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "126c53", new byte[]{35, InterfaceC5106c.f17082c, 72, 89, 2, 33, 43, 7, 102, 35, 110, InterfaceC5106c.f17082c, 85, 18, 4, 45, 54, 93, 78, 55, 37, 62, 81, 30, 12, Base64.padSymbol, 1, 22, 117, 37, 41, DXNanoExpressionOPCode.MAX_COUNT, InterfaceC5106c.f17081b})));
        intent.setAction((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "9aa7f0", new byte[]{41, 96, 6, 74, 86, 41, 116, 67, InterfaceC5106c.f17082c, 106, 102, 107, 23, 90, 77, 38, 42, 14, InterfaceC5106c.f17082c, 119, 45, 109, 27, 71, 23, 8, 10, 101, 30, 88, 1, 71, 45, 112, 124, 21, 12, 105, 19, 66}));
        if (this.f78321a.bindService(intent, this.f78324vf, 1)) {
            try {
                try {
                    SystemClock.sleep(C3774b.f5560a);
                } catch (Exception unused) {
                }
                C25391f1 c25391f1 = this.f78322dt;
                if (c25391f1 != null) {
                    String strM86482vf = m86482vf(c25391f1, (String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "2d3ffa", new byte[]{12, 83, 105, 54}));
                    if (pblbVar != null) {
                        pblbVar.mo86481vf(strM86482vf);
                    }
                }
            } catch (Throwable unused2) {
                z = true;
                try {
                    com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "00fb13", new byte[]{46, 34});
                } finally {
                    if (z) {
                        this.f78321a.unbindService(this.f78324vf);
                    }
                }
            }
        }
    }
}
