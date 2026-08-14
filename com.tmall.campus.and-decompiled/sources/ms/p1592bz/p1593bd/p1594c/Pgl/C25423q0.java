package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.view.InputDeviceCompat;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.volcengine.mobsecBiz.metasec.listener.PglITokenObserver;
import com.volcengine.mobsecBiz.metasec.p1585ml.PglMSManager;
import com.volcengine.mobsecBiz.metasec.p1585ml.PglMSManagerUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONArray;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.q0 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25423q0 {

    /* JADX INFO: renamed from: a */
    private static volatile boolean f78409a = false;

    /* JADX INFO: renamed from: vf */
    public static final /* synthetic */ int f78412vf = 0;

    /* JADX INFO: renamed from: t */
    private static final ConcurrentHashMap f78411t = new ConcurrentHashMap();

    /* JADX INFO: renamed from: dt */
    private static CopyOnWriteArraySet f78410dt = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: ms.bz.bd.c.Pgl.q0$pgla */
    public interface pgla {
        Map<String, String> getFeatureHash(String str, byte[] bArr);

        String getToken();

        void report(String str);

        void setBDDeviceID(String str);

        void setCollectMode(int i);

        void setDeviceID(String str);

        void setInstallID(String str);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C25420p0 m86570a(String str) {
        if (str == null) {
            throw new NullPointerException((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "2284cd", new byte[]{34, 32, 91, 105, 120, DXNanoExpressionOPCode.MAX_COUNT, 60, 6, 122, 112, 99, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 78, 0, 79, 118, 37}));
        }
        if (!f78409a) {
            return null;
        }
        int i = pblz.f78404vf;
        Object objM83695a = com.volcengine.mobsecBiz.matrix.pgla.m83695a(67108866, 0, 0L, str, null);
        if (objM83695a == null) {
            return null;
        }
        pblv pblvVar = (pblv) f78411t.get(str);
        if (pblvVar == null) {
            return null;
        }
        return new C25420p0(pblvVar, pblw.m86553vf().m86554a(), ((Long) objM83695a).longValue());
    }

    /* JADX INFO: renamed from: t */
    public static void m86571t(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "d42e40", new byte[]{122, 56, 115, 20, 27, 40, 117, 1, 69, 60, 123, InterfaceC5106c.f17082c, 82, 25, 75, DXNanoExpressionOPCode.MAX_COUNT, 104, 30, 102, 59, 53, 123, 12, 92, 75});
        Iterator it = f78410dt.iterator();
        while (it.hasNext()) {
            ((PglITokenObserver) it.next()).onTokenLoaded(str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m86573vf(String str) {
        if (pblw.m86553vf().m86554a() != null) {
            pblv pblvVar = (pblv) f78411t.get(str);
            if (m86570a(str) != null && pblvVar != null) {
                f78410dt.addAll(pblvVar.f78397p);
                PglMSManager pglMSManager = PglMSManagerUtils.get(str);
                if (pglMSManager != null) {
                    pglMSManager.report((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "c029e4", new byte[]{77, 59, 79, 68, 78, 28, 114, 20, 115, 102, 96, 38}));
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized boolean m86574vf(Context context, pblv pblvVar) {
        try {
            if (context == null) {
                throw new NullPointerException((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "d8dc29", new byte[]{118, 53, 25, 3, 8, 54, 115, 89, 54, 60, 96, 54, 19, 87, 3, 33, 115, 89, 55, 54, 53, 52, 2, 27, 1}));
            }
            if (pblvVar == null) {
                throw new NullPointerException((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "cc6d77", new byte[]{113, 110, 75, 22, 1, 39, 32, 65, 104, 33, 126, 101, 5, 30, 7, 52, 32, InterfaceC5106c.f17081b, 98, 116, 124, 116, 73, 28}));
            }
            String str = pblvVar.f78382a;
            String str2 = (str == null || str.length() <= 0) ? pblvVar.f78388g : pblvVar.f78382a;
            if (str2 == null || str2.length() <= 0) {
                throw new NullPointerException((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "5895b9", new byte[]{37, 42, 90, 104, 121, 110, 59, 12, 123, 113, 100, 56, 79, 1, 78, 43, 34}));
            }
            if (!f78409a) {
                synchronized (C25423q0.class) {
                    try {
                        if (!f78409a) {
                            m86572vf(context);
                            f78409a = true;
                        }
                    } finally {
                    }
                }
            }
            if (f78411t.containsKey(str2)) {
                return false;
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(pblv.m86551a(pblvVar.f78382a));
            jSONArray.put(pblv.m86551a(pblvVar.f78389h));
            jSONArray.put(pblv.m86551a(pblvVar.f78388g));
            jSONArray.put(pblv.m86551a(pblvVar.f78390i));
            jSONArray.put(pblv.m86551a(C25430s1.m86596vf()));
            jSONArray.put(pblv.m86551a(pblvVar.f78383b));
            jSONArray.put(pblv.m86551a(pblvVar.f78384c));
            jSONArray.put(pblv.m86551a(pblvVar.f78385d));
            jSONArray.put(pblv.m86551a(pblvVar.f78386e));
            jSONArray.put(pblv.m86551a(pblvVar.f78387f));
            jSONArray.put(String.valueOf(pblvVar.f78392k));
            jSONArray.put(String.valueOf(pblvVar.f78393l));
            jSONArray.put(String.valueOf(pblvVar.f78394m));
            JSONArray jSONArray2 = new JSONArray();
            for (Map.Entry<String, String> entry : pblvVar.f78395n.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey())) {
                    jSONArray2.put(pblv.m86551a(entry.getKey()));
                    jSONArray2.put(pblv.m86551a(entry.getValue()));
                }
            }
            jSONArray.put(jSONArray2);
            JSONArray jSONArray3 = new JSONArray();
            for (Map.Entry entry2 : pblvVar.f78396o.entrySet()) {
                if (!TextUtils.isEmpty((CharSequence) entry2.getKey())) {
                    if (((String) entry2.getKey()).equals("kOA1") && TextUtils.equals((CharSequence) entry2.getValue(), "1")) {
                        C25385d1.f78317vf = false;
                        C25385d1.f78315a = pblvVar.f78391j;
                    }
                    jSONArray3.put(pblv.m86551a(entry2.getKey()));
                    jSONArray3.put(pblv.m86551a(entry2.getValue()));
                }
            }
            jSONArray.put(jSONArray3);
            String string = jSONArray.toString();
            int i = pblz.f78404vf;
            if (!((Boolean) com.volcengine.mobsecBiz.matrix.pgla.m83695a(67108865, 0, 0L, string, null)).booleanValue()) {
                return false;
            }
            f78411t.put(str2, pblvVar);
            C25427r1.m86592vf(context).m86595vf();
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m86572vf(Context context) {
        if (!f78409a) {
            Context applicationContext = context.getApplicationContext();
            pblw.m86553vf().m86555vf(applicationContext);
            C25397h1.m86486vf(applicationContext);
            com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "a0b5d8", new byte[]{62, InterfaceC5106c.f17082c, 2});
            pblz.m86568vf(16777218, new C25404k());
            pblz.m86568vf(16777217, new C25437v());
            com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "1164aa", new byte[]{110, 62, 65});
            pblz.m86568vf(16777219, new C25393g0());
            pblz.m86568vf(16777221, new C25402j0());
            pblz.m86568vf(16777222, new C25405k0());
            pblz.m86568vf(16777223, new C25408l0());
            pblz.m86568vf(16777224, new C25411m0());
            pblz.m86568vf(16777225, new C25414n0());
            pblz.m86568vf(16777226, new C25417o0());
            pblz.m86568vf(16777228, new C25373a());
            pblz.m86568vf(InputDeviceCompat.SOURCE_JOYSTICK, new C25377b());
            pblz.m86568vf(16777233, new C25380c());
            pblz.m86568vf(16777235, new C25383d());
            pblz.m86568vf(16777238, new C25386e());
            pblz.m86568vf(16777239, new C25389f());
            pblz.m86568vf(16777241, new C25392g());
            pblz.m86568vf(16777242, new C25395h());
            pblz.m86568vf(16777243, new C25398i());
            pblz.m86568vf(16777244, new C25401j());
            pblz.m86568vf(16777245, new C25407l());
            pblz.m86568vf(16777246, new C25410m());
            pblz.m86568vf(16777247, new C25413n());
            pblz.m86568vf(16777248, new C25416o());
            pblz.m86568vf(16777249, new C25419p());
            pblz.m86568vf(16777250, new C25422q());
            pblz.m86568vf(16777251, new C25425r());
            pblz.m86568vf(16777240, new C25428s());
            pblz.m86568vf(16777252, new C25431t());
            pblz.m86568vf(16777253, new C25434u());
            pblz.m86568vf(16777254, new C25440w());
            pblz.m86568vf(16777255, new C25443x());
            pblz.m86568vf(16777256, new C25446y());
            pblz.m86568vf(16777257, new C25449z());
            pblz.m86568vf(16777317, new C25374a0());
            pblz.m86568vf(16777318, new C25378b0());
            pblz.m86568vf(16777261, new C25381c0());
            pblz.m86568vf(16777266, new C25384d0());
            pblz.m86568vf(16777319, new C25387e0());
            pblz.m86568vf(16777259, new C25390f0());
            pblz.m86568vf(16777262, new C25396h0());
            pblz.m86568vf(33554435, new C25399i0());
            C25447y0.m86603vf();
            C25450z0.m86605vf();
            com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777219, 0, 0L, null, applicationContext);
            f78409a = true;
        }
    }
}
