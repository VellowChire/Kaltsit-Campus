package ms.p1592bz.p1593bd.p1594c.Pgl;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.volcengine.mobsecBiz.matrix.pgla;
import kotlin.text.Typography;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.v1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25439v1 {
    static {
        pgla.m83695a(16777217, 0, 0L, "f62ed5", new byte[]{76, 104, 0, 79, 102});
    }

    /* JADX INFO: renamed from: vf */
    public static String m86599vf(String str) {
        return (str == null || str.length() <= 0) ? "" : str.trim().replace(DinamicTokenizer.TokenSQ, ' ').replace(Typography.quote, ' ').replace('\r', ' ').replace('\n', ' ');
    }
}
