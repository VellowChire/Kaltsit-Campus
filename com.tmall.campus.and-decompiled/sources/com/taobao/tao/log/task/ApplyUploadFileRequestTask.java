package com.taobao.tao.log.task;

import com.taobao.android.tlog.protocol.OpCode;
import com.taobao.android.tlog.protocol.model.reply.base.UploadTokenInfo;
import com.taobao.android.tlog.protocol.model.request.ApplyUploadRequest;
import com.taobao.android.tlog.protocol.model.request.base.FileInfo;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.log.message.SendMessage;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.statistics.ErrorCode;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.statistics.TLogEventHelper;
import com.taobao.tao.log.statistics.UploadFileType;
import com.taobao.tao.log.statistics.UploadReason;
import com.taobao.tao.log.statistics.UploadStage;
import com.taobao.tao.log.upload.FileUploadListener;
import com.taobao.tao.log.upload.FileUploadManager;
import com.taobao.tao.log.upload.UploaderInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ApplyUploadFileRequestTask {
    public static void execute(String sessionID, UploadReason reason, List<String> filePaths, UploadFileType uploadFileType, String bizType, String bizCode, Map<String, String> extraInfos, FileUploadListener listener, boolean isRetry, int flag) {
        TLogEventHelper.UploadEventInfo uploadEventInfo;
        try {
            uploadEventInfo = new TLogEventHelper.UploadEventInfo();
            uploadEventInfo.fileType = uploadFileType;
        } catch (Exception e) {
            e = e;
        }
        try {
            uploadEventInfo.reason = reason;
            uploadEventInfo.bizType = bizType;
            uploadEventInfo.bizCode = bizCode;
            uploadEventInfo.sessionID = sessionID;
            uploadEventInfo.extraInfo = extraInfos;
            uploadEventInfo.listener = listener;
            uploadEventInfo.fileList = filePaths;
            uploadEventInfo.isRetry = isRetry;
            uploadEventInfo.flag = flag;
            FileUploadManager.saveUploadInfo(sessionID, uploadEventInfo);
            if ((flag & 2) == 2 && !TLogUtils.checkNetworkIsWifi(TLogInitializer.getInstance().getContext())) {
                String value = ErrorCode.UPLOAD_NOT_WIFI.getValue();
                TLogEventHelper.uploadFailEvent(uploadFileType, reason, bizType, bizCode, UploadStage.STAGE_REQ_TOKEN, value, "[PUSH_TOKEN_REQ] Need WIFI! ", sessionID);
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, sessionID, "[PUSH_TOKEN_REQ] Need WIFI! ");
                if (listener != null) {
                    listener.onError("", value, "[PUSH_TOKEN_REQ] Need WIFI! ");
                    return;
                }
                return;
            }
            TLogEventHelper.uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_TOKEN_REQ, uploadEventInfo, sessionID);
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, sessionID, "[PUSH_TOKEN_REQ] Request upload token: " + bizCode);
            ApplyUploadRequest applyUploadRequest = new ApplyUploadRequest();
            applyUploadRequest.opCode = OpCode.APPLY_UPLOAD;
            applyUploadRequest.appKey = TLogInitializer.getInstance().getAppkey();
            applyUploadRequest.appId = TLogInitializer.getInstance().getAppId();
            applyUploadRequest.utdid = TLogInitializer.getUTDID();
            applyUploadRequest.user = TLogInitializer.getInstance().getUserNick();
            applyUploadRequest.appVersion = TLogInitializer.getInstance().getAppVersion();
            applyUploadRequest.bizType = bizType;
            applyUploadRequest.bizCode = bizCode;
            applyUploadRequest.debugType = uploadFileType.getName();
            if (extraInfos != null && extraInfos.size() > 0) {
                applyUploadRequest.extraInfo = new HashMap();
                for (Map.Entry<String, String> entry : extraInfos.entrySet()) {
                    applyUploadRequest.extraInfo.put(entry.getKey(), entry.getValue());
                }
            }
            UploaderInfo uploadInfo = TLogInitializer.getInstance().getLogUploader().getUploadInfo();
            UploadTokenInfo uploadTokenInfo = new UploadTokenInfo();
            if (uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_OSS) || uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_ARUP) || uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_CEPH)) {
                uploadTokenInfo.put(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY, TLogInitializer.getInstance().ossBucketName);
            }
            applyUploadRequest.tokenType = uploadInfo.type;
            applyUploadRequest.tokenInfo = uploadTokenInfo;
            ArrayList arrayList = new ArrayList();
            for (String str : filePaths) {
                File file = new File(str);
                if (file.exists()) {
                    FileInfo fileInfo = new FileInfo();
                    fileInfo.fileName = file.getName();
                    fileInfo.absolutePath = str;
                    fileInfo.contentLength = Long.valueOf(file.length());
                    fileInfo.lastModified = Long.valueOf(file.lastModified());
                    fileInfo.contentType = uploadFileType.getContentType();
                    fileInfo.contentEncoding = "gzip";
                    arrayList.add(fileInfo);
                } else {
                    TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, sessionID, "File not exist: " + str);
                }
            }
            if (arrayList.isEmpty()) {
                String value2 = ErrorCode.UPLOAD_NO_FILE.getValue();
                String str2 = "[PUSH_TOKEN_REQ] Upload file is not exist! isRetry: " + isRetry;
                TLogEventHelper.uploadFailEvent(uploadFileType, reason, bizType, bizCode, UploadStage.STAGE_REQ_TOKEN, value2, str2, sessionID);
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, sessionID, str2);
                if (listener != null) {
                    listener.onError("", value2, str2);
                }
                FileUploadManager.removeUploadInfo(sessionID);
                return;
            }
            applyUploadRequest.fileInfos = (FileInfo[]) arrayList.toArray(new FileInfo[0]);
            SendMessage.send(TLogInitializer.getInstance().getContext(), applyUploadRequest.build(sessionID));
        } catch (Exception e2) {
            e = e2;
            String value3 = ErrorCode.CODE_EXC.getValue();
            String str3 = "[PUSH_TOKEN_REQ] Exception: " + e.getMessage();
            TLogEventHelper.uploadFailEvent(uploadFileType, reason, bizType, bizCode, UploadStage.STAGE_REQ_TOKEN, value3, str3, sessionID);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, sessionID, e);
            if (listener != null) {
                listener.onError("", value3, str3);
            }
        }
    }
}
