package com.taobao.tao.log.task;

import android.text.TextUtils;
import com.taobao.android.tlog.protocol.OpCode;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.android.tlog.protocol.model.reply.base.UploadTokenInfo;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.statistics.ErrorCode;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.statistics.TLogEventHelper;
import com.taobao.tao.log.statistics.UploadStage;
import com.taobao.tao.log.upload.FileUploadListener;
import com.taobao.tao.log.upload.LogFileUploadManager;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class UploadFileTask {
    public static synchronized void taskExecute(CommandInfo commandInfo, String uploadId, String tokenType, UploadTokenInfo[] tokenInfos, TLogEventHelper.UploadEventInfo eventInfo) {
        try {
            try {
                HashMap map = new HashMap();
                map.put(TLogEventConst.PARAM_UPLOAD_FILE_TYPE, eventInfo.fileType.getValue());
                map.put("reason", eventInfo.reason.getValue());
                map.put("bizCode", eventInfo.bizCode);
                map.put("bizType", eventInfo.bizType);
                map.put(TLogEventConst.PARAM_IS_RETRY, String.valueOf(eventInfo.isRetry));
                map.put(TLogEventConst.PARAM_UPLOAD_ID, commandInfo.sessionId);
                map.put(TLogEventConst.PARAM_TASK_ID, commandInfo.sessionId);
                if (tokenInfos != null) {
                    map.put(TLogEventConst.PARAM_UPLOAD_FILE_COUNT, String.valueOf(tokenInfos.length));
                }
                TLogEventHelper.event(TLogEventConst.UT_TLOG_FILE_UPLOAD_EXECUTE, map);
                TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, commandInfo.sessionId, "[UploadFile] Prepare for file upload...");
                LogFileUploadManager logFileUploadManager = new LogFileUploadManager(TLogInitializer.getInstance().getContext());
                logFileUploadManager.uploadId = uploadId;
                logFileUploadManager.tokenType = tokenType;
                logFileUploadManager.tokenInfos = tokenInfos;
                logFileUploadManager.mParmas = commandInfo;
                logFileUploadManager.eventInfo = eventInfo;
                for (UploadTokenInfo uploadTokenInfo : tokenInfos) {
                    String str = uploadTokenInfo.fileInfo.absolutePath;
                    if (!TextUtils.isEmpty(str)) {
                        logFileUploadManager.addFile(str);
                    }
                }
                logFileUploadManager.startUpload();
            } catch (Exception e) {
                String value = ErrorCode.CODE_EXC.getValue();
                String str2 = "[UploadFile] Exception:" + e.getMessage();
                TLogEventHelper.uploadFailEvent(eventInfo, UploadStage.STAGE_UPLOAD, value, str2, commandInfo.sessionId);
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, commandInfo.sessionId, e);
                if (commandInfo.opCode.equals(OpCode.APPLY_UPLOAD_TOKEN_REPLY)) {
                    LogUploadReplyTask.executeFailure(commandInfo, uploadId, null, value, str2, null);
                } else {
                    ApplyUploadCompleteRequestTask.executeFailure(commandInfo, uploadId, null, value, str2, null);
                }
                FileUploadListener fileUploadListener = eventInfo.listener;
                if (fileUploadListener != null) {
                    fileUploadListener.onError("", value, str2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
