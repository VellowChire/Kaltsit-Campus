package com.taobao.tao.log.task;

import com.taobao.android.tlog.protocol.OpCode;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.android.tlog.protocol.model.reply.base.UploadTokenInfo;
import com.taobao.android.tlog.protocol.model.request.ApplyTokenRequest;
import com.taobao.android.tlog.protocol.model.request.base.FileInfo;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogInitializer;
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
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ApplyTokenRequestTask {
    public static void execute(CommandInfo commandInfo, String uploadId, List<String> files, UploadFileType uploadFileType, FileUploadListener listener, boolean isRetry) {
        try {
            TLogEventHelper.UploadEventInfo uploadEventInfo = new TLogEventHelper.UploadEventInfo();
            uploadEventInfo.fileType = uploadFileType;
            UploadReason uploadReason = UploadReason.SERVER_PULL;
            uploadEventInfo.reason = uploadReason;
            uploadEventInfo.sessionID = uploadId;
            uploadEventInfo.listener = listener;
            uploadEventInfo.uploadID = uploadId;
            uploadEventInfo.fileList = files;
            uploadEventInfo.isRetry = isRetry;
            FileUploadManager.saveUploadInfo(uploadId, uploadEventInfo);
            TLogEventHelper.uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_TOKEN_REQ, uploadEventInfo.fileType, uploadReason, uploadId);
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, uploadId, "[PULL_TOKEN_REQ] Request token for: " + uploadFileType.getName());
            ApplyTokenRequest applyTokenRequest = new ApplyTokenRequest();
            applyTokenRequest.uploadId = uploadId;
            applyTokenRequest.opCode = OpCode.APPLY_UPLOAD_TOKEN;
            applyTokenRequest.appKey = TLogInitializer.getInstance().getAppkey();
            applyTokenRequest.appId = TLogInitializer.getInstance().getAppId();
            applyTokenRequest.utdid = TLogInitializer.getUTDID();
            applyTokenRequest.user = TLogInitializer.getInstance().getUserNick();
            applyTokenRequest.appVersion = TLogInitializer.getInstance().getAppVersion();
            UploaderInfo uploadInfo = TLogInitializer.getInstance().getLogUploader().getUploadInfo();
            UploadTokenInfo uploadTokenInfo = new UploadTokenInfo();
            String str = uploadInfo.type;
            applyTokenRequest.tokenType = str;
            if (str.equals(TLogConstant.TOKEN_TYPE_OSS) || uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_ARUP) || uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_CEPH)) {
                uploadTokenInfo.put(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY, TLogInitializer.getInstance().ossBucketName);
            }
            applyTokenRequest.tokenInfo = uploadTokenInfo;
            ArrayList arrayList = new ArrayList();
            for (String str2 : files) {
                File file = new File(str2);
                if (file.exists()) {
                    FileInfo fileInfo = new FileInfo();
                    fileInfo.fileName = file.getName();
                    fileInfo.absolutePath = str2;
                    fileInfo.contentLength = Long.valueOf(file.length());
                    fileInfo.lastModified = Long.valueOf(file.lastModified());
                    fileInfo.contentType = uploadFileType.getContentType();
                    fileInfo.contentEncoding = "gzip";
                    arrayList.add(fileInfo);
                } else {
                    TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, uploadId, "File not exist: " + str2);
                }
            }
            if (arrayList.isEmpty()) {
                String value = ErrorCode.UPLOAD_NO_FILE.getValue();
                String str3 = "[PULL_TOKEN_REQ] Upload file is not exist! isRetry: " + uploadEventInfo.isRetry;
                LogUploadReplyTask.executeFailure(commandInfo, uploadId, null, value, str3, null);
                TLogEventHelper.uploadFailEvent(uploadFileType, UploadReason.SERVER_PULL, UploadStage.STAGE_REQ_TOKEN, value, str3, uploadId);
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, uploadId, str3);
                if (listener != null) {
                    listener.onError("", value, str3);
                }
                FileUploadManager.removeUploadInfo(uploadId);
                return;
            }
            applyTokenRequest.fileInfos = (FileInfo[]) arrayList.toArray(new FileInfo[0]);
            SendMessage.send(TLogInitializer.getInstance().getContext(), applyTokenRequest.build(uploadId));
        } catch (Exception e) {
            String value2 = ErrorCode.CODE_EXC.getValue();
            String str4 = "[PULL_TOKEN_REQ] Exception: " + e.getMessage();
            LogUploadReplyTask.executeFailure(commandInfo, uploadId, null, value2, str4, null);
            TLogEventHelper.uploadFailEvent(uploadFileType, UploadReason.SERVER_PULL, UploadStage.STAGE_REQ_TOKEN, value2, str4, uploadId);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, uploadId, e);
            if (listener != null) {
                listener.onError("", value2, str4);
            }
        }
    }
}
