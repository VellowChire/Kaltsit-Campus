package com.taobao.tao.log.upload;

import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.baidu.mobads.sdk.internal.C5735bn;
import com.taobao.android.tlog.protocol.utils.RandomIdUtils;
import com.taobao.tao.log.TLogConfig;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.TLogNative;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.log.monitor.TLogMonitor;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.statistics.ErrorCode;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.statistics.TLogEventHelper;
import com.taobao.tao.log.statistics.UploadFileType;
import com.taobao.tao.log.statistics.UploadReason;
import com.taobao.tao.log.statistics.UploadStage;
import com.taobao.tao.log.task.ApplyTokenRequestTask;
import com.taobao.tao.log.task.ApplyUploadFileRequestTask;
import com.taobao.tao.log.utils.TLogFileManager;
import com.taobao.tao.log.utils.TLogMultiProcessTool;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class FileUploadManager {
    public static final int FLAG_NEED_WIFI = 2;
    public static final int FLAG_NO_RETRY = 1;
    public static final int FLAG_ORIGIN_FILE = 4;
    public static final int FLAG_ORIGIN_WITH_WIFI = 6;
    public static final int FLAG_ORIGIN_WITH_WIFI_NO_RETRY = 7;
    private static final String TAG = "FileUploadManager";
    private static final Map<String, TLogEventHelper.UploadEventInfo> maps = new ConcurrentHashMap();

    public static void uploadCurrentLog(String bizType, String bizCode, Map<String, String> extraInfo, FileUploadListener listener) {
        if (TLogConfig.isUseSlice() && TLogConfig.getUploadSliceScope() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            uploadTLogFileByTime(jCurrentTimeMillis - ((long) TLogConfig.getUploadSliceScope()), jCurrentTimeMillis, bizType, bizCode, extraInfo, listener);
        } else {
            uploadTodayTLogFile(bizType, bizCode, extraInfo, listener);
        }
    }

    public static void uploadTodayTLogFile(String bizType, String bizCode, Map<String, String> extraInfo, FileUploadListener listener) {
        uploadTLogFileByDays(TLogUtils.getDays(1), bizType, bizCode, extraInfo, listener);
    }

    public static void uploadTLogFileByDays(String[] days, String bizType, String bizCode, Map<String, String> extraInfo, FileUploadListener listener) {
        uploadTLogFile(null, days, -1L, -1L, bizType, bizCode, extraInfo, listener);
    }

    public static void uploadTLogFileByTime(long startTime, long endTime, String bizType, String bizCode, Map<String, String> extraInfo, FileUploadListener listener) {
        uploadTLogFile(null, null, startTime, endTime, bizType, bizCode, extraInfo, listener);
    }

    public static boolean uploadUDFFile(File uploadFile, String bizType, String bizCode, Map<String, String> extraInfo, FileUploadListener listener) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(uploadFile.getAbsolutePath());
        return uploadUDFFile(arrayList, bizType, bizCode, extraInfo, listener, 7);
    }

    public static boolean uploadUDFFile(List<String> fileList, String bizType, String bizCode, Map<String, String> extraInfo, FileUploadListener listener, int flag) {
        return uploadUDFFile(RandomIdUtils.getRandomId(), fileList, bizType, bizCode, extraInfo, listener, flag, UploadFileType.UDF);
    }

    public static boolean uploadUDFFile(List<String> fileList, String bizType, String bizCode, Map<String, String> extraInfo, FileUploadListener listener, int flag, UploadFileType fileType) {
        return uploadUDFFile(RandomIdUtils.getRandomId(), fileList, bizType, bizCode, extraInfo, listener, flag, fileType);
    }

    public static boolean uploadUDFFile(String sessionID, List<String> fileList, String bizType, String bizCode, Map<String, String> extraInfo, FileUploadListener listener, int flag, UploadFileType fileType) {
        return uploadFileByPath(sessionID, UploadReason.LOCAL_PUSH, fileList, fileType, bizType, bizCode, extraInfo, listener, flag);
    }

    public static void uploadTLogFile(String sessionID, String[] days, long startTime, long endTime, String bizType, String bizCode, Map<String, String> extraInfo, FileUploadListener listener) {
        List<String> logsByTime;
        String randomId = TextUtils.isEmpty(sessionID) ? RandomIdUtils.getRandomId() : sessionID;
        TLogMultiProcessTool.notifyProcessFlushLog();
        TLogNative.appenderFlushData(false);
        if (days != null) {
            logsByTime = TLogFileManager.getLogsByDate(days);
        } else {
            logsByTime = (startTime <= 0 || endTime <= 0) ? null : TLogFileManager.getLogsByTime(startTime, endTime);
        }
        if (logsByTime == null || logsByTime.isEmpty()) {
            TLogNative.appenderFlushData(true);
            if (days != null) {
                logsByTime = TLogFileManager.getLogsByDate(days);
            } else if (startTime > 0 && endTime > 0) {
                logsByTime = TLogFileManager.getLogsByTime(startTime, endTime);
            }
        }
        uploadFileByPath(randomId, UploadReason.LOCAL_PUSH, logsByTime, UploadFileType.LOG, bizType, bizCode, extraInfo, listener);
    }

    public static boolean uploadFileByPath(String sessionID, UploadReason reason, List<String> filePaths, UploadFileType fileType, String bizType, String bizCode, Map<String, String> extraInfo, FileUploadListener listener) {
        return uploadFileByPath(sessionID, reason, filePaths, fileType, bizType, bizCode, extraInfo, listener, 0);
    }

    public static boolean uploadFileByPath(String sessionID, UploadReason reason, List<String> filePaths, UploadFileType fileType, String bizType, String bizCode, Map<String, String> extraInfo, FileUploadListener listener, int flag) {
        String value;
        String str;
        UploadStage uploadStage = UploadStage.STAGE_REQ;
        TLogEventHelper.uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_REQ, fileType, reason, bizType, bizCode, sessionID);
        TLogMonitor tLogMonitor = TLogInitializer.getInstance().gettLogMonitor();
        String str2 = TLogStage.MSG_LOG_UPLOAD;
        Object[] objArr = new Object[5];
        objArr[0] = reason.getValue();
        objArr[1] = fileType.getName();
        objArr[2] = bizType;
        objArr[3] = bizCode;
        objArr[4] = extraInfo == null ? "null" : extraInfo.toString();
        tLogMonitor.stageInfo(str2, sessionID, String.format("[FILE_UPLOAD]: Upload reason:%s, fileType:%s, bizType:%s, bizCode:%s, extra:%s", objArr));
        if (TextUtils.isEmpty(bizType) || TextUtils.isEmpty(bizCode) || "exception".equalsIgnoreCase(bizType)) {
            String value2 = ErrorCode.BIZ_ERROR.getValue();
            TLogEventHelper.uploadFailEvent(fileType, reason, bizType, bizCode, uploadStage, value2, "[FILE_UPLOAD] Invalid biz info.", sessionID);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, sessionID, "[FILE_UPLOAD] Invalid biz info.");
            if (listener != null) {
                listener.onError("", value2, "[FILE_UPLOAD] Invalid biz info.");
            }
            return false;
        }
        if (filePaths == null || filePaths.isEmpty()) {
            if (!TLogNative.isSoOpen()) {
                value = ErrorCode.TLOG_INIT_ERROR.getValue();
                str = "[FILE_UPLOAD] TLog Init failed.";
            } else {
                value = ErrorCode.UPLOAD_NO_FILE.getValue();
                str = "[FILE_UPLOAD] The file list is empty.";
            }
            String str3 = value;
            String str4 = str;
            TLogEventHelper.uploadFailEvent(fileType, reason, bizType, bizCode, uploadStage, str3, str4, sessionID);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, sessionID, str4);
            if (listener != null) {
                listener.onError("", str3, str4);
            }
            return false;
        }
        ApplyUploadFileRequestTask.execute(sessionID, reason, filePaths, fileType, bizType, bizCode, extraInfo, listener, false, flag);
        return true;
    }

    public static synchronized void saveUploadInfo(String sessionID, TLogEventHelper.UploadEventInfo info) {
        try {
            if (!TextUtils.isEmpty(sessionID)) {
                maps.put(sessionID, info);
                if ((info.flag & 1) == 0) {
                    saveToFile(info);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f A[Catch: all -> 0x0019, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x0011, B:15:0x001f, B:14:0x001c), top: B:20:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized TLogEventHelper.UploadEventInfo getUploadInfo(String sessionID) {
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!TextUtils.isEmpty(sessionID)) {
            Map<String, TLogEventHelper.UploadEventInfo> map = maps;
            if (map.containsKey(sessionID)) {
                return map.get(sessionID);
            }
            return new TLogEventHelper.UploadEventInfo();
        }
    }

    public static synchronized void removeUploadInfo(String sessionID) {
        try {
            maps.remove(sessionID);
            File file = new File(TLogFileManager.getConfigDir(), sessionID);
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    private static void saveToFile(TLogEventHelper.UploadEventInfo info) {
        try {
            File file = new File(TLogFileManager.getConfigDir(), info.sessionID);
            if (file.exists()) {
                return;
            }
            TLogUtils.write(file.getAbsolutePath(), JSON.toJSONString(info));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void checkFailedUpload() {
        Log.d(TAG, "checkFailedUpload");
        File[] fileArrListFiles = TLogFileManager.getConfigDir().listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (!file.isDirectory()) {
                try {
                    Log.d(TAG, "Handle retry file: " + file.getName());
                    if (maps.containsKey(file.getName())) {
                        Log.w(TAG, "Ignore the new upload task: " + file.getName());
                    } else {
                        String str = TLogUtils.read(file.getAbsolutePath());
                        if (!TextUtils.isEmpty(str)) {
                            TLogEventHelper.UploadEventInfo uploadEventInfo = (TLogEventHelper.UploadEventInfo) JSON.parseObject(str, TLogEventHelper.UploadEventInfo.class);
                            if (uploadEventInfo == null || System.currentTimeMillis() - uploadEventInfo.requestTime >= C5735bn.f21294e) {
                                Log.d(TAG, "Delete retry file: " + file.getName());
                                file.delete();
                            } else {
                                TLogEventHelper.uploadRetryEvent(uploadEventInfo);
                                if (uploadEventInfo.reason == UploadReason.LOCAL_PUSH || uploadEventInfo.fileType == UploadFileType.UDF) {
                                    TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, uploadEventInfo.sessionID, "[PUSH Failed Retry] Retry to upload : " + uploadEventInfo.bizCode);
                                    ApplyUploadFileRequestTask.execute(uploadEventInfo.sessionID, uploadEventInfo.reason, uploadEventInfo.fileList, uploadEventInfo.fileType, uploadEventInfo.bizType, uploadEventInfo.bizCode, uploadEventInfo.extraInfo, null, true, uploadEventInfo.flag);
                                } else {
                                    TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, uploadEventInfo.uploadID, "[PULL Failed Retry] Retry to upload");
                                    ApplyTokenRequestTask.execute(null, uploadEventInfo.uploadID, uploadEventInfo.fileList, uploadEventInfo.fileType, null, true);
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    file.delete();
                }
            }
        }
    }
}
