package mtopsdk.security;

import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.security.ISign;
import mtopsdk.security.util.HmacSha1Utils;
import mtopsdk.security.util.SecurityUtils;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: loaded from: classes8.dex */
public class LocalInnerSignImpl extends AbstractSignImpl {
    private static final String TAG = "mtopsdk.LocalInnerSignImpl";
    String appKey;
    String appSecret;

    public LocalInnerSignImpl(String str, String str2) {
        this.appKey = str;
        this.appSecret = str2;
    }

    @Override // mtopsdk.security.ISign
    public String getAppKey(ISign.SignCtx signCtx) {
        return this.appKey;
    }

    @Override // mtopsdk.security.ISign
    public String getMtopApiSign(HashMap<String, String> map, String str, String str2) {
        String instanceId = getInstanceId();
        if (map == null) {
            TBSdkLog.m86610e(TAG, instanceId + " [getMtopApiSign] params is null.appKey=" + str);
            return null;
        }
        if (str == null) {
            map.put(XStateConstants.KEY_SG_ERROR_CODE, "AppKey is null");
            TBSdkLog.m86610e(TAG, instanceId + " [getMtopApiSign] AppKey is null.");
            return null;
        }
        try {
            return getCommonHmacSha1Sign(convertInnerBaseStrMap(map, str), str);
        } catch (Exception e) {
            TBSdkLog.m86613e(TAG, instanceId + " [getMtopApiSign] ISecureSignatureComponent signRequest error", e);
            return null;
        }
    }

    private String convertInnerBaseStrMap(Map<String, String> map, String str) {
        if (map == null || map.size() < 1) {
            return null;
        }
        String str2 = map.get("utdid");
        String str3 = map.get("uid");
        String str4 = map.get(XStateConstants.KEY_REQBIZ_EXT);
        String str5 = map.get("data");
        String str6 = map.get("t");
        String str7 = map.get("api");
        String str8 = map.get("v");
        String str9 = map.get("sid");
        String str10 = map.get("ttid");
        String str11 = map.get("deviceId");
        String str12 = map.get("lat");
        String str13 = map.get("lng");
        String str14 = map.get("extdata");
        String str15 = map.get("x-features");
        StringBuilder sb = new StringBuilder(64);
        sb.append(SecurityUtils.convertNull2Default(str2));
        sb.append("&");
        sb.append(SecurityUtils.convertNull2Default(str3));
        sb.append("&");
        sb.append(SecurityUtils.convertNull2Default(str4));
        sb.append("&");
        sb.append(str);
        sb.append("&");
        sb.append(SecurityUtils.getMd5(str5));
        sb.append("&");
        sb.append(str6);
        sb.append("&");
        sb.append(str7);
        sb.append("&");
        sb.append(str8);
        sb.append("&");
        sb.append(SecurityUtils.convertNull2Default(str9));
        sb.append("&");
        sb.append(SecurityUtils.convertNull2Default(str10));
        sb.append("&");
        sb.append(SecurityUtils.convertNull2Default(str11));
        sb.append("&");
        sb.append(SecurityUtils.convertNull2Default(str12));
        sb.append("&");
        sb.append(SecurityUtils.convertNull2Default(str13));
        sb.append("&");
        if (StringUtils.isNotBlank(str14)) {
            sb.append(str14);
            sb.append("&");
        }
        sb.append(str15);
        return sb.toString();
    }

    @Override // mtopsdk.security.ISign
    public String getCommonHmacSha1Sign(String str, String str2) {
        String instanceId = getInstanceId();
        if (StringUtils.isBlank(str)) {
            TBSdkLog.m86610e(TAG, instanceId + " [getCommonHmacSha1Sign] baseStr is null.appKey=" + str2);
            return null;
        }
        if (str2 == null || !str2.equals(this.appKey)) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(instanceId);
            sb.append(" [getCommonHmacSha1Sign] request appKey mismatches global appKey.requestAppKey=");
            sb.append(str2);
            sb.append(",globalAppKey=");
            sb.append(this.appKey);
            TBSdkLog.m86610e(TAG, sb.toString());
            return null;
        }
        return HmacSha1Utils.hmacSha1Hex(str, this.appSecret);
    }
}
