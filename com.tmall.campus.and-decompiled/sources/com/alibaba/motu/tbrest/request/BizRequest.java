package com.alibaba.motu.tbrest.request;

import android.content.Context;
import android.content.pm.PackageManager;
import com.alibaba.motu.tbrest.SendService;
import com.alibaba.motu.tbrest.utils.ByteUtils;
import com.alibaba.motu.tbrest.utils.GzipUtils;
import com.alibaba.motu.tbrest.utils.LogUtil;
import com.p1580ut.device.UTDevice;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class BizRequest {
    public static long mReceivedDataLen = 0;
    public static String mResponseAdditionalData = null;
    public static boolean needConfigByResponse = false;

    public static byte[] getPackRequest(String str, Context context, Map<String, String> map) throws Exception {
        return getPackRequest(str, context, map, 1);
    }

    public static byte[] getPackRequest(String str, Context context, Map<String, String> map, int i) throws Exception {
        byte[] bArrGzip = GzipUtils.gzip(getPayload(str, context, map));
        if (bArrGzip == null || bArrGzip.length >= 16777216) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(1);
        byteArrayOutputStream.write(ByteUtils.intToBytes3(bArrGzip.length));
        byteArrayOutputStream.write(i);
        byte b = (byte) 9;
        if (needConfigByResponse) {
            b = (byte) (b | 32);
        }
        byteArrayOutputStream.write(b);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(bArrGzip);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e) {
            LogUtil.m1945e(e.toString());
        }
        return byteArray;
    }

    public static byte[] getPayload(String str, Context context, Map<String, String> map) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        String head = getHead(str, context);
        if (head != null && head.length() > 0) {
            byteArrayOutputStream.write(ByteUtils.intToBytes2(head.getBytes().length));
            byteArrayOutputStream.write(head.getBytes());
        } else {
            byteArrayOutputStream.write(ByteUtils.intToBytes2(0));
        }
        if (map != null && map.size() > 0) {
            for (String str2 : map.keySet()) {
                byteArrayOutputStream.write(ByteUtils.intToBytes4(Integer.valueOf(str2).intValue()));
                String str3 = map.get(str2);
                if (str3 != null) {
                    byteArrayOutputStream.write(ByteUtils.intToBytes4(str3.getBytes().length));
                    byteArrayOutputStream.write(str3.getBytes());
                } else {
                    byteArrayOutputStream.write(ByteUtils.intToBytes4(0));
                }
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e) {
            LogUtil.m1945e(e.toString());
        }
        return byteArray;
    }

    public static String getHead(String str, Context context) {
        String str2;
        String str3 = SendService.getInstance().appVersion;
        String str4 = str3 == null ? "" : str3;
        try {
            str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "Unknown";
        }
        String str5 = str2;
        String str6 = SendService.getInstance().channel;
        String str7 = String.format("ak=%s&av=%s&avsys=%s&c=%s&d=%s&sv=%s", str, str4, str5, str6 == null ? "" : str6, UTDevice.getUtdid(context), "6.5.1.3");
        LogUtil.m1947i("send url :" + str7);
        return str7;
    }

    public static int parseResult(byte[] bArr) throws Throwable {
        int iBytesToInt = -1;
        if (bArr == null || bArr.length < 12) {
            LogUtil.m1945e("recv errCode UNKNOWN_ERROR");
        } else {
            mReceivedDataLen = bArr.length;
            if (ByteUtils.bytesToInt(bArr, 1, 3) + 8 != bArr.length) {
                LogUtil.m1945e("recv len error");
            } else {
                boolean z = 1 == (bArr[5] & 1);
                iBytesToInt = ByteUtils.bytesToInt(bArr, 8, 4);
                int length = bArr.length - 12 >= 0 ? bArr.length - 12 : 0;
                if (length <= 0) {
                    mResponseAdditionalData = null;
                } else if (z) {
                    byte[] bArr2 = new byte[length];
                    System.arraycopy(bArr, 12, bArr2, 0, length);
                    byte[] bArrUnGzip = GzipUtils.unGzip(bArr2);
                    mResponseAdditionalData = new String(bArrUnGzip, 0, bArrUnGzip.length);
                } else {
                    mResponseAdditionalData = new String(bArr, 12, length);
                }
            }
        }
        LogUtil.m1944d("errCode:" + iBytesToInt);
        return iBytesToInt;
    }
}
