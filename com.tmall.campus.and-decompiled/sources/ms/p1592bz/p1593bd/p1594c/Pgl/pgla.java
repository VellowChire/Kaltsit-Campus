package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.p1590io.encoding.Base64;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblk;

/* JADX INFO: loaded from: classes8.dex */
public final class pgla {

    /* JADX INFO: renamed from: t */
    private final Context f78406t;

    /* JADX INFO: renamed from: vf */
    public final LinkedBlockingQueue<IBinder> f78407vf = new LinkedBlockingQueue<>(1024);

    /* JADX INFO: renamed from: a */
    ServiceConnection f78405a = new ServiceConnectionC26329pgla();

    /* JADX INFO: renamed from: ms.bz.bd.c.Pgl.pgla$pgla, reason: collision with other inner class name */
    public class ServiceConnectionC26329pgla implements ServiceConnection {
        public ServiceConnectionC26329pgla() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                pgla.this.f78407vf.put(iBinder);
            } catch (Exception unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public pgla(Context context) {
        this.f78406t = context;
    }

    /* JADX INFO: renamed from: vf */
    public final void m86569vf(pblk.pblb pblbVar) {
        try {
            this.f78406t.getPackageManager().getPackageInfo((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "e5f052", new byte[]{119, 56, 24, 10, 11, 54, 115, 7, 121, 109, 103, 54, 91, 119, 31, 53, 118, 24, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 109, 113, 57, 1, 69, 24, 60, 66, Base64.padSymbol, 19}), 0);
        } catch (Exception unused) {
        }
        Intent intent = new Intent();
        intent.setAction((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "366278", new byte[]{33, 59, 72, 8, 9, 60, 37, 4, 41, 111, DXNanoExpressionOPCode.OP_LOAD, 53, 11, 71, 11, 59, 57, 24, 105, 44, 3, 23, 102, 99, 59, 28, 15, DXNanoExpressionOPCode.MAX_COUNT, 78, 70}));
        intent.setComponent(new ComponentName((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "b5cfb4", new byte[]{112, 56, 29, 92, 92, 48, 116, 7, 124, 59, 96, 54, 94, 33, 72, DXNanoExpressionOPCode.MAX_COUNT, 113, 24, 55, 59, 118, 57, 4, 19, 79, 58, 69, Base64.padSymbol, 22}), (String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "72fab2", new byte[]{37, InterfaceC5106c.f17082c, 24, 91, 92, 54, 33, 0, 121, 60, 53, DXNanoExpressionOPCode.OP_LOAD, 91, 38, 72, 53, 36, 31, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 60, 35, 62, 1, 20, 79, 60, 16, 58, 19, ByteCompanionObject.MAX_VALUE, 21, 37, 5, 5, 81, 32, 57, 22, 57, 37, 39, 34, 12, DXNanoExpressionOPCode.OP_LOAD, 116, 1, 7, 22, 37, 39, 47, DXNanoExpressionOPCode.MAX_COUNT, 16})));
        if (this.f78406t.bindService(intent, this.f78405a, 1)) {
            try {
                String strM86508vf = new pblb(this.f78407vf.take()).m86508vf();
                if (pblbVar != null) {
                    pblbVar.mo86481vf(strM86508vf);
                }
            } catch (Exception unused2) {
            } catch (Throwable th) {
                this.f78406t.unbindService(this.f78405a);
                throw th;
            }
            this.f78406t.unbindService(this.f78405a);
        }
    }
}
