package com.taobao.tao.util;

import android.text.TextUtils;
import com.luck.picture.lib.config.PictureMimeType;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.image.ImageStrategyConfig;
import com.taobao.tao.image.Logger;
import com.taobao.tao.util.ImageStrategyExtra;
import com.taobao.tao.util.TaobaoImageUrlStrategy;

/* JADX INFO: loaded from: classes6.dex */
public class ImageStrategyDecider {
    public static String decideUrl(String str, Integer num, Integer num2, Object obj) {
        return decideUrl(str, num, num2, obj, true);
    }

    public static String decideUrl(String str, Integer num, Integer num2, Object obj, boolean z) {
        ImageStrategyConfig imageStrategyConfigBuild;
        int iMax;
        if (obj instanceof ImageStrategyConfig) {
            imageStrategyConfigBuild = (ImageStrategyConfig) obj;
        } else {
            imageStrategyConfigBuild = ImageStrategyConfig.newBuilderWithName("default").build();
        }
        if (imageStrategyConfigBuild.getSizeLimitType() == ImageStrategyConfig.SizeLimitType.WIDTH_LIMIT) {
            iMax = num.intValue();
        } else if (imageStrategyConfigBuild.getSizeLimitType() == ImageStrategyConfig.SizeLimitType.HEIGHT_LIMIT) {
            iMax = num2.intValue();
        } else {
            iMax = Math.max(num.intValue(), num2.intValue());
        }
        if (iMax > 0) {
            iMax = (int) (iMax / TaobaoImageUrlStrategy.getInstance().getDip());
        }
        if (Logger.isLoggable('D')) {
            Logger.m78589d("STRATEGY.ALL", "ImageStrategyDecider decideUrl, url=%s, width=%d, height=%d, info=%s", str, num, num2, imageStrategyConfigBuild.report());
        }
        return TaobaoImageUrlStrategy.getInstance().decideUrl(str, iMax, imageStrategyConfigBuild);
    }

    public static String simpleDecideUrl(String str, Integer num, Integer num2, Object obj) {
        ImageStrategyConfig imageStrategyConfigBuild;
        int iMax;
        if (obj instanceof ImageStrategyConfig) {
            imageStrategyConfigBuild = (ImageStrategyConfig) obj;
        } else {
            imageStrategyConfigBuild = ImageStrategyConfig.newBuilderWithName("default").build();
        }
        if (imageStrategyConfigBuild.getSizeLimitType() == ImageStrategyConfig.SizeLimitType.WIDTH_LIMIT) {
            iMax = num.intValue();
        } else if (imageStrategyConfigBuild.getSizeLimitType() == ImageStrategyConfig.SizeLimitType.HEIGHT_LIMIT) {
            iMax = num2.intValue();
        } else {
            iMax = Math.max(num.intValue(), num2.intValue());
        }
        if (iMax > 0) {
            iMax = (int) (iMax / TaobaoImageUrlStrategy.getInstance().getDip());
        }
        return TaobaoImageUrlStrategy.getInstance().simpleDecideUrl(str, iMax, imageStrategyConfigBuild);
    }

    public static String convergeAndHeif(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String[] h5HeifWhiteList = TaobaoImageUrlStrategy.getInstance().getH5HeifWhiteList();
        String[] h5HeifSourceWhiteList = TaobaoImageUrlStrategy.getInstance().getH5HeifSourceWhiteList();
        if (h5HeifWhiteList != null) {
            for (String str2 : h5HeifWhiteList) {
                if (str.contains(str2) && str.contains("O1CN")) {
                    return decideUrl(str, -1, -1, ImageStrategyConfig.newBuilderWithName("default").skipAvif(true).build(), false);
                }
            }
        }
        if (h5HeifSourceWhiteList != null && h5HeifSourceWhiteList.length > 0) {
            for (String str3 : h5HeifSourceWhiteList) {
                if ((str.contains(str3) || TextUtils.equals(AtomString.ATOM__star_, str3)) && str.contains("O1CN")) {
                    return doStrictConvergeAndHeif(str);
                }
            }
        }
        return justConvergeAndWebP(str);
    }

    public static String justConvergeAndWebP(String str) {
        String strDoStrictConvergeAndWebP = doStrictConvergeAndWebP(str);
        Logger.m78589d("STRATEGY.ALL", "ImageStrategyDecider justConvergeAndWebP, raw=%s, ret=%s", str, strDoStrictConvergeAndWebP);
        return strDoStrictConvergeAndWebP;
    }

    public static String doStrictConvergeAndWebP(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        TaobaoImageUrlStrategy.UriCDNInfo uriCDNInfo = new TaobaoImageUrlStrategy.UriCDNInfo(str);
        if (OssImageUrlStrategy.getInstance().isOssDomain(uriCDNInfo.host)) {
            if (OssImageUrlStrategy.getInstance().isFuzzyExclude(str)) {
                return str;
            }
            ImageStrategyExtra.ImageUrlInfo baseUrlInfo = ImageStrategyExtra.getBaseUrlInfo(str);
            String str2 = baseUrlInfo.base;
            if (TextUtils.isEmpty(str2) || str2.indexOf(64) <= 0) {
                return str;
            }
            if (!PictureMimeType.JPG.equals(baseUrlInfo.ext) && !PictureMimeType.PNG.equals(baseUrlInfo.ext)) {
                return str;
            }
            return str2.substring(0, str2.length() - 4) + ".webp" + baseUrlInfo.suffix;
        }
        if (!TaobaoImageUrlStrategy.getInstance().isStrictCdnImage(uriCDNInfo)) {
            return str;
        }
        if (TaobaoImageUrlStrategy.getInstance().isDomainSwitch()) {
            str = TaobaoImageUrlStrategy.getInstance().strictConvergenceUrl(uriCDNInfo, false);
        }
        ImageStrategyExtra.ImageUrlInfo baseUrlInfo2 = ImageStrategyExtra.getBaseUrlInfo(str);
        String str3 = baseUrlInfo2.base;
        if (TextUtils.isEmpty(str3) || str3.endsWith("_.webp")) {
            return str;
        }
        return str3 + "_.webp" + baseUrlInfo2.suffix;
    }

    public static String doStrictConvergeAndHeif(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        TaobaoImageUrlStrategy.UriCDNInfo uriCDNInfo = new TaobaoImageUrlStrategy.UriCDNInfo(str);
        if (OssImageUrlStrategy.getInstance().isOssDomain(uriCDNInfo.host)) {
            return doStrictConvergeAndWebP(str);
        }
        if (!TaobaoImageUrlStrategy.getInstance().isStrictCdnImage(uriCDNInfo)) {
            return str;
        }
        String heifImageDomain = TaobaoImageUrlStrategy.getInstance().getHeifImageDomain();
        if (TaobaoImageUrlStrategy.getInstance().isDomainSwitch() && !TextUtils.isEmpty(heifImageDomain)) {
            str = TaobaoImageUrlStrategy.getInstance().strictConvergenceUrl(uriCDNInfo, heifImageDomain, false);
        }
        ImageStrategyExtra.ImageUrlInfo baseUrlInfo = ImageStrategyExtra.getBaseUrlInfo(str);
        String str2 = baseUrlInfo.base;
        if (TextUtils.isEmpty(str2) || str2.endsWith("_.heic")) {
            return str;
        }
        if (str2.endsWith("_.webp")) {
            return str2.replace("_.webp", "_.heic");
        }
        return str2 + "_.heic" + baseUrlInfo.suffix;
    }
}
