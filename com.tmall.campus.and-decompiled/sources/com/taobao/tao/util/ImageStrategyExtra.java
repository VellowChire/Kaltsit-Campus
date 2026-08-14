package com.taobao.tao.util;

import android.text.TextUtils;
import com.taobao.tao.image.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public class ImageStrategyExtra {
    public static Pattern sCdnRuleRegex;

    public static class ImageUrlInfo {
        public String base;

        /* JADX INFO: renamed from: cj */
        public String f71319cj = "";
        public boolean existCi;
        public boolean existCo;
        public String ext;
        public int height;
        public String quality;
        public String sharpen;
        public String suffix;
        public int width;
    }

    public static ImageUrlInfo getBaseUrlInfo(String str) {
        ImageUrlInfo imageUrlInfo = new ImageUrlInfo();
        int iIndexOf = str.indexOf("#");
        if (iIndexOf > 0) {
            imageUrlInfo.suffix = str.substring(iIndexOf);
            imageUrlInfo.base = str.substring(0, iIndexOf);
        } else {
            int iIndexOf2 = str.indexOf("?");
            if (iIndexOf2 > 0) {
                imageUrlInfo.suffix = str.substring(iIndexOf2);
                imageUrlInfo.base = str.substring(0, iIndexOf2);
            } else {
                imageUrlInfo.suffix = "";
                imageUrlInfo.base = str;
            }
        }
        int iLastIndexOf = imageUrlInfo.base.lastIndexOf(46);
        if (iLastIndexOf > 0 && iLastIndexOf > imageUrlInfo.base.lastIndexOf(47)) {
            imageUrlInfo.ext = imageUrlInfo.base.substring(iLastIndexOf);
        }
        return imageUrlInfo;
    }

    public static ImageUrlInfo parseImageUrl(String str, ImageUrlInfo imageUrlInfo) {
        return parseImageUrl(str, imageUrlInfo, false);
    }

    public static ImageUrlInfo parseImageUrl(String str, ImageUrlInfo imageUrlInfo, boolean z) {
        int i;
        if (imageUrlInfo == null) {
            imageUrlInfo = new ImageUrlInfo();
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return null;
        }
        imageUrlInfo.ext = str.substring(iLastIndexOf);
        if (z) {
            int iIndexOf = str.indexOf(46);
            if (str.indexOf(".png_", iIndexOf) <= 0 && str.indexOf(".jpg_", iIndexOf) <= 0 && str.indexOf(".webp_", iIndexOf) <= 0) {
                return null;
            }
        }
        if (sCdnRuleRegex == null) {
            sCdnRuleRegex = Pattern.compile("_(?:(?:(?:\\.webp)|(?:\\.heic)|(?:\\.avif))|((?:(?:(\\d+)x(\\d+)(xz)?(co0)?(c[xy]\\d+i\\d)?)|([Qq]\\d{2})|(s\\d{2,3})){1,3}(?:\\.jpg)?(?:_(?:(?:\\.webp)|(?:\\.heic)|(?:\\.avif)))?))(?:END_IMAGE_URL)?$");
        }
        Matcher matcher = sCdnRuleRegex.matcher(str);
        int iLastIndexOf2 = str.lastIndexOf(47);
        if (iLastIndexOf2 < 0) {
            iLastIndexOf2 = 0;
        }
        if (!matcher.find(iLastIndexOf2) || matcher.groupCount() < 6) {
            return null;
        }
        try {
            String strGroup = matcher.group(2);
            String strGroup2 = matcher.group(3);
            String strGroup3 = matcher.group(4);
            imageUrlInfo.existCo = !TextUtils.isEmpty(matcher.group(5));
            imageUrlInfo.existCi = !TextUtils.isEmpty(matcher.group(6));
            String strGroup4 = matcher.group(7);
            String strGroup5 = matcher.group(8);
            if (!TextUtils.isEmpty(strGroup)) {
                imageUrlInfo.width = Integer.parseInt(strGroup);
            }
            if (!TextUtils.isEmpty(strGroup2)) {
                int i2 = Integer.parseInt(strGroup2);
                imageUrlInfo.height = i2;
                if (i2 == 0 && (i = imageUrlInfo.width) > 0) {
                    imageUrlInfo.height = i;
                }
            }
            if (!TextUtils.isEmpty(strGroup3)) {
                imageUrlInfo.f71319cj = strGroup3;
            }
            if (!TextUtils.isEmpty(strGroup4)) {
                imageUrlInfo.quality = strGroup4;
            }
            if (!TextUtils.isEmpty(strGroup5)) {
                imageUrlInfo.sharpen = strGroup5;
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
            Logger.m78590e("STRATEGY.ALL", "ImageStrategyExtra parseImageUrl convert number error:%s", e.getMessage());
        }
        imageUrlInfo.base = matcher.replaceFirst("");
        return imageUrlInfo;
    }
}
