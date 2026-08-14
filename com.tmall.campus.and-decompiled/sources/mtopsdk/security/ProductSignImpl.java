package mtopsdk.security;

import androidx.annotation.NonNull;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;
import com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent;
import com.alibaba.wireless.security.open.umid.IUMIDComponent;
import com.alibaba.wireless.security.open.umid.IUMIDInitListenerEx;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.global.MtopConfig;
import mtopsdk.security.ISign;
import mtopsdk.security.util.SecurityUtils;
import mtopsdk.xstate.XState;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: loaded from: classes8.dex */
public class ProductSignImpl extends AbstractSignImpl {
    private static final String TAG = "mtopsdk.ProductSignImpl";
    private SecurityGuardManager sgMgr = null;

    @Override // mtopsdk.security.AbstractSignImpl, mtopsdk.security.ISign
    public void init(@NonNull MtopConfig mtopConfig) {
        super.init(mtopConfig);
        String instanceId = getInstanceId();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(this.mtopConfig.context);
            this.sgMgr = securityGuardManager;
            String appKeyByIndex = securityGuardManager.getStaticDataStoreComp().getAppKeyByIndex(mtopConfig.appKeyIndex, getAuthCode());
            TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.InfoEnable;
            if (TBSdkLog.isLogEnable(logEnable)) {
                TBSdkLog.m86614i(TAG, instanceId + " [init]ISign get appKey=" + appKeyByIndex + ",authCode=" + getAuthCode());
            }
            initUmidToken(appKeyByIndex, getAuthCode());
            if (TBSdkLog.isLogEnable(logEnable)) {
                TBSdkLog.m86614i(TAG, instanceId + " [init]ISign init SecurityGuard succeed.init time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        } catch (SecException e) {
            TBSdkLog.m86613e(TAG, instanceId + " [init]ISign init SecurityGuard error.errorCode=" + e.getErrorCode(), e);
        } catch (Throwable th) {
            TBSdkLog.m86613e(TAG, instanceId + " [init]ISign init SecurityGuard error.", th);
        }
    }

    private void initUmidToken(String str, String str2) {
        final String instanceId = getInstanceId();
        try {
            IUMIDComponent uMIDComp = this.sgMgr.getUMIDComp();
            if (uMIDComp != null) {
                uMIDComp.initUMID(str, getEnv(), str2, new IUMIDInitListenerEx() { // from class: mtopsdk.security.ProductSignImpl.1
                    @Override // com.alibaba.wireless.security.open.umid.IUMIDInitListenerEx
                    public void onUMIDInitFinishedEx(String str3, int i) {
                        if (i == 200) {
                            XState.setValue(instanceId, XStateConstants.KEY_UMID_TOKEN, str3);
                            TBSdkLog.m86614i(ProductSignImpl.TAG, instanceId + " [initUmidToken]IUMIDComponent initUMID succeed,UMID token=" + str3);
                            return;
                        }
                        TBSdkLog.m86617w(ProductSignImpl.TAG, instanceId + " [initUmidToken]IUMIDComponent initUMID error,resultCode :" + i);
                    }
                });
            }
        } catch (Exception e) {
            TBSdkLog.m86620w(TAG, instanceId + " [initUmidToken]IUMIDComponent initUMID error", e);
        }
    }

    @Override // mtopsdk.security.ISign
    public String getAppKey(ISign.SignCtx signCtx) {
        if (signCtx == null) {
            return null;
        }
        try {
            return this.sgMgr.getStaticDataStoreComp().getAppKeyByIndex(signCtx.index, signCtx.authCode);
        } catch (SecException e) {
            TBSdkLog.m86613e(TAG, getInstanceId() + " [appKey]getAppKeyByIndex error.errorCode=" + e.getErrorCode() + ",index=" + signCtx.index + ",authCode=" + signCtx.authCode, e);
            return null;
        } catch (Exception e2) {
            TBSdkLog.m86613e(TAG, getInstanceId() + " [appKey]getAppKeyByIndex error.index=" + signCtx.index + ",authCode=" + signCtx.authCode, e2);
            return null;
        }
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
        if (this.sgMgr == null) {
            map.put(XStateConstants.KEY_SG_ERROR_CODE, "SGManager is null");
            TBSdkLog.m86610e(TAG, instanceId + " [getMtopApiSign]SecurityGuardManager is null,please call ISign init()");
            return null;
        }
        try {
            SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
            securityGuardParamContext.appKey = str;
            securityGuardParamContext.requestType = 7;
            Map<String, String> mapConvertProductBaseStrMap = convertProductBaseStrMap(map, str);
            mapConvertProductBaseStrMap.put("ATLAS", "c");
            securityGuardParamContext.paramMap = mapConvertProductBaseStrMap;
            return this.sgMgr.getSecureSignatureComp().signRequest(securityGuardParamContext, str2);
        } catch (SecException e) {
            int errorCode = e.getErrorCode();
            map.put(XStateConstants.KEY_SG_ERROR_CODE, String.valueOf(errorCode));
            TBSdkLog.m86613e(TAG, instanceId + " [getMtopApiSign] ISecureSignatureComponent signRequest error,errorCode=" + errorCode, e);
            return null;
        } catch (Throwable th) {
            TBSdkLog.m86613e(TAG, instanceId + " [getMtopApiSign] ISecureSignatureComponent signRequest error", th);
            return null;
        }
    }

    private Map<String, String> convertProductBaseStrMap(Map<String, String> map, String str) {
        if (map == null || map.size() < 1) {
            return null;
        }
        String str2 = map.get("data");
        String str3 = map.get(XStateConstants.KEY_REQBIZ_EXT);
        String str4 = map.get("x-features");
        String str5 = map.get("lat");
        String str6 = map.get("api");
        String str7 = map.get("lng");
        String str8 = map.get("sid");
        String str9 = map.get("uid");
        String str10 = map.get("ttid");
        String str11 = map.get("v");
        String str12 = map.get("t");
        String str13 = map.get("utdid");
        String str14 = map.get(XStateConstants.KEY_PV);
        StringBuilder sb = new StringBuilder(128);
        sb.append(SecurityUtils.getMd5(str2));
        sb.append("&");
        sb.append(SecurityUtils.convertNull2Default(str3));
        sb.append("&");
        sb.append(str4);
        sb.append("&");
        sb.append(SecurityUtils.convertNull2Default(str5));
        sb.append("&");
        sb.append(str);
        sb.append("&");
        sb.append(str6);
        sb.append("&");
        sb.append(SecurityUtils.convertNull2Default(str7));
        sb.append("&");
        sb.append(SecurityUtils.convertNull2Default(str8));
        sb.append("&");
        sb.append(SecurityUtils.convertNull2Default(str9));
        sb.append("&");
        sb.append(SecurityUtils.convertNull2Default(str10));
        sb.append("&");
        sb.append(str11);
        sb.append("&");
        sb.append(str12);
        sb.append("&");
        sb.append(SecurityUtils.convertNull2Default(str13));
        sb.append("&");
        sb.append(SecurityUtils.convertNull2Default(str14));
        HashMap map2 = new HashMap(2);
        map2.put("INPUT", sb.toString());
        return map2;
    }

    @Override // mtopsdk.security.ISign
    public String getCommonHmacSha1Sign(String str, String str2) {
        String instanceId = getInstanceId();
        if (str == null || str2 == null) {
            TBSdkLog.m86610e(TAG, instanceId + " [getCommonHmacSha1Sign] appKey or baseStr is null.appKey=" + str2);
            return null;
        }
        if (this.sgMgr == null) {
            TBSdkLog.m86610e(TAG, instanceId + " [getCommonHmacSha1Sign]SecurityGuardManager is null,please call ISign init()");
            return null;
        }
        try {
            HashMap map = new HashMap(1);
            map.put("INPUT", str);
            SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
            securityGuardParamContext.appKey = str2;
            securityGuardParamContext.requestType = 3;
            securityGuardParamContext.paramMap = map;
            return this.sgMgr.getSecureSignatureComp().signRequest(securityGuardParamContext, getAuthCode());
        } catch (Throwable th) {
            TBSdkLog.m86613e(TAG, instanceId + " [getCommonHmacSha1Sign] ISecureSignatureComponent signRequest error", th);
            return null;
        }
    }

    @Override // mtopsdk.security.AbstractSignImpl, mtopsdk.security.ISign
    public String getSecBodyDataEx(String str, String str2, String str3, HashMap<String, String> map, int i) {
        if (StringUtils.isBlank(str2) || StringUtils.isBlank(str)) {
            return null;
        }
        try {
            return ((ISecurityBodyComponent) this.sgMgr.getInterface(ISecurityBodyComponent.class)).getSecurityBodyDataEx(str, str2, str3, map, i, getEnv());
        } catch (Throwable th) {
            TBSdkLog.m86613e(TAG, getInstanceId() + " [getSecBodyDataEx] ISecurityBodyComponent getSecurityBodyDataEx  error,flag=" + i, th);
            return null;
        }
    }
}
