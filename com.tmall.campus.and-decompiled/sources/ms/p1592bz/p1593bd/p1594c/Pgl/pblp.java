package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblk;

/* JADX INFO: loaded from: classes8.dex */
public final class pblp {

    /* JADX INFO: renamed from: t */
    private final Context f78373t;

    /* JADX INFO: renamed from: vf */
    public final LinkedBlockingQueue<IBinder> f78374vf = new LinkedBlockingQueue<>(1024);

    /* JADX INFO: renamed from: a */
    ServiceConnection f78372a = new pgla();

    public class pgla implements ServiceConnection {
        public pgla() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                pblp.this.f78374vf.put(iBinder);
            } catch (Exception unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public pblp(Context context) {
        this.f78373t = context;
    }

    /* JADX INFO: renamed from: vf */
    public final void m86546vf(pblk.pblb pblbVar) {
        int i = Build.VERSION.SDK_INT;
        if (i != 28 && i < 33) {
            try {
                this.f78373t.getPackageManager().getPackageInfo((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "ab123b", new byte[]{115, 111, 79, 8, 4, 96, 99, 84, 101, 107, 62, 104, 85, 79, 8}), 0);
            } catch (Exception unused) {
            }
            Intent intent = new Intent((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "c519dc", new byte[]{113, 56, 79, 3, 78, 123, 100, 29, 115, 39, 125, 39, 71, 67, 95, 113, 118, 29, 99, 108, 60, 24, 114, 104, 117, 93, 68, 39, 95, 90, 87, 5, 116, 100, 120, 81}));
            intent.setPackage((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "dfcef6", new byte[]{118, 107, 29, 95, 81, 52, 102, 80, 55, 60, 59, 108, 7, 24, 93}));
            if (this.f78373t.bindService(intent, this.f78372a, 1)) {
                try {
                    String strM86507vf = new pbla(this.f78374vf.take()).m86507vf();
                    if (pblbVar != null) {
                        pblbVar.mo86481vf(strM86507vf);
                    }
                } catch (Exception unused2) {
                } catch (Throwable th) {
                    this.f78373t.unbindService(this.f78372a);
                    throw th;
                }
                this.f78373t.unbindService(this.f78372a);
            }
        }
    }
}
