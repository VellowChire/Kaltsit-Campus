package com.taobao.android.sopatch.p1461tb.env;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.taobao.android.sopatch.common.Constants;
import com.taobao.android.sopatch.common.Global;
import com.taobao.android.sopatch.core.SoPatchGroupPool;
import com.taobao.android.sopatch.core.SoPatchLogic;
import com.taobao.android.sopatch.core.SoPatchLogicImpl2;
import com.taobao.android.sopatch.logger.Logger;
import com.taobao.android.sopatch.model.SoPatchConfigure;
import com.taobao.android.sopatch.storage.SoPatchCache;
import com.taobao.android.sopatch.transfer.StringConfigureTransfer;
import com.taobao.android.sopatch.utils.MD5Utils;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class SoPatchLauncher {
    private static final String TAG = "SoPatchLauncher";
    private SoPatchConfigure lastRemoteSoPatchConfigure;
    private SoPatchConfigure localSoPatchConfigure;
    private boolean hasRun = false;
    private SoPatchLogic logic = new SoPatchLogicImpl2();

    public void initPart1(Application application, Map<String, Object> map) {
        Global.instance().setContext(application);
        Global.instance().setAppVersion(getAppVersion(application, map));
        Logger.m78500e(TAG, "init part1 success");
        SoPatchConfigure soPatchConfigureFromDb = SoPatchCache.getSoPatchConfigureFromDb();
        this.localSoPatchConfigure = soPatchConfigureFromDb;
        if (soPatchConfigureFromDb == null || soPatchConfigureFromDb.priority() != 0) {
            return;
        }
        this.localSoPatchConfigure.setMode("local");
        this.logic.loadLocalPatch(this.localSoPatchConfigure);
        this.hasRun = true;
        Logger.m78500e(TAG, "run local so patch in blocked mode");
    }

    public void initPart2() {
        SoPatchConfigure soPatchConfigure = this.localSoPatchConfigure;
        if ((true ^ this.hasRun) & (soPatchConfigure != null)) {
            this.logic.loadLocalPatch(soPatchConfigure);
            Logger.m78500e(TAG, "run local so patch in async mode");
        }
        doPermissionCheck();
        initLocalFile();
        Logger.m78500e(TAG, "init part2 success");
    }

    public void notifyFromUpdate(String str) {
        Logger.m78500e(TAG, "update  so patch data", str);
        SoPatchConfigure remoteSoPatchGroup = getRemoteSoPatchGroup(str);
        if (remoteSoPatchGroup == null || remoteSoPatchGroup == this.lastRemoteSoPatchConfigure) {
            return;
        }
        Logger.m78500e(TAG, "receiver from remote");
        remoteSoPatchGroup.setMode(Constants.Mode.REMOTE);
        this.lastRemoteSoPatchConfigure = remoteSoPatchGroup;
        this.logic.loadRemotePatch(remoteSoPatchGroup);
    }

    private void initLocalFile() {
        File file = new File("/data/local/tmp/.sopatch.json");
        if (file.exists()) {
            Logger.m78500e(TAG, "has test file!");
            SoPatchConfigure remoteSoPatchGroup = getRemoteSoPatchGroup(SoPatchCache.readFileString(file));
            if (remoteSoPatchGroup != null) {
                Logger.m78500e(TAG, "load test patch");
                this.logic.loadRemotePatch(remoteSoPatchGroup);
            }
            Logger.setDebug(true);
        }
    }

    private SoPatchConfigure getRemoteSoPatchGroup(String str) {
        String stringMD5 = MD5Utils.getStringMD5(str);
        Logger.m78500e(TAG, "remote md5", stringMD5);
        SoPatchConfigure soPatchConfigureTransfer = this.lastRemoteSoPatchConfigure;
        if (soPatchConfigureTransfer == null) {
            Logger.m78500e(TAG, "configure == null");
            soPatchConfigureTransfer = this.localSoPatchConfigure;
        }
        if (!TextUtils.isEmpty(stringMD5) && (soPatchConfigureTransfer == null || !TextUtils.equals(soPatchConfigureTransfer.md5(), stringMD5))) {
            SoPatchGroupPool.instance().clearAllPatchGroup();
            soPatchConfigureTransfer = new StringConfigureTransfer().transfer(str);
            if (soPatchConfigureTransfer != null) {
                soPatchConfigureTransfer.setMd5(stringMD5);
            } else {
                Logger.m78500e(TAG, " new configure == null");
            }
            SoPatchCache.updateSoPatchConfigureToDb(soPatchConfigureTransfer);
        }
        return soPatchConfigureTransfer;
    }

    private String getAppVersion(Context context, Map<String, Object> map) {
        Object obj = map.get("appVersion");
        if (obj == null) {
            try {
                obj = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (Exception e) {
                Logger.printThrowable(e);
            }
        }
        return obj == null ? "" : obj.toString();
    }

    private void doPermissionCheck() {
        String[] strArr = {"android.permission.WRITE_EXTERNAL_STORAGE"};
        try {
            Context context = Global.instance().context();
            for (int i = 0; i < 1; i++) {
                if (context.checkSelfPermission(strArr[i]) != 0) {
                    Logger.m78500e("checkSelfPermission", strArr[i], "failed");
                }
            }
        } catch (Throwable th) {
            Logger.printThrowable(th);
        }
    }
}
