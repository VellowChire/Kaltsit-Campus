package com.taobao.tao.log.task;

import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.android.tlog.protocol.model.reply.ApplyUploadReply;
import com.taobao.android.tlog.protocol.model.reply.base.UploadTokenInfo;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.statistics.ErrorCode;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.statistics.TLogEventHelper;
import com.taobao.tao.log.statistics.UploadStage;
import com.taobao.tao.log.upload.FileUploadListener;
import com.taobao.tao.log.upload.FileUploadManager;

/* JADX INFO: loaded from: classes6.dex */
class ApplyUploadFileReplyTask implements ICommandTask {
    @Override // com.taobao.tao.log.task.ICommandTask
    public ICommandTask execute(CommandInfo commandInfo) {
        String str;
        String value;
        TLogEventHelper.UploadEventInfo uploadInfo = FileUploadManager.getUploadInfo(commandInfo.sessionId);
        String str2 = uploadInfo.sessionID;
        FileUploadListener fileUploadListener = uploadInfo.listener;
        try {
            TLogEventHelper.uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_TOKEN_RES, uploadInfo, commandInfo.sessionId);
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, str2, "[PUSH_TOKEN_RES] Reply token: " + commandInfo.replyCode);
        } catch (Exception e) {
            e = e;
            str = "";
        }
        if (!BasicPushStatus.SUCCESS_CODE.equals(commandInfo.replyCode)) {
            String str3 = "[PUSH_TOKEN_RES] Token reply error: " + commandInfo.replyCode;
            if ("403".equals(commandInfo.replyCode)) {
                value = ErrorCode.TOKEN_REFUSE_ERROR.getValue();
            } else {
                value = ErrorCode.TOKEN_REPLY_ERROR.getValue();
            }
            FileUploadManager.removeUploadInfo(str2);
            TLogEventHelper.uploadFailEvent(uploadInfo, UploadStage.STAGE_RES_TOKEN, value, commandInfo.replyCode, commandInfo.sessionId);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, "", str3);
            if (fileUploadListener != null) {
                fileUploadListener.onError("", value, str3);
            }
            return this;
        }
        ApplyUploadReply applyUploadReply = new ApplyUploadReply();
        applyUploadReply.parse(commandInfo.data, commandInfo);
        String str4 = applyUploadReply.uploadId;
        try {
            uploadInfo.uploadID = str4;
            UploadTokenInfo[] uploadTokenInfoArr = applyUploadReply.tokenInfos;
            if (uploadTokenInfoArr != null && uploadTokenInfoArr.length > 0) {
                UploadFileTask.taskExecute(commandInfo, str4, applyUploadReply.tokenType, uploadTokenInfoArr, uploadInfo);
            } else {
                String value2 = ErrorCode.TOKEN_NO_NEED_UPLOAD.getValue();
                TLogEventHelper.uploadFailEvent(uploadInfo, UploadStage.STAGE_RES_TOKEN, value2, "[PUSH_TOKEN_RES] No file need to upload!", commandInfo.sessionId);
                TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, str2, "[PUSH_TOKEN_RES] No file need to upload!");
                ApplyUploadCompleteRequestTask.executeFailure(commandInfo, str4, null, value2, "[PUSH_TOKEN_RES] No file need to upload!", null);
                if (fileUploadListener != null) {
                    fileUploadListener.onError("", value2, "[PUSH_TOKEN_RES] No file need to upload!");
                }
            }
        } catch (Exception e2) {
            e = e2;
            str = str4;
            ErrorCode errorCode = ErrorCode.CODE_EXC;
            String value3 = errorCode.getValue();
            String str5 = "[PUSH_TOKEN_RES] Exception: " + e.getMessage();
            TLogEventHelper.uploadFailEvent(uploadInfo, UploadStage.STAGE_RES_TOKEN, value3, str5, commandInfo.sessionId);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, str2, e);
            ApplyUploadCompleteRequestTask.executeFailure(commandInfo, str, null, value3, str5, null);
            if (fileUploadListener != null) {
                fileUploadListener.onError("", errorCode.getValue(), str5);
            }
        }
        return this;
    }
}
