package com.taobao.update;

import com.taobao.update.adapter.UpdateMonitor;
import com.taobao.update.framework.BeanFactory;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateBuilder {
    public boolean apkUpdateEnabled;
    public boolean checkUpdateOnStartUp;
    public Config config;

    public UpdateBuilder(Config config) {
        this.config = config;
    }

    public UpdateBuilder enableMonitor(UpdateMonitor updateMonitor) {
        Class clsIsClassExists;
        if (updateMonitor == null && (clsIsClassExists = isClassExists("com.taobao.update.monitor.UpdateMonitorImpl")) != null) {
            BeanFactory.registerClass(clsIsClassExists);
        } else if (updateMonitor != null) {
            BeanFactory.registerInstance(updateMonitor);
        } else {
            BeanFactory.registerInstance(new UpdateMonitor.DiscardUpdateMonitor());
        }
        return this;
    }

    public final Class isClassExists(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public UpdateBuilder enableApkUpdate() {
        this.apkUpdateEnabled = true;
        return this;
    }

    public UpdateBuilder enableCheckUpdateOnStartup() {
        this.checkUpdateOnStartUp = true;
        return this;
    }
}
