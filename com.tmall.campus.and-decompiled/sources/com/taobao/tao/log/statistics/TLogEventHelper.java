package com.taobao.tao.log.statistics;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.tao.log.TLogConfig;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.upload.FileUploadListener;
import com.taobao.tao.log.upload.TLogUploadDiagnoseListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class TLogEventHelper {
    private static final String TAG = "TLogEventHelper";
    private static ConcurrentHashMap<String, TLogUploadDiagnoseListener> listenMap = new ConcurrentHashMap<>();

    @Keep
    public static class UploadEventInfo {
        public UploadFileType fileType = UploadFileType.UNKNOWN;
        public UploadReason reason = UploadReason.UNKNOWN;
        public String bizCode = "";
        public String bizType = "";
        public String sessionID = "";
        public Map<String, String> extraInfo = null;

        @JSONField(serialize = false)
        public FileUploadListener listener = null;
        public List<String> fileList = null;
        public long requestTime = System.currentTimeMillis();
        public String uploadID = "";

        @JSONField(serialize = false)
        public boolean isRetry = false;
        public int flag = 0;
    }

    public static void event(String eventName, Map<String, String> params) {
        if (TLogInitializer.getInstance().isScanUploadEnable()) {
            uploadDiagnose(eventName, params);
        }
        if (!TLogStatisticsManager.isIsEnable()) {
            Object[] objArr = new Object[2];
            objArr[0] = eventName;
            objArr[1] = params == null ? "" : params.toString();
            Log.d(TAG, String.format("tlog_ut disable: eventName=%s, data=%s", objArr));
            return;
        }
        ITLogStatistics tLogStatistics = TLogInitializer.getInstance().getTLogStatistics();
        if (tLogStatistics == null) {
            Log.i(TAG, "TLogStatistics is null");
            return;
        }
        if (TextUtils.isEmpty(eventName)) {
            Log.i(TAG, "eventName is null");
            return;
        }
        try {
            params.put(TLogEventConst.PARAM_IS_SLICE, String.valueOf(TLogConfig.isUseSlice()));
            params.put(TLogEventConst.PARAM_IS_INNER, Boolean.toString(TLogConfig.isInnerUser()));
            params.put(TLogEventConst.PARAM_IS_DEBUG, String.valueOf(TLogConfig.isAppDebug()));
            tLogStatistics.event(eventName, params);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void event(String eventName) {
        event(eventName, null);
    }

    public static void event(String eventName, String key, String value) {
        if (!TextUtils.isEmpty(key)) {
            HashMap map = new HashMap();
            map.put(key, value);
            event(eventName, map);
            return;
        }
        event(eventName, null);
    }

    public static void errorEvent(String eventName, String errCode, String errMsg, Map<String, String> params) {
        HashMap map = new HashMap();
        map.put(TLogEventConst.PARAM_ERR_CODE, errCode);
        map.put(TLogEventConst.PARAM_ERR_MSG, errMsg);
        if (params != null) {
            map.putAll(params);
        }
        event(eventName, map);
    }

    public static void errorEvent(String eventName, String errCode, String errMsg) {
        errorEvent(eventName, errCode, errMsg, null);
    }

    public static void errorEvent(String eventName, ErrorCode errCode, String errMsg) {
        errorEvent(eventName, errCode.getValue(), errMsg, null);
    }

    public static void errorEvent(String eventName, ErrorCode errCode) {
        errorEvent(eventName, errCode, "");
    }

    public static void uploadEvent(String eventName, UploadFileType fileType, UploadReason reason, String sessionID) {
        uploadEvent(eventName, fileType, reason, null, null, sessionID);
    }

    public static void uploadEvent(String eventName, UploadFileType fileType, UploadReason reason, String bizType, String bizCode, String sessionID) {
        HashMap map = new HashMap();
        map.put(TLogEventConst.PARAM_UPLOAD_FILE_TYPE, fileType.getValue());
        map.put("reason", reason.getValue());
        if (!TextUtils.isEmpty(bizType)) {
            map.put("bizType", bizType);
        }
        if (!TextUtils.isEmpty(bizCode)) {
            map.put("bizCode", bizCode);
        }
        map.put(TLogEventConst.PARAM_UPLOAD_ID, sessionID);
        map.put(TLogEventConst.PARAM_TASK_ID, sessionID);
        event(eventName, map);
    }

    public static void uploadEvent(String eventName, UploadEventInfo info, String sessionID) {
        if (info == null) {
            info = new UploadEventInfo();
        }
        uploadEvent(eventName, info.fileType, info.reason, info.bizType, info.bizCode, sessionID);
    }

    public static void uploadFailEvent(UploadFileType fileType, UploadReason reason, String bizType, String bizCode, UploadStage stage, String errCode, String errMsg, String sessionID) {
        HashMap map = new HashMap();
        map.put(TLogEventConst.PARAM_UPLOAD_STAGE, stage.getValue());
        map.put(TLogEventConst.PARAM_UPLOAD_FILE_TYPE, fileType.getValue());
        map.put("reason", reason.getValue());
        if (!TextUtils.isEmpty(bizType)) {
            map.put("bizType", bizType);
        }
        if (!TextUtils.isEmpty(bizCode)) {
            map.put("bizCode", bizCode);
        }
        map.put(TLogEventConst.PARAM_ERR_CODE, errCode);
        map.put(TLogEventConst.PARAM_ERR_MSG, errMsg);
        map.put(TLogEventConst.PARAM_UPLOAD_ID, sessionID);
        map.put(TLogEventConst.PARAM_TASK_ID, sessionID);
        event(TLogEventConst.UT_TLOG_FILE_UPLOAD_ERR, map);
    }

    public static void uploadFailEvent(UploadFileType fileType, UploadReason reason, UploadStage stage, String errCode, String errMsg, String sessionID) {
        uploadFailEvent(fileType, reason, null, null, stage, errCode, errMsg, sessionID);
    }

    public static void uploadFailEvent(UploadEventInfo info, UploadStage stage, String errCode, String errMsg, String sessionID) {
        if (info == null) {
            info = new UploadEventInfo();
        }
        uploadFailEvent(info.fileType, info.reason, info.bizType, info.bizCode, stage, errCode, errMsg, sessionID);
    }

    public static void uploadOneEvent(UploadEventInfo info, String sessionID) {
        uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_ONE, info, sessionID);
    }

    public static void uploadOneRetryEvent(UploadEventInfo info, String sessionID) {
        uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_ONE_RETRY, info, sessionID);
    }

    public static void uploadOneSuccessEvent(UploadEventInfo info, String sessionID) {
        uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_ONE_SUCCESS, info, sessionID);
    }

    public static void uploadOneFailEvent(UploadEventInfo info, String sessionID, String errCode, String errMsg) {
        HashMap map = new HashMap();
        map.put(TLogEventConst.PARAM_UPLOAD_FILE_TYPE, info.fileType.getValue());
        map.put("reason", info.reason.getValue());
        map.put("bizType", info.bizType);
        map.put("bizCode", info.bizCode);
        map.put(TLogEventConst.PARAM_UPLOAD_ID, sessionID);
        map.put(TLogEventConst.PARAM_TASK_ID, sessionID);
        map.put(TLogEventConst.PARAM_ERR_CODE, errCode);
        map.put(TLogEventConst.PARAM_ERR_MSG, errMsg);
        map.put(TLogEventConst.PARAM_IS_RETRY, String.valueOf(info.isRetry));
        event(TLogEventConst.UT_TLOG_FILE_UPLOAD_ONE_ERROR, map);
    }

    public static void fileSizeEvent(int totalCount, long totalSize, int totalDays, int prevCount, long prevSize) {
        HashMap map = new HashMap();
        map.put("totalCount", String.valueOf(totalCount));
        map.put("totalSize", String.valueOf(totalSize));
        map.put("totalDays", String.valueOf(totalDays));
        map.put("prevCount", String.valueOf(prevCount));
        map.put("prevSize", String.valueOf(prevSize));
        event(TLogEventConst.UT_TLOG_FILE_SIZE, map);
    }

    public static void uploadRetryEvent(UploadEventInfo info) {
        if (info == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(TLogEventConst.PARAM_UPLOAD_FILE_TYPE, info.fileType.getValue());
        map.put("reason", info.reason.getValue());
        map.put("bizType", info.bizType);
        map.put("bizCode", info.bizCode);
        map.put(TLogEventConst.PARAM_UPLOAD_ID, info.uploadID);
        map.put(TLogEventConst.PARAM_TASK_ID, info.sessionID);
        event(TLogEventConst.UT_TLOG_FILE_UPLOAD_RETRY, map);
    }

    public static void uploadDoneEvent(UploadEventInfo info, int fileCount, int successCount) {
        if (info == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(TLogEventConst.PARAM_UPLOAD_FILE_TYPE, info.fileType.getValue());
        map.put("reason", info.reason.getValue());
        map.put(TLogEventConst.PARAM_UPLOAD_ID, info.uploadID);
        map.put(TLogEventConst.PARAM_TASK_ID, info.sessionID);
        map.put(TLogEventConst.PARAM_UPLOAD_FILE_COUNT, String.valueOf(fileCount));
        map.put(TLogEventConst.PARAM_UPLOAD_SUCCESS_COUNT, String.valueOf(successCount));
        map.put(TLogEventConst.PARAM_IS_RETRY, String.valueOf(info.isRetry));
        event(TLogEventConst.UT_TLOG_FILE_UPLOAD_DONE, map);
    }

    public static UploadFileType getPullFileType(String contentType) {
        if (contentType == null) {
            return UploadFileType.UNKNOWN;
        }
        switch (contentType) {
        }
        return UploadFileType.UNKNOWN;
    }

    public static synchronized void setUploadDiagnoseListener(String sessionID, TLogUploadDiagnoseListener listener) {
        listenMap.put(sessionID, listener);
    }

    public static synchronized void clearUploadDiagnoseListener(String sessionID) {
        listenMap.remove(sessionID);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void uploadDiagnose(String eventName, Map<String, String> data) {
        String value;
        try {
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
        }
        if (!listenMap.isEmpty() && data != null && !data.isEmpty()) {
            String str = "";
            TLogUploadDiagnoseListener tLogUploadDiagnoseListener = null;
            if (data.containsKey(TLogEventConst.PARAM_TASK_ID)) {
                str = data.get(TLogEventConst.PARAM_TASK_ID);
                if (!TextUtils.isEmpty(str) && listenMap.containsKey(str)) {
                    tLogUploadDiagnoseListener = listenMap.get(str);
                }
            }
            UploadStage.UNKNOWN.getValue();
            switch (eventName) {
                case "ut_tlog_file_upload_req":
                    value = UploadStage.STAGE_REQ.getValue();
                    break;
                case "ut_tlog_file_upload_token_req":
                    value = UploadStage.STAGE_REQ_TOKEN.getValue();
                    break;
                case "ut_tlog_file_upload_token_res":
                    value = UploadStage.STAGE_RES_TOKEN.getValue();
                    break;
                case "ut_tlog_file_upload_execute":
                case "ut_tlog_file_upload_one":
                case "ut_tlog_file_upload_one_err":
                case "ut_tlog_file_upload_one_success":
                case "ut_tlog_file_upload_one_retry":
                case "ut_tlog_arup_request":
                case "ut_tlog_arup_start":
                case "ut_tlog_arup_cancel":
                case "ut_tlog_arup_err":
                case "ut_tlog_arup_success":
                case "ut_tlog_file_upload_reply_success":
                case "ut_tlog_file_upload_reply_err":
                    value = UploadStage.STAGE_UPLOAD.getValue();
                    break;
                case "ut_tlog_file_upload_err":
                    value = data.get(TLogEventConst.PARAM_UPLOAD_STAGE);
                    break;
                default:
                    return;
            }
            if (tLogUploadDiagnoseListener != null) {
                tLogUploadDiagnoseListener.onEvent(str, value, eventName, data);
            }
        }
    }
}
