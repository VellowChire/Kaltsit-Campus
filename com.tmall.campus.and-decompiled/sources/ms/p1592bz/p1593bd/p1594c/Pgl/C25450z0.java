package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.lang.reflect.Method;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.z0 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25450z0 {

    /* JADX INFO: renamed from: ms.bz.bd.c.Pgl.z0$pblb */
    public class pblb extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        /* JADX INFO: renamed from: vf */
        public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
            C25385d1.m86478vf(pblw.m86553vf().m86554a());
            return null;
        }
    }

    /* JADX INFO: renamed from: ms.bz.bd.c.Pgl.z0$pblc */
    public class pblc extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        /* JADX INFO: renamed from: vf */
        public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
            return C25385d1.m86478vf(pblw.m86553vf().m86554a()).m86480vf();
        }
    }

    /* JADX INFO: renamed from: ms.bz.bd.c.Pgl.z0$pbld */
    public class pbld extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        /* JADX INFO: renamed from: vf */
        public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
            return C25412m1.m86492a(pblw.m86553vf().m86554a());
        }
    }

    /* JADX INFO: renamed from: ms.bz.bd.c.Pgl.z0$pble */
    public class pble extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        /* JADX INFO: renamed from: vf */
        public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
            return C25409l1.m86491vf(pblw.m86553vf().m86554a());
        }
    }

    /* JADX INFO: renamed from: ms.bz.bd.c.Pgl.z0$pblf */
    public class pblf extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        /* JADX INFO: renamed from: vf */
        public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
            return DXBindingXConstant.f71227NP;
        }
    }

    /* JADX INFO: renamed from: ms.bz.bd.c.Pgl.z0$pblg */
    public class pblg extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        /* JADX INFO: renamed from: vf */
        public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
            return DXBindingXConstant.f71227NP;
        }
    }

    /* JADX INFO: renamed from: ms.bz.bd.c.Pgl.z0$pblh */
    public class pblh extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        /* JADX INFO: renamed from: vf */
        public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
            return C25406k1.m86490vf(pblw.m86553vf().m86554a());
        }
    }

    /* JADX INFO: renamed from: ms.bz.bd.c.Pgl.z0$pbli */
    public class pbli extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        /* JADX INFO: renamed from: vf */
        public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
            return C25406k1.m86489a(pblw.m86553vf().m86554a());
        }
    }

    /* JADX INFO: renamed from: ms.bz.bd.c.Pgl.z0$pblj */
    public class pblj extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        /* JADX INFO: renamed from: vf */
        public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
            return ms.p1592bz.p1593bd.p1594c.Pgl.pblh.m86526vf();
        }
    }

    /* JADX INFO: renamed from: ms.bz.bd.c.Pgl.z0$pblk */
    public class pblk extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        /* JADX INFO: renamed from: vf */
        public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
            return C25415n1.m86494vf(pblw.m86553vf().m86554a());
        }
    }

    /* JADX INFO: renamed from: ms.bz.bd.c.Pgl.z0$pbll */
    public class pbll extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        /* JADX INFO: renamed from: vf */
        public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
            String str2;
            String str3;
            StringBuilder sb;
            String strTrim = "0";
            String strTrim2 = "null";
            try {
                WifiInfo connectionInfo = ((WifiManager) pblw.m86553vf().m86554a().getSystemService(UtilityImpl.NET_TYPE_WIFI)).getConnectionInfo();
                Class<?> cls = connectionInfo.getClass();
                Method declaredMethod = cls.getDeclaredMethod(new String(pblr.m86547vf("6765744253534944")), new Class[0]);
                declaredMethod.setAccessible(true);
                str2 = (String) declaredMethod.invoke(connectionInfo, new Object[0]);
                try {
                    Method declaredMethod2 = cls.getDeclaredMethod(new String(pblr.m86547vf("67657453534944")), new Class[0]);
                    declaredMethod2.setAccessible(true);
                    str3 = (String) declaredMethod2.invoke(connectionInfo, new Object[0]);
                    try {
                        Method declaredMethod3 = cls.getDeclaredMethod(new String(pblr.m86547vf("676574497041646472657373")), new Class[0]);
                        declaredMethod3.setAccessible(true);
                        String string = Integer.toString(((Integer) declaredMethod3.invoke(connectionInfo, new Object[0])).intValue());
                        String strM86599vf = C25439v1.m86599vf(str3);
                        String strM86599vf2 = C25439v1.m86599vf(str2);
                        String strM86599vf3 = C25439v1.m86599vf(string);
                        sb = new StringBuilder();
                        sb.append((strM86599vf2 == null || strM86599vf2.length() <= 0) ? "null" : strM86599vf2.trim());
                        sb.append("[<!>]");
                        if (strM86599vf != null && strM86599vf.length() > 0) {
                            strTrim2 = strM86599vf.trim();
                        }
                        sb.append(strTrim2);
                        sb.append("[<!>]");
                        if (strM86599vf3 != null && strM86599vf3.length() > 0) {
                            strTrim = strM86599vf3.trim();
                        }
                    } catch (Throwable unused) {
                        String strM86599vf4 = C25439v1.m86599vf(str3);
                        String strM86599vf5 = C25439v1.m86599vf(str2);
                        String strM86599vf6 = C25439v1.m86599vf(null);
                        sb = new StringBuilder();
                        sb.append((strM86599vf5 == null || strM86599vf5.length() <= 0) ? "null" : strM86599vf5.trim());
                        sb.append("[<!>]");
                        if (strM86599vf4 != null && strM86599vf4.length() > 0) {
                            strTrim2 = strM86599vf4.trim();
                        }
                        sb.append(strTrim2);
                        sb.append("[<!>]");
                        if (strM86599vf6 != null && strM86599vf6.length() > 0) {
                            strTrim = strM86599vf6.trim();
                        }
                    }
                } catch (Throwable unused2) {
                    str3 = null;
                }
            } catch (Throwable unused3) {
                str2 = null;
                str3 = null;
            }
            sb.append(strTrim);
            sb.append("[<!>]");
            return sb.toString().trim();
        }
    }

    /* JADX INFO: renamed from: ms.bz.bd.c.Pgl.z0$pblm */
    public class pblm extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        /* JADX INFO: renamed from: vf */
        public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
            return C25412m1.m86493vf(pblw.m86553vf().m86554a());
        }
    }

    /* JADX INFO: renamed from: ms.bz.bd.c.Pgl.z0$pgla */
    public class pgla extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        /* JADX INFO: renamed from: vf */
        public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m86605vf() {
        pblz.m86568vf(268435457, new pble());
        pblz.m86568vf(268435458, new pblf());
        pblz.m86568vf(268435459, new pblg());
        pblz.m86568vf(268435460, new pblh());
        pblz.m86568vf(268435461, new pbli());
        pblz.m86568vf(268435462, new pblj());
        pblz.m86568vf(268435463, new pblk());
        pblz.m86568vf(268435464, new pbll());
        pblz.m86568vf(268435465, new pblm());
        pblz.m86568vf(268435466, new pgla());
        pblz.m86568vf(268435467, new pblb());
        pblz.m86568vf(268435468, new pblc());
        pblz.m86568vf(268435469, new pbld());
    }
}
