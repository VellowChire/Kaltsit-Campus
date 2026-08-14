package com.alibaba.analytics.core.sync;

import android.annotation.TargetApi;
import android.content.Context;
import android.text.TextUtils;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.config.DisableUtDebugConfigListener;
import com.alibaba.analytics.core.config.XmoduleConfigListener;
import com.alibaba.analytics.core.config.timestamp.ConfigTimeStampMgr;
import com.alibaba.analytics.core.ipv6.TnetIpv6Manager;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.utils.AppInfoUtil;
import com.alibaba.analytics.utils.ByteUtils;
import com.alibaba.analytics.utils.GzipUtils;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.ReflectUtils;
import com.alibaba.analytics.utils.UTMCDevice;
import com.alibaba.analytics.utils.ZipDictUtils;
import com.alibaba.analytics.version.UTBuildInfo;
import com.taobao.analysis.FlowCenter;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes2.dex */
public class BizRequest {
    public static boolean bTestFlowGenterClsExist = false;
    public static Class flowClz;
    public static long mReceivedDataLen;
    public static String mResponseAdditionalData;
    public static final String LOG_SEPARATE = String.valueOf((char) 1);
    public static GZIPOutputStream mGZIPOutputStream = null;
    public static ByteArrayOutputStream mByteArrayOutputStream = null;
    public static GZIPOutputStream mGZIPOutputStreamForTest = null;
    public static ByteArrayOutputStream mByteArrayOutputStreamForTest = null;

    public static byte[] getPackRequest(Map<String, String> map, boolean z) throws Exception {
        return getPackRequest(map, 1, z);
    }

    public static byte[] getPackRequestByRealtime(Map<String, String> map) throws Exception {
        return getPackRequest(map, 2, false);
    }

    public static byte[] getPackRequest(Map<String, String> map, int i, boolean z) throws Exception {
        byte[] bArrGzip;
        byte b;
        byte b2;
        int length;
        GZIPOutputStream gZIPOutputStream;
        if (Variables.getInstance().isGzipUpload() || Variables.getInstance().isHttpService()) {
            bArrGzip = GzipUtils.gzip(getPayload(map));
            b = 1;
            b2 = 1;
            length = 0;
        } else {
            TnetUtil.initTnetStream();
            byte[] payloadByDictZip = getPayloadByDictZip(map);
            length = payloadByDictZip.length;
            boolean zIsEnableZstd = ZstdMgr.getInstance().isEnableZstd();
            Logger.m1865d("BizRequest", "isEnableZstd", Boolean.valueOf(zIsEnableZstd));
            b2 = 2;
            if (zIsEnableZstd) {
                try {
                    ZstdMgr.getInstance().zstdOutputStream.write(payloadByDictZip);
                    ZstdMgr.getInstance().zstdOutputStream.flush();
                    bArrGzip = ZstdMgr.getInstance().zstdByteArrayOutputStream.toByteArray();
                    ZstdMgr.getInstance().zstdByteArrayOutputStream.reset();
                    if (z && ZstdMgr.getInstance().isEnableZstdLog() && i == 1 && (gZIPOutputStream = mGZIPOutputStreamForTest) != null) {
                        gZIPOutputStream.write(payloadByDictZip);
                        mGZIPOutputStreamForTest.flush();
                        byte[] byteArray = mByteArrayOutputStreamForTest.toByteArray();
                        mByteArrayOutputStreamForTest.reset();
                        ZstdMgr.getInstance().sendZstdLog(length, byteArray.length, bArrGzip.length);
                    }
                    b = 4;
                } catch (Exception unused) {
                    ZstdMgr.getInstance().downgradeByClient();
                    return null;
                }
            } else {
                GZIPOutputStream gZIPOutputStream2 = mGZIPOutputStream;
                if (gZIPOutputStream2 != null) {
                    gZIPOutputStream2.write(payloadByDictZip);
                    mGZIPOutputStream.flush();
                    bArrGzip = mByteArrayOutputStream.toByteArray();
                    mByteArrayOutputStream.reset();
                    b = 2;
                } else {
                    bArrGzip = GzipUtils.gzip(payloadByDictZip);
                    b = 1;
                }
            }
        }
        Logger.m1865d("BizRequest", "compress flags", Byte.valueOf(b), "version", Byte.valueOf(b2));
        if (bArrGzip == null || bArrGzip.length >= 16777216) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(b2);
        byteArrayOutputStream.write(ByteUtils.intToBytes3(bArrGzip.length));
        byteArrayOutputStream.write(i);
        byte b3 = (byte) (b | 8);
        if (Variables.getInstance().isRealTimeDebug()) {
            b3 = (byte) (b3 | 16);
        }
        byte b4 = (byte) (b3 | 32);
        byteArrayOutputStream.write(b4);
        byteArrayOutputStream.write(0);
        Logger.m1865d("BizRequest", "request flags", Byte.valueOf(b4));
        if (Variables.getInstance().isHttpService()) {
            byteArrayOutputStream.write(0);
        } else {
            String xmodule = getXmodule(bArrGzip, i);
            if (ZstdConfigListener.getInstance().isEnableOptionsLength() && length > 0 && length < 16777216) {
                if (xmodule == null || xmodule.isEmpty()) {
                    xmodule = "_ut_len=" + length;
                } else {
                    xmodule = xmodule + "&_ut_len=" + length;
                }
            }
            Logger.m1865d("BizRequest", WeexContainerFragment.KEY_OPTIONS, xmodule);
            if (xmodule == null || xmodule.isEmpty()) {
                byteArrayOutputStream.write(0);
            } else {
                byteArrayOutputStream.write(1);
                byteArrayOutputStream.write(ZipDictUtils.getLengthBytes(xmodule.getBytes().length));
                byteArrayOutputStream.write(xmodule.getBytes());
            }
        }
        byteArrayOutputStream.write(bArrGzip);
        byte[] byteArray2 = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e) {
            Logger.m1867e(null, e, new Object[0]);
        }
        return byteArray2;
    }

    public static byte[] getPayload(Map<String, String> map) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        String head = getHead();
        if (head != null && head.length() > 0) {
            byteArrayOutputStream.write(ByteUtils.intToBytes2(head.getBytes().length));
            byteArrayOutputStream.write(head.getBytes());
        } else {
            byteArrayOutputStream.write(ByteUtils.intToBytes2(0));
        }
        if (map != null && map.size() > 0) {
            for (String str : map.keySet()) {
                try {
                    try {
                        byteArrayOutputStream.write(ByteUtils.intToBytes4(Integer.valueOf(str).intValue()));
                        String str2 = map.get(str);
                        if (str2 != null) {
                            byteArrayOutputStream.write(ByteUtils.intToBytes4(str2.getBytes().length));
                            byteArrayOutputStream.write(str2.getBytes());
                        } else {
                            byteArrayOutputStream.write(ByteUtils.intToBytes4(0));
                        }
                    } catch (Exception unused) {
                        Logger.m1869i("BizRequest", "EventId NumberFormatException. eventId", str, ",eventLogs", map.get(str));
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return byteArray;
    }

    public static byte[] getPayloadByDictZip(Map<String, String> map) throws Exception {
        String[] splitResult;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(ZipDictUtils.getHeadBytes(getHead()));
        if (map != null && map.size() > 0) {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            for (String str : map.keySet()) {
                try {
                    try {
                        byteArrayOutputStream.write(ZipDictUtils.getLengthBytes(Integer.valueOf(str).intValue()));
                        String str2 = map.get(str);
                        if (str2 != null) {
                            for (String str3 : str2.split(LOG_SEPARATE)) {
                                if (!TextUtils.isEmpty(str3) && (splitResult = getSplitResult(str3)) != null && 34 == splitResult.length) {
                                    for (String str4 : splitResult) {
                                        byteArrayOutputStream2.write(ZipDictUtils.getBytes(str4));
                                    }
                                    byteArrayOutputStream2.write(0);
                                }
                            }
                            byteArrayOutputStream.write(ZipDictUtils.getLengthBytes(byteArrayOutputStream2.size()));
                            byteArrayOutputStream.write(byteArrayOutputStream2.toByteArray());
                            byteArrayOutputStream2.reset();
                        } else {
                            byteArrayOutputStream.write(0);
                        }
                    } catch (Throwable unused) {
                    }
                } catch (Exception unused2) {
                    Logger.m1869i("BizRequest", "EventId NumberFormatException. eventId", str, ",eventLogs", map.get(str));
                }
            }
            try {
                byteArrayOutputStream2.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        return byteArray;
    }

    public static String getHead() {
        String str;
        String str2;
        String str3;
        String str4;
        String appkey = AppInfoUtil.getAppkey();
        Context context = Variables.getInstance().getContext();
        String appVersion = Variables.getInstance().getAppVersion();
        if (appVersion == null) {
            appVersion = "";
        }
        Map<String, String> deviceInfo = UTMCDevice.getDeviceInfo(context);
        if (deviceInfo == null || (str = deviceInfo.get(LogField.APPVERSION.toString())) == null) {
            str = "";
        }
        String channel = AppInfoUtil.getChannel();
        if (channel == null) {
            channel = "";
        }
        if (deviceInfo == null) {
            str2 = "";
        } else {
            str2 = deviceInfo.get(LogField.UTDID.toString());
        }
        String fullSDKVersion = UTBuildInfo.getInstance().getFullSDKVersion();
        if (!TnetIpv6Manager.getInstance().isIpv6Connection()) {
            str3 = "0";
        } else {
            str3 = "1";
        }
        String str5 = str3;
        if (Variables.getInstance().isRealTimeDebug() && !DisableUtDebugConfigListener.isDisable()) {
            str4 = String.format("ak=%s&av=%s&avsys=%s&c=%s&d=%s&sv=%s&ipv6=%s&dk=%s&ao=a", appkey, appVersion, str, channel, str2, fullSDKVersion, str5, Variables.getInstance().getDebugKey());
        } else {
            str4 = String.format("ak=%s&av=%s&avsys=%s&c=%s&d=%s&sv=%s&ipv6=%s&ao=a", appkey, appVersion, str, channel, str2, fullSDKVersion, str5);
        }
        StringBuilder sb = new StringBuilder(str4);
        sb.append("&");
        sb.append("_");
        sb.append("ut_sample");
        sb.append("=");
        sb.append(ConfigTimeStampMgr.getInstance().get("ut_sample"));
        sb.append("&");
        sb.append("_");
        sb.append("utap_system");
        sb.append("=");
        sb.append(ConfigTimeStampMgr.getInstance().get("utap_system"));
        sb.append("&");
        sb.append("_");
        sb.append("ap_stat");
        sb.append("=");
        sb.append(ConfigTimeStampMgr.getInstance().get("ap_stat"));
        sb.append("&");
        sb.append("_");
        sb.append("ap_alarm");
        sb.append("=");
        sb.append(ConfigTimeStampMgr.getInstance().get("ap_alarm"));
        sb.append("&");
        sb.append("_");
        sb.append("ap_counter");
        sb.append("=");
        sb.append(ConfigTimeStampMgr.getInstance().get("ap_counter"));
        sb.append("&");
        sb.append("_");
        sb.append("ut_bussiness");
        sb.append("=");
        sb.append(ConfigTimeStampMgr.getInstance().get("ut_bussiness"));
        sb.append("&");
        sb.append("_");
        sb.append("ut_realtime");
        sb.append("=");
        sb.append(ConfigTimeStampMgr.getInstance().get("ut_realtime"));
        if (!Variables.getInstance().isHttpService()) {
            sb.append("&");
            sb.append("_sip");
            sb.append("=");
            sb.append(TnetHostPortMgrCenter.getInstance().getSipSampleType());
            sb.append("&");
            sb.append("_sipnw");
            sb.append("=");
            sb.append(TnetHostPortMgrCenter.getInstance().getSipNetwork());
            sb.append("&");
            sb.append("_fo");
            sb.append("=");
            sb.append(TnetHostPortMgrCenter.getInstance().getFailover());
        }
        String string = sb.toString();
        Logger.m1869i("PostData", "send url :" + string);
        return string;
    }

    @TargetApi(19)
    public static void initOutputStream() {
        closeOutputStream();
        mByteArrayOutputStream = new ByteArrayOutputStream();
        try {
            mGZIPOutputStream = new GZIPOutputStream((OutputStream) mByteArrayOutputStream, true);
        } catch (Exception unused) {
        }
        mByteArrayOutputStreamForTest = new ByteArrayOutputStream();
        try {
            mGZIPOutputStreamForTest = new GZIPOutputStream((OutputStream) mByteArrayOutputStreamForTest, true);
        } catch (Exception unused2) {
        }
        ZstdMgr.getInstance().initZstd();
    }

    public static void closeOutputStream() {
        closeOutputStream(mGZIPOutputStream);
        closeOutputStream(mByteArrayOutputStream);
        closeOutputStream(mGZIPOutputStreamForTest);
        closeOutputStream(mByteArrayOutputStreamForTest);
        ZstdMgr.getInstance().closeOutputStream();
    }

    public static void closeOutputStream(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static String[] getSplitResult(String str) {
        String[] strArr = new String[34];
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= 33) {
                break;
            }
            int iIndexOf = str.indexOf("||", i2);
            if (iIndexOf == -1) {
                strArr[i] = str.substring(i2);
                break;
            }
            strArr[i] = str.substring(i2, iIndexOf);
            i2 = iIndexOf + 2;
            i++;
        }
        strArr[33] = str.substring(i2);
        return strArr;
    }

    public static int parseResult(byte[] bArr) throws Throwable {
        int i = -1;
        if (bArr == null || bArr.length < 12) {
            Logger.m1868e("", "recv errCode UNKNOWN_ERROR");
        } else {
            mReceivedDataLen = bArr.length;
            if (ByteUtils.bytesToInt(bArr, 1, 3) + 8 != bArr.length) {
                Logger.m1868e("", "recv len error");
            } else {
                boolean z = 1 == (bArr[5] & 1);
                int iBytesToInt = ByteUtils.bytesToInt(bArr, 8, 4);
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
                i = iBytesToInt;
            }
        }
        if (107 == i) {
            Variables.getInstance().setHttpService(true);
        }
        if (109 == i) {
            Variables.getInstance().setGzipUpload(true);
        }
        if (115 == i) {
            Variables.getInstance().setRealtimeServiceClosed(true);
        }
        if (116 == i) {
            Variables.getInstance().setAllServiceClosed(true);
        }
        if (105 == i || 120 == i) {
            ZstdMgr.getInstance().downgradeByServer();
        }
        Logger.m1865d("", TLogEventConst.PARAM_ERR_CODE, Integer.valueOf(i));
        return i;
    }

    public static void recordTraffic(long j) {
        Object objInvokeStaticMethod;
        try {
            Context context = Variables.getInstance().getContext();
            if (context != null) {
                if (!bTestFlowGenterClsExist && flowClz != null) {
                    boolean z = FlowCenter.isMainProcess;
                    flowClz = FlowCenter.class;
                    bTestFlowGenterClsExist = true;
                }
                Class cls = flowClz;
                if (cls != null && (objInvokeStaticMethod = ReflectUtils.invokeStaticMethod(cls, "getInstance")) != null) {
                    Logger.m1865d("", "sendBytes", Long.valueOf(j), "mReceivedDataLen", Long.valueOf(mReceivedDataLen));
                    Object[] objArr = {context, "ut", Boolean.TRUE, "ut", Long.valueOf(j), Long.valueOf(mReceivedDataLen)};
                    Class cls2 = Long.TYPE;
                    ReflectUtils.invokeMethod(objInvokeStaticMethod, "commitFlow", objArr, Context.class, String.class, Boolean.TYPE, String.class, cls2, cls2);
                }
            }
        } catch (Throwable unused) {
        }
        mReceivedDataLen = 0L;
    }

    public static String getXmodule(byte[] bArr, int i) {
        HashMap<String, String> securityFactorsImpl;
        if (i == 2 || !XmoduleConfigListener.isEnable() || (securityFactorsImpl = UnifiedSecuritySDK2.getInstance().getSecurityFactorsImpl()) == null || securityFactorsImpl.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Map.Entry<String, String> entry : securityFactorsImpl.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value == null || value.isEmpty()) {
                value = "";
            }
            if (z) {
                sb.append(key);
                sb.append("=");
                sb.append(value);
                z = false;
            } else {
                sb.append("&");
                sb.append(key);
                sb.append("=");
                sb.append(value);
            }
        }
        return sb.toString();
    }
}
