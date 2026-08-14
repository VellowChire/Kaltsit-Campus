package ms.p1592bz.p1593bd.p1594c.Pgl;

import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.volcengine.mobsecBiz.matrix.pgla;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.p1590io.encoding.Base64;

/* JADX INFO: loaded from: classes8.dex */
public final class pbli {
    /* JADX INFO: renamed from: vf */
    public static boolean m86528vf() {
        return m86529vf((String) pgla.m83695a(16777217, 0, 0L, "0494bf", new byte[]{34, 57, 71, 14, 95, 104, 39, 16, 108, 101, 47, 53, 79, 14, 91, 99, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 24, ByteCompanionObject.MAX_VALUE, 107, DXNanoExpressionOPCode.MAX_COUNT, Base64.padSymbol, 4, 67, 82, 99, 54, 91, 123, 96, 42, 59, 69, 78, 84, 101, 60, 7, 38, 84, 38, 58, 121, 100, 118, 92, 60, 27, 97, 112, 46, 36, ByteCompanionObject.MAX_VALUE, 84, 84, 125, 32}));
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m86529vf(String... strArr) {
        boolean z;
        boolean z2 = true;
        for (String str : strArr) {
            try {
                Class.forName(str);
                z = true;
            } catch (Throwable unused) {
                z = false;
            }
            z2 &= z;
            if (!z2) {
                break;
            }
        }
        return z2;
    }
}
