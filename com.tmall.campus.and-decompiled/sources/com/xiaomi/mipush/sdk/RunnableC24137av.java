package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.AbstractC24416n;
import com.xiaomi.push.C24188ay;
import com.xiaomi.push.C24204bn;
import com.xiaomi.push.C24318g;
import com.xiaomi.push.C24364hs;
import com.xiaomi.push.C24372i;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.C24414l;
import com.xiaomi.push.EnumC24351hf;
import com.xiaomi.push.EnumC24361hp;
import com.xiaomi.push.service.C24460au;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.av */
/* JADX INFO: loaded from: classes8.dex */
public final class RunnableC24137av implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f75978a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f75979a;

    public RunnableC24137av(Context context, boolean z) {
        this.f75978a = context;
        this.f75979a = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map<String, String> map;
        String strM83916d;
        String str;
        AbstractC24090b.m83710a("do sync info");
        C24377ie c24377ie = new C24377ie(C24460au.m86117a(), false);
        C24138b c24138bM83918a = C24138b.m83918a(this.f75978a);
        c24377ie.m85526c(EnumC24361hp.SyncInfo.f77187a);
        c24377ie.m85522b(c24138bM83918a.m83920a());
        c24377ie.m85530d(this.f75978a.getPackageName());
        HashMap map2 = new HashMap();
        c24377ie.f77460a = map2;
        Context context = this.f75978a;
        AbstractC24416n.m85864a(map2, "app_version", C24318g.m84966a(context, context.getPackageName()));
        Map<String, String> map3 = c24377ie.f77460a;
        Context context2 = this.f75978a;
        AbstractC24416n.m85864a(map3, "app_version_code", Integer.toString(C24318g.m84959a(context2, context2.getPackageName())));
        AbstractC24416n.m85864a(c24377ie.f77460a, "push_sdk_vn", "3_8_6");
        AbstractC24416n.m85864a(c24377ie.f77460a, "push_sdk_vc", Integer.toString(30806));
        AbstractC24416n.m85864a(c24377ie.f77460a, "token", c24138bM83918a.m83929b());
        C24372i.m85422a(this.f75978a, c24377ie.f77460a);
        if (!C24414l.m85860d()) {
            String strM84194a = C24204bn.m84194a(C24372i.m85441f(this.f75978a));
            String strM85443h = C24372i.m85443h(this.f75978a);
            if (!TextUtils.isEmpty(strM85443h)) {
                strM84194a = strM84194a + SymbolExpUtil.SYMBOL_COMMA + strM85443h;
            }
            if (!TextUtils.isEmpty(strM84194a)) {
                AbstractC24416n.m85864a(c24377ie.f77460a, "imei_md5", strM84194a);
            }
        }
        C24188ay.m84091a(this.f75978a).m84093a(c24377ie.f77460a);
        AbstractC24416n.m85864a(c24377ie.f77460a, "reg_id", c24138bM83918a.m83933c());
        AbstractC24416n.m85864a(c24377ie.f77460a, "reg_secret", c24138bM83918a.m83936d());
        AbstractC24416n.m85864a(c24377ie.f77460a, "accept_time", MiPushClient.getAcceptTime(this.f75978a).replace(SymbolExpUtil.SYMBOL_COMMA, "-"));
        if (this.f75979a) {
            AbstractC24416n.m85864a(c24377ie.f77460a, "aliases_md5", C24136au.m83915c(MiPushClient.getAllAlias(this.f75978a)));
            AbstractC24416n.m85864a(c24377ie.f77460a, "topics_md5", C24136au.m83915c(MiPushClient.getAllTopic(this.f75978a)));
            map = c24377ie.f77460a;
            strM83916d = C24136au.m83915c(MiPushClient.getAllUserAccount(this.f75978a));
            str = "accounts_md5";
        } else {
            AbstractC24416n.m85864a(c24377ie.f77460a, "aliases", C24136au.m83916d(MiPushClient.getAllAlias(this.f75978a)));
            AbstractC24416n.m85864a(c24377ie.f77460a, "topics", C24136au.m83916d(MiPushClient.getAllTopic(this.f75978a)));
            map = c24377ie.f77460a;
            strM83916d = C24136au.m83916d(MiPushClient.getAllUserAccount(this.f75978a));
            str = "user_accounts";
        }
        AbstractC24416n.m85864a(map, str, strM83916d);
        C24129an.m83860a(this.f75978a).m83880a(c24377ie, EnumC24351hf.Notification, false, (C24364hs) null);
    }
}
