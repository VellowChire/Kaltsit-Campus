package mtopsdk.security;

import androidx.annotation.NonNull;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;
import com.alibaba.wireless.security.open.middletier.IUnifiedSecurityComponent;
import com.alibaba.wireless.security.open.middletier.p036fc.IFCComponent;
import com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.global.MtopConfig;
import mtopsdk.security.ISign;
import mtopsdk.security.util.SecurityUtils;
import mtopsdk.security.util.SignConstants;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: loaded from: classes8.dex */
public class OpenSignImpl extends AbstractSignImpl {
    private static final String TAG = "mtopsdk.OpenSignImpl";
    private IUnifiedSecurityComponent mUnifiedSign;
    private SecurityGuardManager sgMgr = null;

    @Override // mtopsdk.security.AbstractSignImpl, mtopsdk.security.ISign
    public void init(@NonNull MtopConfig mtopConfig) {
        super.init(mtopConfig);
        String instanceId = getInstanceId();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.sgMgr = SecurityGuardManager.getInstance(this.mtopConfig.context);
            initMiddleTier(mtopConfig);
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86614i(TAG, instanceId + " [init]ISign init succeed.init time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        } catch (SecException e) {
            TBSdkLog.m86613e(TAG, instanceId + " [init]init securityguard error.errorCode=" + e.getErrorCode(), e);
        } catch (Throwable th) {
            TBSdkLog.m86613e(TAG, instanceId + " [init]init securityguard error.", th);
        }
    }

    private void initMiddleTier(MtopConfig mtopConfig) {
        boolean z;
        if (mtopConfig == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            HashMap<String, Object> map = new HashMap<>();
            map.put(SignConstants.MIDDLE_PARAM_AUTHCODE, getAuthCode());
            if (this.mUnifiedSign == null) {
                IUnifiedSecurityComponent iUnifiedSecurityComponent = (IUnifiedSecurityComponent) SecurityGuardManager.getInstance(mtopConfig.context).getInterface(IUnifiedSecurityComponent.class);
                this.mUnifiedSign = iUnifiedSecurityComponent;
                if (iUnifiedSecurityComponent != null) {
                    iUnifiedSecurityComponent.init(map);
                } else if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86610e(TAG, getInstanceId() + " [initMiddleTier]init sign failed");
                }
            }
        } catch (SecException e) {
            TBSdkLog.m86613e(TAG, getInstanceId() + " [initMiddleTier]init middleTier failed with errorCode " + e.getErrorCode() + ",appKeyIndex=" + mtopConfig.appKeyIndex + ",authCode=" + mtopConfig.authCode, e);
        } catch (Exception e2) {
            TBSdkLog.m86613e(TAG, getInstanceId() + " [initMiddleTier]init middleTier failed with unknown exception, appKeyIndex=" + mtopConfig.appKeyIndex + ",authCode=" + mtopConfig.authCode, e2);
        }
        try {
            HashMap map2 = new HashMap();
            try {
                Class.forName("com.ali.auth.third.core.MemberSDK");
                z = true;
            } catch (Throwable unused) {
                z = false;
            }
            map2.put("key_login_module", Boolean.valueOf(z ? z : true));
            IFCComponent iFCComponent = (IFCComponent) SecurityGuardManager.getInstance(mtopConfig.context).getInterface(IFCComponent.class);
            if (iFCComponent != null) {
                iFCComponent.setUp(mtopConfig.context, map2);
                mtopConfig.mtopGlobalHeaders.put(SignConstants.BX_VERSION, iFCComponent.getFCPluginVersion());
            }
        } catch (SecException e3) {
            TBSdkLog.m86613e(TAG, getInstanceId() + " [initMiddleTier]init ifcComponent failed with errorCode " + e3.getErrorCode() + ",appKeyIndex=" + mtopConfig.appKeyIndex + ",authCode=" + mtopConfig.authCode, e3);
        } catch (Exception e4) {
            TBSdkLog.m86613e(TAG, getInstanceId() + " [initMiddleTier]init ifcComponent failed with unknown exception, appKeyIndex=" + mtopConfig.appKeyIndex + ",authCode=" + mtopConfig.authCode, e4);
        }
        TBSdkLog.m86611e(TAG, "[initMiddleTier] execute initMiddleTier cost time ", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // mtopsdk.security.ISign
    public String getAppKey(ISign.SignCtx signCtx) {
        String appKeyByIndex = null;
        if (signCtx == null) {
            return null;
        }
        String instanceId = getInstanceId();
        try {
            appKeyByIndex = this.sgMgr.getStaticDataStoreComp().getAppKeyByIndex(signCtx.index, signCtx.authCode);
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86614i(TAG, instanceId + " [getAppKey]ISign getAppKey.index=" + signCtx.index + ",authCode=" + signCtx.authCode + ",appKey=" + appKeyByIndex);
            }
        } catch (SecException e) {
            TBSdkLog.m86613e(TAG, instanceId + " [getAppKey]ISign getAppKey error.errorCode=" + e.getErrorCode() + ",index=" + signCtx.index + ",authCode=" + signCtx.authCode, e);
        } catch (Exception e2) {
            TBSdkLog.m86613e(TAG, instanceId + " [getAppKey]ISign getAppKey error.index=" + signCtx.index + ",authCode=" + signCtx.authCode, e2);
        }
        return appKeyByIndex;
    }

    @Override // mtopsdk.security.ISign
    public String getMtopApiSign(HashMap<String, String> map, String str, String str2) {
        String instanceId = getInstanceId();
        if (map == null) {
            TBSdkLog.m86610e(TAG, instanceId + " [getMtopApiSign] params is null.appkey=" + str);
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
            Map<String, String> mapConvertOpenBaseStrMap = convertOpenBaseStrMap(map, str);
            mapConvertOpenBaseStrMap.put("ATLAS", "a");
            securityGuardParamContext.paramMap = mapConvertOpenBaseStrMap;
            return this.sgMgr.getSecureSignatureComp().signRequest(securityGuardParamContext, getAuthCode());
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

    private Map<String, String> convertOpenBaseStrMap(Map<String, String> map, String str) {
        if (map == null || map.size() < 1) {
            return null;
        }
        String str2 = map.get("api");
        String str3 = map.get("v");
        String str4 = map.get("data");
        String str5 = map.get(XStateConstants.KEY_ACCESS_TOKEN);
        String str6 = map.get("t");
        String str7 = map.get("utdid");
        String str8 = map.get(XStateConstants.KEY_PV);
        String str9 = map.get("x-features");
        String str10 = map.get("ttid");
        String str11 = map.get("sid");
        String str12 = map.get("wua");
        String str13 = map.get(XStateConstants.KEY_OPEN_BIZ);
        String str14 = map.get(XStateConstants.KEY_MINI_APPKEY);
        String str15 = map.get(XStateConstants.KEY_REQ_APPKEY);
        String str16 = map.get(XStateConstants.KEY_OPEN_BIZ_DATA);
        StringBuilder sb = new StringBuilder(64);
        sb.append(str2);
        sb.append("&");
        sb.append(str3);
        sb.append("&");
        sb.append(SecurityUtils.getMd5(str4));
        sb.append("&");
        sb.append(str);
        sb.append("&");
        sb.append(SecurityUtils.convertNull2Default(str5));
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
        sb.append(SecurityUtils.convertNull2Default(str11));
        sb.append("&");
        sb.append(SecurityUtils.convertNull2Default(str12));
        sb.append("&");
        sb.append(SecurityUtils.convertNull2Default(str13));
        sb.append("&");
        sb.append(SecurityUtils.convertNull2Default(str14));
        sb.append("&");
        sb.append(SecurityUtils.convertNull2Default(str15));
        sb.append("&");
        sb.append(SecurityUtils.convertNull2Default(str16));
        HashMap map2 = new HashMap(2);
        map2.put("INPUT", sb.toString());
        return map2;
    }

    @Override // mtopsdk.security.ISign
    public String getCommonHmacSha1Sign(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        String instanceId = getInstanceId();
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
            return ((ISecurityBodyComponent) this.sgMgr.getInterface(ISecurityBodyComponent.class)).getSecurityBodyDataEx(str, str2, str3, null, i, getEnv());
        } catch (Throwable th) {
            TBSdkLog.m86613e(TAG, getInstanceId() + "[getSecBodyDataEx] ISecurityBodyComponent getSecurityBodyDataEx  error,flag=" + i, th);
            return null;
        }
    }

    @Override // mtopsdk.security.AbstractSignImpl, mtopsdk.security.ISign
    public HashMap<String, String> getUnifiedSign(HashMap<String, String> map, HashMap<String, String> map2, String str, String str2, boolean z, String str3) {
        String instanceId = getInstanceId();
        if (str == null) {
            map.put(XStateConstants.KEY_SG_ERROR_CODE, "AppKey is null");
            TBSdkLog.m86610e(TAG, instanceId + " [getUnifiedSign] AppKey is null.");
            return null;
        }
        if (map == null) {
            TBSdkLog.m86610e(TAG, instanceId + " [getUnifiedSign] params is null.appKey=" + str);
            return null;
        }
        if (this.mUnifiedSign == null) {
            map.put(XStateConstants.KEY_SG_ERROR_CODE, "unified is null");
            TBSdkLog.m86610e(TAG, instanceId + " [getUnifiedSign]sg unified sign is null, please call ISign init()");
            return null;
        }
        try {
            HashMap<String, Object> map3 = new HashMap<>();
            String str4 = convertOpenBaseStrMap(map, str).get("INPUT");
            if (StringUtils.isBlank(str4)) {
                TBSdkLog.m86611e(TAG, getInstanceId() + " [getUnifiedSign]get sign failed with sign data empty ", "appKeyIndex=" + this.mtopConfig.appKeyIndex + ",authCode=" + this.mtopConfig.authCode);
                return null;
            }
            map3.put("appkey", str);
            map3.put("data", str4);
            map3.put(SignConstants.MIDDLE_PARAM_USE_WUA, Boolean.valueOf(z));
            map3.put(SignConstants.MIDDLE_PARAM_ENV, Integer.valueOf(getMiddleTierEnv()));
            map3.put(SignConstants.MIDDLE_PARAM_AUTHCODE, str2);
            map3.put(SignConstants.MIDDLE_PARAM_EXT_PARAM, map2);
            map3.put(SignConstants.MIDDLE_PARAM_REQUEST_ID, str3);
            map3.put("api", map.get("api"));
            HashMap<String, String> securityFactors = this.mUnifiedSign.getSecurityFactors(map3);
            if (securityFactors != null && !securityFactors.isEmpty()) {
                return securityFactors;
            }
            TBSdkLog.m86611e(TAG, getInstanceId() + " [getUnifiedSign]get sign failed with no output ", "appKeyIndex=" + this.mtopConfig.appKeyIndex + ",authCode=" + this.mtopConfig.authCode);
            return null;
        } catch (SecException e) {
            TBSdkLog.m86613e(TAG, getInstanceId() + " [getUnifiedSign]get sign failed and SecException errorCode " + e.getErrorCode() + ",appKeyIndex=" + this.mtopConfig.appKeyIndex + ",authCode=" + this.mtopConfig.authCode, e);
            return null;
        } catch (Throwable th) {
            TBSdkLog.m86613e(TAG, getInstanceId() + " [getUnifiedSign]get sign failed exception ,appKeyIndex=" + this.mtopConfig.appKeyIndex + ",authCode=" + this.mtopConfig.authCode, th);
            return null;
        }
    }

    private int getMiddleTierEnv() {
        if (getEnv() == EnvModeEnum.PREPARE.getEnvMode()) {
            return 1;
        }
        return (getEnv() == EnvModeEnum.TEST.getEnvMode() || getEnv() == EnvModeEnum.TEST_SANDBOX.getEnvMode()) ? 2 : 0;
    }
}
