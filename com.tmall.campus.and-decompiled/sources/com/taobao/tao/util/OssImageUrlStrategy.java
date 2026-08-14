package com.taobao.tao.util;

import android.os.Build;
import android.text.TextUtils;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.luck.picture.lib.config.PictureMimeType;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.tao.image.ImageStrategyConfig;
import com.taobao.tao.image.Logger;
import com.taobao.tao.util.ImageStrategyExtra;
import com.taobao.tao.util.TaobaoImageUrlStrategy;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public class OssImageUrlStrategy {
    public static OssImageUrlStrategy sInstance;
    public Pattern mCdnRuleRegex;
    public static final String[] DEFAULT_OSS_DOMAINS = {"ossgw.alicdn.com"};
    public static final String[] DEFAULT_FUZZY_EXCLUDES = {"getAvatar", "@watermark"};
    public String[] mOssDomains = DEFAULT_OSS_DOMAINS;
    public String[] mFuzzyExcludePath = DEFAULT_FUZZY_EXCLUDES;
    public final ReentrantReadWriteLock mRWLock = new ReentrantReadWriteLock();

    public static synchronized OssImageUrlStrategy getInstance() {
        try {
            if (sInstance == null) {
                sInstance = new OssImageUrlStrategy();
            }
        } catch (Throwable th) {
            throw th;
        }
        return sInstance;
    }

    public boolean isOssDomain(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (TextUtils.equals(str, "ossgw.alicdn.com")) {
            return true;
        }
        this.mRWLock.readLock().lock();
        try {
            String[] strArr = this.mOssDomains;
            if (strArr != null) {
                int length = strArr.length;
                for (int i = 0; i < length; i++) {
                    if (str.indexOf(this.mOssDomains[i]) >= 0) {
                        return true;
                    }
                }
            }
            return false;
        } finally {
            this.mRWLock.readLock().unlock();
        }
    }

    public boolean isFuzzyExclude(String str) {
        this.mRWLock.readLock().lock();
        try {
            String[] strArr = this.mFuzzyExcludePath;
            if (strArr != null) {
                int length = strArr.length;
                for (int i = 0; i < length; i++) {
                    if (str.indexOf(this.mFuzzyExcludePath[i]) >= 0) {
                        this.mRWLock.readLock().unlock();
                        return true;
                    }
                }
            }
            return false;
        } finally {
            this.mRWLock.readLock().unlock();
        }
    }

    public String decideUrl(String str, int i, ImageStrategyConfig imageStrategyConfig) {
        if (isFuzzyExclude(str)) {
            Logger.m78589d("STRATEGY.ALL", "[OSS] fuzzy exclude, url=%s", str);
            return str;
        }
        ImageStrategyExtra.ImageUrlInfo ossRule = parseOssRule(str);
        StringBuilder sb = new StringBuilder(ossRule.base.length() + 26);
        sb.append(ossRule.base);
        sb.append(DinamicTokenizer.TokenDLR);
        decideWH(ossRule, imageStrategyConfig, i);
        String str2 = "";
        if (ossRule.width > 0) {
            sb.append("");
            sb.append(ossRule.width);
            sb.append("w");
            str2 = "_";
        }
        if (ossRule.height > 0) {
            sb.append(str2);
            sb.append(ossRule.height);
            sb.append(IAdInterListener.AdReqParam.HEIGHT);
            str2 = "_";
        }
        decideQuality(ossRule, imageStrategyConfig);
        if (!TextUtils.isEmpty(ossRule.quality)) {
            sb.append(str2);
            sb.append(ossRule.quality);
            str2 = "_";
        }
        if (decideSharpen(ossRule, imageStrategyConfig)) {
            sb.append(str2);
            sb.append(ossRule.sharpen);
            str2 = "_";
        }
        if (decideCut(ossRule, imageStrategyConfig)) {
            sb.append(str2);
            sb.append(ossRule.f71319cj);
            str2 = "_";
        }
        sb.append(str2);
        sb.append("1l");
        decideExtend(ossRule, imageStrategyConfig);
        if (TextUtils.isEmpty(ossRule.ext)) {
            sb.append("_");
            sb.append("1wh");
            sb.append(PictureMimeType.JPG);
        } else {
            sb.append(ossRule.ext);
        }
        sb.append(ossRule.suffix);
        String strSubstring = sb.substring(0);
        Logger.m78589d("STRATEGY.ALL", "[OSS] origin url=%s\ndecide url=%s", str, strSubstring);
        return strSubstring;
    }

    public final void decideWH(ImageStrategyExtra.ImageUrlInfo imageUrlInfo, ImageStrategyConfig imageStrategyConfig, int i) {
        int dip;
        TaobaoImageUrlStrategy taobaoImageUrlStrategy = TaobaoImageUrlStrategy.getInstance();
        if (taobaoImageUrlStrategy.isNetworkSlow()) {
            dip = (int) (((double) (i * taobaoImageUrlStrategy.getDip())) * 0.7d);
        } else {
            dip = (int) (i * taobaoImageUrlStrategy.getDip());
        }
        if (imageStrategyConfig.getFinalWidth() > 0 && imageStrategyConfig.getFinalHeight() > 0) {
            imageUrlInfo.width = imageStrategyConfig.getFinalWidth();
            imageUrlInfo.height = imageStrategyConfig.getFinalHeight();
            return;
        }
        if ((imageStrategyConfig.getSizeLimitType() != ImageStrategyConfig.SizeLimitType.ALL_LIMIT || imageUrlInfo.width <= 0 || imageUrlInfo.height <= 0) && dip >= 0) {
            int iTaobaoCDNPatten = taobaoImageUrlStrategy.taobaoCDNPatten(dip, true, !isConfigDisabled(imageStrategyConfig.isEnabledLevelModel()));
            int i2 = C209071.f71320x842d1be2[imageStrategyConfig.getSizeLimitType().ordinal()];
            if (i2 == 1) {
                imageUrlInfo.width = iTaobaoCDNPatten;
                imageUrlInfo.height = 0;
            } else if (i2 == 2) {
                imageUrlInfo.width = 0;
                imageUrlInfo.height = iTaobaoCDNPatten;
            } else {
                if (i2 != 3) {
                    return;
                }
                imageUrlInfo.height = iTaobaoCDNPatten;
                imageUrlInfo.width = iTaobaoCDNPatten;
            }
        }
    }

    /* JADX INFO: renamed from: com.taobao.tao.util.OssImageUrlStrategy$1 */
    public static /* synthetic */ class C209071 {

        /* JADX INFO: renamed from: $SwitchMap$com$taobao$tao$image$ImageStrategyConfig$SizeLimitType */
        public static final /* synthetic */ int[] f71320x842d1be2;

        static {
            int[] iArr = new int[ImageStrategyConfig.SizeLimitType.values().length];
            f71320x842d1be2 = iArr;
            try {
                iArr[ImageStrategyConfig.SizeLimitType.WIDTH_LIMIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71320x842d1be2[ImageStrategyConfig.SizeLimitType.HEIGHT_LIMIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71320x842d1be2[ImageStrategyConfig.SizeLimitType.ALL_LIMIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public final boolean decideQuality(ImageStrategyExtra.ImageUrlInfo imageUrlInfo, ImageStrategyConfig imageStrategyConfig) {
        if (isConfigDisabled(imageStrategyConfig.isEnabledQuality()) || imageStrategyConfig.getFinalImageQuality() == TaobaoImageUrlStrategy.ImageQuality.non) {
            return false;
        }
        if (imageStrategyConfig.getFinalImageQuality() != null) {
            imageUrlInfo.quality = imageStrategyConfig.getFinalImageQuality().getOssQuality();
            return true;
        }
        if (TaobaoImageUrlStrategy.getInstance().isNetworkSlow()) {
            imageUrlInfo.quality = TaobaoImageUrlStrategy.ImageQuality.q75.getOssQuality();
            return true;
        }
        imageUrlInfo.quality = TaobaoImageUrlStrategy.ImageQuality.q90.getOssQuality();
        return true;
    }

    public final boolean decideSharpen(ImageStrategyExtra.ImageUrlInfo imageUrlInfo, ImageStrategyConfig imageStrategyConfig) {
        if (isConfigDisabled(imageStrategyConfig.isEnabledSharpen()) || !TaobaoImageUrlStrategy.getInstance().isNetworkSlow()) {
            return false;
        }
        imageUrlInfo.sharpen = "1sh";
        return true;
    }

    public static boolean decideCut(ImageStrategyExtra.ImageUrlInfo imageUrlInfo, ImageStrategyConfig imageStrategyConfig) {
        if (imageStrategyConfig.getCutType() == null || imageStrategyConfig.getCutType() == TaobaoImageUrlStrategy.CutType.non) {
            return false;
        }
        imageUrlInfo.f71319cj = imageStrategyConfig.getCutType().getOssCut();
        return true;
    }

    public final void decideExtend(ImageStrategyExtra.ImageUrlInfo imageUrlInfo, ImageStrategyConfig imageStrategyConfig) {
        if (".gif".equals(imageUrlInfo.ext)) {
            return;
        }
        boolean z = ImageStrategyConfig.isWebpDegrade && Build.VERSION.SDK_INT == 28;
        if (imageStrategyConfig.isForcedWebPOn() || !(isConfigDisabled(imageStrategyConfig.isEnabledWebP()) || !TaobaoImageUrlStrategy.getInstance().isSupportWebP() || imageUrlInfo.suffix.contains("imgwebptag=0"))) {
            if (z) {
                return;
            }
            imageUrlInfo.ext = ".webp";
        } else if (".webp".equals(imageUrlInfo.ext)) {
            imageUrlInfo.ext = null;
        }
    }

    public final boolean isConfigDisabled(Boolean bool) {
        return (bool == null || bool.booleanValue()) ? false : true;
    }

    public final ImageStrategyExtra.ImageUrlInfo parseOssRule(String str) {
        ImageStrategyExtra.ImageUrlInfo baseUrlInfo = ImageStrategyExtra.getBaseUrlInfo(str);
        String str2 = baseUrlInfo.base;
        int iLastIndexOf = str2.lastIndexOf(64);
        if (iLastIndexOf < 0) {
            return baseUrlInfo;
        }
        if (this.mCdnRuleRegex == null) {
            this.mCdnRuleRegex = Pattern.compile(String.format("%s(?:(?:%s?(\\d+)w[%s\\.])|(?:%s?(\\d+)w$)|(?:%s?(\\d+)h)|(?:%s?(\\d+[Qq]))|(?:%s?[^%s.]+))+", Character.valueOf(DinamicTokenizer.TokenDLR), "_", "_", "_", "_", "_", "_", "_"));
        }
        Matcher matcher = this.mCdnRuleRegex.matcher(str2);
        baseUrlInfo.base = str2.substring(0, iLastIndexOf);
        if (!matcher.find(iLastIndexOf) || matcher.groupCount() < 4) {
            return baseUrlInfo;
        }
        try {
            String strGroup = matcher.group(1);
            if (strGroup == null) {
                strGroup = matcher.group(2);
            }
            String strGroup2 = matcher.group(3);
            String strGroup3 = matcher.group(4);
            if (!TextUtils.isEmpty(strGroup)) {
                baseUrlInfo.width = Integer.parseInt(strGroup);
            }
            if (!TextUtils.isEmpty(strGroup2)) {
                baseUrlInfo.height = Integer.parseInt(strGroup2);
            }
            if (!TextUtils.isEmpty(strGroup3)) {
                baseUrlInfo.quality = strGroup3;
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
            Logger.m78590e("STRATEGY.ALL", "ImageStrategyExtra parseImageUrl convert number error:%s", e.getMessage());
        }
        return baseUrlInfo;
    }
}
