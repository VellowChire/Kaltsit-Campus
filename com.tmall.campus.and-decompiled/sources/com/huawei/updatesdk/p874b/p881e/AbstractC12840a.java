package com.huawei.updatesdk.p874b.p881e;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.GrsClient;
import com.huawei.updatesdk.p860a.p861a.C12793a;
import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;
import com.huawei.updatesdk.p860a.p869b.p870a.C12810a;
import com.huawei.updatesdk.p874b.p878b.C12824a;
import com.huawei.updatesdk.p874b.p884h.C12852b;
import com.huawei.updatesdk.service.otaupdate.C12888f;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.e.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12840a {
    /* JADX INFO: renamed from: a */
    private String m57852a(Context context, String str) {
        String strSynGetGrsUrl;
        try {
            GrsBaseInfo grsBaseInfo = new GrsBaseInfo();
            grsBaseInfo.setSerCountry(str);
            strSynGetGrsUrl = new GrsClient(context, grsBaseInfo).synGetGrsUrl(mo57855a(), "ROOT");
        } catch (Throwable th) {
            C12793a.m57628c("AbstractTaskInit", "UpdateSDK Get url from GRS_SDK error: " + th.toString());
            strSynGetGrsUrl = null;
        }
        if (TextUtils.isEmpty(strSynGetGrsUrl)) {
            C12793a.m57627b("AbstractTaskInit", "UpdateSDK Get url is default url");
            return mo57856a(context);
        }
        C12793a.m57627b("AbstractTaskInit", "UpdateSDK Get url from GRS_SDK Success!" + m57853a(strSynGetGrsUrl));
        return strSynGetGrsUrl;
    }

    /* JADX INFO: renamed from: a */
    private String m57853a(String str) {
        if (str == null) {
            return null;
        }
        try {
            return str.substring(0, str.indexOf(46));
        } catch (Exception e) {
            C12796a.m57642b("AbstractTaskInit", e.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m57854b(Context context, String str) {
        if (!C12852b.m57894d(context, str)) {
            return false;
        }
        if (Math.abs(System.currentTimeMillis() - C12824a.m57791d().m57798b(str)) >= 86400000) {
            return true;
        }
        C12888f.m58015f().m58017a(C12824a.m57791d().m57793a(str));
        return false;
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo57855a();

    /* JADX INFO: renamed from: a */
    public abstract String mo57856a(Context context);

    /* JADX INFO: renamed from: b */
    public abstract String mo57857b();

    /* JADX INFO: renamed from: b */
    public String m57858b(Context context) {
        String strM58016a = C12888f.m58015f().m58016a();
        if (!TextUtils.isEmpty(strM58016a)) {
            return m57852a(context, strM58016a);
        }
        C12793a.m57627b("AbstractTaskInit", "UpdateSDK accoutZone is empty, so url is default");
        return mo57856a(context);
    }

    /* JADX INFO: renamed from: c */
    public void m57859c() {
        Context contextM57718a = C12810a.m57717c().m57718a();
        String strMo57857b = mo57857b();
        if (m57854b(contextM57718a, strMo57857b)) {
            AsyncTaskC12843d asyncTaskC12843d = new AsyncTaskC12843d(String.format(Locale.ROOT, "content://%s.commondata/item/1", strMo57857b), strMo57857b);
            asyncTaskC12843d.executeOnExecutor(Executors.newSingleThreadExecutor(), new Void[0]);
            try {
                asyncTaskC12843d.get(1000L, TimeUnit.MILLISECONDS);
            } catch (Exception e) {
                C12793a.m57626a("AbstractTaskInit", "init AccountZone error: " + e.toString());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo57860d();
}
