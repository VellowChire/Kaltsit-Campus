package ms.p1592bz.p1593bd.p1594c.Pgl;

import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class pblx extends pblz.pgla {

    /* JADX INFO: renamed from: vf */
    private static pblx f78400vf;

    public static class pgla {

        /* JADX INFO: renamed from: a */
        private String f78401a;

        /* JADX INFO: renamed from: vf */
        private long f78402vf;

        /* JADX INFO: renamed from: a */
        public final void m86559a(String str, int i) {
            pblx pblxVarM86556vf = pblx.m86556vf();
            if (pblxVarM86556vf == null) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.f78402vf;
            pblxVarM86556vf.mo86530a(jCurrentTimeMillis - j, j, this.f78401a, str, i);
        }

        /* JADX INFO: renamed from: vf */
        public final void m86560vf(String str) {
            this.f78401a = str;
            this.f78402vf = System.currentTimeMillis();
        }

        /* JADX INFO: renamed from: vf */
        public final void m86561vf(String str, int i) {
            pblx pblxVarM86556vf = pblx.m86556vf();
            if (pblxVarM86556vf == null) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.f78402vf;
            pblxVarM86556vf.mo86531vf(jCurrentTimeMillis - j, j, this.f78401a, str, i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized pblx m86556vf() {
        return f78400vf;
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m86557vf(pblx pblxVar) {
        f78400vf = pblxVar;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo86530a(long j, long j2, String str, String str2, int i);

    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    /* JADX INFO: renamed from: vf */
    public final Object mo86558vf(int i, int i2, long j, String str, Object obj) throws Throwable {
        if (i == 131073) {
            if (str == null || !mo86533vf(str)) {
                return null;
            }
            return (String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "5838bc", new byte[]{11, 17});
        }
        if (i == 131074) {
            String[] strArr = (String[]) obj;
            if (str != null && strArr != null && strArr.length != 0) {
                mo86532vf(str, new JSONObject(strArr[0]), new JSONObject(strArr[1]), new JSONObject(strArr[2]));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public abstract void mo86531vf(long j, long j2, String str, String str2, int i);

    /* JADX INFO: renamed from: vf */
    public abstract void mo86532vf(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);

    /* JADX INFO: renamed from: vf */
    public abstract boolean mo86533vf(String str);
}
