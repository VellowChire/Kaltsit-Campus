package com.alibaba.motu.crashreporter;

import android.content.Context;
import com.alibaba.motu.crashreporter.ignores.FakeFinallzeExceptionIgnore;

/* JADX INFO: loaded from: classes2.dex */
public class LabFeatureManager {
    public CatcherManager mCatcherManager;
    public Configuration mConfiguration;
    public Context mContext;

    public LabFeatureManager(Context context, Configuration configuration, CatcherManager catcherManager) {
        this.mContext = context;
        this.mConfiguration = configuration;
        this.mCatcherManager = catcherManager;
        if (configuration.getBoolean("Configuration.enableFinalizeFake", true)) {
            this.mCatcherManager.addUncaughtExceptionIgnore(new FakeFinallzeExceptionIgnore());
        }
    }

    public void enable() {
        this.mConfiguration.getBoolean("Configuration.disableJitCompilation", true);
    }
}
