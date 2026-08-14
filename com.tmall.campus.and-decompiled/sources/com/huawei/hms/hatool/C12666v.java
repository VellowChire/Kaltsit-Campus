package com.huawei.hms.hatool;

import android.os.Build;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.hatool.v */
/* JADX INFO: loaded from: classes5.dex */
public class C12666v {
    /* JADX INFO: renamed from: a */
    public static C12619c1 m57009a(String str, String str2) {
        C12619c1 c12619c1 = new C12619c1();
        c12619c1.m56940a(C12671x0.m57034a().m57035a(str, str2));
        return c12619c1;
    }

    /* JADX INFO: renamed from: a */
    public static C12622d1 m57010a(String str, String str2, String str3, String str4) {
        C12622d1 c12622d1 = new C12622d1();
        c12622d1.m56944a(str);
        c12622d1.m56945b(AbstractC12614b.m56698c());
        c12622d1.m56948e(str2);
        c12622d1.m56946c(str4);
        StringBuffer stringBuffer = new StringBuffer("hmshi");
        stringBuffer.append(str3);
        stringBuffer.append("qrt");
        c12622d1.m56947d(stringBuffer.toString());
        return c12622d1;
    }

    /* JADX INFO: renamed from: a */
    public static C12625e1 m57011a(String str, String str2, String str3) {
        C12625e1 c12625e1 = new C12625e1();
        c12625e1.m56955c(AbstractC12614b.m56703g());
        c12625e1.m56957e(AbstractC12614b.m56705i());
        c12625e1.m56953a(str3);
        c12625e1.m56954b(C12671x0.m57034a().m57038b(str2, str));
        return c12625e1;
    }

    /* JADX INFO: renamed from: a */
    public static C12658r m57012a() {
        C12672y.m57055c("hmsSdk", "generate UploadData EventModelHandlerBase");
        C12670x.m57024f().m57028d();
        if (!TextUtils.isEmpty(C12670x.m57024f().m57025a())) {
            return new C12658r(C12670x.m57024f().m57027c());
        }
        C12672y.m57060f("hmsSdk", "event chifer is empty");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static Map<String, String> m57013b(String str, String str2) {
        HashMap map = new HashMap();
        map.put("App-Id", AbstractC12614b.m56698c());
        map.put("App-Ver", AbstractC12614b.m56700d());
        map.put("Sdk-Name", "hianalytics");
        map.put("Sdk-Ver", "2.2.0.308");
        map.put("Device-Type", Build.MODEL);
        map.put("servicetag", str);
        C12672y.m57050a("hmsSdk", "sendData RequestId : %s", str2);
        map.put("Request-Id", str2);
        return map;
    }
}
