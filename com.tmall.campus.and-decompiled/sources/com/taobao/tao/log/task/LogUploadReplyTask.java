package com.taobao.tao.log.task;

import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.taobao.android.tlog.protocol.OpCode;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.android.tlog.protocol.model.RequestResult;
import com.taobao.android.tlog.protocol.model.reply.LogUploadReply;
import com.taobao.android.tlog.protocol.model.reply.base.LogReplyBaseInfo;
import com.taobao.android.tlog.protocol.model.reply.base.RemoteFileInfo;
import com.taobao.android.tlog.protocol.model.reply.base.StorageInfo;
import com.taobao.android.tlog.protocol.model.reply.base.UploadTokenInfo;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.message.SendMessage;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.statistics.TLogEventHelper;
import com.taobao.tao.log.statistics.UploadReason;
import com.taobao.tao.log.upload.UploaderInfo;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class LogUploadReplyTask {
    /* JADX WARN: Removed duplicated region for block: B:10:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void executeSuccess(CommandInfo info, String uploadId, String originalFilePath, String urlLocation, String contentType, String ossObjectKey, String ossEndpoint) {
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, info.sessionId, "发送文件上传成功消息");
        UploaderInfo uploadInfo = TLogInitializer.getInstance().getLogUploader().getUploadInfo();
        if (uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_OSS)) {
            if (ossEndpoint != null) {
                urlLocation = "http://" + TLogInitializer.getInstance().ossBucketName + "/" + ossEndpoint + "/" + urlLocation;
            } else {
                urlLocation = "";
            }
        } else if (!uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_ARUP)) {
        }
        sendReply(info, uploadId, originalFilePath, contentType, BasicPushStatus.SUCCESS_CODE, "", ossObjectKey, urlLocation);
        TLogEventHelper.uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_REPLY_SUCCESS, TLogEventHelper.getPullFileType(contentType), UploadReason.SERVER_PULL, info.sessionId);
    }

    public static void executeFailure(CommandInfo info, String uploadId, String filePath, String errCode, String errMsg, String contentType) {
        TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, info.sessionId, "发送文件上传失败消息");
        sendReply(info, uploadId, filePath, contentType, errCode, errMsg, "", "");
        TLogEventHelper.uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_REPLY_ERROR, TLogEventHelper.getPullFileType(contentType), UploadReason.SERVER_PULL, info.sessionId);
    }

    private static void sendReply(CommandInfo info, String uploadId, String filePath, String contentType, String replyCode, String replyMsg, String ossObjectKey, String ossPath) {
        try {
            LogUploadReply logUploadReply = new LogUploadReply();
            UploaderInfo uploadInfo = TLogInitializer.getInstance().getLogUploader().getUploadInfo();
            logUploadReply.uploadId = uploadId;
            StorageInfo storageInfo = new StorageInfo();
            UploadTokenInfo uploadTokenInfo = new UploadTokenInfo();
            if (uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_OSS) || uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_ARUP) || uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_CEPH)) {
                uploadTokenInfo.put(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY, TLogInitializer.getInstance().ossBucketName);
                storageInfo.put(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY, TLogInitializer.getInstance().ossBucketName);
                storageInfo.put("ossObjectKey", ossObjectKey);
                storageInfo.put("ossPath", ossPath);
            }
            RemoteFileInfo[] remoteFileInfoArr = new RemoteFileInfo[1];
            RemoteFileInfo remoteFileInfo = new RemoteFileInfo();
            if (filePath != null) {
                File file = new File(filePath);
                if (file.exists()) {
                    remoteFileInfo.absolutePath = file.getAbsolutePath();
                    remoteFileInfo.contentLength = Long.valueOf(file.length());
                    remoteFileInfo.fileName = file.getName();
                    remoteFileInfo.contentEncoding = "gzip";
                    remoteFileInfo.contentType = contentType;
                    remoteFileInfo.lastModified = Long.valueOf(file.lastModified());
                    if (remoteFileInfo.contentType == null) {
                        remoteFileInfo.contentType = "application/x-tlog";
                    }
                }
            }
            remoteFileInfoArr[0] = remoteFileInfo;
            String str = uploadInfo.type;
            remoteFileInfo.storageType = str;
            remoteFileInfo.storageInfo = storageInfo;
            logUploadReply.remoteFileInfos = remoteFileInfoArr;
            logUploadReply.tokenType = str;
            logUploadReply.tokenInfo = uploadTokenInfo;
            LogReplyBaseInfo logReplyBaseInfo = new LogReplyBaseInfo();
            logReplyBaseInfo.appKey = TLogInitializer.getInstance().getAppkey();
            logReplyBaseInfo.appId = TLogInitializer.getInstance().getAppId();
            logReplyBaseInfo.utdid = TLogInitializer.getUTDID();
            logReplyBaseInfo.replyOpCode = OpCode.LOG_UPLOAD_REPLY;
            logReplyBaseInfo.replyCode = replyCode;
            logReplyBaseInfo.replyMsg = replyMsg;
            RequestResult requestResult = new RequestResult();
            requestResult.content = logUploadReply.build(info, logReplyBaseInfo);
            SendMessage.send(TLogInitializer.getInstance().getContext(), requestResult);
        } catch (Exception e) {
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, uploadId, e);
        }
    }
}
