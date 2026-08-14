package com.taobao.tao.log.task;

import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.android.tlog.protocol.model.reply.ApplyTokenReply;
import com.taobao.android.tlog.protocol.model.reply.base.UploadTokenInfo;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.statistics.ErrorCode;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.statistics.TLogEventHelper;
import com.taobao.tao.log.statistics.UploadFileType;
import com.taobao.tao.log.statistics.UploadReason;
import com.taobao.tao.log.statistics.UploadStage;
import com.taobao.tao.log.upload.FileUploadListener;
import com.taobao.tao.log.upload.FileUploadManager;

/* JADX INFO: loaded from: classes6.dex */
class ApplyTokenReplyTask implements ICommandTask {
    @Override // com.taobao.tao.log.task.ICommandTask
    public ICommandTask execute(CommandInfo commandInfo) {
        UploadReason uploadReason;
        String value;
        String str = commandInfo.sessionId;
        TLogEventHelper.UploadEventInfo uploadInfo = FileUploadManager.getUploadInfo(str);
        try {
            UploadFileType uploadFileType = uploadInfo.fileType;
            uploadReason = UploadReason.SERVER_PULL;
            TLogEventHelper.uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_TOKEN_RES, uploadFileType, uploadReason, str);
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, str, "[PULL_TOKEN_RES] Reply token: " + commandInfo.replyCode);
        } catch (Exception e) {
            String value2 = ErrorCode.CODE_EXC.getValue();
            String str2 = "[PULL_TOKEN_RES] Exception: " + e.getMessage();
            TLogEventHelper.uploadFailEvent(uploadInfo.fileType, UploadReason.SERVER_PULL, UploadStage.STAGE_RES_TOKEN, value2, str2, str);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, str, e);
            LogUploadReplyTask.executeFailure(commandInfo, str, null, value2, str2, null);
            FileUploadListener fileUploadListener = uploadInfo.listener;
            if (fileUploadListener != null) {
                fileUploadListener.onError("", value2, str2);
            }
        }
        if (!BasicPushStatus.SUCCESS_CODE.equals(commandInfo.replyCode)) {
            String str3 = "[PULL_TOKEN_RES] Token reply error: " + commandInfo.replyCode;
            if ("403".equals(commandInfo.replyCode)) {
                value = ErrorCode.TOKEN_REFUSE_ERROR.getValue();
            } else {
                value = ErrorCode.TOKEN_REPLY_ERROR.getValue();
            }
            String str4 = value;
            FileUploadManager.removeUploadInfo(str);
            TLogEventHelper.uploadFailEvent(uploadInfo.fileType, uploadReason, UploadStage.STAGE_RES_TOKEN, str4, commandInfo.replyCode, str);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, str, str3);
            FileUploadListener fileUploadListener2 = uploadInfo.listener;
            if (fileUploadListener2 != null) {
                fileUploadListener2.onError("", str4, str3);
            }
            return this;
        }
        ApplyTokenReply applyTokenReply = new ApplyTokenReply();
        applyTokenReply.parse(commandInfo.data, commandInfo);
        UploadTokenInfo[] uploadTokenInfoArr = applyTokenReply.tokenInfos;
        if (uploadTokenInfoArr != null && uploadTokenInfoArr.length > 0) {
            UploadFileTask.taskExecute(commandInfo, str, applyTokenReply.tokenType, uploadTokenInfoArr, uploadInfo);
        } else {
            String value3 = ErrorCode.TOKEN_NO_NEED_UPLOAD.getValue();
            TLogEventHelper.uploadFailEvent(uploadInfo.fileType, uploadReason, UploadStage.STAGE_RES_TOKEN, value3, "[PULL_TOKEN_RES] No file need to upload!", str);
            LogUploadReplyTask.executeFailure(commandInfo, str, null, value3, "[PULL_TOKEN_RES] No file need to upload!", null);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, str, "[PULL_TOKEN_RES] No file need to upload!");
            FileUploadListener fileUploadListener3 = uploadInfo.listener;
            if (fileUploadListener3 != null) {
                fileUploadListener3.onError("", value3, "[PULL_TOKEN_RES] No file need to upload!");
            }
        }
        return this;
    }
}
