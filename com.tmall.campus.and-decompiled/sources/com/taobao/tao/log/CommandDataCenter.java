package com.taobao.tao.log;

import android.text.TextUtils;
import android.util.Log;
import com.taobao.android.tlog.protocol.TLogReply;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.statistics.ErrorCode;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.statistics.TLogEventHelper;
import com.taobao.tao.log.task.CommandManager;

/* JADX INFO: loaded from: classes6.dex */
public class CommandDataCenter {
    private static final String TAG = "TLOG.CommandDataCenter";

    private CommandDataCenter() {
    }

    public static class CreateInstance {
        private static CommandDataCenter instance = new CommandDataCenter();

        private CreateInstance() {
        }
    }

    public static synchronized CommandDataCenter getInstance() {
        return CreateInstance.instance;
    }

    public void onData(String serviceId, String userId, String dataId, byte[] msg) {
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_REVEIVE_COUNT, "RECEIVE MESSAGE COUNT", "成功接收到消息，还未开始处理");
        if (msg == null) {
            Log.e(TAG, "msg is null");
            TLogEventHelper.errorEvent(TLogEventConst.UT_TLOG_CMD_PARSE_ERR, ErrorCode.DATA_EMPTY, "onData msg is null");
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_REVEIVE, "NULL MESSAGE", "接收到的服务端消息为空");
            return;
        }
        try {
            String content = TLogReply.getInstance().parseContent(serviceId, userId, dataId, msg);
            if (TextUtils.isEmpty(content)) {
                return;
            }
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_REVEIVE, "RECEIVE MESSAGE", "成功接收到消息");
            Log.i(TAG, "CommandDataCenter.onData : " + content);
            CommandManager.getInstance().dealCommandData(msg, content, userId, serviceId);
        } catch (Exception e) {
            TLogEventHelper.errorEvent(TLogEventConst.UT_TLOG_CMD_PARSE_ERR, ErrorCode.CODE_EXC, e.getMessage());
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_REVEIVE, "PARSE MESSAGE ERROR", e);
        }
    }
}
