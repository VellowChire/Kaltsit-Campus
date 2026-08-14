package com.p1580ut.mini.behavior.config;

import android.content.Context;
import com.alibaba.analytics.core.ClientVariables;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.sync.HttpsUtil;
import com.alibaba.analytics.utils.FileUtils;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.StringUtils;
import com.alibaba.analytics.utils.TaskExecutor;
import com.alibaba.fastjson.JSON;
import com.p1580ut.mini.behavior.module.ModulesConfig;
import com.p1580ut.mini.behavior.module.ModulesMgr;
import com.p1580ut.mini.behavior.trigger.TriggerConfig;
import com.p1580ut.mini.behavior.trigger.TriggerMgr;
import java.io.File;
import java.util.Random;

/* JADX INFO: loaded from: classes8.dex */
public class UTBehaviorConfigMgr {
    private static final int MAX_SAMPLING_SEED = 10000;
    private static final String TAG = "UTBehaviorConfigMgr";
    private static final String UT_BEHAVIOR_CONFIG_FILE = "3c080a1447baf9ff";
    private static final int VERSION = 1;
    private static boolean bInit = false;
    private static int mSampleSeed = 0;
    private static long mTimestamp = 0;
    private static boolean mUpdatingConfig = false;

    public static synchronized void initConfig() {
        if (bInit) {
            return;
        }
        bInit = true;
        Logger.m1865d(TAG, "init");
        mSampleSeed = new Random().nextInt(10000);
        TaskExecutor.getInstance().submit(new Runnable() { // from class: com.ut.mini.behavior.config.UTBehaviorConfigMgr.1
            @Override // java.lang.Runnable
            public void run() {
                String uTBehaviorConfigFilePath = UTBehaviorConfigMgr.getUTBehaviorConfigFilePath();
                if (uTBehaviorConfigFilePath != null) {
                    UTBehaviorConfigMgr.init(FileUtils.readFile(uTBehaviorConfigFilePath));
                }
                UTBehaviorConfigListener.init();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean init(String str) {
        if (StringUtils.isEmpty(str)) {
            initNull();
            return false;
        }
        try {
            UTBehaviorConfig uTBehaviorConfig = (UTBehaviorConfig) JSON.parseObject(str, UTBehaviorConfig.class);
            if (uTBehaviorConfig != null && uTBehaviorConfig.f75505v == 1) {
                mTimestamp = uTBehaviorConfig.timestamp;
                ModulesMgr.getInstance().init(uTBehaviorConfig.modulesConfig);
                TriggerMgr.getInstance().init(uTBehaviorConfig.triggerConfig);
                Logger.m1865d(TAG, "init config timestamp", Long.valueOf(mTimestamp));
                return true;
            }
        } catch (Exception e) {
            Logger.m1867e(TAG, e, new Object[0]);
        }
        initNull();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initNull() {
        mTimestamp = 0L;
        ModulesMgr.getInstance().init((ModulesConfig) null);
        TriggerMgr.getInstance().init((TriggerConfig) null);
        Logger.m1865d(TAG, "init null config");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getUTBehaviorConfigFilePath() {
        Context context = Variables.getInstance().getContext();
        if (context == null) {
            context = ClientVariables.getInstance().getContext();
        }
        if (context == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir().getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append(".fa4fe598cb947ffc");
        String string = sb.toString();
        FileUtils.isDirExist(string);
        return string + str + UT_BEHAVIOR_CONFIG_FILE;
    }

    public static void updateConfig(final String str, final long j) {
        TaskExecutor.getInstance().submit(new Runnable() { // from class: com.ut.mini.behavior.config.UTBehaviorConfigMgr.2
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                if (!UTBehaviorConfigMgr.mUpdatingConfig) {
                    boolean unused = UTBehaviorConfigMgr.mUpdatingConfig = true;
                    Logger.m1865d(UTBehaviorConfigMgr.TAG, "updateConfig host", str, "timestamp", Long.valueOf(j));
                    if (StringUtils.isEmpty(str)) {
                        UTBehaviorConfigMgr.initNull();
                        String uTBehaviorConfigFilePath = UTBehaviorConfigMgr.getUTBehaviorConfigFilePath();
                        if (uTBehaviorConfigFilePath != null) {
                            FileUtils.deleteFile(uTBehaviorConfigFilePath);
                            return;
                        }
                        return;
                    }
                    Logger.m1865d(UTBehaviorConfigMgr.TAG, "File Timestamp", Long.valueOf(UTBehaviorConfigMgr.mTimestamp));
                    if (j > UTBehaviorConfigMgr.mTimestamp) {
                        UTBehaviorConfigMgr.downloadConfig(str);
                    } else {
                        Logger.m1865d(UTBehaviorConfigMgr.TAG, "Do not need update Config");
                    }
                    boolean unused2 = UTBehaviorConfigMgr.mUpdatingConfig = false;
                    return;
                }
                Logger.m1865d(UTBehaviorConfigMgr.TAG, "Config is updating...");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void downloadConfig(String str) throws Throwable {
        byte[] bArr;
        if (StringUtils.isEmpty(str)) {
            return;
        }
        String str2 = str + "/v1.json";
        HttpsUtil.HttpsResponse httpsResponseSendGetRequest = new HttpsUtil().sendGetRequest(str2);
        Logger.m1865d(TAG, "downloadConfig url", str2, "response", httpsResponseSendGetRequest);
        if (httpsResponseSendGetRequest == null || (bArr = httpsResponseSendGetRequest.data) == null) {
            return;
        }
        try {
            String str3 = new String(bArr, 0, bArr.length);
            if (init(str3)) {
                FileUtils.saveFile(getUTBehaviorConfigFilePath(), str3);
            }
        } catch (Throwable th) {
            Logger.m1867e(TAG, th, new Object[0]);
        }
    }

    public static boolean enableSample(long j) {
        return ((long) mSampleSeed) < j;
    }
}
