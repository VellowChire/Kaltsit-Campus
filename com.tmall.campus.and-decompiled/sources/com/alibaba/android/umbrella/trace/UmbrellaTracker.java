package com.alibaba.android.umbrella.trace;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.alibaba.android.umbrella.trace.UmbrellaInfo;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class UmbrellaTracker {
    public static final String ERROR_BUSINESS_TYPE = "UMBRELLA_ERROR";
    public static final String PURCHASE_MODULE = "Page_Trade_Govern";
    public static final String PURCHASE_POINT_POST = "_Service";
    public static final String PURCHASE_POINT_PRE = "Monitor_";
    private static final UMUniformErrorReporter sUniformError = new UMUniformErrorReporter();
    private static HashMap<String, Integer> identifyMap = new HashMap<>();
    private static int currIndex = 1;
    private static Handler sHandler = new Handler(Looper.getMainLooper()) { // from class: com.alibaba.android.umbrella.trace.UmbrellaTracker.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String str;
            String str2;
            super.handleMessage(message);
            Object obj = message.obj;
            if (obj instanceof UmbrellaInfo) {
                UmbrellaInfo umbrellaInfo = (UmbrellaInfo) obj;
                Map<String, String> map = umbrellaInfo.args;
                if (map == null) {
                    str = "";
                    str2 = "";
                } else {
                    str = map.get("errorCode");
                    str2 = umbrellaInfo.args.get(MediationConstant.KEY_ERROR_MSG);
                }
                UmbrellaTracker.commitFailureStability(umbrellaInfo, str, str2);
            }
        }
    };

    public static void commitSuccessStability(UmbrellaInfo umbrellaInfo) {
        if (UmbrellaSimple.isForceCloseSuccess() || umbrellaInfo == null || TextUtils.isEmpty(umbrellaInfo.mainBizName) || !UmbrellaSimple.getSampleResult(umbrellaInfo)) {
            return;
        }
        AppMonitor.Alarm.commitSuccess(PURCHASE_MODULE, PURCHASE_POINT_PRE + umbrellaInfo.mainBizName + PURCHASE_POINT_POST, umbrellaInfo.toJsonString());
    }

    public static void commitSuccessStability(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        if (UmbrellaSimple.isForceCloseSuccess()) {
            return;
        }
        UmbrellaInfo.UmbrellaBuilder umbrellaBuilder = new UmbrellaInfo.UmbrellaBuilder(str2, str3, str, str4, str5);
        umbrellaBuilder.setVersion(str3).setParams(map);
        commitSuccessStability(umbrellaBuilder.build());
    }

    public static void commitFailureStability(UmbrellaInfo umbrellaInfo, String str, String str2) {
        if (UmbrellaSimple.isForceCloseFailure() || UmbrellaUtils.isFlowControl(str) || TextUtils.isEmpty(str) || umbrellaInfo == null || !UmbrellaSimple.getFailSampleResult(umbrellaInfo, str)) {
            return;
        }
        AppMonitor.Alarm.commitFail(PURCHASE_MODULE, PURCHASE_POINT_PRE + umbrellaInfo.mainBizName + PURCHASE_POINT_POST, umbrellaInfo.toJsonString(), str, str2);
        sUniformError.commit(umbrellaInfo, str, str2);
    }

    public static void commitFailureStability(String str, String str2, String str3, String str4, String str5, Map<String, String> map, String str6, String str7) {
        if (UmbrellaSimple.isForceCloseFailure()) {
            return;
        }
        UmbrellaInfo.UmbrellaBuilder umbrellaBuilder = new UmbrellaInfo.UmbrellaBuilder(str2, str3, str, str4, str5);
        umbrellaBuilder.setVersion(str3).setParams(map);
        commitFailureStability(umbrellaBuilder.build(), str6, str7);
    }

    private static int getMessageIndex(String str) {
        Integer numValueOf = identifyMap.get(str);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(currIndex);
            identifyMap.put(str, Integer.valueOf(currIndex));
            currIndex++;
        }
        return numValueOf.intValue();
    }

    private static String getIdentify(String str, String str2, String str3) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        return str + "_" + str2 + "_" + str3;
    }

    public static void traceProcessBegin(String str, String str2, String str3, String str4, String str5, Map<String, String> map, String str6, String str7, long j) {
        if (UmbrellaSimple.isForceCloseFailure()) {
            return;
        }
        int messageIndex = getMessageIndex(getIdentify(str, str2, str3));
        UmbrellaInfo.UmbrellaBuilder umbrellaBuilder = new UmbrellaInfo.UmbrellaBuilder(str2, str3, str, str4, str5);
        HashMap map2 = new HashMap();
        map2.put("errorCode", str6);
        map2.put(MediationConstant.KEY_ERROR_MSG, str7);
        umbrellaBuilder.setParams(map2);
        umbrellaBuilder.setVersion(str3).setParams(map);
        Message messageObtainMessage = sHandler.obtainMessage(messageIndex);
        messageObtainMessage.obj = umbrellaBuilder.build();
        sHandler.removeMessages(messageIndex);
        sHandler.sendMessageDelayed(messageObtainMessage, j);
    }

    public static void traceProcessEnd(String str, String str2, String str3) {
        if (UmbrellaSimple.isForceCloseFailure()) {
            return;
        }
        sHandler.removeMessages(getMessageIndex(getIdentify(str, str2, str3)));
    }
}
