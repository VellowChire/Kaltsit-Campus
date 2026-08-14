package com.taobao.update.apk;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.update.adapter.SlideMonitor;
import com.taobao.update.adapter.UpdateMonitor;
import com.taobao.update.apk.datalab.ApkSlideMonitor;
import com.taobao.update.apk.history.ApkUpdateHistory;
import com.taobao.update.datasource.UpdateDataSource;
import com.taobao.update.datasource.UpdateListener;
import com.taobao.update.datasource.logger.Log;
import com.taobao.update.datasource.logger.LoggerWrapper;
import com.taobao.update.framework.BeanFactory;
import com.taobao.update.framework.TaskContext;
import com.taobao.update.framework.UpdateLifeCycle;
import com.taobao.update.framework.UpdateRuntime;
import com.taobao.update.main.R$string;
import com.taobao.update.utils.CacheFileUtil;
import com.taobao.update.utils.UpdateUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import p1609qm.p1610qm.p1611qm.C25842a;

/* JADX INFO: loaded from: classes7.dex */
public class ApkUpdater extends UpdateLifeCycle implements UpdateListener {
    public Log log = LoggerWrapper.getLog(ApkUpdater.class, (Log) null);
    public UpdateListener.PatchListener patchListener;
    public boolean slideEnabled;
    public UpdateMonitor updateMonitor;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public ApkUpdater() {
        UpdateDataSource.getInstance().registerListener("main", this);
        this.updateMonitor = (UpdateMonitor) BeanFactory.getInstance(UpdateMonitor.class);
        try {
            logUpdate();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        boolean zHasSlide = UpdateDataSource.sUpdateAdapter.hasSlide();
        this.slideEnabled = zHasSlide;
        if (zHasSlide) {
            BeanFactory.registerInstance(new ApkSlideMonitor());
        } else {
            BeanFactory.registerInstance(new SlideMonitor.DiscardMonitor());
        }
    }

    public boolean doUpdate(JSONObject jSONObject, boolean z, String str) {
        if (jSONObject == null || !UpdateUtils.greaterThen(jSONObject.getString("version"), UpdateUtils.getVersionName())) {
            if (z) {
                return false;
            }
            UpdateRuntime.toast(UpdateUtils.getAppNameString(R$string.notice_noupdate, UpdateRuntime.sAppName));
            return false;
        }
        UpdateListener.PatchListener patchListener = this.patchListener;
        if (patchListener != null) {
            patchListener.patchStart();
        }
        try {
            MainUpdateData mainUpdateData = (MainUpdateData) UpdateUtils.toJavaObject(jSONObject, MainUpdateData.class);
            File file = new File("/sdcard/test_pri.txt");
            if (file.exists()) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                    String strTrim = bufferedReader.readLine().trim();
                    android.util.Log.e(C25842a.f78984d, " FIXME delete before release ... " + strTrim);
                    if (strTrim != null) {
                        mainUpdateData.remindStrategy = Integer.valueOf(strTrim).intValue();
                        String strTrim2 = bufferedReader.readLine().trim();
                        if (strTrim2 != null) {
                            mainUpdateData.remindCount = Integer.valueOf(strTrim2).intValue();
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            android.util.Log.e("main_update", JSON.toJSONString(mainUpdateData));
            TaskContext taskContextExecute = new ApkUpdateFlowController().execute(z, mainUpdateData);
            if (taskContextExecute != null && taskContextExecute.success) {
                UpdateDataSource.getInstance().clearCache();
                UpdateListener.PatchListener patchListener2 = this.patchListener;
                if (patchListener2 == null) {
                    return true;
                }
                patchListener2.patchSuccess();
                return true;
            }
            UpdateListener.PatchListener patchListener3 = this.patchListener;
            if (patchListener3 == null) {
                return true;
            }
            patchListener3.patchFailed(taskContextExecute.errorMsg);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    public final void logUpdate() {
        String strValueOf;
        String str;
        ApkUpdateHistory.Data data = ApkUpdateHistory.getData();
        if (data != null) {
            boolean zEquals = UpdateUtils.getVersionName().equals(data.toVersion);
            if (zEquals) {
                try {
                    new File(data.ext).delete();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            if (zEquals) {
                strValueOf = "";
                str = strValueOf;
            } else {
                strValueOf = String.valueOf(UpdateUtils.getVersionName().equals(data.fromVersion) ? -71 : -72);
                str = "fromVersion=" + data.fromVersion + ",toVersion=" + data.toVersion;
            }
            UpdateMonitor updateMonitor = this.updateMonitor;
            if (updateMonitor != null) {
                updateMonitor.add("apefficiency", zEquals, "install", strValueOf, str, data.fromVersion, data.toVersion, "");
                this.updateMonitor.commit("apefficiency");
            }
            ApkUpdateHistory.reset();
        }
        deleteHisApks();
    }

    public final void deleteHisApks() {
        File file = new File(UpdateUtils.getStorePath(UpdateRuntime.getContext()) + "/apkupdate");
        if (!file.exists() || file.listFiles() == null) {
            return;
        }
        String versionName = UpdateUtils.getVersionName();
        for (File file2 : file.listFiles()) {
            if (UpdateUtils.greaterThen(versionName, file2.getName())) {
                CacheFileUtil.deleteDir(file2);
            }
        }
    }

    @Override // com.taobao.update.datasource.UpdateListener
    public void onUpdate(boolean z, JSONObject jSONObject, String str) {
        doUpdate(jSONObject, z, str);
    }

    @Override // com.taobao.update.datasource.UpdateListener
    public void patchProcessListener(UpdateListener.PatchListener patchListener) {
        this.patchListener = patchListener;
    }
}
