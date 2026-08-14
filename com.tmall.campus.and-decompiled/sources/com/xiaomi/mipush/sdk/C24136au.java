package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoaderConfigure;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24168ae;
import com.xiaomi.push.C24173aj;
import com.xiaomi.push.C24204bn;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.EnumC24356hk;
import com.xiaomi.push.service.C24457ar;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.au */
/* JADX INFO: loaded from: classes8.dex */
public class C24136au {
    /* JADX INFO: renamed from: a */
    public static void m83911a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        long j = sharedPreferences.getLong("last_sync_info", -1L);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        long jM86100a = C24457ar.m86099a(context).m86100a(EnumC24356hk.SyncInfoFrequency.m85185a(), AVMDLDataLoaderConfigure.DEFAULT_MAX_CACHE_AGE);
        if (j != -1) {
            if (Math.abs(jCurrentTimeMillis - j) <= jM86100a) {
                return;
            } else {
                m83913a(context, true);
            }
        }
        sharedPreferences.edit().putLong("last_sync_info", jCurrentTimeMillis).commit();
    }

    /* JADX INFO: renamed from: a */
    public static void m83912a(Context context, C24377ie c24377ie) {
        AbstractC24090b.m83710a("need to update local info with: " + c24377ie.m85515a());
        String str = c24377ie.m85515a().get("accept_time");
        if (str != null) {
            MiPushClient.removeAcceptTime(context);
            String[] strArrSplit = str.split("-");
            if (strArrSplit.length == 2) {
                MiPushClient.addAcceptTime(context, strArrSplit[0], strArrSplit[1]);
                if ("00:00".equals(strArrSplit[0]) && "00:00".equals(strArrSplit[1])) {
                    C24138b.m83918a(context).m83926a(true);
                } else {
                    C24138b.m83918a(context).m83926a(false);
                }
            }
        }
        String str2 = c24377ie.m85515a().get("aliases");
        if (str2 != null) {
            MiPushClient.removeAllAliases(context);
            if (!"".equals(str2)) {
                for (String str3 : str2.split(SymbolExpUtil.SYMBOL_COMMA)) {
                    MiPushClient.addAlias(context, str3);
                }
            }
        }
        String str4 = c24377ie.m85515a().get("topics");
        if (str4 != null) {
            MiPushClient.removeAllTopics(context);
            if (!"".equals(str4)) {
                for (String str5 : str4.split(SymbolExpUtil.SYMBOL_COMMA)) {
                    MiPushClient.addTopic(context, str5);
                }
            }
        }
        String str6 = c24377ie.m85515a().get("user_accounts");
        if (str6 != null) {
            MiPushClient.removeAllAccounts(context);
            if ("".equals(str6)) {
                return;
            }
            for (String str7 : str6.split(SymbolExpUtil.SYMBOL_COMMA)) {
                MiPushClient.addAccount(context, str7);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83913a(Context context, boolean z) {
        C24173aj.m84029a(context).m84034a(new RunnableC24137av(context, z));
    }

    /* JADX INFO: renamed from: c */
    public static String m83915c(List<String> list) {
        String strM84194a = C24204bn.m84194a(m83916d(list));
        return (TextUtils.isEmpty(strM84194a) || strM84194a.length() <= 4) ? "" : strM84194a.substring(0, 4).toLowerCase();
    }

    /* JADX INFO: renamed from: d */
    public static String m83916d(List<String> list) {
        String str = "";
        if (C24168ae.m84021a(list)) {
            return "";
        }
        ArrayList<String> arrayList = new ArrayList(list);
        Collections.sort(arrayList, Collator.getInstance(Locale.CHINA));
        for (String str2 : arrayList) {
            if (!TextUtils.isEmpty(str)) {
                str = str + SymbolExpUtil.SYMBOL_COMMA;
            }
            str = str + str2;
        }
        return str;
    }
}
