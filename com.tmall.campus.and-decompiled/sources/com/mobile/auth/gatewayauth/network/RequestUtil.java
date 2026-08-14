package com.mobile.auth.gatewayauth.network;

import android.content.Context;
import android.net.Network;
import android.text.TextUtils;
import com.ali.user.open.core.util.ParamsConstants;
import com.baidu.mobads.sdk.internal.C5750cb;
import com.mobile.auth.BuildConfig;
import com.mobile.auth.OO000o0;
import com.mobile.auth.OO00O0;
import com.mobile.auth.OO00O0o;
import com.mobile.auth.gatewayauth.Constant;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.annotations.SafeProtector;
import com.mobile.auth.gatewayauth.model.ConfigRule;
import com.mobile.auth.gatewayauth.model.DowngradeConfig;
import com.mobile.auth.gatewayauth.model.DowngradeInfoList;
import com.mobile.auth.gatewayauth.model.LimitConfig;
import com.mobile.auth.gatewayauth.model.RStruct;
import com.mobile.auth.gatewayauth.model.TopErrorResponse;
import com.mobile.auth.gatewayauth.model.UploadLog;
import com.mobile.auth.gatewayauth.model.pns_vendor_query.PscInfoUploadResponse;
import com.mobile.auth.gatewayauth.model.pns_vendor_query.UploadRB;
import com.mobile.auth.gatewayauth.model.popsdkconfig.ConfigData;
import com.mobile.auth.gatewayauth.model.popsdkconfig.DownGradleConfig;
import com.mobile.auth.gatewayauth.model.popsdkconfig.SDKConfigData;
import com.mobile.auth.gatewayauth.model.popsdkconfig.SDKConfigRespone;
import com.mobile.auth.gatewayauth.model.popsdkconfig.UploadData;
import com.mobile.auth.gatewayauth.model.psc_sdk_config.ConfigRB;
import com.mobile.auth.gatewayauth.model.psc_sdk_config.PscQueryConfigResponse;
import com.mobile.auth.gatewayauth.model.psc_sdk_config.Result;
import com.mobile.auth.gatewayauth.utils.AESUtils;
import com.mobile.auth.gatewayauth.utils.EncryptUtils;
import com.mobile.auth.gatewayauth.utils.O0000Oo;
import com.mobile.auth.gatewayauth.utils.security.PackageUtils;
import com.nirvana.tools.core.CryptUtil;
import com.nirvana.tools.jsoner.JSONUtils;
import com.nirvana.tools.jsoner.JsonType;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_framework.common.MUSConfig;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class RequestUtil {
    public static final String PUBLIC_SECKEY = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCLShWjAtxJv3g2VPIYOOAv4rnVDdLkdseKm7+KOkCBLV9SKY5oqksFaXcLZ+nRnjnczhze5eGKhevwliUyag6x96GyXI2WagKIoB7Uwl2byl0xB5bNvYzf+x/DKHTSoGJshU6shXWXcjGFq+mUiPhM3WGZoqdY+vvqOWD+tga8XQIDAQAB";

    @SafeProtector
    private static String assembleCustomizeToken(Context context, String str, String str2) {
        try {
            try {
                String packageName = PackageUtils.getPackageName(context);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(ParamsConstants.Key.PARAM_SCENE_CODE, str);
                jSONObject.put("packageName", packageName);
                jSONObject.put("packageSign", PackageUtils.getSign(context));
                jSONObject.put(Constants.KEY_OS_TYPE, MUSConfig.ANDROID);
                String strGenerateAesKey = EncryptUtils.generateAesKey();
                RStruct rStruct = new RStruct();
                rStruct.setC(AESUtils.encryptString2Base64(jSONObject.toString(), strGenerateAesKey, "0000000000000000"));
                rStruct.setK(EncryptUtils.encrpytAESKey(PUBLIC_SECKEY, strGenerateAesKey));
                rStruct.setRid(str2);
                return CryptUtil.Base64.encode(JSONUtils.toJson(rStruct, null).toString().getBytes());
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    @SafeProtector
    private static String assembleToken(Context context, String str, String str2, String str3) {
        try {
            try {
                String packageName = PackageUtils.getPackageName(context);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(ParamsConstants.Key.PARAM_SCENE_CODE, str);
                jSONObject.put("packageName", packageName);
                jSONObject.put("sign", PackageUtils.getSign(context));
                jSONObject.put(Constants.KEY_OS_TYPE, MUSConfig.ANDROID);
                jSONObject.put("clientSdkVersion", BuildConfig.VERSION_NAME);
                String strGenerateAesKey = EncryptUtils.generateAesKey();
                RStruct rStruct = new RStruct();
                rStruct.setC(AESUtils.encryptString2Base64(jSONObject.toString(), strGenerateAesKey, "0000000000000000"));
                rStruct.setK(EncryptUtils.encrpytAESKey(PUBLIC_SECKEY, strGenerateAesKey));
                rStruct.setRid(str2);
                return CryptUtil.Base64.encode(JSONUtils.toJson(rStruct, null).toString().getBytes());
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String getCmOpeatorInfo(String str, String str2) {
        try {
            CmOperatorInfoRequest cmOperatorInfoRequest = new CmOperatorInfoRequest();
            cmOperatorInfoRequest.setAppId(str);
            cmOperatorInfoRequest.setToken(str2);
            cmOperatorInfoRequest.setCt(String.valueOf(System.currentTimeMillis() / 1000));
            try {
                String strO000000o = OO000o0.O000000o(Constant.CMCC_NT_GETINFO, cmOperatorInfoRequest.buildPopRequestParamas(), 1000, 1000);
                O0000Oo.O000000o("getCmOpeatorInfo:" + strO000000o);
                return strO000000o;
            } catch (IOException e) {
                e.printStackTrace();
                return "";
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String getCmOpeatorMsg(Context context, String str, Network network) {
        try {
            CmOperatorRequest cmOperatorRequest = new CmOperatorRequest();
            cmOperatorRequest.setAppId(str);
            cmOperatorRequest.setCt(String.valueOf(System.currentTimeMillis() / 1000));
            try {
                String strO000000o = OO000o0.O000000o(context, Constant.CMCC_NT_PRETOKEN, cmOperatorRequest.buildPopRequestParamas(), 1000, 1000, network);
                O0000Oo.O000000o("getCmOpeatorMsg:" + strO000000o);
                return strO000000o;
            } catch (IOException e) {
                e.printStackTrace();
                return "";
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    private static LimitConfig getConfig(ConfigData configData) {
        try {
            LimitConfig limitConfig = new LimitConfig();
            if (configData == null) {
                return null;
            }
            limitConfig.setIs_limited(configData.getIsLimited());
            limitConfig.setLimit_count(configData.getLimitCount());
            limitConfig.setLimit_time_hour(configData.getLimitTimeHour());
            limitConfig.setMsg(configData.getMsg());
            return limitConfig;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static OO00O0o getPrivateKey(Context context, String str, String str2) {
        try {
            PrivacteKeyRequest privacteKeyRequest = new PrivacteKeyRequest();
            privacteKeyRequest.setSign(false);
            privacteKeyRequest.setAction("GetStsToken");
            privacteKeyRequest.setBaseUrl("https://dypnsapi-dualstack.aliyuncs.com/?");
            privacteKeyRequest.setRequestMethod("POST");
            privacteKeyRequest.setTerminalInfo(assembleCustomizeToken(context, str, str2));
            OO00O0o oO00O0oO00000Oo = OO00O0.O000000o().O000000o(privacteKeyRequest).O00000Oo();
            RequestState.getInstance().setUseRequest(false);
            O0000Oo.O000000o("getPrivateKey result:" + oO00O0oO00000Oo.O000000o());
            return oO00O0oO00000Oo;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String getSDKConfigByPop(String str, String str2) {
        JSONObject jSONObject;
        try {
            O0000Oo.O000000o("getSDKConfig:" + str2);
            SDKConfigRequest sDKConfigRequest = new SDKConfigRequest();
            sDKConfigRequest.setTerminalInfo(str2);
            sDKConfigRequest.setSign(true);
            sDKConfigRequest.setAction("QuerySdkConfig");
            sDKConfigRequest.setBaseUrl("https://dypnsapi-dualstack.aliyuncs.com/?");
            sDKConfigRequest.setAccessKeySecret(str);
            sDKConfigRequest.setSecurityToken(RequestState.getInstance().getKeyRespone().getStsToken());
            sDKConfigRequest.setAccessKeyId(RequestState.getInstance().getKeyRespone().getAk());
            sDKConfigRequest.setRequestMethod("POST");
            OO00O0o oO00O0oO00000Oo = OO00O0.O000000o().O000000o(sDKConfigRequest).O00000Oo();
            ConfigRB configRB = new ConfigRB();
            if (!oO00O0oO00000Oo.O00000Oo() || TextUtils.isEmpty(oO00O0oO00000Oo.O000000o())) {
                TopErrorResponse topErrorResponse = new TopErrorResponse();
                topErrorResponse.setCode(-1);
                topErrorResponse.setMsg("result is ermpty");
                configRB.setErrorResponse(topErrorResponse);
            } else {
                try {
                    jSONObject = new JSONObject(oO00O0oO00000Oo.O000000o());
                } catch (JSONException e) {
                    e.printStackTrace();
                    jSONObject = null;
                }
                SDKConfigRespone sDKConfigRespone = (SDKConfigRespone) JSONUtils.fromJson(jSONObject, (JsonType) new JsonType<SDKConfigRespone>() { // from class: com.mobile.auth.gatewayauth.network.RequestUtil.1
                }, (List<Field>) null);
                if (C5750cb.f21390k.equals(sDKConfigRespone.getCode())) {
                    ArrayList arrayList = new ArrayList();
                    SDKConfigData data = sDKConfigRespone.getData();
                    if (data.getDownGradeInfoList() != null && data.getDownGradeInfoList().size() > 0) {
                        for (int i = 0; i < data.getDownGradeInfoList().size(); i++) {
                            DownGradleConfig downGradleConfig = data.getDownGradeInfoList().get(i);
                            DowngradeConfig downgradeConfig = new DowngradeConfig();
                            downgradeConfig.setDowngrade(downGradleConfig.isDownGrade());
                            downgradeConfig.setDowngrade_name(downGradleConfig.getDownGradeName());
                            arrayList.add(downgradeConfig);
                        }
                    }
                    ConfigRule configRule = new ConfigRule();
                    if (arrayList.size() > 0) {
                        DowngradeInfoList downgradeInfoList = new DowngradeInfoList();
                        downgradeInfoList.setDowngradeInfo(arrayList);
                        configRule.setDowngradeInfoList(downgradeInfoList);
                    }
                    configRule.setIs_auth_demoted(data.getIsAuthDemoted());
                    configRule.setIs_crash_demoted(data.getIsCrashDemoted());
                    configRule.setIs_demoted(data.getIsDemoted());
                    configRule.setIs_login_demoted(data.getIsLoginDemoted());
                    configRule.setIs_sls_demoted(data.getIsSLSDemoted());
                    UploadLog uploadLog = new UploadLog();
                    uploadLog.setEnd_time(data.getUploadLog().getEndTime());
                    uploadLog.setLevel(data.getUploadLog().getLevel());
                    uploadLog.setStart_time(data.getUploadLog().getStartTime());
                    configRule.setUpload_log(uploadLog);
                    configRule.setAuth_token(getConfig(data.getAuthToken()));
                    configRule.setGet_config(getConfig(data.getGetConfig()));
                    configRule.setGet_vendor_list(getConfig(data.getGetVendorList()));
                    configRule.setLogin_page(getConfig(data.getLoginPage()));
                    configRule.setLogin_phone(getConfig(data.getLoginPhone()));
                    configRule.setLogin_token(getConfig(data.getLoginToken()));
                    configRule.setSls(getConfig(data.getSls()));
                    Result result = new Result();
                    result.setModel(configRule);
                    result.setCode(sDKConfigRespone.getCode());
                    result.setMsg(sDKConfigRespone.getMessage());
                    PscQueryConfigResponse pscQueryConfigResponse = new PscQueryConfigResponse();
                    pscQueryConfigResponse.setRequest_id(sDKConfigRespone.getRequestId());
                    pscQueryConfigResponse.setResult(result);
                    configRB.setResponse(pscQueryConfigResponse);
                } else {
                    TopErrorResponse topErrorResponse2 = new TopErrorResponse();
                    topErrorResponse2.setCode(-1);
                    topErrorResponse2.setMsg(sDKConfigRespone.getMessage());
                    topErrorResponse2.setRequestId(sDKConfigRespone.getRequestId());
                    configRB.setErrorResponse(topErrorResponse2);
                }
            }
            JSONObject jsonControlPop = configRB.toJsonControlPop();
            if (configRB.getErrorResponse() == null) {
                jsonControlPop.remove("error_response");
            }
            if (configRB.getResponse() == null) {
                jsonControlPop.remove("response");
            }
            return jsonControlPop.toString();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static DispatchInfoRespone queryDispatchInfo(Context context, String str, String str2, String str3, int i) {
        JSONObject jSONObject;
        try {
            O0000Oo.O000000o("dispatchinfo param:" + str + "  https://dypnsapi-dualstack.aliyuncs.com/?");
            DispatchInfoRequest dispatchInfoRequest = new DispatchInfoRequest();
            dispatchInfoRequest.setAction("QueryPnsDispatchInfo");
            dispatchInfoRequest.setSceneCode(str);
            dispatchInfoRequest.setAbility(str3);
            dispatchInfoRequest.setSdkVersion("V9");
            dispatchInfoRequest.setSign(false);
            dispatchInfoRequest.setBaseUrl("https://dypnsapi-dualstack.aliyuncs.com/?");
            dispatchInfoRequest.setTerminalInfo(assembleToken(context, str, str2, str3));
            dispatchInfoRequest.setRequestMethod("POST");
            OO00O0o oO00O0oO00000Oo = OO00O0.O000000o().O000000o(i).O000000o(dispatchInfoRequest).O00000Oo();
            if (!oO00O0oO00000Oo.O00000Oo() || TextUtils.isEmpty(oO00O0oO00000Oo.O000000o())) {
                return null;
            }
            try {
                jSONObject = new JSONObject(oO00O0oO00000Oo.O000000o());
            } catch (JSONException e) {
                e.printStackTrace();
                jSONObject = null;
            }
            DispatchInfoRespone dispatchInfoRespone = (DispatchInfoRespone) JSONUtils.fromJson(jSONObject, (JsonType) new JsonType<DispatchInfoRespone>() { // from class: com.mobile.auth.gatewayauth.network.RequestUtil.3
            }, (List<Field>) null);
            if (dispatchInfoRespone != null && dispatchInfoRespone.isSuccess() && !TextUtils.isEmpty(dispatchInfoRespone.getData())) {
                try {
                    String strDecryptBy3DesAndBase64 = CryptUtil.decryptBy3DesAndBase64(dispatchInfoRespone.getData(), PackageUtils.getPackageName(context) + PackageUtils.getSign(context));
                    O0000Oo.O000000o("dispatchinfo  result:" + strDecryptBy3DesAndBase64);
                    List<DispatchInfoItem> jsonArray2JsonerList = JSONUtils.parseJsonArray2JsonerList(strDecryptBy3DesAndBase64, new JsonType<DispatchInfoItem>() { // from class: com.mobile.auth.gatewayauth.network.RequestUtil.4
                    });
                    if (jsonArray2JsonerList != null && jsonArray2JsonerList.size() > 0) {
                        dispatchInfoRespone.setItems(jsonArray2JsonerList);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            return dispatchInfoRespone;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String uploadUserTrackInfoByPop(String str, String str2) throws IOException {
        JSONObject jSONObject;
        try {
            O0000Oo.O000000o("uploadUserTrackInfoByPop:" + str2);
            UploadRequest uploadRequest = new UploadRequest();
            uploadRequest.setUploadInfo(str2);
            uploadRequest.setSign(true);
            uploadRequest.setAction("UploadMonitorInfo");
            uploadRequest.setBaseUrl("https://dypnsapi-dualstack.aliyuncs.com/?");
            uploadRequest.setAccessKeySecret(str);
            uploadRequest.setSecurityToken(RequestState.getInstance().getKeyRespone().getStsToken());
            uploadRequest.setAccessKeyId(RequestState.getInstance().getKeyRespone().getAk());
            uploadRequest.setRequestMethod("POST");
            OO00O0o oO00O0oO00000Oo = OO00O0.O000000o().O000000o(uploadRequest).O00000Oo();
            UploadRB uploadRB = new UploadRB();
            if (oO00O0oO00000Oo.O00000Oo() && !TextUtils.isEmpty(oO00O0oO00000Oo.O000000o())) {
                try {
                    jSONObject = new JSONObject(oO00O0oO00000Oo.O000000o());
                } catch (JSONException e) {
                    e.printStackTrace();
                    jSONObject = null;
                }
                UploadData uploadData = (UploadData) JSONUtils.fromJson(jSONObject, (JsonType) new JsonType<UploadData>() { // from class: com.mobile.auth.gatewayauth.network.RequestUtil.2
                }, (List<Field>) null);
                O0000Oo.O000000o("uploadUserTrackInfoByPop respone:" + uploadData.getCode() + "  " + uploadData.getMessage());
                if (C5750cb.f21390k.equals(uploadData.getCode())) {
                    PscInfoUploadResponse pscInfoUploadResponse = new PscInfoUploadResponse();
                    com.mobile.auth.gatewayauth.model.pns_vendor_query.Result result = new com.mobile.auth.gatewayauth.model.pns_vendor_query.Result();
                    result.setCode(uploadData.getCode());
                    result.setMessage(uploadData.getMessage());
                    pscInfoUploadResponse.setRequest_id(uploadData.getRequestId());
                    pscInfoUploadResponse.setResult(result);
                    uploadRB.setAlibaba_aliqin_psc_info_upload_response(pscInfoUploadResponse);
                }
            }
            O0000Oo.O000000o("uploadUserTrackInfoByPop result:" + uploadRB.toJson().toString());
            return uploadRB.toJson().toString();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }
}
