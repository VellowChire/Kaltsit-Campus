package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.byazt.p403ha.C8099t;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes8.dex */
public final class pblk {

    /* JADX INFO: renamed from: vf */
    private final pblb f78366vf;

    public interface pblb {
        /* JADX INFO: renamed from: vf */
        void mo86481vf(String str);
    }

    public class pgla implements Runnable {

        /* JADX INFO: renamed from: vf */
        final /* synthetic */ Context f78368vf;

        public pgla(Context context) {
            this.f78368vf = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "479b8e", new byte[]{4, 6, ByteCompanionObject.MAX_VALUE, 37})).equals(pblk.m86538vf(pblk.this).toUpperCase())) {
                    new ms.p1592bz.p1593bd.p1594c.Pgl.pgla(this.f78368vf).m86569vf(pblk.this.f78366vf);
                    return;
                }
                if (((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "b88cb8", new byte[]{91, 15, 106, 32, 120, 6})).equals(pblk.m86538vf(pblk.this).toUpperCase())) {
                    new pblp(this.f78368vf).m86546vf(pblk.this.f78366vf);
                    return;
                }
                if (((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "583e7a", new byte[]{11, 10, 112, 62})).equals(pblk.m86538vf(pblk.this).toUpperCase()) || ((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "7cb84f", new byte[]{9, 79, 52, 124, 39, 68, 7})).equals(pblk.m86538vf(pblk.this).toUpperCase())) {
                    C25388e1 c25388e1 = new C25388e1(this.f78368vf);
                    c25388e1.m86484vf(pblk.this.f78366vf);
                    return;
                }
                if (((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "e9ad9a", new byte[]{78, 15, 55})).equals(pblk.m86538vf(pblk.this).toUpperCase()) || ((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "fadcbc", new byte[]{81, 70, 37, 37, 112, 81, 74, 115})).equals(pblk.m86538vf(pblk.this).toUpperCase())) {
                    return;
                }
                pblk.this.getClass();
                if (pblk.m86539vf() || ((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "e581bb", new byte[]{71, 4, 126, 108})).equals(pblk.m86538vf(pblk.this).toUpperCase())) {
                    return;
                }
                pblk.this.getClass();
                if (pblk.m86536a() || ((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "a9510b", new byte[]{67, 26, 107, 118, 58, 91, 69})).equals(pblk.m86538vf(pblk.this).toUpperCase())) {
                    return;
                }
                if (((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "f62680", new byte[]{91, 17, 111, 109, DXNanoExpressionOPCode.OP_LOAD, 8})).equals(pblk.m86538vf(pblk.this).toUpperCase()) || ((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "36c235", new byte[]{15, 27, 36, 105, 32, 13, 2, 54})).equals(pblk.m86538vf(pblk.this).toUpperCase())) {
                    pblt pbltVar = new pblt(this.f78368vf);
                    pbltVar.m86549vf(pblk.this.f78366vf);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public pblk(pblb pblbVar) {
        this.f78366vf = pblbVar;
    }

    /* JADX INFO: renamed from: a */
    private void m86535a(Context context) {
        new C8099t(new pgla(context), "bd/c/Pgl/pblk").start();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86536a() {
        String strM86537vf = m86537vf((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "3cea58", new byte[]{48, 110, 88, 6, 25, 58, 57, 12, 36, 35, 45, 101, 3, 22, 30}));
        return (TextUtils.isEmpty(strM86537vf) || strM86537vf.equalsIgnoreCase((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "cc8470", new byte[]{103, 111, InterfaceC5106c.f17081b, 78, 7, 48, 110}))) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    private static String m86537vf(String str) {
        if (str == null) {
            return null;
        }
        try {
            Class<?> cls = Class.forName((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "6f53ff", new byte[]{38, 106, 66, 85, 86, 120, DXNanoExpressionOPCode.OP_LOAD, 9, 107, 112, 105, 87, 95, 84, 77, 116, 56, 119, 118, 108, 55, 97, 84, 83, 80, 116, 38}));
            return (String) cls.getMethod((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "058b47", new byte[]{38, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 95}), String.class, String.class).invoke(cls, str, (String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "e71f7f", new byte[]{97, 59, 73, 28, 7, 102, 104}));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m86538vf(pblk pblkVar) {
        pblkVar.getClass();
        return Build.MANUFACTURER.toUpperCase();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m86539vf() {
        String strM86537vf = m86537vf((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "3fca99", new byte[]{48, 107, 94, 23, 19, 39, 60, 67, 124, 55, 48, 97, 21, 24, 3, 96, 60, 70, 48, 52, 46}));
        return !TextUtils.isEmpty(strM86537vf) && strM86537vf.equalsIgnoreCase((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "dff479", new byte[]{83, 86, 48, 101, 37, 11, 72, 116}));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x023e  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m86540vf(Context context) {
        String strM86476vf;
        String str = (String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "7fd210", new byte[]{7, 87, 34, 117});
        String str2 = Build.MANUFACTURER;
        if (str.equals(str2.toUpperCase().toUpperCase()) || ((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "a65732", new byte[]{88, 1, 103, 116, 41, 12})).equals(str2.toUpperCase().toUpperCase()) || ((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "184382", new byte[]{12, 31, 105, 104, DXNanoExpressionOPCode.OP_LOAD, 10})).equals(str2.toUpperCase().toUpperCase()) || ((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "ddd091", new byte[]{88, 73, 35, 107, 42, 9, 85, 100})).equals(str2.toUpperCase().toUpperCase())) {
            m86535a(context);
            strM86476vf = null;
        } else {
            if (((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "b50d91", new byte[]{94, 18, 106, 42, DXNanoExpressionOPCode.MAX_COUNT})).equals(str2.toUpperCase().toUpperCase())) {
                new C25375a1(context).m86475vf(this.f78366vf);
            } else if (((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "ba8d8a", new byte[]{93, 86, 105, 57, 38})).equals(str2.toUpperCase().toUpperCase())) {
                strM86476vf = new C25382c1(context).m86477vf();
            } else if (!((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "82e3f9", new byte[]{6, 0, 38, 104})).equals(str2.toUpperCase().toUpperCase()) && !((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "0c839d", new byte[]{18, InterfaceC5106c.f17081b, 102, 116, DXNanoExpressionOPCode.MAX_COUNT, 93, 20})).equals(str2.toUpperCase().toUpperCase())) {
                if (((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "109b73", new byte[]{22, 27, 124, 57})).equals(str2.toUpperCase().toUpperCase())) {
                    strM86476vf = new C25451z1(context).m86606vf();
                } else if (((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "16475b", new byte[]{24, 29, 102, 108, 39, 92})).equals(str2.toUpperCase().toUpperCase()) || ((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "9de541", new byte[]{10, 74, 55, 98, 32, 21, 18, 100, 6, 78})).equals(str2.toUpperCase().toUpperCase())) {
                    strM86476vf = new C25376a2(context).m86476vf();
                } else if (((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "d3deb8", new byte[]{90, 31, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 33, 113, 26, 84})).equals(str2.toUpperCase().toUpperCase()) || ((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "13043a", new byte[]{26, 5, 102})).equals(str2.toUpperCase().toUpperCase()) || ((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "682784", new byte[]{1, 31, 115, 113, 42, 6, 26, 42})).equals(str2.toUpperCase().toUpperCase()) || m86539vf() || ((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "016c3d", new byte[]{18, 0, 112, 62})).equals(str2.toUpperCase().toUpperCase()) || m86536a()) {
                }
            }
            strM86476vf = null;
        }
        pblb pblbVar = this.f78366vf;
        if (pblbVar != null) {
            pblbVar.mo86481vf(strM86476vf);
        }
    }
}
