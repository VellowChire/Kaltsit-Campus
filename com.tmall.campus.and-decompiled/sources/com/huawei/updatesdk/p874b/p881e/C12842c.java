package com.huawei.updatesdk.p874b.p881e;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.huawei.appgallery.serviceverifykit.api.ServiceVerifyKit;
import com.huawei.updatesdk.p860a.p861a.C12793a;
import com.huawei.updatesdk.p860a.p869b.p870a.C12810a;
import com.huawei.updatesdk.p860a.p869b.p872c.AsyncTaskC12814b;
import com.huawei.updatesdk.p860a.p869b.p872c.p873c.C12817c;
import com.huawei.updatesdk.p860a.p869b.p872c.p873c.C12818d;
import com.huawei.updatesdk.p874b.p879c.AbstractC12830c;
import com.huawei.updatesdk.p874b.p879c.C12829b;
import com.huawei.updatesdk.p874b.p884h.C12853c;
import com.huawei.updatesdk.service.appmgr.bean.C12860a;
import com.huawei.updatesdk.service.appmgr.bean.C12861b;
import java.util.Iterator;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.e.c */
/* JADX INFO: loaded from: classes5.dex */
public class C12842c extends AbstractC12840a {

    /* JADX INFO: renamed from: a */
    private static String f54056a;

    /* JADX INFO: renamed from: e */
    private String m57861e() {
        String strGenVerifiedPackageName = null;
        try {
            Context contextM57718a = C12810a.m57717c().m57718a();
            ServiceVerifyKit.Builder builder = new ServiceVerifyKit.Builder();
            builder.setContext(contextM57718a).setTargetComponent(new Intent("com.huawei.appmarket.appmarket.intent.action.AppDetail.withdetailId"), ServiceVerifyKit.Builder.ComponentType.ACTIVITY);
            AbstractC12830c abstractC12830cM57816a = C12829b.m57816a();
            Iterator<String> it = abstractC12830cM57816a.mo57814g().iterator();
            while (it.hasNext()) {
                builder.addLegacyInfo(abstractC12830cM57816a.mo57810a(), it.next());
            }
            strGenVerifiedPackageName = builder.genVerifiedPackageName();
            C12793a.m57627b("DefaultTaskInit", "UpdateSDK get market packagename from verify kit is: " + strGenVerifiedPackageName);
            return strGenVerifiedPackageName;
        } catch (Throwable th) {
            C12793a.m57628c("DefaultTaskInit", "UpdateSDK genVerifiedPackageName error: " + th.toString());
            return strGenVerifiedPackageName;
        }
    }

    /* JADX INFO: renamed from: f */
    private void m57862f() {
        String str;
        C12817c.m57750c(mo57856a(C12810a.m57717c().m57718a()));
        C12818d c12818dM57746c = new AsyncTaskC12814b(new C12860a(null), null).m57746c();
        if (c12818dM57746c.m57767f()) {
            C12861b c12861b = (C12861b) c12818dM57746c;
            if (c12861b.m57927g() != null) {
                f54056a = c12861b.m57927g().m57931d();
                str = "getPackageName from store: " + f54056a;
            } else {
                str = "getPackageName from store: error" + c12861b.toString();
            }
            C12793a.m57627b("DefaultTaskInit", str);
        }
    }

    @Override // com.huawei.updatesdk.p874b.p881e.AbstractC12840a
    /* JADX INFO: renamed from: a */
    public String mo57855a() {
        return "com.huawei.updatesdk";
    }

    @Override // com.huawei.updatesdk.p874b.p881e.AbstractC12840a
    /* JADX INFO: renamed from: a */
    public String mo57856a(Context context) {
        return C12853c.m57901d(context, "upsdk_store_url");
    }

    @Override // com.huawei.updatesdk.p874b.p881e.AbstractC12840a
    /* JADX INFO: renamed from: b */
    public String mo57857b() {
        return f54056a;
    }

    @Override // com.huawei.updatesdk.p874b.p881e.AbstractC12840a
    /* JADX INFO: renamed from: d */
    public void mo57860d() {
        if (TextUtils.isEmpty(f54056a)) {
            String strM57861e = m57861e();
            f54056a = strM57861e;
            if (TextUtils.isEmpty(strM57861e)) {
                m57862f();
            }
            C12793a.m57627b("DefaultTaskInit", "UpdateSDK genVerifiedPackageName is: " + f54056a);
        }
    }
}
