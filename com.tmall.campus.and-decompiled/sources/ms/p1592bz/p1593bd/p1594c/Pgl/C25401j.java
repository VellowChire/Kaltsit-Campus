package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.net.DhcpInfo;
import android.net.wifi.WifiManager;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.volcengine.mobsecBiz.matrix.pgla;
import kotlin.p1590io.encoding.Base64;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;
import org.json.JSONArray;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.j */
/* JADX INFO: loaded from: classes8.dex */
final class C25401j extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    /* JADX INFO: renamed from: vf */
    public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
        JSONArray jSONArray = new JSONArray();
        try {
            DhcpInfo dhcpInfo = ((WifiManager) pblw.m86553vf().m86554a().getApplicationContext().getSystemService((String) pgla.m83695a(16777217, 0, 0L, "489329", new byte[]{DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, DXNanoExpressionOPCode.MAX_COUNT, 76, 78}))).getDhcpInfo();
            jSONArray.put((dhcpInfo.dns1 & 255) + ((String) pgla.m83695a(16777217, 0, 0L, "b54338", new byte[]{Base64.padSymbol})) + ((dhcpInfo.dns1 >> 8) & 255) + ((String) pgla.m83695a(16777217, 0, 0L, "dab0f6", new byte[]{59})) + ((dhcpInfo.dns1 >> 16) & 255) + ((String) pgla.m83695a(16777217, 0, 0L, "3a7275", new byte[]{108})) + ((dhcpInfo.dns1 >> 24) & 255));
            jSONArray.put((dhcpInfo.dns2 & 255) + ((String) pgla.m83695a(16777217, 0, 0L, "09f501", new byte[]{111})) + ((dhcpInfo.dns2 >> 8) & 255) + ((String) pgla.m83695a(16777217, 0, 0L, "e9ccdd", new byte[]{58})) + ((dhcpInfo.dns2 >> 16) & 255) + ((String) pgla.m83695a(16777217, 0, 0L, "10dee0", new byte[]{110})) + ((dhcpInfo.dns2 >> 24) & 255));
        } catch (Throwable unused) {
            pgla.m83695a(16777217, 0, 0L, "f2ebb5", new byte[]{122, 57, 30, 41, 89, 46});
        }
        return jSONArray.toString();
    }
}
