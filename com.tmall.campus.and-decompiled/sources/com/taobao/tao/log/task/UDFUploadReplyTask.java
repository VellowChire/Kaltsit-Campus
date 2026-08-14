package com.taobao.tao.log.task;

import android.util.Log;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.taobao.android.tlog.protocol.OpCode;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.android.tlog.protocol.model.RequestResult;
import com.taobao.android.tlog.protocol.model.reply.UserDefineUploadReply;
import com.taobao.android.tlog.protocol.model.reply.base.LogReplyBaseInfo;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.message.SendMessage;
import com.taobao.tao.log.monitor.TLogStage;

/* JADX INFO: loaded from: classes6.dex */
public class UDFUploadReplyTask {
    private static final String TAG = "UDFUploadReply";

    public static void executeSuccess(CommandInfo info) {
        sendReply(info, BasicPushStatus.SUCCESS_CODE, "");
    }

    public static void executeFailure(CommandInfo info, String errCode, String errMsg) {
        sendReply(info, errCode, errMsg);
    }

    private static void sendReply(CommandInfo info, String replyCode, String replyMsg) {
        LogReplyBaseInfo logReplyBaseInfo = new LogReplyBaseInfo();
        logReplyBaseInfo.appKey = TLogInitializer.getInstance().getAppkey();
        logReplyBaseInfo.appId = TLogInitializer.getInstance().getAppId();
        logReplyBaseInfo.utdid = TLogInitializer.getUTDID();
        logReplyBaseInfo.replyOpCode = OpCode.USER_DEFINED_UPLOAD_REPLY;
        logReplyBaseInfo.replyCode = replyCode;
        logReplyBaseInfo.replyMsg = replyMsg;
        UserDefineUploadReply userDefineUploadReply = new UserDefineUploadReply();
        try {
            RequestResult requestResult = new RequestResult();
            requestResult.content = userDefineUploadReply.build(info, logReplyBaseInfo);
            SendMessage.send(TLogInitializer.getInstance().getContext(), requestResult);
        } catch (Exception e) {
            Log.e(TAG, "user define log upload reply error", e);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, info.sessionId, e);
        }
    }
}
