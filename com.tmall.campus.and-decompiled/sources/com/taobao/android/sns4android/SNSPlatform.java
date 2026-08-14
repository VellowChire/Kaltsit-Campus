package com.taobao.android.sns4android;

import android.text.TextUtils;
import com.ali.user.open.core.Site;
import com.alipay.sdk.p048m.p087u.C3786n;

/* JADX INFO: loaded from: classes6.dex */
public enum SNSPlatform {
    PLATFORM_GOOGLE("google", "", false),
    PLATFORM_FACEBOOK("facebook", "com.facebook.katana", true),
    PLATFORM_TWITTER("twitter", "com.twitter.android", true),
    PLATFORM_LINKEDIN("linkedin", "com.linkedin.android", true),
    PLATFORM_QQ("qq", "com.tencent.mobileqq", false),
    PLATFORM_WEIXIN("weixin", "com.tencent.mm", false),
    PLATFORM_WEIBO("weibo", "com.sina.weibo", true),
    PLATFORM_ALIPAY("alipay", C3786n.f5621b, true),
    PLATFORM_ALIPAYINSIDE("alipay", C3786n.f5621b, true),
    PLATFORM_LINE("line", "jp.naver.line.android", true),
    PLATFORM_TAOBAO("taobao", "com.taobao.taobao", true),
    PLATFORM_OTHERS("other", "", false),
    PLATFORM_HUAWEI("Huawei", "", false),
    PLATFORM_UC("UC", "", true),
    PLATFORM_NETEASE("wangyi_mail", "", true),
    PLATFORM_WC("ctid", "cn.cyberIdentity.certification", false),
    PLATFORM_DINGTALK_EA("dingtalk", "com.alibaba.android.rimet ", false),
    PLATFORM_DINGDING(Site.DING, "com.alibaba.android.rimet ", false),
    PLATFORM_HONOR("honor", "", false);

    private boolean canAuthByH5;
    private String packageName;
    private String platform;

    public String getPlatform() {
        return this.platform;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public boolean canAuthByH5() {
        return this.canAuthByH5;
    }

    SNSPlatform(String str, String str2, boolean z) {
        this.platform = str;
        this.packageName = str2;
        this.canAuthByH5 = z;
    }

    public static SNSPlatform convertSNSPlatform(String str) {
        if (TextUtils.equals(str, "qq")) {
            return PLATFORM_QQ;
        }
        if (TextUtils.equals(str, "alipay") || TextUtils.equals(str, "alipay3")) {
            return PLATFORM_ALIPAY;
        }
        if (TextUtils.equals(str, "weibo") || TextUtils.equals(str, "sina")) {
            return PLATFORM_WEIBO;
        }
        if (TextUtils.equals(str, "weixin") || TextUtils.equals(str, "wechat")) {
            return PLATFORM_WEIXIN;
        }
        if (TextUtils.equals(str, "taobao")) {
            return PLATFORM_TAOBAO;
        }
        return null;
    }
}
