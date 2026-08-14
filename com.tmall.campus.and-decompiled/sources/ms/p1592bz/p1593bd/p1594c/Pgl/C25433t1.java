package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.byazt.p505ln.C8826qa;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.t1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25433t1 extends pblx {

    /* JADX INFO: renamed from: vf */
    private SDKMonitor f78431vf;

    /* JADX INFO: renamed from: ms.bz.bd.c.Pgl.t1$pgla */
    public class pgla implements SDKMonitor.IGetExtendParams {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f78432a;

        /* JADX INFO: renamed from: vf */
        final /* synthetic */ JSONObject f78433vf;

        public pgla(JSONObject jSONObject, String str) {
            this.f78433vf = jSONObject;
            this.f78432a = str;
        }
    }

    @Override // ms.p1592bz.p1593bd.p1594c.Pgl.pblx
    /* JADX INFO: renamed from: a */
    public final void mo86530a(long j, long j2, String str, String str2, int i) {
        SDKMonitor sDKMonitor = this.f78431vf;
        if (sDKMonitor == null) {
            return;
        }
        sDKMonitor.monitorApiError(j, j2, str, (String) null, str2, i, (JSONObject) null);
    }

    @Override // ms.p1592bz.p1593bd.p1594c.Pgl.pblx
    /* JADX INFO: renamed from: vf */
    public final void mo86531vf(long j, long j2, String str, String str2, int i) {
        SDKMonitor sDKMonitor = this.f78431vf;
        if (sDKMonitor == null) {
            return;
        }
        sDKMonitor.monitorSLA(j, j2, str, (String) null, str2, i, (JSONObject) null);
    }

    @Override // ms.p1592bz.p1593bd.p1594c.Pgl.pblx
    /* JADX INFO: renamed from: vf */
    public final void mo86532vf(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "666dd2", new byte[]{20, 56, 68, 2, 95, 36, 39, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 113, DXNanoExpressionOPCode.OP_LOAD, 41, 32, 105, 31, 92, 8, 52, 25, 102, DXNanoExpressionOPCode.MAX_COUNT, 34, 38, 5, 3, 94, 55, 35, 30, 100, DXNanoExpressionOPCode.OP_LOAD, 41, 53, 72, 21, 27, 104, 120, 90, 39});
        if (this.f78431vf == null) {
            return;
        }
        try {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "6fc593", new byte[]{52, 97, 2, 87, 15, 39, 48, 73, DXNanoExpressionOPCode.MAX_COUNT, 104, 34}), str);
            jSONObject4.put((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "f76843", new byte[]{116, 52, 81, 73, 12, 43, 119, 15}), jSONObject);
            jSONObject4.put((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "5b8f2e", new byte[]{41, 101, 95, 0, 4, 113}), jSONObject2);
            jSONObject4.put((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "e12643", new byte[]{120, 60, 70, 103, 19, 48, 116}), jSONObject3);
            C8826qa.m41125dt((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "177c0d", new byte[]{13, 16, 112, 54, 60, 86, 17}), jSONObject4.toString());
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        if (jSONObject.length() > 0 || jSONObject2.length() > 0) {
            this.f78431vf.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        }
    }

    @Override // ms.p1592bz.p1593bd.p1594c.Pgl.pblx
    /* JADX INFO: renamed from: vf */
    public final boolean mo86533vf(String str) {
        JSONObject jSONObject;
        String str2;
        String string;
        Context contextM86554a = pblw.m86553vf().m86554a();
        String string2 = null;
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException unused) {
                com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "34a302", new byte[]{DXNanoExpressionOPCode.OP_LOAD, DXNanoExpressionOPCode.MAX_COUNT, 31});
                jSONObject = null;
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return false;
        }
        try {
            string = jSONObject.getString((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "73ee60", new byte[]{53, 53, 29, 46, 8, 46, 48}));
        } catch (JSONException unused2) {
            str2 = null;
        }
        try {
            string2 = jSONObject.getString((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "bed5fc", new byte[]{123, 104, 4, 85, 102, 117, 104, InterfaceC5106c.f17081b}));
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            JSONArray jSONArray = jSONObject.getJSONArray((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "e4603c", new byte[]{119, 57, 75, 66, 5, 115, 83, 39, 75, 115}));
            JSONArray jSONArray2 = jSONObject.getJSONArray((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "743353", new byte[]{52, DXNanoExpressionOPCode.MAX_COUNT, 80, 72, 24, 48, 1, 39, 78, 112}));
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.getString(i));
            }
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                arrayList2.add(jSONArray2.getString(i2));
            }
            if (arrayList.size() <= 0 || arrayList2.size() <= 0) {
                return false;
            }
            SDKMonitorUtils.setConfigUrl(string, arrayList);
            SDKMonitorUtils.setDefaultReportUrl(string, arrayList2);
        } catch (JSONException unused3) {
            str2 = string2;
            string2 = string;
            com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "15fa4c", new byte[]{DXNanoExpressionOPCode.MAX_COUNT, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 24, 42, 2});
            string = string2;
            string2 = str2;
        }
        jSONObject.remove((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "15488b", new byte[]{35, 56, 73, 74, 14, 114, 7, 38, 73, 123}));
        jSONObject.remove((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "0159f0", new byte[]{DXNanoExpressionOPCode.MAX_COUNT, 54, 86, 66, 75, DXNanoExpressionOPCode.MAX_COUNT, 6, 34, 72, 122}));
        SDKMonitorUtils.initMonitor(contextM86554a, string, jSONObject, new pgla(jSONObject, string2));
        this.f78431vf = SDKMonitorUtils.getInstance(string);
        return true;
    }
}
