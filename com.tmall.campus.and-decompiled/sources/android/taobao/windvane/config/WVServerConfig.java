package android.taobao.windvane.config;

import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.webview.IUrlFilter;
import android.text.TextUtils;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes.dex */
public class WVServerConfig {
    public static String ALLOW_ACCESS_DOMAIN_PATTERN = "https?:\\/\\/(g|img|gw)\\.alicdn\\.com\\/.*";
    public static String DOMAIN_PATTERN = "^https?:\\/\\/(([^/\\?#]+\\.)*((mp\\.dfkhgj|mp\\.iuynfg|mp\\.edcdfg|mp\\.asczwa|taobao|tmall|juhuasuan|xiami|amap|taobaocdn|alipay|etao|alibaba|aliyun|alimama|weibo|tanx|laiwang|alicdn|mmstat|yunos|alibaba-inc|alitrip|aliloan|kanbox|wirlesshare|dingtalk|alimei|cnzz|kuaidadi|autonavi|m\\.yintai|polyinno|spdyidea|h5util|h5tool|5945i|miaostreet|1688|cainiao-inc|cainiao|taohua|m\\.jiaoyimao|m\\.dfkhgj|m\\.edcdfg|liangxinyao|taopiaopiao|fliggy|feizhu|mashangfangxin|youku|im\\.alisoft|100x100w|koubei|alibabausercontent|hemaos|alihive|(jishi|cdn)\\.rantu|ishuqi|jishi\\.aligames|aligames|h5\\.shyhhema|duanqu|y\\.xevddy|l\\.xevddy|portalpro\\.hemaos)\\.com|(tb|tbcdn|weibo|mashort|mybank|uc|feizhu|alihealth|alios|xixi\\.fullspeed|image\\.9game|pass\\.alios|damai|portal-h5\\.hemayx)\\.cn|(fastidea|juzone)\\.(me|cc)|(lemon\\.faas\\.ele|marketing-feast\\.faas\\.ele|lemon\\.ele|tb\\.ele|h5\\.ele|juhs|t-series-act\\.faas\\.ele|2018-bill\\.faas\\.ele)\\.me|lwurl\\.to|(taobao|alipay|cnzz|fliggy|feizhu|tmall)\\.net|tdd\\.la|yao\\.95095\\.com|(tmall|alipay|fliggy)\\.hk|ahd\\.so|atb\\.so|mshare\\.cc|xianyu\\.mobi|ynuf\\.aliapp\\.org|doctoryou\\.ai|m\\.10010\\.com\\/queen\\/alitrip\\/alipay\\.html|gseller\\.cn-shanghai\\.oss\\.aliyun-inc\\.com|gw\\.alipayobjects\\.com\\/as\\/g\\/memberAsset\\/zfb-tbcard|wegame-web-daily\\.uc\\.test)([\\?|#|/].*)?|go(/.*)?)$";
    public static String EMBED_DOMAIN_PATTERN = "";
    public static String FORBIDDEN_DOMAIN_PATTERN = "";
    public static String SUPPORT_DOWNLOAD_DOMAIN_PATTERN = "";
    public static String THIRD_PARTY_DOMAIN_PATTERN = "^((https?:)?\\/\\/([^/\\?#]+\\.)*((5317wan|guahao|wap\\.wandafilm|wrating|alipayobjects|(hft|\\w+app)\\.evergrande|jmt\\.wxcsgd|mpay\\.cx580|mt\\.locojoy|cpa1\\.locojoy|miiee|imaijia)\\.com|(h5\\.edaijia|beta\\.library\\.sh|web\\.chelaile\\.net|app3\\.shmzj\\.gov|bsfw\\.qingdao\\.gov|www\\.hzpolice\\.gov|www\\.sxgajj\\.gov|service\\.zjzwfw\\.gov|people\\.com|hbjg\\.premier-tech)\\.cn|(aliplay|ali\\.hk515)\\.net|tmall\\.pp\\.cc|ele\\.me)([\\?|#|/|:].*)?)$";
    public static Pattern allowAccessDomain;
    public static Pattern domainPat;
    public static Pattern forbiddenDomain;
    public static Pattern supportDownloadDomain;
    public static Pattern thirdPartyDomain;

    public static boolean isTrustedUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (WVCommonConfig.commonConfig.useURLConfigInServerConfig) {
            return WVUrlMatchUtils.getInstance().isTrustedUrl(str);
        }
        return isTrustedUrlByOldMatcher(str);
    }

    public static boolean isTrustedUrlByOldMatcher(String str) {
        if (domainPat == null) {
            if (TextUtils.isEmpty(DOMAIN_PATTERN)) {
                DOMAIN_PATTERN = "^https?:\\/\\/(([^/\\?#]+\\.)*((mp\\.dfkhgj|mp\\.iuynfg|mp\\.edcdfg|mp\\.asczwa|taobao|tmall|juhuasuan|xiami|amap|taobaocdn|alipay|etao|alibaba|aliyun|alimama|weibo|tanx|laiwang|alicdn|mmstat|yunos|alibaba-inc|alitrip|aliloan|kanbox|wirlesshare|dingtalk|alimei|cnzz|kuaidadi|autonavi|m\\.yintai|polyinno|spdyidea|h5util|h5tool|5945i|miaostreet|1688|cainiao-inc|cainiao|taohua|m\\.jiaoyimao|m\\.dfkhgj|m\\.edcdfg|liangxinyao|taopiaopiao|fliggy|feizhu|mashangfangxin|youku|im\\.alisoft|100x100w|koubei|alibabausercontent|hemaos|alihive|(jishi|cdn)\\.rantu|ishuqi|jishi\\.aligames|aligames|h5\\.shyhhema|duanqu|y\\.xevddy|l\\.xevddy|portalpro\\.hemaos)\\.com|(tb|tbcdn|weibo|mashort|mybank|uc|feizhu|alihealth|alios|xixi\\.fullspeed|image\\.9game|pass\\.alios|damai|portal-h5\\.hemayx)\\.cn|(fastidea|juzone)\\.(me|cc)|(lemon\\.faas\\.ele|marketing-feast\\.faas\\.ele|lemon\\.ele|tb\\.ele|h5\\.ele|juhs|t-series-act\\.faas\\.ele|2018-bill\\.faas\\.ele)\\.me|lwurl\\.to|(taobao|alipay|cnzz|fliggy|feizhu|tmall)\\.net|tdd\\.la|yao\\.95095\\.com|(tmall|alipay|fliggy)\\.hk|ahd\\.so|atb\\.so|mshare\\.cc|xianyu\\.mobi|ynuf\\.aliapp\\.org|doctoryou\\.ai|m\\.10010\\.com\\/queen\\/alitrip\\/alipay\\.html|gseller\\.cn-shanghai\\.oss\\.aliyun-inc\\.com|gw\\.alipayobjects\\.com\\/as\\/g\\/memberAsset\\/zfb-tbcard|wegame-web-daily\\.uc\\.test)([\\?|#|/].*)?|go(/.*)?)$";
            }
            try {
                domainPat = Pattern.compile(DOMAIN_PATTERN, 2);
                TaoLog.m17d("WVServerConfig", "compile pattern domainPat rule, " + DOMAIN_PATTERN);
            } catch (PatternSyntaxException e) {
                TaoLog.m19e("WVServerConfig", " PatternSyntaxException pattern:" + e.getMessage());
            }
        }
        try {
            Pattern pattern = domainPat;
            if (pattern != null) {
                return pattern.matcher(str).matches();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isThirdPartyUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (WVCommonConfig.commonConfig.useURLConfigInServerConfig) {
            return WVUrlMatchUtils.getInstance().isThirdPartyUrl(str);
        }
        return isThirdPartyUrlByOldMatcher(str);
    }

    public static boolean isThirdPartyUrlByOldMatcher(String str) {
        if (thirdPartyDomain == null) {
            if (TextUtils.isEmpty(THIRD_PARTY_DOMAIN_PATTERN)) {
                THIRD_PARTY_DOMAIN_PATTERN = "^((https?:)?\\/\\/([^/\\?#]+\\.)*((5317wan|guahao|wap\\.wandafilm|wrating|alipayobjects|(hft|\\w+app)\\.evergrande|jmt\\.wxcsgd|mpay\\.cx580|mt\\.locojoy|cpa1\\.locojoy|miiee|imaijia)\\.com|(h5\\.edaijia|beta\\.library\\.sh|web\\.chelaile\\.net|app3\\.shmzj\\.gov|bsfw\\.qingdao\\.gov|www\\.hzpolice\\.gov|www\\.sxgajj\\.gov|service\\.zjzwfw\\.gov|people\\.com|hbjg\\.premier-tech)\\.cn|(aliplay|ali\\.hk515)\\.net|tmall\\.pp\\.cc|ele\\.me)([\\?|#|/|:].*)?)$";
            }
            try {
                thirdPartyDomain = Pattern.compile(THIRD_PARTY_DOMAIN_PATTERN, 2);
                TaoLog.m17d("WVServerConfig", "compile pattern thirdPartyDomain rule, " + THIRD_PARTY_DOMAIN_PATTERN);
            } catch (PatternSyntaxException e) {
                TaoLog.m19e("WVServerConfig", " PatternSyntaxException pattern:" + e.getMessage());
            }
        }
        try {
            Pattern pattern = thirdPartyDomain;
            if (pattern != null) {
                return pattern.matcher(str).matches();
            }
            return false;
        } catch (Exception e2) {
            TaoLog.m19e("WVServerConfig", "error " + e2.toString());
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean isBlackUrl(String str, IUrlFilter iUrlFilter) {
        if (iUrlFilter.canUseUrlConfig()) {
            return WVUrlMatchUtils.getInstance().isForbiddenOpen(str);
        }
        return isBlackUrl(str);
    }

    public static boolean isBlackUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (WVCommonConfig.commonConfig.useURLConfigInServerConfig) {
            return WVUrlMatchUtils.getInstance().isForbiddenOpen(str);
        }
        return isBlackUrlByOldMatcher(str);
    }

    public static boolean isBlackUrlByOldMatcher(String str) {
        if (forbiddenDomain == null) {
            if (TextUtils.isEmpty(FORBIDDEN_DOMAIN_PATTERN)) {
                FORBIDDEN_DOMAIN_PATTERN = "";
            }
            try {
                forbiddenDomain = Pattern.compile(FORBIDDEN_DOMAIN_PATTERN, 2);
                TaoLog.m17d("WVServerConfig", "compile pattern black rule, " + FORBIDDEN_DOMAIN_PATTERN);
            } catch (PatternSyntaxException e) {
                TaoLog.m19e("WVServerConfig", " PatternSyntaxException pattern:" + e.getMessage());
            }
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return forbiddenDomain.matcher(str).matches();
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isAllowAccess(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (allowAccessDomain == null) {
            if (TextUtils.isEmpty(ALLOW_ACCESS_DOMAIN_PATTERN)) {
                ALLOW_ACCESS_DOMAIN_PATTERN = "";
            }
            try {
                allowAccessDomain = Pattern.compile(ALLOW_ACCESS_DOMAIN_PATTERN, 2);
                TaoLog.m17d("WVServerConfig", "compile pattern allowAccessDomain rule, " + ALLOW_ACCESS_DOMAIN_PATTERN);
            } catch (PatternSyntaxException e) {
                TaoLog.m19e("WVServerConfig", " PatternSyntaxException pattern:" + e.getMessage());
            }
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                return allowAccessDomain.matcher(str).matches();
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
