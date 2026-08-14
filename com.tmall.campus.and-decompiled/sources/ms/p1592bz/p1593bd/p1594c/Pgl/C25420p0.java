package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.view.InputDeviceCompat;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.util.HashMap;
import java.util.Map;
import ms.p1592bz.p1593bd.p1594c.Pgl.C25423q0;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.p0 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25420p0 implements C25423q0.pgla {

    /* JADX INFO: renamed from: a */
    private final Context f78338a;

    /* JADX INFO: renamed from: t */
    private final pblv f78339t;

    /* JADX INFO: renamed from: vf */
    private final long f78340vf;

    public C25420p0(pblv pblvVar, Context context, long j) {
        if (context == null) {
            throw new NullPointerException("context could not be null");
        }
        this.f78339t = pblvVar;
        this.f78338a = context.getApplicationContext();
        this.f78340vf = j;
    }

    @Override // ms.p1592bz.p1593bd.p1594c.Pgl.C25423q0.pgla
    public final Map<String, String> getFeatureHash(String str, byte[] bArr) {
        HashMap map = new HashMap();
        if (str != null && str.length() != 0) {
            long j = this.f78340vf;
            int i = pblz.f78404vf;
            String[] strArr = (String[]) pgla.m83695a(33554438, 0, j, str, bArr);
            if (strArr != null && strArr.length % 2 == 0) {
                for (int i2 = 0; i2 < strArr.length; i2 += 2) {
                    String str2 = strArr[i2];
                    String str3 = strArr[i2 + 1];
                    if (str2 != null && str3 != null) {
                        map.put(str2, str3);
                    }
                }
            }
        }
        return map;
    }

    @Override // ms.p1592bz.p1593bd.p1594c.Pgl.C25423q0.pgla
    public final String getToken() {
        long j = this.f78340vf;
        if (j == -1) {
            return "";
        }
        int i = pblz.f78404vf;
        return (String) pgla.m83695a(33554439, 0, j, null, null);
    }

    @Override // ms.p1592bz.p1593bd.p1594c.Pgl.C25423q0.pgla
    public final void report(String str) {
        if (this.f78340vf == -1 || TextUtils.isEmpty(str)) {
            return;
        }
        long j = this.f78340vf;
        Context context = this.f78338a;
        int i = pblz.f78404vf;
        pgla.m83695a(InputDeviceCompat.SOURCE_HDMI, 0, j, str, context);
    }

    @Override // ms.p1592bz.p1593bd.p1594c.Pgl.C25423q0.pgla
    public final void setBDDeviceID(String str) {
        this.f78339t.f78385d = str;
        long j = this.f78340vf;
        if (j != -1) {
            Context context = this.f78338a;
            int i = pblz.f78404vf;
            pgla.m83695a(33554437, 0, j, str, context);
        }
    }

    @Override // ms.p1592bz.p1593bd.p1594c.Pgl.C25423q0.pgla
    public final void setCollectMode(int i) {
        long j = this.f78340vf;
        if (j != -1) {
            int i2 = pblz.f78404vf;
            pgla.m83695a(33554441, i, j, null, null);
        }
    }

    @Override // ms.p1592bz.p1593bd.p1594c.Pgl.C25423q0.pgla
    public final void setDeviceID(String str) {
        this.f78339t.f78384c = str;
        long j = this.f78340vf;
        if (j != -1) {
            Context context = this.f78338a;
            int i = pblz.f78404vf;
            pgla.m83695a(33554434, 0, j, str, context);
        }
    }

    @Override // ms.p1592bz.p1593bd.p1594c.Pgl.C25423q0.pgla
    public final void setInstallID(String str) {
        this.f78339t.f78386e = str;
        long j = this.f78340vf;
        if (j != -1) {
            Context context = this.f78338a;
            int i = pblz.f78404vf;
            pgla.m83695a(33554435, 0, j, str, context);
        }
    }
}
