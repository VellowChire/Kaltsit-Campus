package com.taobao.themis.kernel.launcher.step;

import com.alibaba.fastjson.JSONObject;
import com.taobao.themis.kernel.TMSError;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.launcher.ITMSLaunchListener;
import com.taobao.themis.kernel.launcher.TMSBaseLauncher;
import com.taobao.themis.kernel.logger.TMSRemoteLogger;
import com.taobao.themis.kernel.logger.TMSRemoteLoggerKt;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSTraceUtils;

/* JADX INFO: loaded from: classes7.dex */
public abstract class TMSBaseLaunchStep {
    public TMSError error;
    public TMSInstance mInstance;
    public TMSBaseLauncher mLauncher;
    public ITMSLaunchListener mListener;
    public String mLogTraceId;
    public String mModuleName;
    public TMSBaseLaunchStep mNextStep;
    public String mParentTraceId;
    public Status mStatus;
    public final Long mTraceId = Long.valueOf(TMSTraceUtils.generateTraceId());

    public enum Status {
        BEFORE_EXECUTE,
        EXECUTING,
        SUCCESS,
        ERROR
    }

    public abstract String getName();

    public abstract void onAfterExecute();

    public abstract void onBeforeExecute();

    public abstract void onExecuting();

    public TMSBaseLaunchStep(TMSInstance tMSInstance, TMSBaseLauncher tMSBaseLauncher) {
        this.mInstance = tMSInstance;
        this.mLauncher = tMSBaseLauncher;
        this.mListener = tMSBaseLauncher.getListener();
        String logTraceId = TMSRemoteLoggerKt.getLogTraceId(this.mInstance);
        this.mParentTraceId = logTraceId;
        this.mLogTraceId = TMSRemoteLogger.generateSubTraceId(logTraceId);
        this.mModuleName = "Themis/Launch/" + getName();
        this.mStatus = Status.BEFORE_EXECUTE;
    }

    public TMSBaseLaunchStep setNext(TMSBaseLaunchStep tMSBaseLaunchStep) {
        this.mNextStep = tMSBaseLaunchStep;
        return tMSBaseLaunchStep;
    }

    public TMSBaseLauncher getLauncher() {
        return this.mLauncher;
    }

    public void execute() {
        this.mStatus = Status.EXECUTING;
        TMSRemoteLogger.m78617i(this.mModuleName, "ON_EXECUTE", this.mParentTraceId, this.mLogTraceId, new JSONObject());
        onBeforeExecute();
        TMSLogger.m78603e("TMSLaunchStep", getName());
        TMSTraceUtils.asyncBegin(getName() + "#onExecuting", this.mTraceId.longValue(), null);
        onExecuting();
    }

    public void onSuccess() {
        TMSTraceUtils.asyncEnd(getName() + "#onExecuting", this.mTraceId.longValue(), null);
        if (this.mStatus != Status.EXECUTING) {
            return;
        }
        this.mStatus = Status.SUCCESS;
        TMSRemoteLogger.m78617i(this.mModuleName, "ON_SUCCESS", this.mParentTraceId, this.mLogTraceId, new JSONObject());
        onAfterExecute();
        next();
    }

    public void onError(TMSError tMSError) {
        TMSTraceUtils.asyncEnd(getName() + "#onExecuting", this.mTraceId.longValue(), null);
        if (TMSConfigUtils.enableDowngradeUniAppWhenMainfestHasError()) {
            if (this.mStatus == Status.ERROR) {
                return;
            }
        } else if (this.mStatus != Status.EXECUTING) {
            return;
        }
        this.mStatus = Status.ERROR;
        ITMSLaunchListener iTMSLaunchListener = this.mListener;
        if (iTMSLaunchListener != null) {
            iTMSLaunchListener.onLaunchError(tMSError);
        }
        this.error = tMSError;
        onAfterExecute();
        TMSRemoteLogger.criticalError(this.mModuleName, "ON_ERROR", this.mParentTraceId, this.mLogTraceId, tMSError.errorCode, tMSError.errorMsg, null);
    }

    public void next() {
        ITMSLaunchListener iTMSLaunchListener;
        if (this.mNextStep == null && (iTMSLaunchListener = this.mListener) != null) {
            iTMSLaunchListener.onLaunchSuccess();
        }
        TMSBaseLaunchStep tMSBaseLaunchStep = this.mNextStep;
        if (tMSBaseLaunchStep != null) {
            tMSBaseLaunchStep.execute();
        }
    }
}
