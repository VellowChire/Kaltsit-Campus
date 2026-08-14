package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblk;

/* JADX INFO: loaded from: classes8.dex */
public final class pblt {

    /* JADX INFO: renamed from: a */
    ServiceConnection f78377a = new pgla();

    /* JADX INFO: renamed from: t */
    private final Context f78378t;

    /* JADX INFO: renamed from: vf */
    pblu f78379vf;

    public class pgla implements ServiceConnection {
        public pgla() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            pblt.this.f78379vf = new pblu(iBinder);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public pblt(Context context) {
        this.f78378t = context;
    }

    /* JADX INFO: renamed from: vf */
    public final void m86549vf(pblk.pblb pblbVar) {
        Intent intent = new Intent();
        intent.setClassName((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "b8e8d0", new byte[]{112, 53, 27, 2, 65, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 104, 87, 48, 109, 101, DXNanoExpressionOPCode.MAX_COUNT, 21, 73, 82, 35, 114, 28, 38, 126, 122, 57, 19}), (String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "f452cd", new byte[]{116, 57, 75, 8, 70, 102, 108, 91, 96, 103, 97, InterfaceC5106c.f17082c, 69, 67, 85, 119, 118, 16, 118, 116, 126, 53, 67, 8, 120, 118, 115, 28, 103, 103, 126, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 117, 67, 78, 101, 108, 22, 97}));
        if (this.f78378t.bindService(intent, this.f78377a, 1)) {
            try {
                pblu pbluVar = this.f78379vf;
                if (pbluVar != null) {
                    String strM86550vf = pbluVar.m86550vf();
                    if (pblbVar != null) {
                        pblbVar.mo86481vf(strM86550vf);
                    }
                }
            } catch (Throwable unused) {
            }
            this.f78378t.unbindService(this.f78377a);
        }
    }
}
