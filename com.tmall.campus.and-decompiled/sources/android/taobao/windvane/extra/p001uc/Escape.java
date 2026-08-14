package android.taobao.windvane.extra.p001uc;

import android.text.TextUtils;
import androidx.room.RoomMasterTable;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.p1274qq.p1275e.comm.managers.setting.GlobalSetting;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.ubixnow.ooooo.o0OO000;
import com.unionpay.UPPayAssistEx;
import java.net.URI;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes.dex */
public class Escape {
    public static final String[] hex = {"00", HiAnalyticsConstant.KeyAndValue.NUMBER_01, UPPayAssistEx.SDK_TYPE, o0OO000.OooO0OO.OooO0oo, o0OO000.OooO0OO.OooO, "05", "06", "07", "08", "09", "0A", "0B", "0C", "0D", "0E", "0F", "10", AgooConstants.ACK_BODY_NULL, AgooConstants.ACK_PACK_NULL, AgooConstants.ACK_FLAG_NULL, AgooConstants.ACK_PACK_NOBIND, AgooConstants.ACK_PACK_ERROR, "16", "17", "18", "19", "1A", "1B", "1C", "1D", "1E", "1F", "20", AgooConstants.REPORT_MESSAGE_NULL, AgooConstants.REPORT_ENCRYPT_FAIL, AgooConstants.REPORT_DUPLICATE_FAIL, AgooConstants.REPORT_NOT_ENCRYPT, "25", "26", "27", "28", "29", "2A", "2B", "2C", "2D", "2E", "2F", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "3A", "3B", "3C", "3D", "3E", "3F", "40", "41", RoomMasterTable.DEFAULT_ID, "43", "44", "45", "46", "47", "48", "49", "4A", "4B", "4C", "4D", "4E", "4F", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59", "5A", "5B", "5C", "5D", "5E", "5F", "60", "61", "62", "63", "64", "65", "66", "67", "68", "69", "6A", "6B", "6C", "6D", "6E", "6F", "70", "71", "72", "73", "74", "75", "76", "77", "78", "79", "7A", "7B", "7C", "7D", "7E", "7F", "80", "81", "82", "83", "84", "85", "86", "87", "88", "89", "8A", "8B", "8C", "8D", "8E", "8F", "90", "91", "92", "93", "94", "95", "96", "97", "98", "99", "9A", "9B", "9C", "9D", "9E", "9F", "A0", "A1", "A2", "A3", "A4", "A5", "A6", "A7", "A8", "A9", "AA", "AB", "AC", "AD", "AE", "AF", "B0", "B1", "B2", "B3", "B4", "B5", "B6", "B7", "B8", "B9", "BA", "BB", "BC", GlobalSetting.BD_SDK_WRAPPER, "BE", "BF", "C0", "C1", "C2", "C3", "C4", "C5", "C6", "C7", "C8", "C9", "CA", "CB", "CC", "CD", "CE", "CF", "D0", "D1", "D2", "D3", "D4", "D5", "D6", "D7", "D8", "D9", "DA", DXMonitorConstant.DX_MONITOR_DB, "DC", "DD", "DE", "DF", "E0", "E1", "E2", "E3", "E4", "E5", "E6", "E7", "E8", "E9", "EA", "EB", "EC", "ED", "EE", "EF", "F0", "F1", "F2", "F3", "F4", "F5", "F6", "F7", "F8", "F9", "FA", "FB", "FC", "FD", "FE", "FF"};
    public static final byte[] val = {InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, 10, 11, 12, 13, 14, 15, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, 10, 11, 12, 13, 14, 15, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c, InterfaceC5106c.f17082c};

    public static String unescape(String str) {
        int i;
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '+') {
                stringBuffer.append(' ');
            } else if ('A' <= cCharAt && cCharAt <= 'Z') {
                stringBuffer.append(cCharAt);
            } else if ('a' <= cCharAt && cCharAt <= 'z') {
                stringBuffer.append(cCharAt);
            } else if ('0' <= cCharAt && cCharAt <= '9') {
                stringBuffer.append(cCharAt);
            } else if (cCharAt == '-' || cCharAt == '_' || cCharAt == '.' || cCharAt == '!' || cCharAt == '~' || cCharAt == '*' || cCharAt == '/' || cCharAt == '(' || cCharAt == ')') {
                stringBuffer.append(cCharAt);
            } else if (cCharAt == '%') {
                int i3 = i2 + 1;
                if ('u' != str.charAt(i3)) {
                    byte[] bArr = val;
                    i2 += 2;
                    i = (bArr[str.charAt(i3)] << 4) | bArr[str.charAt(i2)];
                } else {
                    byte[] bArr2 = val;
                    int i4 = ((((bArr2[str.charAt(i2 + 2)] << 4) | bArr2[str.charAt(i2 + 3)]) << 4) | bArr2[str.charAt(i2 + 4)]) << 4;
                    i2 += 5;
                    i = bArr2[str.charAt(i2)] | i4;
                }
                stringBuffer.append((char) i);
            }
            i2++;
        }
        return stringBuffer.toString();
    }

    public static String tryDecodeUrl(String str) {
        try {
            URI.create(str);
            return str;
        } catch (Throwable unused) {
            return decodeUrl(str);
        }
    }

    public static String tryDecode(String str) {
        String strDecode = "";
        if (!TextUtils.isEmpty(str)) {
            try {
                strDecode = URLDecoder.decode(str, SymbolExpUtil.CHARSET_UTF8);
            } catch (Throwable unused) {
            }
            if (TextUtils.isEmpty(strDecode)) {
                try {
                    strDecode = URLDecoder.decode(str, "gbk");
                } catch (Throwable unused2) {
                }
            }
            if (TextUtils.isEmpty(strDecode)) {
                try {
                    strDecode = unescape(str);
                } catch (Throwable unused3) {
                }
            }
            if (TextUtils.isEmpty(strDecode)) {
                return str;
            }
        }
        return strDecode;
    }

    public static String decodeUrl(String str) {
        try {
            URL url = new URL(str);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(url.getProtocol());
            stringBuffer.append("://");
            stringBuffer.append(url.getHost());
            int port = url.getPort();
            if (port != 80 && port != -1) {
                stringBuffer.append(SymbolExpUtil.SYMBOL_COLON + port);
            }
            String path = url.getPath();
            String query = url.getQuery();
            if (!TextUtils.isEmpty(path)) {
                boolean z = true;
                if (path.length() <= 1 || path.lastIndexOf("/") != path.length() - 1) {
                    z = false;
                }
                String[] strArrSplit = path.split("/");
                if (strArrSplit != null) {
                    stringBuffer.append("/");
                    int length = strArrSplit.length;
                    for (int i = 0; i < length; i++) {
                        if (!TextUtils.isEmpty(strArrSplit[i])) {
                            stringBuffer.append(URLEncoder.encode(tryDecode(strArrSplit[i]), SymbolExpUtil.CHARSET_UTF8));
                            if (i < length - 1) {
                                stringBuffer.append("/");
                            }
                        }
                    }
                }
                if (z) {
                    stringBuffer.append("/");
                }
            }
            if (!TextUtils.isEmpty(query)) {
                stringBuffer.append("?");
                String[] strArrSplit2 = query.split("&");
                if (strArrSplit2 != null) {
                    int length2 = strArrSplit2.length;
                    for (int i2 = 0; i2 < length2; i2++) {
                        int iIndexOf = strArrSplit2[i2].indexOf(61);
                        if (-1 != iIndexOf) {
                            stringBuffer.append(strArrSplit2[i2].substring(0, iIndexOf) + "=" + URLEncoder.encode(tryDecode(strArrSplit2[i2].substring(iIndexOf + 1)), SymbolExpUtil.CHARSET_UTF8));
                            if (i2 < length2 - 1) {
                                stringBuffer.append("&");
                            }
                        }
                    }
                }
            }
            return stringBuffer.toString();
        } catch (Throwable unused) {
            return str;
        }
    }
}
