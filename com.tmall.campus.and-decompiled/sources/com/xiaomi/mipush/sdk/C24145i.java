package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24173aj;
import com.xiaomi.push.C24421r;
import com.xiaomi.push.service.C24457ar;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.i */
/* JADX INFO: loaded from: classes8.dex */
public class C24145i {

    /* JADX INFO: renamed from: a */
    public static HashMap<String, String> f76010a = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public static synchronized String m83967a(Context context, String str) {
        String str2;
        str2 = f76010a.get(str);
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        return str2;
    }

    /* JADX INFO: renamed from: a */
    public static String m83968a(EnumC24141e enumC24141e) {
        int i = C24147k.f76014a[enumC24141e.ordinal()];
        if (i == 1) {
            return "hms_push_token";
        }
        if (i == 2) {
            return "fcm_push_token";
        }
        if (i == 3) {
            return "cos_push_token";
        }
        if (i != 4) {
            return null;
        }
        return "ftos_push_token";
    }

    /* JADX INFO: renamed from: a */
    public static HashMap<String, String> m83969a(Context context, EnumC24141e enumC24141e) {
        StringBuilder sb;
        EnumC24122af enumC24122af;
        HashMap<String, String> map = new HashMap<>();
        String strM83968a = m83968a(enumC24141e);
        if (TextUtils.isEmpty(strM83968a)) {
            return map;
        }
        int i = C24147k.f76014a[enumC24141e.ordinal()];
        String string = null;
        ApplicationInfo applicationInfo = null;
        if (i != 1) {
            if (i == 2) {
                sb = new StringBuilder();
                sb.append("brand:");
                enumC24122af = EnumC24122af.FCM;
            } else if (i == 3) {
                sb = new StringBuilder();
                sb.append("brand:");
                enumC24122af = EnumC24122af.OPPO;
            } else if (i == 4) {
                sb = new StringBuilder();
                sb.append("brand:");
                enumC24122af = EnumC24122af.VIVO;
            }
            sb.append(enumC24122af.name());
            sb.append("~");
            sb.append("token");
            sb.append(SymbolExpUtil.SYMBOL_COLON);
            sb.append(m83967a(context, strM83968a));
            sb.append("~");
            sb.append("package_name");
            sb.append(SymbolExpUtil.SYMBOL_COLON);
            sb.append(context.getPackageName());
            string = sb.toString();
        } else {
            try {
                applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            } catch (Exception e) {
                AbstractC24090b.m83718d(e.toString());
            }
            string = "brand:" + C24150n.m83981a(context).name() + "~token" + SymbolExpUtil.SYMBOL_COLON + m83967a(context, strM83968a) + "~package_name" + SymbolExpUtil.SYMBOL_COLON + context.getPackageName() + "~app_id" + SymbolExpUtil.SYMBOL_COLON + (applicationInfo != null ? applicationInfo.metaData.getInt("com.huawei.hms.client.appid") : -1);
        }
        map.put("RegInfo", string);
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static void m83970a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        String strM83968a = m83968a(EnumC24141e.ASSEMBLE_PUSH_HUAWEI);
        String strM83968a2 = m83968a(EnumC24141e.ASSEMBLE_PUSH_FCM);
        if (TextUtils.isEmpty(sharedPreferences.getString(strM83968a, "")) || !TextUtils.isEmpty(sharedPreferences.getString(strM83968a2, ""))) {
            return;
        }
        C24129an.m83860a(context).m83873a(2, strM83968a);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m83971a(Context context, EnumC24141e enumC24141e) {
        if (C24148l.m83979a(enumC24141e) != null) {
            return C24457ar.m86099a(context).m86107a(C24148l.m83979a(enumC24141e).m85185a(), true);
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static void m83972b(Context context) {
        C24142f.m83957a(context).register();
    }

    /* JADX INFO: renamed from: b */
    public static void m83973b(Context context, EnumC24141e enumC24141e, String str) {
        C24173aj.m84029a(context).m84034a(new RunnableC24146j(str, context, enumC24141e));
    }

    /* JADX INFO: renamed from: c */
    public static void m83974c(Context context) {
        C24142f.m83957a(context).unregister();
    }

    /* JADX INFO: renamed from: d */
    public static synchronized void m83976d(Context context, EnumC24141e enumC24141e, String str) {
        String strM83968a = m83968a(enumC24141e);
        if (TextUtils.isEmpty(strM83968a)) {
            AbstractC24090b.m83710a("ASSEMBLE_PUSH : can not find the key of token used in sp file");
            return;
        }
        C24421r.m85873a(context.getSharedPreferences("mipush_extra", 0).edit().putString(strM83968a, str));
        AbstractC24090b.m83710a("ASSEMBLE_PUSH : update sp file success!  " + str);
    }
}
