package com.taobao.update.apk;

import android.content.Intent;
import com.taobao.android.sopatch.common.Constants;
import com.taobao.update.adapter.UpdateMonitor;
import com.taobao.update.apk.ApkUpdateContext;
import com.taobao.update.apk.processor.ApkUpdateProcessorFactory;
import com.taobao.update.apk.processor.EnvCheckProcessor;
import com.taobao.update.apk.processor.KillAppProcessor;
import com.taobao.update.apk.processor.NotifyCheckProcessor;
import com.taobao.update.framework.BeanFactory;
import com.taobao.update.framework.TaskContext;
import com.taobao.update.framework.UpdateRuntime;

/* JADX INFO: loaded from: classes7.dex */
public class ApkUpdateFlowController {
    public UpdateMonitor updateMonitor;

    public ApkUpdateFlowController() {
        this.updateMonitor = null;
        try {
            this.updateMonitor = (UpdateMonitor) BeanFactory.getInstance(UpdateMonitor.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public TaskContext execute(boolean z, MainUpdateData mainUpdateData) {
        ApkUpdateContext apkUpdateContextDoExecute = null;
        try {
            Intent intent = new Intent("app_update_msg");
            intent.putExtra("hasApkUpdate", true);
            UpdateRuntime.getContext().sendBroadcast(intent);
            apkUpdateContextDoExecute = doExecute(z, mainUpdateData);
            UpdateMonitor updateMonitor = this.updateMonitor;
            if (updateMonitor != null) {
                updateMonitor.commit("apefficiency");
            }
            if (apkUpdateContextDoExecute.isForceUpdate() && !apkUpdateContextDoExecute.isDownloadError) {
                UpdateRuntime.log("UpdateFlowController start to do KillAppProcessor ");
                new KillAppProcessor().execute(apkUpdateContextDoExecute);
            }
        } catch (Throwable th) {
            UpdateRuntime.log("do apk update error", th);
        }
        return apkUpdateContextDoExecute;
    }

    public final ApkUpdateContext doExecute(boolean z, MainUpdateData mainUpdateData) {
        ApkUpdateContext apkUpdateContext = new ApkUpdateContext();
        apkUpdateContext.context = UpdateRuntime.getContext();
        apkUpdateContext.background = z;
        apkUpdateContext.mainUpdate = mainUpdateData;
        String str = mainUpdateData.version;
        String downloadUrl = mainUpdateData.getDownloadUrl();
        UpdateMonitor updateMonitor = this.updateMonitor;
        if (updateMonitor != null) {
            updateMonitor.add("apefficiency", true, Constants.Stage.REV_UPDATE, "", "", str, downloadUrl, 0L, 0L);
        }
        UpdateRuntime.log("UpdateFlowController start to execute in background " + z);
        ApkUpdateProcessorFactory.getProcessor(EnvCheckProcessor.class).execute(apkUpdateContext);
        UpdateMonitor updateMonitor2 = this.updateMonitor;
        if (updateMonitor2 != null) {
            updateMonitor2.add("apefficiency", apkUpdateContext.success, "disk", String.valueOf(apkUpdateContext.errorCode), apkUpdateContext.errorMsg, str, downloadUrl, 0L, 0L);
        }
        if (!apkUpdateContext.success) {
            UpdateRuntime.log("UpdateFlowController failed to pass EnvCheckProcessor " + apkUpdateContext);
            return apkUpdateContext;
        }
        UpdateRuntime.log("UpdateFlowController start to do apk update ");
        ApkUpdateProcessorFactory.getProcessor(NotifyCheckProcessor.class).execute(apkUpdateContext);
        UpdateMonitor updateMonitor3 = this.updateMonitor;
        if (updateMonitor3 != null) {
            updateMonitor3.add("apefficiency", apkUpdateContext.success, "notifytimes", String.valueOf(apkUpdateContext.errorCode), apkUpdateContext.errorMsg, str, downloadUrl, 0L, 0L);
        }
        if (apkUpdateContext.success) {
            return (apkUpdateContext.isForceUpdate() || apkUpdateContext.notifyPolicy == ApkUpdateContext.NotifyPolicy.DEFAULT) ? NextStageUpdateFlow.getInstance().doUpdate(apkUpdateContext, str, downloadUrl) : apkUpdateContext;
        }
        if (apkUpdateContext.exceedUpdateTimes.booleanValue()) {
            UpdateRuntime.log("update check not pass, exceedUpdateTimes=true");
        } else {
            UpdateRuntime.log("update check not pass, exceedUpdateTimes=false");
        }
        UpdateRuntime.log("UpdateFlowController failed to pass NotifyTimesCheckProcessor " + apkUpdateContext);
        return apkUpdateContext;
    }
}
