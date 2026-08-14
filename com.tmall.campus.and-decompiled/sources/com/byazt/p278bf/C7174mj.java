package com.byazt.p278bf;

import android.text.TextUtils;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8831vf;
import com.byazt.p575oy.C9389a;
import com.byazt.p623rd.C9727lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import com.byazt.rzt.C9871vf;
import com.byazt.zjs.C11074a;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bf.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 583, 120})
public class C7174mj implements InterfaceC7171dt {

    /* JADX INFO: renamed from: vf */
    public C7175t f29966vf;

    @Override // com.byazt.p278bf.InterfaceC7171dt
    /* JADX INFO: renamed from: a */
    public boolean mo29364a(C9871vf c9871vf) {
        return false;
    }

    public C7174mj(C7175t c7175t) {
        this.f29966vf = c7175t;
    }

    @Override // com.byazt.p278bf.InterfaceC7171dt
    /* JADX INFO: renamed from: vf */
    public boolean mo29365vf(final C9871vf c9871vf) {
        if (!this.f29966vf.m29404t()) {
            return false;
        }
        long jM29401dt = this.f29966vf.m29401dt();
        final C11074a c11074aM46867vf = C9727lg.m46867vf();
        if (c11074aM46867vf == null || !m29399vf(1440L, this.f29966vf.m29403mj())) {
            return false;
        }
        C8811fo.m41000vf().postDelayed(new Runnable() { // from class: com.byazt.bf.mj.1
            @Override // java.lang.Runnable
            public void run() {
                HashMap map = new HashMap();
                map.put("app_name", c9871vf.m47456vf());
                map.put("app_icon_url", c9871vf.m47442a());
                map.put(UTDataCollectorNodeColumn.EVENT_ID, Integer.valueOf(c9871vf.m47445dt()));
                map.put("package_name", c9871vf.m47454t());
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("value", c9871vf.m47461y());
                    jSONObject.putOpt("log_extra", c9871vf.m47450i());
                    jSONObject.putOpt("tag", c9871vf.m47452mj());
                    jSONObject.putOpt("download_url", c9871vf.m47447fo());
                    jSONObject.putOpt("save_path", c9871vf.m47448g());
                } catch (Exception unused) {
                }
                boolean zM54478a = C11136po.m54478a(c9871vf.m47454t());
                map.put("event_token", C8831vf.m41160a(jSONObject.toString()));
                c11074aM46867vf.m54026vf(zM54478a ? 102 : 101, map);
            }
        }, jM29401dt * 1000);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m29399vf(long j, int i) {
        try {
            Long lValueOf = -1L;
            boolean z = true;
            try {
                lValueOf = Long.valueOf(j * 60000);
            } catch (Exception e) {
                C8826qa.m41123a(RemoteMessageConst.NOTIFICATION, "error", e.getMessage());
                i = -1;
            }
            if (lValueOf.longValue() >= 0 && i >= 0 && lValueOf.longValue() != 0 && i != 0) {
                String strM29397vf = m29397vf();
                StringBuilder sb = new StringBuilder();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (TextUtils.isEmpty(strM29397vf)) {
                    sb.append(jCurrentTimeMillis);
                    m29398vf(sb.toString());
                    return true;
                }
                String[] strArrSplit = strM29397vf.split("_");
                int length = strArrSplit.length;
                if (length < i) {
                    Long.parseLong(strArrSplit[length - 1]);
                    for (String str : strArrSplit) {
                        sb.append(str);
                        sb.append("_");
                    }
                    sb.append(jCurrentTimeMillis);
                    m29398vf(sb.toString());
                    return true;
                }
                int i2 = length - i;
                if (jCurrentTimeMillis - Long.parseLong(strArrSplit[i2]) <= lValueOf.longValue()) {
                    z = false;
                }
                for (int i3 = i2; i3 < length; i3++) {
                    String str2 = strArrSplit[i3];
                    if (i3 != i2 && !TextUtils.isEmpty(str2)) {
                        sb.append(str2);
                        sb.append("_");
                    }
                }
                sb.append(jCurrentTimeMillis);
                m29398vf(sb.toString());
                return z;
            }
            return false;
        } catch (Exception e2) {
            C8826qa.m41139vf(e2);
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m29397vf() {
        return C9389a.m44356vf().get("notification_b", "");
    }

    /* JADX INFO: renamed from: vf */
    public static void m29398vf(String str) {
        C9389a.m44356vf().put("notification_b", str);
    }
}
