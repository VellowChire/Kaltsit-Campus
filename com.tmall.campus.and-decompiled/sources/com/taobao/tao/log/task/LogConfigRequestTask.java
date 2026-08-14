package com.taobao.tao.log.task;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.android.tlog.protocol.model.request.LogConfigRequest;
import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogController;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.statistics.TLogEventHelper;
import com.taobao.tao.log.utils.TLogFileManager;
import com.taobao.tao.log.utils.TLogMultiProcessTool;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class LogConfigRequestTask implements ICommandTask {
    private String TAG = "TLOG.LogConfigRequestTask";

    @Override // com.taobao.tao.log.task.ICommandTask
    public ICommandTask execute(CommandInfo commandInfo) {
        try {
            TLogEventHelper.event(TLogEventConst.UT_TLOG_CONFIG_RECEIVE);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, this.TAG, "消息处理：请求修改日志配置消息");
            LogConfigRequest logConfigRequest = new LogConfigRequest();
            logConfigRequest.parse(commandInfo.data, commandInfo);
            Boolean bool = logConfigRequest.enable;
            Boolean bool2 = logConfigRequest.destroy;
            String str = logConfigRequest.level;
            String str2 = logConfigRequest.module;
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(TLogInitializer.getInstance().getContext()).edit();
            editorEdit.putString(TLogConstant.REMOTE_DEBUGER_LOG_VERSION, TLogInitializer.getInstance().getAppVersion()).apply();
            if (bool2 != null && bool2.booleanValue()) {
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, this.TAG, "消息处理：销毁日志");
                TLogController.getInstance().closeLog();
                TLogUtils.cleanDir(TLogFileManager.getLogFileDir());
                editorEdit.putBoolean(TLogConstant.REMOTE_DEBUGER_LOG_DESTROY, true).apply();
            } else {
                editorEdit.putBoolean(TLogConstant.REMOTE_DEBUGER_LOG_DESTROY, false).apply();
            }
            if (bool != null && !bool.booleanValue()) {
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, this.TAG, "消息处理：日志开关 " + bool);
                TLogController.getInstance().closeLog();
                editorEdit.putBoolean("tlog_switch", bool.booleanValue()).apply();
            }
            if (str != null) {
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, this.TAG, "消息处理：日志级别修改 " + str);
                LogLevel logLevelConvertLogLevel = TLogUtils.convertLogLevel(str);
                editorEdit.putString(TLogConstant.REMOTE_DEBUGER_LOG_LEVEL, str).apply();
                TLogController.getInstance().setLogLevel(logLevelConvertLogLevel);
                TLogMultiProcessTool.notifyProcessChangeLogLevel(logLevelConvertLogLevel);
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, this.TAG, "消息处理：日志级别修改完成:" + logLevelConvertLogLevel.getName());
            }
            if (TLogConstant.TLOG_MODULE_OFF.equals(str2)) {
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, this.TAG, "消息处理：log model关闭");
                TLogController.getInstance().cleanModuleFilter();
                editorEdit.remove(TLogConstant.REMOTE_DEBUGER_LOG_MODULE).apply();
                TLogMultiProcessTool.notifyProcessChangeModuleLevel(str2);
            } else {
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, this.TAG, "消息处理：修改module信息: " + str2);
                Map<String, LogLevel> mapMakeModule = TLogUtils.makeModule(str2);
                if (mapMakeModule != null && mapMakeModule.size() > 0) {
                    TLogController.getInstance().addModuleFilter(mapMakeModule);
                    editorEdit.putString(TLogConstant.REMOTE_DEBUGER_LOG_MODULE, str2).apply();
                    TLogMultiProcessTool.notifyProcessChangeModuleLevel(str2);
                }
            }
            LogConfigureReplyTask.execute(commandInfo);
        } catch (Exception e) {
            Log.e(this.TAG, "execute error", e);
            TLogEventHelper.event(TLogEventConst.UT_TLOG_CONFIG_ERR);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, this.TAG, e);
        }
        return this;
    }
}
