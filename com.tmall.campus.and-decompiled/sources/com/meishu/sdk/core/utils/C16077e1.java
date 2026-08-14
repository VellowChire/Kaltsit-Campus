package com.meishu.sdk.core.utils;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.core.webview.C16179o;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.platform.p1179ms.splash.C16520k;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.e1 */
/* JADX INFO: compiled from: RewardWebUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16077e1 {

    /* JADX INFO: renamed from: a */
    public static BaseAdSlot f60179a;

    /* JADX INFO: renamed from: a */
    public static boolean m71848a(Context context, BaseAdSlot baseAdSlot) {
        BaseAdSlot baseAdSlot2;
        if (!m71849b(context) || TextUtils.isEmpty(baseAdSlot.getReward_tmp_url()) || baseAdSlot.getRewardTmpId() <= 0 || baseAdSlot.getReward_tmp_type() <= 0 || !C16179o.m72063a(baseAdSlot.getReward_tmp_url())) {
            return false;
        }
        f60179a = baseAdSlot;
        try {
            if (!TextUtils.isEmpty(((C16233f) baseAdSlot).title) || !TextUtils.isEmpty(f60179a.getDesc()) || !TextUtils.isEmpty(f60179a.getIcon())) {
                if (m71850c(context)) {
                    return true;
                }
                if (m71847a(context) && (baseAdSlot2 = f60179a) != null && !TextUtils.isEmpty(baseAdSlot2.getDeep_link())) {
                    return true;
                }
                try {
                    if (f60179a.getInteractionType() == 1 && f60179a.getDirect_market() == 1) {
                        if (!TextUtils.isEmpty(f60179a.getPackageName())) {
                            return true;
                        }
                    }
                } catch (Exception unused) {
                }
                if (f60179a.getInteractionType() != 1) {
                    if (f60179a.getdUrl() != null) {
                        return true;
                    }
                }
            }
        } catch (Exception unused2) {
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m71849b(Context context) {
        try {
            return ((context.getResources().getConfiguration().orientation == 2) || Boolean.TRUE.equals(C16520k.m72303a(context))) ? false : true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m71850c(Context context) {
        if (TextUtils.isEmpty(f60179a.getWx_username()) || TextUtils.isEmpty(f60179a.getWx_appid())) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.tencent.mm", 256) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m71847a(Context context) {
        BaseAdSlot baseAdSlot = f60179a;
        boolean z = false;
        if (baseAdSlot == null) {
            return false;
        }
        String packageName = baseAdSlot.getPackageName();
        try {
            if (!TextUtils.isEmpty(packageName) && !packageName.contains("://")) {
                if (context.getPackageManager().getPackageInfo(packageName, 256) != null) {
                    z = true;
                }
            } else {
                Intent uri = Intent.parseUri(f60179a.getDeep_link(), 0);
                uri.addCategory("android.intent.category.BROWSABLE");
                uri.setComponent(null);
                uri.setSelector(null);
                if (uri.resolveActivity(AdSdk.getContext().getPackageManager()) != null) {
                    z = true;
                }
            }
        } catch (Exception unused) {
        }
        return z;
    }
}
