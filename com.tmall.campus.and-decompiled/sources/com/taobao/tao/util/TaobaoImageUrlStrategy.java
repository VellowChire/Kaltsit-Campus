package com.taobao.tao.util;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.ali.user.mobile.login.action.LoginResActions;
import com.ali.user.mobile.login.model.LoginConstant;
import com.alibaba.wireless.security.SecExceptionCode;
import com.amap.api.services.core.AMapException;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.luck.picture.lib.config.PictureMimeType;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.tao.image.ImageInitBusinss;
import com.taobao.tao.image.ImageStrategyConfig;
import com.taobao.tao.image.Logger;
import com.taobao.tao.util.ImageStrategyExtra;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"NewApi"})
public class TaobaoImageUrlStrategy {
    public static final String[] DEFAULT_CDN_DOMAIN_WHITE_LIST;
    public int[] mAvifBizWhiteList;
    public int[] mHeifBizWhiteList;
    public boolean mIsNetworkSlow;
    public long mLastUpdateTime;
    public HashMap<String, ServiceImageSwitch> mServiceImageSwitchList;
    public static final int[] CDN = {16, 20, 24, 30, 32, 36, 40, 48, 50, 60, 64, 70, 72, 80, 88, 90, 100, 110, 120, 125, 128, 130, MediaPlayer.MEDIA_PLAYER_OPTION_SINGLE_PLAY_DOWNLOAD_BYTES, 160, 170, 180, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME, 200, 210, MediaPlayer.MEDIA_PLAYER_OPTION_FASTOPEN_LIVE_STREAM, MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_TRY_COUNT, 234, 240, 250, 270, 290, 300, 310, 315, 320, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_START_TIME, 350, 360, 400, 430, 460, 468, 480, 490, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HW_ERR_REASON, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEMUX_NONBLOCK_READ, 570, 580, 600, 640, 670, LoginConstant.RESULT_WINDWANE_CLOSEW, LoginResActions.LoginFailCode.AUTO_LOGIN_LIMIT, 760, 960, 970};
    public static final int[] CDN10000Width = {110, 150, 170, MediaPlayer.MEDIA_PLAYER_OPTION_FASTOPEN_LIVE_STREAM, 240, 290, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, 570, 580, MediaPlayer.MEDIA_PLAYER_OPTION_FORMATER_CREATE_TIME, 790};
    public static final int[] CDN10000Height = {170, MediaPlayer.MEDIA_PLAYER_OPTION_FASTOPEN_LIVE_STREAM, MediaPlayer.MEDIA_PLAYER_OPTION_NEED_CHECK_DROP_AUDIO, 500};
    public static final int[] XZCDN = {72, 88, 90, 100, 110, 120, MediaPlayer.MEDIA_PLAYER_OPTION_SINGLE_PLAY_DOWNLOAD_BYTES, 160, 170, 180, 200, MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_TRY_COUNT, 240, 270, 290, 310, 320, 360, 430, 460, 580, 640};
    public static final int[] LEVEL_MODEL_CDN = {90, 110, 200, 320, 460, 600, 760, 960, AMapException.CODE_AMAP_SERVICE_INVALID_PARAMS};
    public static final int[] LEVEL_MODEL_XZCDN = {90, 110, 200, 320, 460, 640};
    public static final String[] FUZZY_EXCLUDE_PATH = {"getAvatar"};
    public static final String[] LOOSE_CDN_DOMAIN_WHITE_LIST = {".alicdn.com", ".tbcdn.cn", ".taobaocdn.com", ".wimg.taobao.com", "img.taobao.com", "i.mmcdn.cn"};
    public static final String[] LOOSE_CDN_DOMAIN_BLACK_LIST = {"a.tbcdn.cn", "b.tbcdn.cn", "gqrcode.alicdn.com", "g.tbcdn.cn", "m.alicdn.com", "assets.alicdn.com", "g.alicdn.com", "ag.alicdn.com", "a.dd.alicdn.com", "uaction.alicdn.com", "wwc.alicdn.com", "osdes.alicdn.com", "download.taobaocdn.com", "gtb-fun.alicdn.com", "qianniu.alicdn.com", "gamc.alicdn.com", "glife-img.alicdn.com", "ossgw.alicdn.com", "gjusp.alicdn.com", "alchemy-img.alicdn.com", "alpha.alicdn.com", "h5.m.taobao.com", "nonpublic.alicdn.com"};
    public static final String[] LOOSE_CONVERGENCE_BLACK_LIST = {"i.mmcdn.cn", "cbu01.alicdn.com", "ilce.alicdn.com"};
    public static final String[] STRICT_CDN_DOMAIN_WHITE_LIST = {".tbcdn.cn", ".taobaocdn.com", ".wimg.taobao.com", "img.taobao.com", "i.mmcdn.cn", "gw.alicdn.com", "img.alicdn.com", "gtms03.alicdn.com", "ilce.alicdn.com"};
    public static final String[] STRICT_CDN_DOMAIN_BLACK_LIST = {"a.tbcdn.cn", "b.tbcdn.cn", "g.tbcdn.cn", "download.taobaocdn.com"};
    public static final String[] STRICT_CONVERGENCE_BLACK_LIST = {"i.mmcdn.cn", "ilce.alicdn.com"};
    public static final String[] H5_HEIF_WHITE_LIST = {"-yinhe"};
    public static final String[] H5_HEIF_SOURCE_WHITE_LIST = new String[0];
    public static HashMap<String, Boolean> sStringBooleanHashMap = new HashMap<>();
    public int[] mCdn10000Width = CDN10000Width;
    public int[] mCdn10000Height = CDN10000Height;
    public int[] mCdnSizes = CDN;
    public int[] mXzCdnSizes = XZCDN;
    public int[] mLevelModelCdnSizes = LEVEL_MODEL_CDN;
    public int[] mLevelModelXzCdnSizes = LEVEL_MODEL_XZCDN;
    public String[] mLooseCDNDomainWhiteList = LOOSE_CDN_DOMAIN_WHITE_LIST;
    public String[] mLooseCDNDomainBlackList = LOOSE_CDN_DOMAIN_BLACK_LIST;
    public String[] mLooseConvergenceBlackList = LOOSE_CONVERGENCE_BLACK_LIST;
    public String[] mFuzzyExcludePath = FUZZY_EXCLUDE_PATH;
    public String mDoMainDest = "gw.alicdn.com";
    public String mHeifImageDomain = "heic.alicdn.com";
    public String mAvifImageDomain = "avif.picasso.taobao.com";
    public String mSpecialDomain = "picasso.alicdn.com";
    public String[] mStrictCDNDomainWhiteList = STRICT_CDN_DOMAIN_WHITE_LIST;
    public String[] mStrictCDNDomainBlackList = STRICT_CDN_DOMAIN_BLACK_LIST;
    public String[] mStrictConvergenceBlackList = STRICT_CONVERGENCE_BLACK_LIST;
    public String[] mH5HeifWhiteList = H5_HEIF_WHITE_LIST;
    public String[] mH5HeifSourceWhiteList = H5_HEIF_SOURCE_WHITE_LIST;
    public String[] mDefaultCDNDomainWhiteList = DEFAULT_CDN_DOMAIN_WHITE_LIST;
    public boolean mGlobalSwitch = true;
    public boolean mDomainSwitch = true;
    public float mDip = 1.0f;
    public boolean mWebpOn = true;
    public boolean mIsLowQuality = false;
    public float mLevelRatio = 0.1f;
    public int mDeviceLevel = 0;

    public static class TImageUrlStrategyHolder {
        public static final TaobaoImageUrlStrategy instance = new TaobaoImageUrlStrategy();
    }

    static {
        String[] strArr = {"gw.alicdn.com"};
        DEFAULT_CDN_DOMAIN_WHITE_LIST = strArr;
        for (String str : strArr) {
            sStringBooleanHashMap.put(str, Boolean.TRUE);
        }
    }

    public float getDip() {
        return this.mDip;
    }

    public boolean isDomainSwitch() {
        return this.mDomainSwitch;
    }

    public String[] getH5HeifWhiteList() {
        return this.mH5HeifWhiteList;
    }

    public String[] getH5HeifSourceWhiteList() {
        return this.mH5HeifSourceWhiteList;
    }

    public String getHeifImageDomain() {
        return this.mHeifImageDomain;
    }

    public int taoXZCDN(int i, boolean z, boolean z2) {
        if (z2) {
            int[] iArr = this.mLevelModelXzCdnSizes;
            return findBestLevel(iArr, iArr.length / 2, i);
        }
        int[] iArr2 = this.mXzCdnSizes;
        return iArr2[binarySearch(iArr2, i, z)];
    }

    public int taobaoCDNPatten(int i, boolean z, boolean z2) {
        if (z2) {
            int[] iArr = this.mLevelModelCdnSizes;
            return findBestLevel(iArr, iArr.length / 2, i);
        }
        int[] iArr2 = this.mCdnSizes;
        return iArr2[binarySearch(iArr2, i, z)];
    }

    public final int findBestLevel(int[] iArr, int i, int i2) {
        int length = iArr.length;
        byte b = -1;
        while (i >= 0 && i < length) {
            int i3 = iArr[i];
            if (i2 > i3) {
                if (b >= 0) {
                    if (b == 2) {
                        break;
                    }
                } else {
                    b = 1;
                }
                i++;
            } else {
                if (i2 >= i3) {
                    break;
                }
                if (b >= 0) {
                    if (b == 1) {
                        break;
                    }
                } else {
                    b = 2;
                }
                i--;
            }
        }
        if (i < 0) {
            i = 0;
        } else if (i >= length) {
            i = length - 1;
        } else if (b == 1 && i2 <= iArr[i - 1] * (this.mLevelRatio + 1.0f)) {
            i--;
        } else if (b == 2 && i2 > iArr[i] * (this.mLevelRatio + 1.0f)) {
            i++;
        }
        return iArr[i];
    }

    public int taobaoCDN10000Width(int i, boolean z) {
        return this.mCdn10000Width[binarySearch(this.mCdn10000Width, i, z)];
    }

    public int taobaoCDN10000Height(int i, boolean z) {
        return this.mCdn10000Height[binarySearch(this.mCdn10000Height, i, z)];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0236 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0293 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:222:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cc  */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v25, types: [int] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String decideUrl(String str, int i, ImageStrategyConfig imageStrategyConfig) {
        String str2;
        double d;
        String suffix;
        double d2;
        double highDeviceScale;
        double d3;
        double d4;
        boolean z;
        String str3;
        String str4;
        StringBuffer stringBuffer;
        ImageStrategyExtra.ImageUrlInfo imageUrlInfo;
        String str5;
        String str6;
        String str7;
        String str8;
        StringBuffer stringBuffer2;
        TaobaoImageUrlStrategy taobaoImageUrlStrategy;
        ImageStrategyExtra.ImageUrlInfo imageUrlInfo2;
        String imageQuality;
        String imageQuality2;
        TaobaoImageUrlStrategy taobaoImageUrlStrategy2;
        String highNetSharpen;
        String lowNetSharpen;
        String imageBlur;
        int i2;
        boolean z2;
        boolean z3;
        ?? r6;
        String str9;
        int iLastIndexOf;
        String imageQuality3;
        if (imageStrategyConfig.isSkipped()) {
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            Logger.m78591w("STRATEGY.ALL", "origin url is null", new Object[0]);
            return null;
        }
        if (str.contains("0x0q0")) {
            return str;
        }
        String strChangeUrl = changeUrl(str);
        UriCDNInfo uriCDNInfo = new UriCDNInfo(strChangeUrl);
        if (OssImageUrlStrategy.getInstance().isOssDomain(uriCDNInfo.host)) {
            return OssImageUrlStrategy.getInstance().decideUrl(strChangeUrl, i, imageStrategyConfig);
        }
        if (!isCdnImage(uriCDNInfo)) {
            Logger.m78591w("STRATEGY.ALL", "origin not cdn url:%s", str);
            return str;
        }
        String str10 = uriCDNInfo.host;
        boolean zDecideUrlWH = true;
        if (!(imageStrategyConfig.isEnabledMergeDomain() == null && this.mDomainSwitch) && (imageStrategyConfig.isEnabledMergeDomain() == null || !imageStrategyConfig.isEnabledMergeDomain().booleanValue())) {
            str2 = strChangeUrl;
        } else {
            String[] strArrConvergenceUrl = convergenceUrl(uriCDNInfo, false);
            String str11 = strArrConvergenceUrl[0];
            str10 = strArrConvergenceUrl[1];
            str2 = str11;
        }
        String str12 = str10;
        ImageStrategyExtra.ImageUrlInfo baseUrlInfo = ImageStrategyExtra.getBaseUrlInfo(str2);
        if (baseUrlInfo.base.endsWith("_sum.jpg")) {
            baseUrlInfo.base = baseUrlInfo.base.substring(0, r0.length() - 8);
        } else if (baseUrlInfo.base.endsWith("_m.jpg") || baseUrlInfo.base.endsWith("_b.jpg")) {
            baseUrlInfo.base = baseUrlInfo.base.substring(0, r0.length() - 6);
        }
        ImageStrategyExtra.parseImageUrl(baseUrlInfo.base, baseUrlInfo);
        if (baseUrlInfo.existCo || baseUrlInfo.existCi) {
            return str2;
        }
        StringBuffer stringBuffer3 = new StringBuffer(baseUrlInfo.base.length() + 27);
        stringBuffer3.append(baseUrlInfo.base);
        String name = imageStrategyConfig.getName();
        ServiceImageSwitch serviceImageSwitch = (!this.mGlobalSwitch || this.mServiceImageSwitchList == null || TextUtils.isEmpty(name)) ? null : this.mServiceImageSwitchList.get(name);
        if (serviceImageSwitch == null) {
            d = 0.7d;
            suffix = "";
            d2 = 1.0d;
            highDeviceScale = 1.0d;
            d3 = 1.0d;
            d4 = 1.0d;
            z = true;
        } else {
            double lowNetScale = serviceImageSwitch.getLowNetScale();
            double highNetScale = serviceImageSwitch.getHighNetScale();
            suffix = serviceImageSwitch.getSuffix();
            z = !serviceImageSwitch.isUseCdnSizes();
            double lowDeviceScale = serviceImageSwitch.getLowDeviceScale();
            double midDeviceScale = serviceImageSwitch.getMidDeviceScale();
            highDeviceScale = serviceImageSwitch.getHighDeviceScale();
            d4 = lowDeviceScale;
            d3 = midDeviceScale;
            d2 = highNetScale;
            d = lowNetScale;
        }
        boolean zBooleanValue = imageStrategyConfig.isEnabledLevelModel() != null ? imageStrategyConfig.isEnabledLevelModel().booleanValue() : z;
        boolean zSupportHighQualityAccess = supportHighQualityAccess(imageStrategyConfig, baseUrlInfo);
        if (zSupportHighQualityAccess) {
            stringBuffer3.append("_0x0q0");
            str4 = name;
            str3 = suffix;
            stringBuffer = stringBuffer3;
            imageUrlInfo = baseUrlInfo;
            str5 = str2;
            str6 = str12;
            str7 = "STRATEGY.ALL";
        } else {
            str3 = suffix;
            str4 = name;
            stringBuffer = stringBuffer3;
            imageUrlInfo = baseUrlInfo;
            str5 = str2;
            str6 = str12;
            str7 = "STRATEGY.ALL";
            zDecideUrlWH = decideUrlWH(false, stringBuffer3, baseUrlInfo, imageStrategyConfig.getFinalWidth(), imageStrategyConfig.getFinalHeight(), d, d2, i, imageStrategyConfig.getCutType(), zBooleanValue, highDeviceScale, d3, d4, supportHeightScale(imageStrategyConfig));
        }
        if (!zSupportHighQualityAccess && zDecideUrlWH && imageStrategyConfig.isShortEdgeEnable().booleanValue()) {
            str8 = str;
            if (str8.contains("O1CN")) {
                stringBuffer2 = stringBuffer;
                stringBuffer2.append("xl");
            }
            if (zSupportHighQualityAccess) {
                imageUrlInfo2 = imageUrlInfo;
                if (i < 0 && !TextUtils.isEmpty(imageUrlInfo2.quality)) {
                    imageQuality3 = imageUrlInfo2.quality;
                } else if (imageStrategyConfig.isEnabledQuality() != null && !imageStrategyConfig.isEnabledQuality().booleanValue()) {
                    taobaoImageUrlStrategy = this;
                } else if (imageStrategyConfig.getFinalImageQuality() != null) {
                    imageQuality3 = imageStrategyConfig.getFinalImageQuality().getImageQuality();
                } else {
                    if (serviceImageSwitch != null) {
                        String lowNetQ = serviceImageSwitch.getLowNetQ();
                        imageQuality2 = serviceImageSwitch.getHighNetQ();
                        imageQuality = lowNetQ;
                        taobaoImageUrlStrategy2 = this;
                        if (imageQuality != null && imageQuality2 != null) {
                            if (Process.is64Bit() || getDeviceLevel() == 3) {
                                ImageInitBusinss.getInstance();
                            }
                            zDecideUrlWH = !taobaoImageUrlStrategy2.decideValueByNetwork(zDecideUrlWH, stringBuffer2, imageQuality, imageQuality2) || zDecideUrlWH;
                        }
                        if (i < 0 && !TextUtils.isEmpty(imageUrlInfo2.sharpen)) {
                            lowNetSharpen = imageUrlInfo2.sharpen;
                        } else {
                            if (imageStrategyConfig.isEnabledSharpen() != null || imageStrategyConfig.isEnabledSharpen().booleanValue()) {
                                ImageSharpen imageSharpen = ImageSharpen.non;
                                String imageSharpen2 = imageSharpen.getImageSharpen();
                                String imageSharpen3 = imageSharpen.getImageSharpen();
                                if (serviceImageSwitch == null) {
                                    lowNetSharpen = serviceImageSwitch.getLowNetSharpen();
                                    highNetSharpen = serviceImageSwitch.getHighNetSharpen();
                                } else {
                                    highNetSharpen = imageSharpen3;
                                    lowNetSharpen = imageSharpen2;
                                }
                                if (lowNetSharpen != null && highNetSharpen != null) {
                                    zDecideUrlWH = !taobaoImageUrlStrategy2.decideValueByNetwork(zDecideUrlWH, stringBuffer2, lowNetSharpen, highNetSharpen) || zDecideUrlWH;
                                }
                                imageBlur = imageStrategyConfig.getImageBlur() != null ? imageStrategyConfig.getImageBlur().getImageBlur() : null;
                                if (!TextUtils.isEmpty(imageBlur)) {
                                    zDecideUrlWH = taobaoImageUrlStrategy2.decideValueByNetwork(zDecideUrlWH, stringBuffer2, imageBlur, imageBlur) || zDecideUrlWH;
                                }
                                taobaoImageUrlStrategy2.decideUrlSuffix(zDecideUrlWH, stringBuffer2, str3);
                                ImageInitBusinss.getInstance();
                                if (!imageStrategyConfig.isForcedWebPOn()) {
                                    i2 = 1;
                                    taobaoImageUrlStrategy2.decideUrlWebP(stringBuffer2, true, true);
                                    r6 = 0;
                                } else {
                                    i2 = 1;
                                    if (!imageStrategyConfig.isSkipAvif() && taobaoImageUrlStrategy2.isAvifAllowedWithBiz(imageStrategyConfig.getBizId())) {
                                        ImageInitBusinss.getInstance();
                                    }
                                    if (taobaoImageUrlStrategy2.isHeifAllowedWithBiz(imageStrategyConfig.getBizId())) {
                                        ImageInitBusinss.getInstance();
                                    }
                                    boolean z4 = !imageUrlInfo2.suffix.contains("imgwebptag=0");
                                    boolean z5 = serviceImageSwitch == null || serviceImageSwitch.isUseWebp();
                                    if (!z4 || (!(imageStrategyConfig.isEnabledWebP() == null && z5) && (imageStrategyConfig.isEnabledWebP() == null || !imageStrategyConfig.isEnabledWebP().booleanValue()))) {
                                        z2 = false;
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                        z2 = false;
                                    }
                                    taobaoImageUrlStrategy2.decideUrlWebP(stringBuffer2, z2, z3);
                                    r6 = z2;
                                }
                                if (ImageStrategyConfig.isUseSpecialDomain && !TextUtils.isEmpty(str6)) {
                                    str9 = str6;
                                    if ((!str9.equals(taobaoImageUrlStrategy2.mDoMainDest) || str9.equals(taobaoImageUrlStrategy2.mHeifImageDomain) || str9.equals(taobaoImageUrlStrategy2.mAvifImageDomain)) && (iLastIndexOf = str8.lastIndexOf("/") + i2) > 0 && iLastIndexOf < str.length() && !TextUtils.isEmpty(taobaoImageUrlStrategy2.mSpecialDomain) && str8.substring(iLastIndexOf).startsWith("O1CNA1")) {
                                        int iIndexOf = stringBuffer2.indexOf(str9);
                                        stringBuffer2.replace(iIndexOf, str9.length() + iIndexOf, taobaoImageUrlStrategy2.mSpecialDomain);
                                    }
                                }
                                stringBuffer2.append(imageUrlInfo2.suffix);
                                ?? string = stringBuffer2.toString();
                                if (Logger.isLoggable('D')) {
                                    Logger.m78589d(str7, "Dip=%.1f UISize=%d Area=%s\nOriginUrl=%s\nDecideUrl=%s", Float.valueOf(taobaoImageUrlStrategy2.mDip), Integer.valueOf(i), str4, str5, string);
                                }
                                return (ImageStrategyConfig.isWebpDegrade || Build.VERSION.SDK_INT != 28 || string.contains(PictureMimeType.PNG)) ? string : ((string.contains("O1CN") || !(string.endsWith("jpg_.heic") || string.endsWith("jpg_.avif"))) && !string.endsWith("jpg_.webp")) ? string : string.substring(r6, string.length() - 6);
                            }
                            lowNetSharpen = null;
                        }
                        highNetSharpen = lowNetSharpen;
                        if (lowNetSharpen != null) {
                            if (taobaoImageUrlStrategy2.decideValueByNetwork(zDecideUrlWH, stringBuffer2, lowNetSharpen, highNetSharpen)) {
                                zDecideUrlWH = !taobaoImageUrlStrategy2.decideValueByNetwork(zDecideUrlWH, stringBuffer2, lowNetSharpen, highNetSharpen) || zDecideUrlWH;
                            }
                        }
                        imageBlur = imageStrategyConfig.getImageBlur() != null ? imageStrategyConfig.getImageBlur().getImageBlur() : null;
                        if (!TextUtils.isEmpty(imageBlur)) {
                        }
                        taobaoImageUrlStrategy2.decideUrlSuffix(zDecideUrlWH, stringBuffer2, str3);
                        ImageInitBusinss.getInstance();
                        if (!imageStrategyConfig.isForcedWebPOn()) {
                        }
                        if (ImageStrategyConfig.isUseSpecialDomain) {
                            str9 = str6;
                            if (!str9.equals(taobaoImageUrlStrategy2.mDoMainDest)) {
                                int iIndexOf2 = stringBuffer2.indexOf(str9);
                                stringBuffer2.replace(iIndexOf2, str9.length() + iIndexOf2, taobaoImageUrlStrategy2.mSpecialDomain);
                            } else {
                                int iIndexOf22 = stringBuffer2.indexOf(str9);
                                stringBuffer2.replace(iIndexOf22, str9.length() + iIndexOf22, taobaoImageUrlStrategy2.mSpecialDomain);
                            }
                        }
                        stringBuffer2.append(imageUrlInfo2.suffix);
                        ?? string2 = stringBuffer2.toString();
                        if (Logger.isLoggable('D')) {
                        }
                        return (ImageStrategyConfig.isWebpDegrade || Build.VERSION.SDK_INT != 28 || string2.contains(PictureMimeType.PNG)) ? string2 : ((string2.contains("O1CN") || !(string2.endsWith("jpg_.heic") || string2.endsWith("jpg_.avif"))) && !string2.endsWith("jpg_.webp")) ? string2 : string2.substring(r6, string2.length() - 6);
                    }
                    TaobaoImageUrlStrategy taobaoImageUrlStrategy3 = this;
                    imageQuality = (taobaoImageUrlStrategy3.mIsLowQuality ? ImageQuality.q50 : ImageQuality.q75).getImageQuality();
                    imageQuality2 = (taobaoImageUrlStrategy3.mIsLowQuality ? ImageQuality.q75 : ImageQuality.q90).getImageQuality();
                    taobaoImageUrlStrategy2 = taobaoImageUrlStrategy3;
                    if (imageQuality != null) {
                        if (Process.is64Bit()) {
                            ImageInitBusinss.getInstance();
                            if (taobaoImageUrlStrategy2.decideValueByNetwork(zDecideUrlWH, stringBuffer2, imageQuality, imageQuality2)) {
                                zDecideUrlWH = !taobaoImageUrlStrategy2.decideValueByNetwork(zDecideUrlWH, stringBuffer2, imageQuality, imageQuality2) || zDecideUrlWH;
                            }
                        }
                    }
                    if (i < 0) {
                        if (imageStrategyConfig.isEnabledSharpen() != null) {
                        }
                        ImageSharpen imageSharpen4 = ImageSharpen.non;
                        String imageSharpen22 = imageSharpen4.getImageSharpen();
                        String imageSharpen32 = imageSharpen4.getImageSharpen();
                        if (serviceImageSwitch == null) {
                        }
                    }
                    if (lowNetSharpen != null) {
                    }
                    imageBlur = imageStrategyConfig.getImageBlur() != null ? imageStrategyConfig.getImageBlur().getImageBlur() : null;
                    if (!TextUtils.isEmpty(imageBlur)) {
                    }
                    taobaoImageUrlStrategy2.decideUrlSuffix(zDecideUrlWH, stringBuffer2, str3);
                    ImageInitBusinss.getInstance();
                    if (!imageStrategyConfig.isForcedWebPOn()) {
                    }
                    if (ImageStrategyConfig.isUseSpecialDomain) {
                    }
                    stringBuffer2.append(imageUrlInfo2.suffix);
                    ?? string22 = stringBuffer2.toString();
                    if (Logger.isLoggable('D')) {
                    }
                    if (ImageStrategyConfig.isWebpDegrade) {
                    }
                }
                imageQuality = imageQuality3;
                imageQuality2 = imageQuality;
                taobaoImageUrlStrategy2 = this;
                if (imageQuality != null) {
                }
                if (i < 0) {
                }
                if (lowNetSharpen != null) {
                }
                imageBlur = imageStrategyConfig.getImageBlur() != null ? imageStrategyConfig.getImageBlur().getImageBlur() : null;
                if (!TextUtils.isEmpty(imageBlur)) {
                }
                taobaoImageUrlStrategy2.decideUrlSuffix(zDecideUrlWH, stringBuffer2, str3);
                ImageInitBusinss.getInstance();
                if (!imageStrategyConfig.isForcedWebPOn()) {
                }
                if (ImageStrategyConfig.isUseSpecialDomain) {
                }
                stringBuffer2.append(imageUrlInfo2.suffix);
                ?? string222 = stringBuffer2.toString();
                if (Logger.isLoggable('D')) {
                }
                if (ImageStrategyConfig.isWebpDegrade) {
                }
            } else {
                taobaoImageUrlStrategy = this;
                imageUrlInfo2 = imageUrlInfo;
            }
            imageQuality = null;
            imageQuality2 = null;
            taobaoImageUrlStrategy2 = taobaoImageUrlStrategy;
            if (imageQuality != null) {
            }
            if (i < 0) {
            }
            if (lowNetSharpen != null) {
            }
            imageBlur = imageStrategyConfig.getImageBlur() != null ? imageStrategyConfig.getImageBlur().getImageBlur() : null;
            if (!TextUtils.isEmpty(imageBlur)) {
            }
            taobaoImageUrlStrategy2.decideUrlSuffix(zDecideUrlWH, stringBuffer2, str3);
            ImageInitBusinss.getInstance();
            if (!imageStrategyConfig.isForcedWebPOn()) {
            }
            if (ImageStrategyConfig.isUseSpecialDomain) {
            }
            stringBuffer2.append(imageUrlInfo2.suffix);
            ?? string2222 = stringBuffer2.toString();
            if (Logger.isLoggable('D')) {
            }
            if (ImageStrategyConfig.isWebpDegrade) {
            }
        } else {
            str8 = str;
        }
        stringBuffer2 = stringBuffer;
        if (zSupportHighQualityAccess) {
        }
        imageQuality = null;
        imageQuality2 = null;
        taobaoImageUrlStrategy2 = taobaoImageUrlStrategy;
        if (imageQuality != null) {
        }
        if (i < 0) {
        }
        if (lowNetSharpen != null) {
        }
        imageBlur = imageStrategyConfig.getImageBlur() != null ? imageStrategyConfig.getImageBlur().getImageBlur() : null;
        if (!TextUtils.isEmpty(imageBlur)) {
        }
        taobaoImageUrlStrategy2.decideUrlSuffix(zDecideUrlWH, stringBuffer2, str3);
        ImageInitBusinss.getInstance();
        if (!imageStrategyConfig.isForcedWebPOn()) {
        }
        if (ImageStrategyConfig.isUseSpecialDomain) {
        }
        stringBuffer2.append(imageUrlInfo2.suffix);
        ?? string22222 = stringBuffer2.toString();
        if (Logger.isLoggable('D')) {
        }
        if (ImageStrategyConfig.isWebpDegrade) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0235 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0292 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:226:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01cb  */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v20, types: [int] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String simpleDecideUrl(String str, int i, ImageStrategyConfig imageStrategyConfig) {
        boolean z;
        double d;
        double highDeviceScale;
        double midDeviceScale;
        double lowDeviceScale;
        double d2;
        String str2;
        boolean z2;
        String str3;
        ImageStrategyExtra.ImageUrlInfo imageUrlInfo;
        StringBuffer stringBuffer;
        String str4;
        String str5;
        StringBuffer stringBuffer2;
        TaobaoImageUrlStrategy taobaoImageUrlStrategy;
        ImageStrategyExtra.ImageUrlInfo imageUrlInfo2;
        String imageQuality;
        String imageQuality2;
        TaobaoImageUrlStrategy taobaoImageUrlStrategy2;
        String highNetSharpen;
        String lowNetSharpen;
        String imageBlur;
        int i2;
        boolean z3;
        boolean z4;
        ?? r6;
        String str6;
        String imageQuality3;
        if (imageStrategyConfig.isSkipped()) {
            return str;
        }
        if (str == null) {
            return null;
        }
        if (str.isEmpty() || str.contains("getAvatar") || str.contains("0x0q0")) {
            return str;
        }
        String strChangeUrl = changeUrl(str);
        UriCDNInfo uriCDNInfo = new UriCDNInfo(strChangeUrl);
        if (OssImageUrlStrategy.getInstance().isOssDomain(uriCDNInfo.host)) {
            return OssImageUrlStrategy.getInstance().decideUrl(strChangeUrl, i, imageStrategyConfig);
        }
        boolean zDecideUrlWH = true;
        if (isSimpleCdnImage(uriCDNInfo)) {
            z = true;
        } else {
            if (!isCdnImage(uriCDNInfo)) {
                return str;
            }
            z = false;
        }
        String str7 = uriCDNInfo.host;
        if (z) {
            strChangeUrl = uriCDNInfo.url;
        } else if ((imageStrategyConfig.isEnabledMergeDomain() == null && this.mDomainSwitch) || (imageStrategyConfig.isEnabledMergeDomain() != null && imageStrategyConfig.isEnabledMergeDomain().booleanValue())) {
            String[] strArrConvergenceUrl = convergenceUrl(uriCDNInfo, false);
            String str8 = strArrConvergenceUrl[0];
            str7 = strArrConvergenceUrl[1];
            strChangeUrl = str8;
        }
        String str9 = str7;
        ImageStrategyExtra.ImageUrlInfo baseUrlInfo = ImageStrategyExtra.getBaseUrlInfo(strChangeUrl);
        if (baseUrlInfo.base.endsWith("_sum.jpg")) {
            baseUrlInfo.base = baseUrlInfo.base.substring(0, r1.length() - 8);
        } else if (baseUrlInfo.base.endsWith("_m.jpg") || baseUrlInfo.base.endsWith("_b.jpg")) {
            baseUrlInfo.base = baseUrlInfo.base.substring(0, r1.length() - 6);
        }
        ImageStrategyExtra.parseImageUrl(baseUrlInfo.base, baseUrlInfo, true);
        if (baseUrlInfo.existCo || baseUrlInfo.existCi) {
            return strChangeUrl;
        }
        StringBuffer stringBuffer3 = new StringBuffer(baseUrlInfo.base.length() + 27);
        stringBuffer3.append(baseUrlInfo.base);
        String name = imageStrategyConfig.getName();
        ServiceImageSwitch serviceImageSwitch = (!this.mGlobalSwitch || this.mServiceImageSwitchList == null || TextUtils.isEmpty(name)) ? null : this.mServiceImageSwitchList.get(name);
        if (serviceImageSwitch == null) {
            d = 1.0d;
            highDeviceScale = 1.0d;
            midDeviceScale = 1.0d;
            lowDeviceScale = 1.0d;
            d2 = 0.7d;
            str2 = "";
            z2 = true;
        } else {
            double lowNetScale = serviceImageSwitch.getLowNetScale();
            double highNetScale = serviceImageSwitch.getHighNetScale();
            String suffix = serviceImageSwitch.getSuffix();
            z2 = !serviceImageSwitch.isUseCdnSizes();
            lowDeviceScale = serviceImageSwitch.getLowDeviceScale();
            midDeviceScale = serviceImageSwitch.getMidDeviceScale();
            highDeviceScale = serviceImageSwitch.getHighDeviceScale();
            d2 = lowNetScale;
            d = highNetScale;
            str2 = suffix;
        }
        boolean zBooleanValue = imageStrategyConfig.isEnabledLevelModel() != null ? imageStrategyConfig.isEnabledLevelModel().booleanValue() : z2;
        boolean zSupportHighQualityAccess = supportHighQualityAccess(imageStrategyConfig, baseUrlInfo);
        if (zSupportHighQualityAccess) {
            stringBuffer3.append("_0x0q0");
            str3 = str2;
            imageUrlInfo = baseUrlInfo;
            stringBuffer = stringBuffer3;
            str4 = str9;
        } else {
            str3 = str2;
            imageUrlInfo = baseUrlInfo;
            stringBuffer = stringBuffer3;
            str4 = str9;
            zDecideUrlWH = decideUrlWH(false, stringBuffer3, baseUrlInfo, imageStrategyConfig.getFinalWidth(), imageStrategyConfig.getFinalHeight(), d2, d, i, imageStrategyConfig.getCutType(), zBooleanValue, highDeviceScale, midDeviceScale, lowDeviceScale, supportHeightScale(imageStrategyConfig));
        }
        if (!zSupportHighQualityAccess && zDecideUrlWH && imageStrategyConfig.isShortEdgeEnable().booleanValue()) {
            str5 = str;
            if (str5.contains("O1CN")) {
                stringBuffer2 = stringBuffer;
                stringBuffer2.append("xl");
            }
            if (zSupportHighQualityAccess) {
                imageUrlInfo2 = imageUrlInfo;
                if (i < 0 && !TextUtils.isEmpty(imageUrlInfo2.quality)) {
                    imageQuality3 = imageUrlInfo2.quality;
                } else if (imageStrategyConfig.isEnabledQuality() != null && !imageStrategyConfig.isEnabledQuality().booleanValue()) {
                    taobaoImageUrlStrategy = this;
                } else if (imageStrategyConfig.getFinalImageQuality() != null) {
                    imageQuality3 = imageStrategyConfig.getFinalImageQuality().getImageQuality();
                } else {
                    if (serviceImageSwitch != null) {
                        String lowNetQ = serviceImageSwitch.getLowNetQ();
                        imageQuality2 = serviceImageSwitch.getHighNetQ();
                        imageQuality = lowNetQ;
                        taobaoImageUrlStrategy2 = this;
                        if (imageQuality != null && imageQuality2 != null) {
                            if (Process.is64Bit() || getDeviceLevel() == 3) {
                                ImageInitBusinss.getInstance();
                            }
                            zDecideUrlWH = !taobaoImageUrlStrategy2.decideValueByNetwork(zDecideUrlWH, stringBuffer2, imageQuality, imageQuality2) || zDecideUrlWH;
                        }
                        if (i < 0 && !TextUtils.isEmpty(imageUrlInfo2.sharpen)) {
                            lowNetSharpen = imageUrlInfo2.sharpen;
                        } else {
                            if (imageStrategyConfig.isEnabledSharpen() != null || imageStrategyConfig.isEnabledSharpen().booleanValue()) {
                                ImageSharpen imageSharpen = ImageSharpen.non;
                                String imageSharpen2 = imageSharpen.getImageSharpen();
                                String imageSharpen3 = imageSharpen.getImageSharpen();
                                if (serviceImageSwitch == null) {
                                    lowNetSharpen = serviceImageSwitch.getLowNetSharpen();
                                    highNetSharpen = serviceImageSwitch.getHighNetSharpen();
                                } else {
                                    highNetSharpen = imageSharpen3;
                                    lowNetSharpen = imageSharpen2;
                                }
                                if (lowNetSharpen != null && highNetSharpen != null) {
                                    zDecideUrlWH = !taobaoImageUrlStrategy2.decideValueByNetwork(zDecideUrlWH, stringBuffer2, lowNetSharpen, highNetSharpen) || zDecideUrlWH;
                                }
                                imageBlur = imageStrategyConfig.getImageBlur() != null ? imageStrategyConfig.getImageBlur().getImageBlur() : null;
                                if (!TextUtils.isEmpty(imageBlur)) {
                                    zDecideUrlWH = taobaoImageUrlStrategy2.decideValueByNetwork(zDecideUrlWH, stringBuffer2, imageBlur, imageBlur) || zDecideUrlWH;
                                }
                                taobaoImageUrlStrategy2.decideUrlSuffix(zDecideUrlWH, stringBuffer2, str3);
                                ImageInitBusinss.getInstance();
                                if (!imageStrategyConfig.isForcedWebPOn()) {
                                    i2 = 1;
                                    taobaoImageUrlStrategy2.decideUrlWebP(stringBuffer2, true, true);
                                    r6 = 0;
                                } else {
                                    i2 = 1;
                                    if (!imageStrategyConfig.isSkipAvif()) {
                                        ImageInitBusinss.getInstance();
                                    }
                                    ImageInitBusinss.getInstance();
                                    boolean z5 = !imageUrlInfo2.suffix.contains("imgwebptag=0");
                                    boolean z6 = serviceImageSwitch == null || serviceImageSwitch.isUseWebp();
                                    if (!z5 || (!(imageStrategyConfig.isEnabledWebP() == null && z6) && (imageStrategyConfig.isEnabledWebP() == null || !imageStrategyConfig.isEnabledWebP().booleanValue()))) {
                                        z3 = false;
                                        z4 = false;
                                    } else {
                                        z4 = true;
                                        z3 = false;
                                    }
                                    taobaoImageUrlStrategy2.decideUrlWebP(stringBuffer2, z3, z4);
                                    r6 = z3;
                                }
                                if (ImageStrategyConfig.isUseSpecialDomain) {
                                    if (z) {
                                        str6 = str4;
                                    } else if (!TextUtils.isEmpty(str4)) {
                                        str6 = str4;
                                        if (str6.equals(taobaoImageUrlStrategy2.mDoMainDest) || str6.equals(taobaoImageUrlStrategy2.mHeifImageDomain) || str6.equals(taobaoImageUrlStrategy2.mAvifImageDomain)) {
                                        }
                                    }
                                    int iLastIndexOf = str5.lastIndexOf("/") + i2;
                                    if (iLastIndexOf > 0 && iLastIndexOf < str.length() && !TextUtils.isEmpty(taobaoImageUrlStrategy2.mSpecialDomain) && str5.substring(iLastIndexOf).startsWith("O1CNA1")) {
                                        int iIndexOf = stringBuffer2.indexOf(str6);
                                        stringBuffer2.replace(iIndexOf, str6.length() + iIndexOf, taobaoImageUrlStrategy2.mSpecialDomain);
                                    }
                                }
                                stringBuffer2.append(imageUrlInfo2.suffix);
                                ?? string = stringBuffer2.toString();
                                return (ImageStrategyConfig.isWebpDegrade || Build.VERSION.SDK_INT != 28 || string.contains(PictureMimeType.PNG)) ? string : ((string.contains("O1CN") || !(string.endsWith("jpg_.heic") || string.endsWith("jpg_.avif"))) && !string.endsWith("jpg_.webp")) ? string : string.substring(r6, string.length() - 6);
                            }
                            lowNetSharpen = null;
                        }
                        highNetSharpen = lowNetSharpen;
                        if (lowNetSharpen != null) {
                            if (taobaoImageUrlStrategy2.decideValueByNetwork(zDecideUrlWH, stringBuffer2, lowNetSharpen, highNetSharpen)) {
                                zDecideUrlWH = !taobaoImageUrlStrategy2.decideValueByNetwork(zDecideUrlWH, stringBuffer2, lowNetSharpen, highNetSharpen) || zDecideUrlWH;
                            }
                        }
                        imageBlur = imageStrategyConfig.getImageBlur() != null ? imageStrategyConfig.getImageBlur().getImageBlur() : null;
                        if (!TextUtils.isEmpty(imageBlur)) {
                        }
                        taobaoImageUrlStrategy2.decideUrlSuffix(zDecideUrlWH, stringBuffer2, str3);
                        ImageInitBusinss.getInstance();
                        if (!imageStrategyConfig.isForcedWebPOn()) {
                        }
                        if (ImageStrategyConfig.isUseSpecialDomain) {
                        }
                        stringBuffer2.append(imageUrlInfo2.suffix);
                        ?? string2 = stringBuffer2.toString();
                        return (ImageStrategyConfig.isWebpDegrade || Build.VERSION.SDK_INT != 28 || string2.contains(PictureMimeType.PNG)) ? string2 : ((string2.contains("O1CN") || !(string2.endsWith("jpg_.heic") || string2.endsWith("jpg_.avif"))) && !string2.endsWith("jpg_.webp")) ? string2 : string2.substring(r6, string2.length() - 6);
                    }
                    TaobaoImageUrlStrategy taobaoImageUrlStrategy3 = this;
                    imageQuality = (taobaoImageUrlStrategy3.mIsLowQuality ? ImageQuality.q50 : ImageQuality.q75).getImageQuality();
                    imageQuality2 = (taobaoImageUrlStrategy3.mIsLowQuality ? ImageQuality.q75 : ImageQuality.q90).getImageQuality();
                    taobaoImageUrlStrategy2 = taobaoImageUrlStrategy3;
                    if (imageQuality != null) {
                        if (Process.is64Bit()) {
                            ImageInitBusinss.getInstance();
                            if (taobaoImageUrlStrategy2.decideValueByNetwork(zDecideUrlWH, stringBuffer2, imageQuality, imageQuality2)) {
                                zDecideUrlWH = !taobaoImageUrlStrategy2.decideValueByNetwork(zDecideUrlWH, stringBuffer2, imageQuality, imageQuality2) || zDecideUrlWH;
                            }
                        }
                    }
                    if (i < 0) {
                        if (imageStrategyConfig.isEnabledSharpen() != null) {
                        }
                        ImageSharpen imageSharpen4 = ImageSharpen.non;
                        String imageSharpen22 = imageSharpen4.getImageSharpen();
                        String imageSharpen32 = imageSharpen4.getImageSharpen();
                        if (serviceImageSwitch == null) {
                        }
                    }
                    if (lowNetSharpen != null) {
                    }
                    imageBlur = imageStrategyConfig.getImageBlur() != null ? imageStrategyConfig.getImageBlur().getImageBlur() : null;
                    if (!TextUtils.isEmpty(imageBlur)) {
                    }
                    taobaoImageUrlStrategy2.decideUrlSuffix(zDecideUrlWH, stringBuffer2, str3);
                    ImageInitBusinss.getInstance();
                    if (!imageStrategyConfig.isForcedWebPOn()) {
                    }
                    if (ImageStrategyConfig.isUseSpecialDomain) {
                    }
                    stringBuffer2.append(imageUrlInfo2.suffix);
                    ?? string22 = stringBuffer2.toString();
                    if (ImageStrategyConfig.isWebpDegrade) {
                    }
                }
                imageQuality = imageQuality3;
                imageQuality2 = imageQuality;
                taobaoImageUrlStrategy2 = this;
                if (imageQuality != null) {
                }
                if (i < 0) {
                }
                if (lowNetSharpen != null) {
                }
                imageBlur = imageStrategyConfig.getImageBlur() != null ? imageStrategyConfig.getImageBlur().getImageBlur() : null;
                if (!TextUtils.isEmpty(imageBlur)) {
                }
                taobaoImageUrlStrategy2.decideUrlSuffix(zDecideUrlWH, stringBuffer2, str3);
                ImageInitBusinss.getInstance();
                if (!imageStrategyConfig.isForcedWebPOn()) {
                }
                if (ImageStrategyConfig.isUseSpecialDomain) {
                }
                stringBuffer2.append(imageUrlInfo2.suffix);
                ?? string222 = stringBuffer2.toString();
                if (ImageStrategyConfig.isWebpDegrade) {
                }
            } else {
                taobaoImageUrlStrategy = this;
                imageUrlInfo2 = imageUrlInfo;
            }
            imageQuality = null;
            imageQuality2 = null;
            taobaoImageUrlStrategy2 = taobaoImageUrlStrategy;
            if (imageQuality != null) {
            }
            if (i < 0) {
            }
            if (lowNetSharpen != null) {
            }
            imageBlur = imageStrategyConfig.getImageBlur() != null ? imageStrategyConfig.getImageBlur().getImageBlur() : null;
            if (!TextUtils.isEmpty(imageBlur)) {
            }
            taobaoImageUrlStrategy2.decideUrlSuffix(zDecideUrlWH, stringBuffer2, str3);
            ImageInitBusinss.getInstance();
            if (!imageStrategyConfig.isForcedWebPOn()) {
            }
            if (ImageStrategyConfig.isUseSpecialDomain) {
            }
            stringBuffer2.append(imageUrlInfo2.suffix);
            ?? string2222 = stringBuffer2.toString();
            if (ImageStrategyConfig.isWebpDegrade) {
            }
        } else {
            str5 = str;
        }
        stringBuffer2 = stringBuffer;
        if (zSupportHighQualityAccess) {
        }
        imageQuality = null;
        imageQuality2 = null;
        taobaoImageUrlStrategy2 = taobaoImageUrlStrategy;
        if (imageQuality != null) {
        }
        if (i < 0) {
        }
        if (lowNetSharpen != null) {
        }
        imageBlur = imageStrategyConfig.getImageBlur() != null ? imageStrategyConfig.getImageBlur().getImageBlur() : null;
        if (!TextUtils.isEmpty(imageBlur)) {
        }
        taobaoImageUrlStrategy2.decideUrlSuffix(zDecideUrlWH, stringBuffer2, str3);
        ImageInitBusinss.getInstance();
        if (!imageStrategyConfig.isForcedWebPOn()) {
        }
        if (ImageStrategyConfig.isUseSpecialDomain) {
        }
        stringBuffer2.append(imageUrlInfo2.suffix);
        ?? string22222 = stringBuffer2.toString();
        if (ImageStrategyConfig.isWebpDegrade) {
        }
    }

    public final boolean isHeifAllowedWithBiz(int i) {
        int[] iArr = this.mHeifBizWhiteList;
        if (iArr == null || iArr.length <= 0) {
            return true;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public final boolean isAvifAllowedWithBiz(int i) {
        int[] iArr = this.mAvifBizWhiteList;
        if (iArr == null || iArr.length <= 0) {
            return true;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public final int getDeviceLevel() {
        if (this.mDeviceLevel == 0) {
            this.mDeviceLevel = SceneIdentifier.getDeviceLevel();
        }
        return this.mDeviceLevel;
    }

    public final boolean decideUrlWH(boolean z, StringBuffer stringBuffer, ImageStrategyExtra.ImageUrlInfo imageUrlInfo, int i, int i2, double d, double d2, int i3, CutType cutType, boolean z2, double d3, double d4, double d5, boolean z3) {
        int iTaobaoCDNPatten;
        ImageSize imageSize;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = i3;
        if (i9 > 0) {
            double d6 = isNetworkSlow() ? d : d2;
            ImageInitBusinss.getInstance();
            if (getDeviceLevel() == 3) {
                ImageInitBusinss.getInstance();
            }
            i9 = (int) (((double) i9) * d6);
        }
        if (i9 < 0) {
            imageSize = (imageUrlInfo == null || (i7 = imageUrlInfo.width) <= 0 || (i8 = imageUrlInfo.height) <= 0) ? null : new ImageSize(true, false, i7, i8);
        } else if (i >= 0 && i2 >= 0) {
            imageSize = matchWH2CDN10000(i, i2, i9, z2);
            imageSize.keep = false;
        } else if (imageUrlInfo != null && (i4 = imageUrlInfo.width) > 0 && (i5 = imageUrlInfo.height) > 0) {
            imageSize = matchWH2CDN10000(i4, i5, i9, z2);
        } else {
            if (cutType != null && cutType != CutType.non) {
                iTaobaoCDNPatten = taoXZCDN((int) (i9 * this.mDip), true, z2);
            } else {
                iTaobaoCDNPatten = taobaoCDNPatten((int) (i9 * this.mDip), true, z2);
            }
            imageSize = new ImageSize(iTaobaoCDNPatten, iTaobaoCDNPatten);
        }
        if (imageSize == null) {
            return false;
        }
        if (!z) {
            stringBuffer.append('_');
        }
        if (getDeviceLevel() == 3 && imageSize.width == 1200 && imageSize.height == 1200) {
            stringBuffer.append(960);
            stringBuffer.append('x');
            stringBuffer.append(960);
        } else if (z3 && getDeviceLevel() != 3 && (i6 = imageSize.width) == imageSize.height && (i6 == 1200 || i6 == 960 || i6 == 760 || i6 == 600 || i6 == 460)) {
            stringBuffer.append(i6);
            stringBuffer.append('x');
            stringBuffer.append(0);
        } else {
            stringBuffer.append(imageSize.width);
            stringBuffer.append('x');
            stringBuffer.append(imageSize.height);
        }
        if (imageSize.keep && imageUrlInfo != null) {
            stringBuffer.append(imageUrlInfo.f71319cj);
        } else if (!imageSize.limitWH && cutType != null) {
            stringBuffer.append(cutType.getCutType());
        }
        return true;
    }

    public final boolean decideValueByNetwork(boolean z, StringBuffer stringBuffer, String str, String str2) {
        if (!isNetworkSlow()) {
            str = str2;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!z) {
            stringBuffer.append('_');
        }
        stringBuffer.append(str);
        return true;
    }

    public final void decideUrlSuffix(boolean z, StringBuffer stringBuffer, String str) {
        if (!TextUtils.isEmpty(str)) {
            stringBuffer.append(str);
        } else if (!z) {
            return;
        }
        stringBuffer.append(PictureMimeType.JPG);
    }

    public final void decideUrlWebP(StringBuffer stringBuffer, boolean z, boolean z2) {
        if (z || (z2 && this.mWebpOn && isSupportWebP())) {
            stringBuffer.append("_.webp");
        }
    }

    public final ImageSize matchWH2CDN10000(int i, int i2, int i3, boolean z) {
        boolean z2 = true;
        boolean z3 = false;
        if ((i == 10000 && i2 == 10000) || (i == 0 && i2 == 0)) {
            i = taobaoCDNPatten((int) (i3 * this.mDip), true, z);
            i2 = i;
            z2 = false;
        } else {
            if (i2 == 10000) {
                i = taobaoCDN10000Width((int) (i3 * this.mDip), true);
                i2 = 10000;
            } else if (i == 10000) {
                i2 = taobaoCDN10000Height((int) (i3 * this.mDip), true);
                i = 10000;
            }
            z3 = true;
            z2 = false;
        }
        return new ImageSize(z2, z3, i, i2);
    }

    public final String changeUrl(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA);
        if (iIndexOf > 0) {
            str = str.substring(0, iIndexOf);
        }
        return str.replace(TextNode.PADDING_TEXT, "");
    }

    public final boolean isExcludeUrl(String[] strArr, String str, String str2) {
        Uri uri;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (strArr != null) {
            if (str2 == null && (uri = Uri.parse(str)) != null) {
                str2 = uri.getHost();
            }
            for (String str3 : strArr) {
                if (str3.equals(str2)) {
                    return true;
                }
            }
        }
        if (this.mFuzzyExcludePath != null) {
            int i = 0;
            while (true) {
                String[] strArr2 = this.mFuzzyExcludePath;
                if (i >= strArr2.length) {
                    break;
                }
                if (str.indexOf(strArr2[i]) >= 0) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public final String[] convergenceUrl(String[] strArr, String[] strArr2, String str, String str2, boolean z) {
        return convergenceUrl(strArr, strArr2, str, str2, this.mDoMainDest, z);
    }

    public final String[] convergenceUrl(String[] strArr, String[] strArr2, String str, String str2, String str3, boolean z) {
        Uri uri;
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str)) {
            return new String[]{str, str2};
        }
        if (str2 == null && (uri = Uri.parse(str)) != null) {
            str2 = uri.getHost();
        }
        if (str2 == null || str2.equals(str3)) {
            return new String[]{str, str2};
        }
        int i = 0;
        int length = strArr2 != null ? strArr2.length : 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (str2.indexOf(strArr2[i2]) >= 0) {
                return new String[]{str, str2};
            }
        }
        if (z) {
            int length2 = strArr != null ? strArr.length : 0;
            while (i < length2 && str2.indexOf(strArr[i]) < 0) {
                i++;
            }
            if (i >= length2) {
                return new String[]{str, str2};
            }
        }
        return new String[]{str.replaceFirst(str2, str3), str3};
    }

    public String[] convergenceUrl(UriCDNInfo uriCDNInfo, boolean z) {
        return convergenceUrl(this.mLooseCDNDomainWhiteList, this.mLooseConvergenceBlackList, uriCDNInfo.url, uriCDNInfo.host, z);
    }

    public String strictConvergenceUrl(UriCDNInfo uriCDNInfo, boolean z) {
        return convergenceUrl(this.mStrictCDNDomainWhiteList, this.mStrictConvergenceBlackList, uriCDNInfo.url, uriCDNInfo.host, z)[0];
    }

    public String strictConvergenceUrl(UriCDNInfo uriCDNInfo, String str, boolean z) {
        return convergenceUrl(this.mStrictCDNDomainWhiteList, this.mStrictConvergenceBlackList, uriCDNInfo.url, uriCDNInfo.host, str, z)[0];
    }

    public boolean isSimpleCdnImage(UriCDNInfo uriCDNInfo) {
        try {
            return uriCDNInfo.host.equals("gw.alicdn.com");
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean isCdnImage(UriCDNInfo uriCDNInfo) {
        return isCdnImage(uriCDNInfo.url, uriCDNInfo.host);
    }

    public final boolean isCdnImage(String str, String str2) {
        Uri uri;
        if (isExcludeUrl(this.mLooseCDNDomainBlackList, str, str2)) {
            return false;
        }
        if (str2 == null && (uri = Uri.parse(str)) != null) {
            str2 = uri.getHost();
        }
        if (str2 != null) {
            int i = 0;
            while (true) {
                String[] strArr = this.mLooseCDNDomainWhiteList;
                if (i >= strArr.length) {
                    break;
                }
                if (str2.indexOf(strArr[i]) >= 0) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public boolean isStrictCdnImage(UriCDNInfo uriCDNInfo) {
        String str = uriCDNInfo.host;
        if (!isExcludeUrl(this.mStrictCDNDomainBlackList, uriCDNInfo.url, str) && str != null) {
            int i = 0;
            while (true) {
                String[] strArr = this.mStrictCDNDomainWhiteList;
                if (i >= strArr.length) {
                    break;
                }
                if (str.indexOf(strArr[i]) >= 0) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public final int binarySearch(int[] iArr, int i, boolean z) {
        int i2;
        int length = iArr.length - 1;
        int i3 = 0;
        while (i3 <= length) {
            int i4 = (i3 + length) / 2;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i4 - 1;
            } else {
                i3 = i4 + 1;
            }
        }
        if (length < 0) {
            return 0;
        }
        return (!z || (i2 = length + 1) > iArr.length + (-1)) ? length : i2;
    }

    public boolean isSupportWebP() {
        ImageInitBusinss.getInstance();
        return false;
    }

    public boolean isNetworkSlow() {
        long jNanoTime = System.nanoTime();
        if (jNanoTime - this.mLastUpdateTime > 2000000000) {
            ImageInitBusinss.getInstance();
            this.mIsNetworkSlow = false;
            this.mLastUpdateTime = jNanoTime;
        }
        return this.mIsNetworkSlow;
    }

    public static TaobaoImageUrlStrategy getInstance() {
        return TImageUrlStrategyHolder.instance;
    }

    public enum CutType {
        xz("xz", "1c"),
        non("", "");

        String ossCut;
        String tfsCut;

        CutType(String str, String str2) {
            this.tfsCut = str;
            this.ossCut = str2;
        }

        public String getCutType() {
            return this.tfsCut;
        }

        public String getOssCut() {
            return this.ossCut;
        }
    }

    public enum ImageQuality {
        q99("q99", "99q"),
        q90("q90", "90q"),
        q75("q75", "75q"),
        q60("q60", "60q"),
        q50("q50", "50q"),
        q30("q30", "30q"),
        non("", "");

        String ossQ;
        String tfsQ;

        ImageQuality(String str, String str2) {
            this.tfsQ = str;
            this.ossQ = str2;
        }

        public String getImageQuality() {
            return this.tfsQ;
        }

        public String getOssQuality() {
            return this.ossQ;
        }
    }

    public enum ImageSharpen {
        s100("s100"),
        s110("s110"),
        s120("s120"),
        s130("s130"),
        s140("s140"),
        s150("s150"),
        non("");

        String mImageSharpen;

        ImageSharpen(String str) {
            this.mImageSharpen = str;
        }

        public String getImageSharpen() {
            return this.mImageSharpen;
        }
    }

    public enum ImageBlur {
        b10("b10"),
        b20("b20"),
        b30("b30"),
        b40("b40"),
        b50("b50"),
        b100("b100"),
        b150("b150"),
        b200("b200"),
        b250("b250");

        String mImageBlur;

        ImageBlur(String str) {
            this.mImageBlur = str;
        }

        public String getImageBlur() {
            return this.mImageBlur;
        }
    }

    public static class ServiceImageSwitch {
        public String areaName;
        public double highDeviceScale;
        public double highNetScale;
        public String highNetSharpen;
        public double lowDeviceScale;
        public double lowNetScale;
        public String lowNetSharpen;
        public double midDeviceScale;
        public String suffix;
        public boolean useCdnSizes;
        public boolean useWebp = true;
        public String lowNetQ = ImageQuality.q75.getImageQuality();
        public String highNetQ = ImageQuality.q90.getImageQuality();

        public String toString() {
            return "areaName =" + this.areaName + " useWebp =" + this.useWebp + " lowNetQ =" + this.lowNetQ + " highNetQ =" + this.highNetQ + " lowNetSharpen =" + this.lowNetSharpen + " highNetSharpen =" + this.highNetSharpen + " lowNetScale =" + this.lowNetScale + " highNetScale =" + this.highNetScale + " useCdnSizes=" + this.useCdnSizes;
        }

        public ServiceImageSwitch() {
            ImageSharpen imageSharpen = ImageSharpen.non;
            this.lowNetSharpen = imageSharpen.getImageSharpen();
            this.highNetSharpen = imageSharpen.getImageSharpen();
            this.lowNetScale = 1.0d;
            this.highNetScale = 1.0d;
            this.lowDeviceScale = 1.0d;
            this.midDeviceScale = 1.0d;
            this.highDeviceScale = 1.0d;
            this.useCdnSizes = false;
        }

        public boolean isUseWebp() {
            return this.useWebp;
        }

        public boolean isUseCdnSizes() {
            return this.useCdnSizes;
        }

        public String getSuffix() {
            return this.suffix;
        }

        public String getLowNetQ() {
            return this.lowNetQ;
        }

        public String getHighNetQ() {
            return this.highNetQ;
        }

        public String getLowNetSharpen() {
            return this.lowNetSharpen;
        }

        public String getHighNetSharpen() {
            return this.highNetSharpen;
        }

        public double getLowNetScale() {
            return this.lowNetScale;
        }

        public double getHighNetScale() {
            return this.highNetScale;
        }

        public double getMidDeviceScale() {
            return this.midDeviceScale;
        }

        public double getHighDeviceScale() {
            return this.highDeviceScale;
        }

        public double getLowDeviceScale() {
            return this.lowDeviceScale;
        }
    }

    public static class ImageSize {
        public int height;
        public boolean keep;
        public boolean limitWH;
        public int width;

        public ImageSize(boolean z, boolean z2, int i, int i2) {
            this.keep = z;
            this.limitWH = z2;
            this.width = i;
            this.height = i2;
        }

        public ImageSize(int i, int i2) {
            this(false, false, i, i2);
        }
    }

    public static class UriCDNInfo {
        public String host;
        public Uri uri;
        public final String url;

        public UriCDNInfo(String str) {
            this.url = str;
            if (ImageStrategyConfig.isUseOptimize) {
                this.host = getHostFromPath(str);
                return;
            }
            Uri uri = Uri.parse(str);
            this.uri = uri;
            if (uri != null && uri.getHost() != null) {
                this.host = this.uri.getHost();
            } else {
                this.host = "";
            }
        }

        public static String getHostFromPath(String str) {
            int i;
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            if (str.startsWith("//")) {
                i = 2;
            } else {
                int iIndexOf = str.indexOf("://");
                i = iIndexOf < 0 ? 0 : iIndexOf + 3;
            }
            if (i >= str.length()) {
                return "";
            }
            int iIndexOf2 = str.indexOf(47, i);
            if (iIndexOf2 < 0) {
                iIndexOf2 = str.length();
            }
            return str.substring(i, iIndexOf2);
        }
    }

    public boolean supportHighQualityAccess(ImageStrategyConfig imageStrategyConfig, ImageStrategyExtra.ImageUrlInfo imageUrlInfo) {
        if (imageStrategyConfig != null && imageUrlInfo != null && imageStrategyConfig.isForceHighQualityAccess()) {
            ImageInitBusinss.getInstance();
        }
        return false;
    }

    public boolean supportHeightScale(ImageStrategyConfig imageStrategyConfig) {
        if (imageStrategyConfig != null && imageStrategyConfig.isHeightScale()) {
            ImageInitBusinss.getInstance();
        }
        return false;
    }
}
