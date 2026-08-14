package com.ali.user.open.core;

import android.text.TextUtils;
import com.ali.user.open.core.config.ConfigManager;
import com.ali.user.open.core.util.CommonUtils;
import mtopsdk.mtop.intf.MtopAccountSiteUtils;

/* JADX INFO: loaded from: classes2.dex */
public class Site {
    public static final String ALIPAY = "alipay";
    public static final String ALIYUN_YUNPAN = "yunpan";
    public static final String AMAP = "gaode";
    public static final String CAINIAO = "cainiao";
    public static final String CAINIAO2C = "cainiao2c";
    public static final String DAMAI = "damai";
    public static final String DING = "dingding";
    public static final String ELEME = "eleme";
    public static final String HONOR = "honor";
    public static final String ICBU = "icbu";
    public static final String JIUYOU = "jiuyou";
    public static final String KAOLA = "kaola";
    public static final String KOUBEI = "koubei";
    public static final String LAIFENG_NEW = "laifeng";
    public static final String MIFENG = "mifeng";
    public static final String NETEASE = "netease";

    /* JADX INFO: renamed from: QQ */
    public static final String f4311QQ = "qq";
    public static final String QURAK = "qurak";
    public static final String QU_TOUTIAO = "qu_toutiao";
    public static final String STARBUCKS = "starbucks";
    public static final String TAOBAO = "taobao";
    public static final String TUDOU = "tudou";

    /* JADX INFO: renamed from: UC */
    public static final String f4312UC = "uc";
    public static final String WECHAT = "wechat";
    public static final String WEIBO = "weibo";
    public static final String WENYU_GAME = "wenyu_game";
    public static final String XIAMI = "xiami";
    public static final String XIANYU = "xianyu";
    public static final String YABO = "yabo";
    public static final String YOUKU = "youku";

    public @interface SiteName {
    }

    public static boolean isHavanaSite(String str) {
        return TextUtils.equals(str, "taobao") || TextUtils.equals(str, ICBU) || TextUtils.equals(str, DAMAI) || TextUtils.equals(str, YABO) || TextUtils.equals(str, YOUKU) || TextUtils.equals(str, ALIYUN_YUNPAN) || TextUtils.equals(str, CAINIAO) || TextUtils.equals(str, CAINIAO2C) || TextUtils.equals(str, KOUBEI);
    }

    public static int getHavanaSite(String str) {
        if (TextUtils.equals(str, "taobao")) {
            return 0;
        }
        if (TextUtils.equals(str, ICBU)) {
            return 4;
        }
        if (TextUtils.equals(str, DAMAI)) {
            return 18;
        }
        if (TextUtils.equals(str, CAINIAO)) {
            return 21;
        }
        if (TextUtils.equals(str, "eleme")) {
            return 25;
        }
        if (TextUtils.equals(str, YABO)) {
            return 28;
        }
        if (TextUtils.equals(str, KAOLA)) {
            return 39;
        }
        if (TextUtils.equals(str, ALIYUN_YUNPAN)) {
            return 52;
        }
        if (TextUtils.equals(str, "xianyu")) {
            return 77;
        }
        if (TextUtils.equals(str, CAINIAO2C)) {
            return 78;
        }
        return TextUtils.equals(str, KOUBEI) ? 82 : 0;
    }

    public static String getMtopInstanceTag(String str) {
        if (ConfigManager.getInstance().useNewMtopInstanceId) {
            try {
                int i = MtopAccountSiteUtils.$r8$clinit;
                return (String) MtopAccountSiteUtils.class.getMethod("getInstanceId", String.class).invoke(null, str);
            } catch (Throwable th) {
                CommonUtils.sendUT("ucc_getMtopInstanceTag_exception");
                th.printStackTrace();
                return "";
            }
        }
        return "havana-instance-" + str;
    }
}
