package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24204bn;
import com.xiaomi.push.C24354hi;
import com.xiaomi.push.C24355hj;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.C24388ip;
import com.xiaomi.push.C24526t;
import com.xiaomi.push.C24532z;
import com.xiaomi.push.EnumC24361hp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.xiaomi.push.service.bp */
/* JADX INFO: loaded from: classes8.dex */
public class C24482bp {

    /* JADX INFO: renamed from: a */
    public static String f78057a;

    /* JADX INFO: renamed from: a */
    public static SimpleDateFormat f78058a;

    /* JADX INFO: renamed from: a */
    public static AtomicLong f78059a = new AtomicLong(0);

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd");
        f78058a = simpleDateFormat;
        f78057a = simpleDateFormat.format(Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX INFO: renamed from: a */
    public static C24377ie m86203a(String str, String str2, C24354hi c24354hi) {
        return new C24377ie(BiddingConst.ADN_ID.OTHER, false).m85530d(str).m85522b(str2).m85513a(C24532z.m86375a(C24388ip.m85766a(c24354hi))).m85526c(EnumC24361hp.UploadTinyData.f77187a);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized String m86204a() {
        String str;
        try {
            str = f78058a.format(Long.valueOf(System.currentTimeMillis()));
            if (!TextUtils.equals(f78057a, str)) {
                f78059a.set(0L);
                f78057a = str;
            }
        } catch (Throwable th) {
            throw th;
        }
        return str + "-" + f78059a.incrementAndGet();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList<C24377ie> m86205a(List<C24355hj> list, String str, String str2, int i) {
        int length;
        String str3;
        if (list == null) {
            str3 = "requests can not be null in TinyDataHelper.transToThriftObj().";
        } else {
            if (list.size() != 0) {
                ArrayList<C24377ie> arrayList = new ArrayList<>();
                C24354hi c24354hi = new C24354hi();
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    C24355hj c24355hj = list.get(i3);
                    if (c24355hj != null) {
                        if (c24355hj.m85156a() == null || !c24355hj.m85156a().containsKey("item_size")) {
                            length = 0;
                        } else {
                            String str4 = c24355hj.m85156a().get("item_size");
                            if (TextUtils.isEmpty(str4)) {
                                length = 0;
                                if (c24355hj.m85156a().size() != 1) {
                                }
                            } else {
                                try {
                                    length = Integer.parseInt(str4);
                                } catch (Exception unused) {
                                    length = 0;
                                }
                                if (c24355hj.m85156a().size() != 1) {
                                    c24355hj.m85153a((Map<String, String>) null);
                                } else {
                                    c24355hj.m85156a().remove("item_size");
                                }
                            }
                        }
                        if (length <= 0) {
                            length = C24388ip.m85766a(c24355hj).length;
                        }
                        if (length > i) {
                            AbstractC24090b.m83718d("TinyData is too big, ignore upload request item:" + c24355hj.m85172d());
                        } else {
                            if (i2 + length > i) {
                                arrayList.add(m86203a(str, str2, c24354hi));
                                c24354hi = new C24354hi();
                                i2 = 0;
                            }
                            c24354hi.m85146a(c24355hj);
                            i2 += length;
                        }
                    }
                }
                if (c24354hi.m85143a() != 0) {
                    arrayList.add(m86203a(str, str2, c24354hi));
                }
                return arrayList;
            }
            str3 = "requests.length is 0 in TinyDataHelper.transToThriftObj().";
        }
        AbstractC24090b.m83718d(str3);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m86206a(Context context, String str, String str2, long j, String str3) {
        C24355hj c24355hj = new C24355hj();
        c24355hj.m85171d(str);
        c24355hj.m85167c(str2);
        c24355hj.m85151a(j);
        c24355hj.m85163b(str3);
        c24355hj.m85152a("push_sdk_channel");
        c24355hj.m85179g(context.getPackageName());
        c24355hj.m85174e(context.getPackageName());
        c24355hj.m85154a(true);
        c24355hj.m85162b(System.currentTimeMillis());
        c24355hj.m85177f(m86204a());
        C24483bq.m86209a(context, c24355hj);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86207a(C24355hj c24355hj, boolean z) {
        String str;
        if (c24355hj == null) {
            str = "item is null, verfiy ClientUploadDataItem failed.";
        } else if (!z && TextUtils.isEmpty(c24355hj.f76973a)) {
            str = "item.channel is null or empty, verfiy ClientUploadDataItem failed.";
        } else if (TextUtils.isEmpty(c24355hj.f76980d)) {
            str = "item.category is null or empty, verfiy ClientUploadDataItem failed.";
        } else if (TextUtils.isEmpty(c24355hj.f76979c)) {
            str = "item.name is null or empty, verfiy ClientUploadDataItem failed.";
        } else if (!C24204bn.m84201a(c24355hj.f76980d)) {
            str = "item.category can only contain ascii char, verfiy ClientUploadDataItem failed.";
        } else if (C24204bn.m84201a(c24355hj.f76979c)) {
            String str2 = c24355hj.f76978b;
            if (str2 == null || str2.length() <= 10240) {
                return false;
            }
            str = "item.data is too large(" + c24355hj.f76978b.length() + "), max size for data is 10240 , verfiy ClientUploadDataItem failed.";
        } else {
            str = "item.name can only contain ascii char, verfiy ClientUploadDataItem failed.";
        }
        AbstractC24090b.m83710a(str);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86208a(String str) {
        return !C24526t.m86359b() || "com.miui.hybrid".equals(str);
    }
}
