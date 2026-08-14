package com.taobao.phenix.compat.mtop;

import android.os.Process;
import android.text.TextUtils;
import android.util.Pair;
import com.luck.picture.lib.config.PictureMimeType;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.phenix.intf.Phenix;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class HostConvertUtils {
    public static final String[] sHostWhiteList = {"img.alicdn.com", "gw.alicdn.com", "mdn.alicdn.com", "picasso.alicdn.com", "cbu01.alicdn.com"};

    public static Pair<String, Boolean> convertJPEGRequestUrl(String str) {
        String string;
        Pair<String, Boolean> pair = new Pair<>(str, Boolean.FALSE);
        if (!TextUtils.isEmpty(str) && str.endsWith(PictureMimeType.JPG) && !str.contains("-cib")) {
            try {
                String hostFromPath = getHostFromPath(str);
                for (String str2 : sHostWhiteList) {
                    if (TextUtils.equals(str2, hostFromPath)) {
                        StringBuilder sb = new StringBuilder(str);
                        int iIndexOf = sb.indexOf(str2);
                        if (str.contains(".jpg_") || str.contains(".png_")) {
                            if (Phenix.instance().isTurnOffFormatConvert()) {
                                return pair;
                            }
                            StringBuilder sbReplace = sb.replace(iIndexOf, str2.length() + iIndexOf, "heic.alicdn.com");
                            sbReplace.append("_.heic");
                            string = sbReplace.toString();
                        } else {
                            String str3 = "_1200x1200q90.jpg";
                            if (Phenix.instance().lowQuality() && (!Process.is64Bit() || SceneIdentifier.getDeviceLevel() == 3)) {
                                str3 = "_960x960q75.jpg";
                            }
                            StringBuilder sbReplace2 = sb.replace(iIndexOf, str2.length() + iIndexOf, "heic.alicdn.com");
                            sbReplace2.append(str3);
                            sbReplace2.append("_.heic");
                            string = sbReplace2.toString();
                        }
                        return new Pair<>(string, Boolean.TRUE);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return pair;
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
        String strSubstring = str.substring(i, iIndexOf2);
        return (strSubstring.contains("{") || strSubstring.contains(SymbolExpUtil.SYMBOL_COMMA) || !strSubstring.contains(".")) ? "" : strSubstring;
    }

    public static boolean isWhiteListHost(String str) {
        String hostFromPath = getHostFromPath(str);
        for (String str2 : sHostWhiteList) {
            if (TextUtils.equals(str2, hostFromPath)) {
                return true;
            }
        }
        return false;
    }
}
