package mtopsdk.framework.filter.after;

import androidx.annotation.NonNull;
import java.util.HashMap;
import mtopsdk.common.util.MtopUtils;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.framework.domain.FilterResult;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.framework.filter.IAfterFilter;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.stat.IMtopMonitor;
import mtopsdk.mtop.stat.MtopMonitor;
import mtopsdk.mtop.util.ErrorConstant;

/* JADX INFO: loaded from: classes8.dex */
public class ErrorCodeMappingAfterFilter implements IAfterFilter {
    private static final String TAG = "mtopsdk.ErrorCodeMappingAfterFilter";

    @Override // mtopsdk.framework.filter.IMtopFilter
    @NonNull
    public String getName() {
        return TAG;
    }

    @Override // mtopsdk.framework.filter.IAfterFilter
    public String doAfter(MtopContext mtopContext) throws Throwable {
        String str;
        String str2;
        String str3;
        String str4 = IMtopMonitor.MtopMonitorType.TYPE_ERROR_REQUEST;
        String str5 = mtopContext.seqNo;
        if (!SwitchConfig.getInstance().isGlobalErrorCodeMappingOpen()) {
            TBSdkLog.m86615i(TAG, str5, "GlobalErrorCodeMappingOpen=false,Don't do ErrorCode Mapping.");
            return FilterResult.CONTINUE;
        }
        MtopResponse mtopResponse = mtopContext.mtopResponse;
        if (mtopResponse.isApiSuccess()) {
            return FilterResult.CONTINUE;
        }
        try {
            if (mtopResponse.isNoNetwork()) {
                mtopContext.stats.isNoNetwork = true;
            }
            if (mtopResponse.isNetworkError()) {
                mtopResponse.mappingCodeSuffix = ErrorConstant.getMappingCodeByErrorCode(mtopResponse.getRetCode());
                mtopResponse.mappingCode = ErrorConstant.appendMappingCode(mtopResponse.getResponseCode(), mtopResponse.mappingCodeSuffix);
                String str6 = SwitchConfig.errorMappingMsgMap.get(ErrorConstant.ErrorMappingType.NETWORK_ERROR_MAPPING);
                if (str6 == null) {
                    str6 = ErrorConstant.MappingMsg.NETWORK_MAPPING_MSG;
                }
                mtopResponse.setRetMsg(str6);
                mtopContext.stats.retType = 1;
                TBSdkLog.m86611e(TAG, str5, mtopResponse.getResponseLog());
                TBSdkLog.m86611e(TAG, str5, mtopContext.mtopRequest.getRequestLog() + mtopContext.getNetRequestHeadersLog());
                if (MtopMonitor.getInstance() != null) {
                    HashMap<String, String> map = new HashMap<>();
                    map.put(IMtopMonitor.DATA_REQUEST, mtopContext.mtopRequest.getRequestLog());
                    map.put(IMtopMonitor.DATA_RESPONSE, mtopResponse.getResponseLog());
                    map.put(IMtopMonitor.DATA_SEQ, mtopContext.seqNo);
                    IMtopMonitor mtopMonitor = MtopMonitor.getInstance();
                    if (mtopResponse.getHeaderFields() != null) {
                        str4 = IMtopMonitor.MtopMonitorType.TYPE_ERROR_RESPONSE;
                    }
                    mtopMonitor.onCommit(str4, map);
                }
                return FilterResult.CONTINUE;
            }
            mtopContext.stats.retType = 2;
            boolean zIs41XResult = mtopResponse.is41XResult();
            String str7 = ErrorConstant.UNKNOWN_SERVER_MAPPING_CODE_SUFFIX;
            try {
                if (zIs41XResult || mtopResponse.isApiLockedResult()) {
                    String mappingCodeByErrorCode = ErrorConstant.getMappingCodeByErrorCode(mtopResponse.getRetCode());
                    if (StringUtils.isNotBlank(mappingCodeByErrorCode)) {
                        str7 = mappingCodeByErrorCode;
                    }
                    mtopResponse.mappingCodeSuffix = str7;
                    mtopResponse.mappingCode = ErrorConstant.appendMappingCode(mtopResponse.getResponseCode(), mtopResponse.mappingCodeSuffix);
                    String str8 = SwitchConfig.errorMappingMsgMap.get(ErrorConstant.ErrorMappingType.FLOW_LIMIT_ERROR_MAPPING);
                    if (str8 == null) {
                        str8 = ErrorConstant.MappingMsg.FLOW_LIMIT_MAPPING_MSG;
                    }
                    mtopResponse.setRetMsg(str8);
                    TBSdkLog.m86611e(TAG, str5, mtopResponse.getResponseLog());
                    TBSdkLog.m86611e(TAG, str5, mtopContext.mtopRequest.getRequestLog() + mtopContext.getNetRequestHeadersLog());
                    if (MtopMonitor.getInstance() != null) {
                        HashMap<String, String> map2 = new HashMap<>();
                        map2.put(IMtopMonitor.DATA_REQUEST, mtopContext.mtopRequest.getRequestLog());
                        map2.put(IMtopMonitor.DATA_RESPONSE, mtopResponse.getResponseLog());
                        map2.put(IMtopMonitor.DATA_SEQ, mtopContext.seqNo);
                        MtopMonitor.getInstance().onCommit(mtopResponse.getHeaderFields() != null ? IMtopMonitor.MtopMonitorType.TYPE_ERROR_RESPONSE : IMtopMonitor.MtopMonitorType.TYPE_ERROR_REQUEST, map2);
                    }
                    return FilterResult.CONTINUE;
                }
                boolean zIsMtopServerError = mtopResponse.isMtopServerError();
                String str9 = ErrorConstant.MappingMsg.SERVICE_MAPPING_MSG;
                if (zIsMtopServerError) {
                    if (StringUtils.isBlank(mtopResponse.mappingCodeSuffix)) {
                        String mappingCodeByErrorCode2 = ErrorConstant.getMappingCodeByErrorCode(mtopResponse.getRetCode());
                        if (StringUtils.isNotBlank(mappingCodeByErrorCode2)) {
                            str7 = mappingCodeByErrorCode2;
                        }
                        mtopResponse.mappingCodeSuffix = str7;
                    }
                    mtopResponse.mappingCode = ErrorConstant.appendMappingCode(mtopResponse.getResponseCode(), mtopResponse.mappingCodeSuffix);
                    String str10 = SwitchConfig.errorMappingMsgMap.get(ErrorConstant.ErrorMappingType.SERVICE_ERROR_MAPPING);
                    if (str10 != null) {
                        str9 = str10;
                    }
                    mtopResponse.setRetMsg(str9);
                    TBSdkLog.m86611e(TAG, str5, mtopResponse.getResponseLog());
                    TBSdkLog.m86611e(TAG, str5, mtopContext.mtopRequest.getRequestLog() + mtopContext.getNetRequestHeadersLog());
                    if (MtopMonitor.getInstance() != null) {
                        HashMap<String, String> map3 = new HashMap<>();
                        map3.put(IMtopMonitor.DATA_REQUEST, mtopContext.mtopRequest.getRequestLog());
                        map3.put(IMtopMonitor.DATA_RESPONSE, mtopResponse.getResponseLog());
                        map3.put(IMtopMonitor.DATA_SEQ, mtopContext.seqNo);
                        IMtopMonitor mtopMonitor2 = MtopMonitor.getInstance();
                        if (mtopResponse.getHeaderFields() != null) {
                            str4 = IMtopMonitor.MtopMonitorType.TYPE_ERROR_RESPONSE;
                        }
                        mtopMonitor2.onCommit(str4, map3);
                    }
                    return FilterResult.CONTINUE;
                }
                if (mtopResponse.isMtopSdkError()) {
                    String retCode = mtopResponse.getRetCode();
                    String mappingCodeByErrorCode3 = ErrorConstant.getMappingCodeByErrorCode(retCode);
                    if (retCode != null && retCode.startsWith(ErrorConstant.ERRCODE_GENERATE_MTOP_SIGN_ERROR)) {
                        mappingCodeByErrorCode3 = ErrorConstant.MAPPING_CODE_GENERATE_MTOP_SIGN_ERROR;
                    }
                    if (!StringUtils.isNotBlank(mappingCodeByErrorCode3)) {
                        mappingCodeByErrorCode3 = ErrorConstant.UNKNOWN_CLIENT_MAPPING_CODE_SUFFIX;
                    }
                    mtopResponse.mappingCodeSuffix = mappingCodeByErrorCode3;
                    mtopResponse.mappingCode = ErrorConstant.appendMappingCode(mtopResponse.getResponseCode(), mtopResponse.mappingCodeSuffix);
                    String str11 = SwitchConfig.errorMappingMsgMap.get(ErrorConstant.ErrorMappingType.SERVICE_ERROR_MAPPING);
                    if (str11 != null) {
                        str9 = str11;
                    }
                    mtopResponse.setRetMsg(str9);
                    TBSdkLog.m86611e(TAG, str5, mtopResponse.getResponseLog());
                    TBSdkLog.m86611e(TAG, str5, mtopContext.mtopRequest.getRequestLog() + mtopContext.getNetRequestHeadersLog());
                    if (MtopMonitor.getInstance() != null) {
                        HashMap<String, String> map4 = new HashMap<>();
                        map4.put(IMtopMonitor.DATA_REQUEST, mtopContext.mtopRequest.getRequestLog());
                        map4.put(IMtopMonitor.DATA_RESPONSE, mtopResponse.getResponseLog());
                        map4.put(IMtopMonitor.DATA_SEQ, mtopContext.seqNo);
                        IMtopMonitor mtopMonitor3 = MtopMonitor.getInstance();
                        if (mtopResponse.getHeaderFields() != null) {
                            str4 = IMtopMonitor.MtopMonitorType.TYPE_ERROR_RESPONSE;
                        }
                        mtopMonitor3.onCommit(str4, map4);
                    }
                    return FilterResult.CONTINUE;
                }
                mtopContext.stats.retType = 3;
                if (StringUtils.isNotBlank(mtopResponse.mappingCodeSuffix)) {
                    mtopResponse.mappingCode = mtopResponse.mappingCodeSuffix;
                    TBSdkLog.m86611e(TAG, str5, mtopResponse.getResponseLog());
                    TBSdkLog.m86611e(TAG, str5, mtopContext.mtopRequest.getRequestLog() + mtopContext.getNetRequestHeadersLog());
                    if (MtopMonitor.getInstance() != null) {
                        HashMap<String, String> map5 = new HashMap<>();
                        map5.put(IMtopMonitor.DATA_REQUEST, mtopContext.mtopRequest.getRequestLog());
                        map5.put(IMtopMonitor.DATA_RESPONSE, mtopResponse.getResponseLog());
                        map5.put(IMtopMonitor.DATA_SEQ, mtopContext.seqNo);
                        IMtopMonitor mtopMonitor4 = MtopMonitor.getInstance();
                        if (mtopResponse.getHeaderFields() != null) {
                            str4 = IMtopMonitor.MtopMonitorType.TYPE_ERROR_RESPONSE;
                        }
                        mtopMonitor4.onCommit(str4, map5);
                    }
                    return FilterResult.CONTINUE;
                }
                String retCode2 = mtopResponse.getRetCode();
                mtopResponse.mappingCode = retCode2;
                if (StringUtils.isBlank(retCode2)) {
                    TBSdkLog.m86611e(TAG, str5, mtopResponse.getResponseLog());
                    TBSdkLog.m86611e(TAG, str5, mtopContext.mtopRequest.getRequestLog() + mtopContext.getNetRequestHeadersLog());
                    if (MtopMonitor.getInstance() != null) {
                        HashMap<String, String> map6 = new HashMap<>();
                        map6.put(IMtopMonitor.DATA_REQUEST, mtopContext.mtopRequest.getRequestLog());
                        map6.put(IMtopMonitor.DATA_RESPONSE, mtopResponse.getResponseLog());
                        map6.put(IMtopMonitor.DATA_SEQ, mtopContext.seqNo);
                        IMtopMonitor mtopMonitor5 = MtopMonitor.getInstance();
                        if (mtopResponse.getHeaderFields() != null) {
                            str4 = IMtopMonitor.MtopMonitorType.TYPE_ERROR_RESPONSE;
                        }
                        mtopMonitor5.onCommit(str4, map6);
                    }
                    return FilterResult.CONTINUE;
                }
                if (!SwitchConfig.getInstance().isBizErrorCodeMappingOpen()) {
                    TBSdkLog.m86615i(TAG, str5, "BizErrorCodeMappingOpen=false,Don't do BizErrorCode Mapping.");
                    TBSdkLog.m86611e(TAG, str5, mtopResponse.getResponseLog());
                    TBSdkLog.m86611e(TAG, str5, mtopContext.mtopRequest.getRequestLog() + mtopContext.getNetRequestHeadersLog());
                    if (MtopMonitor.getInstance() != null) {
                        HashMap<String, String> map7 = new HashMap<>();
                        map7.put(IMtopMonitor.DATA_REQUEST, mtopContext.mtopRequest.getRequestLog());
                        map7.put(IMtopMonitor.DATA_RESPONSE, mtopResponse.getResponseLog());
                        map7.put(IMtopMonitor.DATA_SEQ, mtopContext.seqNo);
                        IMtopMonitor mtopMonitor6 = MtopMonitor.getInstance();
                        if (mtopResponse.getHeaderFields() != null) {
                            str4 = IMtopMonitor.MtopMonitorType.TYPE_ERROR_RESPONSE;
                        }
                        mtopMonitor6.onCommit(str4, map7);
                    }
                    return FilterResult.CONTINUE;
                }
                if (retCode2.length() == 17 && retCode2.charAt(1) == '-') {
                    TBSdkLog.m86611e(TAG, str5, mtopResponse.getResponseLog());
                    TBSdkLog.m86611e(TAG, str5, mtopContext.mtopRequest.getRequestLog() + mtopContext.getNetRequestHeadersLog());
                    if (MtopMonitor.getInstance() != null) {
                        HashMap<String, String> map8 = new HashMap<>();
                        map8.put(IMtopMonitor.DATA_REQUEST, mtopContext.mtopRequest.getRequestLog());
                        map8.put(IMtopMonitor.DATA_RESPONSE, mtopResponse.getResponseLog());
                        map8.put(IMtopMonitor.DATA_SEQ, mtopContext.seqNo);
                        IMtopMonitor mtopMonitor7 = MtopMonitor.getInstance();
                        if (mtopResponse.getHeaderFields() != null) {
                            str4 = IMtopMonitor.MtopMonitorType.TYPE_ERROR_RESPONSE;
                        }
                        mtopMonitor7.onCommit(str4, map8);
                    }
                    return FilterResult.CONTINUE;
                }
                if (SwitchConfig.getInstance().degradeBizErrorMappingApiSet != null) {
                    String key = mtopContext.mtopRequest.getKey();
                    if (SwitchConfig.getInstance().degradeBizErrorMappingApiSet.contains(key)) {
                        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.m86615i(TAG, str5, "apiKey in degradeBizErrorMappingApiSet,apiKey=" + key);
                        }
                        TBSdkLog.m86611e(TAG, str5, mtopResponse.getResponseLog());
                        TBSdkLog.m86611e(TAG, str5, mtopContext.mtopRequest.getRequestLog() + mtopContext.getNetRequestHeadersLog());
                        if (MtopMonitor.getInstance() != null) {
                            HashMap<String, String> map9 = new HashMap<>();
                            map9.put(IMtopMonitor.DATA_REQUEST, mtopContext.mtopRequest.getRequestLog());
                            map9.put(IMtopMonitor.DATA_RESPONSE, mtopResponse.getResponseLog());
                            map9.put(IMtopMonitor.DATA_SEQ, mtopContext.seqNo);
                            IMtopMonitor mtopMonitor8 = MtopMonitor.getInstance();
                            if (mtopResponse.getHeaderFields() != null) {
                                str4 = IMtopMonitor.MtopMonitorType.TYPE_ERROR_RESPONSE;
                            }
                            mtopMonitor8.onCommit(str4, map9);
                        }
                        return FilterResult.CONTINUE;
                    }
                }
                try {
                } catch (Exception e) {
                    e = e;
                    str2 = IMtopMonitor.MtopMonitorType.TYPE_ERROR_REQUEST;
                    str3 = IMtopMonitor.MtopMonitorType.TYPE_ERROR_RESPONSE;
                }
                if (MtopUtils.isContainChineseCharacter(retCode2)) {
                    mtopResponse.mappingCode = ErrorConstant.UNKNOWN_SERVICE_PROVIDER_MAPPING_CODE_SUFFIX;
                    TBSdkLog.m86611e(TAG, str5, "retCode contain chinese character,retCode=" + retCode2);
                    TBSdkLog.m86611e(TAG, str5, mtopResponse.getResponseLog());
                    TBSdkLog.m86611e(TAG, str5, mtopContext.mtopRequest.getRequestLog() + mtopContext.getNetRequestHeadersLog());
                    if (MtopMonitor.getInstance() != null) {
                        HashMap<String, String> map10 = new HashMap<>();
                        map10.put(IMtopMonitor.DATA_REQUEST, mtopContext.mtopRequest.getRequestLog());
                        map10.put(IMtopMonitor.DATA_RESPONSE, mtopResponse.getResponseLog());
                        map10.put(IMtopMonitor.DATA_SEQ, mtopContext.seqNo);
                        IMtopMonitor mtopMonitor9 = MtopMonitor.getInstance();
                        if (mtopResponse.getHeaderFields() != null) {
                            str4 = IMtopMonitor.MtopMonitorType.TYPE_ERROR_RESPONSE;
                        }
                        mtopMonitor9.onCommit(str4, map10);
                    }
                    return FilterResult.CONTINUE;
                }
                String strCaesarEncrypt = MtopUtils.caesarEncrypt(retCode2);
                if (StringUtils.isNotBlank(strCaesarEncrypt)) {
                    long globalBizErrorMappingCodeLength = SwitchConfig.getInstance().getGlobalBizErrorMappingCodeLength();
                    int length = strCaesarEncrypt.length();
                    str2 = IMtopMonitor.MtopMonitorType.TYPE_ERROR_REQUEST;
                    str3 = IMtopMonitor.MtopMonitorType.TYPE_ERROR_RESPONSE;
                    try {
                        if (length <= globalBizErrorMappingCodeLength || globalBizErrorMappingCodeLength <= 0) {
                            mtopResponse.mappingCode = strCaesarEncrypt;
                        } else {
                            mtopResponse.mappingCode = strCaesarEncrypt.substring(0, (int) globalBizErrorMappingCodeLength);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        TBSdkLog.m86612e(TAG, str5, "Mapping biz retCode to mappingCode error.retCode=" + retCode2, e);
                    }
                } else {
                    str2 = IMtopMonitor.MtopMonitorType.TYPE_ERROR_REQUEST;
                    str3 = IMtopMonitor.MtopMonitorType.TYPE_ERROR_RESPONSE;
                }
                TBSdkLog.m86611e(TAG, str5, mtopResponse.getResponseLog());
                TBSdkLog.m86611e(TAG, str5, mtopContext.mtopRequest.getRequestLog() + mtopContext.getNetRequestHeadersLog());
                if (MtopMonitor.getInstance() != null) {
                    HashMap<String, String> map11 = new HashMap<>();
                    map11.put(IMtopMonitor.DATA_REQUEST, mtopContext.mtopRequest.getRequestLog());
                    map11.put(IMtopMonitor.DATA_RESPONSE, mtopResponse.getResponseLog());
                    map11.put(IMtopMonitor.DATA_SEQ, mtopContext.seqNo);
                    MtopMonitor.getInstance().onCommit(mtopResponse.getHeaderFields() != null ? str3 : str2, map11);
                }
                return FilterResult.CONTINUE;
            } catch (Throwable th) {
                th = th;
                TBSdkLog.m86611e(TAG, str5, mtopResponse.getResponseLog());
                TBSdkLog.m86611e(TAG, str5, mtopContext.mtopRequest.getRequestLog() + mtopContext.getNetRequestHeadersLog());
                if (MtopMonitor.getInstance() != null) {
                    HashMap<String, String> map12 = new HashMap<>();
                    map12.put(IMtopMonitor.DATA_REQUEST, mtopContext.mtopRequest.getRequestLog());
                    map12.put(IMtopMonitor.DATA_RESPONSE, mtopResponse.getResponseLog());
                    map12.put(IMtopMonitor.DATA_SEQ, mtopContext.seqNo);
                    IMtopMonitor mtopMonitor10 = MtopMonitor.getInstance();
                    if (mtopResponse.getHeaderFields() != null) {
                        str = IMtopMonitor.MtopMonitorType.TYPE_ERROR_RESPONSE;
                    }
                    mtopMonitor10.onCommit(str, map12);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            str = IMtopMonitor.MtopMonitorType.TYPE_ERROR_REQUEST;
        }
    }
}
