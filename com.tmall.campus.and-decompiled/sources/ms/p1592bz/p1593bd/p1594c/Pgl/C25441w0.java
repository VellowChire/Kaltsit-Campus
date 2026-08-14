package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.util.HashMap;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.w0 */
/* JADX INFO: loaded from: classes8.dex */
final class C25441w0 extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    /* JADX INFO: renamed from: vf */
    public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
        String string;
        Context contextM86554a = pblw.m86553vf().m86554a();
        ApplicationInfo applicationInfo = contextM86554a.getPackageManager().getApplicationInfo(contextM86554a.getPackageName(), 0);
        String str2 = applicationInfo.sourceDir;
        if (str2 == null) {
            str2 = applicationInfo.publicSourceDir;
        }
        HashMap mapM86509vf = pblc.m86509vf(str2);
        String string2 = "";
        String str3 = (mapM86509vf == null || !mapM86509vf.containsKey(1903654775)) ? "" : (String) mapM86509vf.get(1903654775);
        if (str3 != null && str3.length() > 0) {
            JSONObject jSONObject = new JSONObject(str3);
            try {
                string = jSONObject.getString((String) pgla.m83695a(16777217, 0, 0L, "b4191a", new byte[]{126, DXNanoExpressionOPCode.MAX_COUNT, 86, 76, DXNanoExpressionOPCode.OP_LOAD, 99, 108, 16, 110, 110, 76, 53, 74, 76, 0, 120, 100, 25}));
            } catch (JSONException unused) {
                string = "";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append((String) pgla.m83695a(16777217, 0, 0L, "18b57b", new byte[]{123}));
            try {
                string2 = jSONObject.getString((String) pgla.m83695a(16777217, 0, 0L, "807df7", new byte[]{59, 55, 72, 21, 88, DXNanoExpressionOPCode.MAX_COUNT, 62, 46, 100, 33, 32, 62, InterfaceC5106c.f17081b}));
            } catch (JSONException unused2) {
            }
            sb.append(string2);
            string2 = sb.toString();
        }
        return string2.length() == 0 ? (String) pgla.m83695a(16777217, 0, 0L, "d874b2", new byte[]{91, 53, 74, 69}) : string2;
    }
}
