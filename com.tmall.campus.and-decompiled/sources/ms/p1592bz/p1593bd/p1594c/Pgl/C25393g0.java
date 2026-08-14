package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.p1590io.encoding.Base64;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.g0 */
/* JADX INFO: loaded from: classes8.dex */
final class C25393g0 extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    /* JADX INFO: renamed from: vf */
    public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
        Method declaredMethod;
        Context contextM86554a = pblw.m86553vf().m86554a();
        JSONArray jSONArray = new JSONArray();
        AccessibilityManager accessibilityManager = (AccessibilityManager) contextM86554a.getSystemService((String) pgla.m83695a(16777217, 0, 0L, "5b1ee3", new byte[]{37, 99, 65, 20, 73, 55, InterfaceC5106c.f17082c, 65, 105, 57, 45, 116, 91}));
        if (accessibilityManager != null) {
            try {
                declaredMethod = accessibilityManager.getClass().getDeclaredMethod((String) pgla.m83695a(16777217, 0, 0L, "4f4ddf", new byte[]{34, 97, 83, 57, 85, 98, 35, 70, 105, 56, 32, 96, 102, 19, 88, 116, 36, 84, 108, 54, 44, 104, 78, 4, 66, 66, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 85, 115, Base64.padSymbol, 38, 97, 107, 25, 72, 101}), new Class[0]);
            } catch (Throwable unused) {
            }
            List<AccessibilityServiceInfo> list = declaredMethod != null ? (List) declaredMethod.invoke(accessibilityManager, new Object[0]) : null;
            if (list == null || list.size() == 0) {
                return jSONArray.toString();
            }
            for (AccessibilityServiceInfo accessibilityServiceInfo : list) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put((String) pgla.m83695a(16777217, 0, 0L, "fbb1c2", new byte[]{114, 118}), accessibilityServiceInfo.eventTypes);
                    jSONObject.put((String) pgla.m83695a(16777217, 0, 0L, "126c7a", new byte[]{41, 52}), accessibilityServiceInfo.getId());
                    jSONArray.put(jSONObject);
                } catch (Throwable unused2) {
                }
            }
        }
        return jSONArray.toString();
    }
}
