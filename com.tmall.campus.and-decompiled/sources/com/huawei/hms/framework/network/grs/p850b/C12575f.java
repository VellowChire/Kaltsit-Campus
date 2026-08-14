package com.huawei.hms.framework.network.grs.p850b;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.p849a.C12566a;
import com.huawei.hms.framework.network.grs.p851c.C12584c;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.b.f */
/* JADX INFO: loaded from: classes5.dex */
public class C12575f {

    /* JADX INFO: renamed from: a */
    private static final String f53152a = "f";

    /* JADX INFO: renamed from: b */
    public static final Set<String> f53153b = Collections.unmodifiableSet(new C12574e(16));

    /* JADX INFO: renamed from: a */
    public static String m56528a(Context context, C12566a c12566a, String str, GrsBaseInfo grsBaseInfo, boolean z) {
        if (TextUtils.isEmpty(str)) {
            Logger.m56461w(f53152a, "routeBy must be not empty string or null.");
            return null;
        }
        if (!"no_route".equals(str) && !"unconditional".equals(str)) {
            return m56529b(context, c12566a, str, grsBaseInfo, z);
        }
        Logger.m56459v(f53152a, "routeBy equals NO_ROUTE_POLICY");
        return "no_route_country";
    }

    /* JADX INFO: renamed from: b */
    private static String m56529b(Context context, C12566a c12566a, String str, GrsBaseInfo grsBaseInfo, boolean z) {
        String str2;
        StringBuilder sb;
        String str3;
        String serCountry = grsBaseInfo.getSerCountry();
        String regCountry = grsBaseInfo.getRegCountry();
        String issueCountry = grsBaseInfo.getIssueCountry();
        for (String str4 : str.split(">")) {
            if (f53153b.contains(str4.trim())) {
                if (!"ser_country".equals(str4.trim()) || TextUtils.isEmpty(serCountry) || "UNKNOWN".equals(serCountry)) {
                    if ("reg_country".equals(str4.trim()) && !TextUtils.isEmpty(regCountry) && !"UNKNOWN".equals(regCountry)) {
                        Logger.m56457i(f53152a, "current route_by is regCountry and routerCountry is:" + regCountry);
                        return regCountry;
                    }
                    if ("issue_country".equals(str4.trim()) && !TextUtils.isEmpty(issueCountry) && !"UNKNOWN".equals(issueCountry)) {
                        Logger.m56457i(f53152a, "current route_by is issueCountry and routerCountry is:" + issueCountry);
                        return issueCountry;
                    }
                    if ("geo_ip".equals(str4.trim())) {
                        serCountry = new C12584c(context, c12566a, new GrsBaseInfo()).m56558a(z);
                        str2 = f53152a;
                        sb = new StringBuilder();
                        str3 = "current route_by is geo_ip and routerCountry is: ";
                    }
                } else {
                    str2 = f53152a;
                    sb = new StringBuilder();
                    str3 = "current route_by is serCountry and routerCountry is:";
                }
                sb.append(str3);
                sb.append(serCountry);
                Logger.m56457i(str2, sb.toString());
                return serCountry;
            }
        }
        return "";
    }
}
