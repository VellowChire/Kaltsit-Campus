package com.alibaba.motu.tbrest.rest;

import android.content.Context;
import com.alibaba.motu.tbrest.data.RestBizOrangeConfigure;
import com.alibaba.motu.tbrest.data.RestOrangeConfigure;
import com.alibaba.motu.tbrest.request.BizRequest;
import com.alibaba.motu.tbrest.request.UrlWrapper;
import com.alibaba.motu.tbrest.utils.LogUtil;
import com.alibaba.motu.tbrest.utils.RandomUtils;
import com.alibaba.motu.tbrest.utils.StringUtils;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class RestReqSend {
    public static final RestBlockHandler REST_BLOCK_HANDLER = new RestBlockHandler();

    public static boolean sendLog(String str, Context context, String str2, long j, String str3, int i, Object obj, Object obj2, Object obj3, Map<String, String> map) {
        return innerSendLog(str, context, str2, j, str3, i, obj, obj2, obj3, map, false);
    }

    @Deprecated
    public static String sendLogByUrl(String str, String str2, Context context, long j, String str3, int i, Object obj, Object obj2, Object obj3, Map<String, String> map) {
        try {
            LogUtil.m1947i("sendLogByUrl RestAPI start send log!");
            RestReqDataBuildResult restReqDataBuildResultBuildMonkeyPostReqDataObj = RestReqDataBuilder.buildMonkeyPostReqDataObj(str2, str, context, j, str3, i, obj, obj2, obj3, map);
            if (restReqDataBuildResultBuildMonkeyPostReqDataObj != null) {
                LogUtil.m1947i("sendLogByUrl RestAPI build data succ!");
                Map<String, Object> postReqData = restReqDataBuildResultBuildMonkeyPostReqDataObj.getPostReqData();
                if (postReqData == null) {
                    LogUtil.m1947i("sendLogByUrl postReqData is null!");
                    return null;
                }
                String reqUrl = restReqDataBuildResultBuildMonkeyPostReqDataObj.getReqUrl();
                if (StringUtils.isEmpty(reqUrl)) {
                    LogUtil.m1947i("sendLogByUrl reqUrl is null!");
                    return null;
                }
                byte[] bArrSendRequest = RestHttpUtils.sendRequest(2, reqUrl, postReqData, true);
                if (bArrSendRequest != null) {
                    try {
                        String str4 = new String(bArrSendRequest, "UTF-8");
                        if (!StringUtils.isEmpty(str4)) {
                            return str4;
                        }
                    } catch (UnsupportedEncodingException e) {
                        LogUtil.m1946e("sendLogByUrl result encoding UTF-8 error!", e);
                    }
                }
            } else {
                LogUtil.m1947i("sendLogByUrl UTRestAPI build data failure!");
            }
        } catch (Throwable th) {
            LogUtil.m1946e("sendLogByUrl system error!", th);
        }
        return null;
    }

    public static boolean innerSendLog(String str, Context context, String str2, long j, String str3, int i, Object obj, Object obj2, Object obj3, Map<String, String> map, boolean z) {
        try {
            LogUtil.m1947i("RestAPI start send log by url!");
            String strBuildRequestData = RestReqDataBuilder.buildRequestData(str, j, str3, i, obj, obj2, obj3, map);
            if (StringUtils.isNotBlank(strBuildRequestData)) {
                LogUtil.m1947i("RestAPI build data succ by url!");
                if (i == 61006 || i == 1 || RestOrangeConfigure.instance().isUseOldLogic()) {
                    try {
                        return sendBlockInfo(i, str, context, str2, strBuildRequestData);
                    } catch (Exception unused) {
                        return false;
                    }
                }
                if (isNeedUpdate(i + str3)) {
                    return REST_BLOCK_HANDLER.sendAsyncInfo(i, str, context, str2, strBuildRequestData);
                }
            } else {
                LogUtil.m1947i("UTRestAPI build data failure by url!");
            }
        } catch (Throwable th) {
            LogUtil.m1946e("system error by url!", th);
        }
        return false;
    }

    public static boolean isNeedUpdate(String str) {
        return RandomUtils.nextFloat() < RestBizOrangeConfigure.instance().getSampleByBizID(str);
    }

    public static boolean sendBlockInfo(int i, String str, Context context, String str2, String str3) {
        byte[] bArrPackageRequest;
        try {
            LogUtil.m1947i("RestAPI start send log!");
            if (StringUtils.isNotBlank(str3)) {
                LogUtil.m1947i("RestAPI build data succ!");
                HashMap map = new HashMap(1);
                map.put(String.valueOf(i), str3);
                try {
                    bArrPackageRequest = packageRequest(str, context, map);
                } catch (Exception e) {
                    LogUtil.m1945e(e.toString());
                    bArrPackageRequest = null;
                }
                if (bArrPackageRequest == null) {
                    return false;
                }
                LogUtil.m1947i("packRequest success!");
                return UrlWrapper.sendRequest(str2, bArrPackageRequest).isSuccess();
            }
            LogUtil.m1947i("UTRestAPI build data failure!");
            return false;
        } catch (Throwable th) {
            LogUtil.m1946e("system error!", th);
            return false;
        }
    }

    public static byte[] packageRequest(String str, Context context, Map<String, String> map) {
        try {
            return BizRequest.getPackRequest(str, context, map);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void sendAllCacheData() {
        REST_BLOCK_HANDLER.sendAllCacheData();
    }
}
