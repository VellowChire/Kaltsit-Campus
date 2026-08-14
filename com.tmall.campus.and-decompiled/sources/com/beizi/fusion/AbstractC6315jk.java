package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.beizi.fusion.C6135d7;
import com.beizi.fusion.model.RequestInfo;

/* JADX INFO: renamed from: com.beizi.fusion.jk */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6315jk {

    /* JADX INFO: renamed from: a */
    static String f24797a = "OaidUtil";

    /* JADX INFO: renamed from: b */
    private static String f24798b;

    /* JADX INFO: renamed from: c */
    public static C6135d7.b f24799c = new a();

    /* JADX INFO: renamed from: d */
    private static boolean f24800d = true;

    /* JADX INFO: renamed from: com.beizi.fusion.jk$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements C6135d7.b {
        @Override // com.beizi.fusion.C6135d7.b
        /* JADX INFO: renamed from: a */
        public void mo20677a(String str) {
            Log.e(AbstractC6315jk.f24797a, "code cn Oaid:" + str);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String unused = AbstractC6315jk.f24798b = str;
            Context contextM23874n = C6508q1.m23854i().m23874n();
            AbstractC6236go.m21587b(contextM23874n, "__OAID__", AbstractC6315jk.f24798b);
            AbstractC6236go.m21587b(contextM23874n, "__CNOAID__", AbstractC6315jk.f24798b);
            if (RequestInfo.getInstance(contextM23874n).getDevInfo() != null) {
                if (AbstractC6149dl.m20768c() && BeiZis.isLimitPersonalAds()) {
                    return;
                }
                RequestInfo.getInstance(contextM23874n).getDevInfo().setOaid(AbstractC6315jk.f24798b);
                RequestInfo.getInstance(contextM23874n).getDevInfo().setCnOaid(AbstractC6315jk.f24798b);
            }
        }
    }
}
