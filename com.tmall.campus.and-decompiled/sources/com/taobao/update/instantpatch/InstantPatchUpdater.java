package com.taobao.update.instantpatch;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import com.alibaba.fastjson.JSONObject;
import com.android.alibaba.ip.common.PatchInfo;
import com.android.alibaba.ip.server.InstantPatcher;
import com.android.alibaba.ip.server.Restarter;
import com.taobao.android.sopatch.common.Constants;
import com.taobao.update.adapter.SlideMonitor;
import com.taobao.update.adapter.UpdateAdapter;
import com.taobao.update.datasource.UpdateConstant;
import com.taobao.update.datasource.UpdateDataSource;
import com.taobao.update.datasource.UpdateListener;
import com.taobao.update.framework.UpdateLifeCycle;
import com.taobao.update.instantpatch.flow.PatchDownloader;
import com.taobao.update.instantpatch.flow.PatchInstaller;
import com.taobao.update.instantpatch.model.InstantUpdateInfo;
import com.taobao.update.instantpatch.monitor.PatchMonitor;
import com.taobao.update.instantpatch.monitor.PatchSlideMonitor;
import com.taobao.update.utils.UpdateUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class InstantPatchUpdater extends UpdateLifeCycle implements UpdateListener {
    public boolean DEBUG;
    public Context mContext;
    public String mMainVersion;
    public UpdateListener.PatchListener mPatchListener;
    public PublishType mPublishType;
    public String mPublishVersion;
    public boolean mWaitForRestart;
    public SharedPreferences sharedPreferences;
    public SlideMonitor slideMonitor;
    public boolean slideMonitorEnabled;
    public volatile boolean updating;

    public enum PublishType {
        BETA,
        RELEASE
    }

    public InstantPatchUpdater() {
        boolean z = false;
        this.mWaitForRestart = false;
        this.slideMonitorEnabled = false;
        UpdateAdapter updateAdapter = UpdateDataSource.sUpdateAdapter;
        if (updateAdapter != null && updateAdapter.hasSlide()) {
            z = true;
        }
        this.slideMonitorEnabled = z;
        if (z) {
            this.slideMonitor = new PatchSlideMonitor();
        } else {
            this.slideMonitor = new SlideMonitor.DiscardMonitor();
        }
    }

    public static InstantPatchUpdater instance() {
        return InstantPatchUpdaterHolder.INSTANCE;
    }

    @Override // com.taobao.update.framework.UpdateLifeCycle
    public void init(Context context) {
        this.mContext = context;
        this.mMainVersion = UpdateUtils.getVersionName();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        this.sharedPreferences = defaultSharedPreferences;
        if (this.mMainVersion.equals(defaultSharedPreferences.getString("instantpatch_mainversion", ""))) {
            return;
        }
        this.sharedPreferences.edit().putString("instantpatch_mainversion", this.mMainVersion).putString("instantpatch_effective_version", "").putString("instantpatch_effective_type", "").apply();
        try {
            InstantPatcher.create(context).purge();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.taobao.update.framework.UpdateLifeCycle
    public void onBackground() {
        super.onBackground();
        if (this.mWaitForRestart) {
            clearActivityStack();
            UpdateUtils.killChildProcesses(getContext());
            System.exit(0);
        }
    }

    public Context getContext() {
        return this.mContext;
    }

    public void setDisabledPatchClazzes(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        List listAsList = Arrays.asList(str.split(SymbolExpUtil.SYMBOL_COMMA));
        if (isNumeric((String) listAsList.get(0))) {
            InstantPatcher.create(this.mContext).setDisabledClazzes((String) listAsList.get(0), Arrays.asList(Arrays.copyOfRange(listAsList.toArray(new String[0]), 1, listAsList.size())));
        } else {
            Log.e("InstantPatchUpdater", "DisabledPatchClazzes must has patchVersion!");
        }
    }

    public static boolean isNumeric(String str) {
        try {
            new BigDecimal(str).toString();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static class InstantPatchUpdaterHolder {
        public static final InstantPatchUpdater INSTANCE = new InstantPatchUpdater();
    }

    @Override // com.taobao.update.datasource.UpdateListener
    public void onUpdate(boolean z, JSONObject jSONObject, String str) {
        InstantUpdateInfo instantUpdateInfoCreate;
        if (needDoPatch(str)) {
            if (this.updating) {
                if (str.equals(UpdateConstant.SCAN)) {
                    toast("instantpatch updating ......");
                    return;
                }
                return;
            }
            this.updating = true;
            try {
                try {
                    instantUpdateInfoCreate = InstantUpdateInfo.create(jSONObject);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (!TextUtils.isEmpty(instantUpdateInfoCreate.patchUrl) || instantUpdateInfoCreate.rollback) {
                    if (instantUpdateInfoCreate.rollback) {
                        rollback();
                        return;
                    }
                    if (hasPatched(instantUpdateInfoCreate)) {
                        if (str.equals(UpdateConstant.SCAN)) {
                            toast("instantpatch from scan has patched, please clear data and retry!");
                        }
                    } else if (publishTypeValidate(instantUpdateInfoCreate)) {
                        doInstantPatch(instantUpdateInfoCreate, str);
                    }
                }
            } finally {
                this.updating = false;
            }
        }
    }

    public final boolean needDoPatch(String str) {
        if (!isDebug() || UpdateConstant.SCAN.equals(str)) {
            return UpdateConstant.SCAN.equals(str) || !getLastPatchSource().equals(UpdateConstant.SCAN);
        }
        return false;
    }

    public final String getLastPatchSource() {
        return this.sharedPreferences.getString("patch_from", "");
    }

    public final boolean publishTypeValidate(InstantUpdateInfo instantUpdateInfo) {
        this.mPublishType = instantUpdateInfo.beta ? PublishType.BETA : PublishType.RELEASE;
        this.mPublishVersion = instantUpdateInfo.patchVersion;
        String string = this.sharedPreferences.getString("instantpatch_effective_type", "");
        String string2 = this.sharedPreferences.getString("instantpatch_effective_version", "");
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
            return true;
        }
        int i = C210402.f71336xb0e228b2[this.mPublishType.ordinal()];
        return i != 1 ? i != 2 || string.equals(this.mPublishType.name()) || !string.equals(PublishType.BETA) || Integer.valueOf(this.mPublishVersion).intValue() > Integer.valueOf(string2).intValue() : Integer.valueOf(this.mPublishVersion).intValue() > Integer.valueOf(string2).intValue();
    }

    /* JADX INFO: renamed from: com.taobao.update.instantpatch.InstantPatchUpdater$2 */
    public static /* synthetic */ class C210402 {

        /* JADX INFO: renamed from: $SwitchMap$com$taobao$update$instantpatch$InstantPatchUpdater$PublishType */
        public static final /* synthetic */ int[] f71336xb0e228b2;

        static {
            int[] iArr = new int[PublishType.values().length];
            f71336xb0e228b2 = iArr;
            try {
                iArr[PublishType.BETA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71336xb0e228b2[PublishType.RELEASE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public final boolean hasPatched(InstantUpdateInfo instantUpdateInfo) {
        return InstantPatcher.create(this.mContext).hasPatched(createPatchInfo(instantUpdateInfo));
    }

    public final void doInstantPatch(InstantUpdateInfo instantUpdateInfo, String str) {
        if (str.equals(UpdateConstant.SCAN)) {
            toast("start to do instantpatch!");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        PatchMonitor.stat(true, Constants.Stage.REV_UPDATE, 0L, 0, "", Long.valueOf(instantUpdateInfo.patchVersion).longValue());
        InstantUpdateContext instantUpdateContext = new InstantUpdateContext();
        instantUpdateContext.context = this.mContext;
        instantUpdateContext.workDir = instantUpdateContext.getPatchPath();
        new PatchDownloader(instantUpdateContext).download(instantUpdateInfo);
        if (!instantUpdateContext.success || TextUtils.isEmpty(instantUpdateContext.path)) {
            this.slideMonitor.commitDownload(false, "download failed");
            if (str.equals(UpdateConstant.SCAN)) {
                toast("instantpatch download failed!");
            }
            PatchMonitor.stat(false, Constants.Stage.DOWNLOAD, 0L, instantUpdateContext.errorCode, instantUpdateContext.errorMsg, Long.valueOf(instantUpdateInfo.patchVersion).longValue());
            UpdateListener.PatchListener patchListener = this.mPatchListener;
            if (patchListener != null) {
                patchListener.patchFailed(instantUpdateContext.errorMsg);
                return;
            }
            return;
        }
        this.slideMonitor.commitDownload(true, "");
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (str.equals(UpdateConstant.SCAN)) {
            toast("instantpatch download success!");
        }
        PatchMonitor.stat(true, Constants.Stage.DOWNLOAD, jCurrentTimeMillis2, instantUpdateContext.errorCode, instantUpdateContext.errorMsg, Long.valueOf(instantUpdateInfo.patchVersion).longValue());
        new PatchInstaller(instantUpdateContext).install(instantUpdateInfo);
        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (instantUpdateContext.success) {
            PatchMonitor.stat(true, "install", jCurrentTimeMillis3, instantUpdateContext.errorCode, instantUpdateContext.errorMsg, Long.valueOf(instantUpdateInfo.patchVersion).longValue());
            savePublishType(str);
            UpdateListener.PatchListener patchListener2 = this.mPatchListener;
            if (patchListener2 != null) {
                patchListener2.patchSuccess();
            }
            if (str.equals(UpdateConstant.SCAN)) {
                toast("instantpatch do patch success!");
                if (InstantPatcher.hasResources && InstantPatchAction.waitForConfirmAction("Instantpatch当前有资源patch,重启生效?")) {
                    Context context = this.mContext;
                    Restarter.restartApp(context, Restarter.getActivities(context, false));
                }
            }
            if (InstantPatcher.hasResources) {
                this.mWaitForRestart = true;
            }
            this.slideMonitor.commitUse(true, "");
            return;
        }
        PatchMonitor.stat(false, "install", 0L, instantUpdateContext.errorCode, instantUpdateContext.errorMsg, Long.valueOf(instantUpdateInfo.patchVersion).longValue());
        UpdateListener.PatchListener patchListener3 = this.mPatchListener;
        if (patchListener3 != null) {
            patchListener3.patchFailed(instantUpdateContext.errorMsg);
        }
        if (str.equals(UpdateConstant.SCAN)) {
            toast("instantpatch do patch failed!");
        }
        this.slideMonitor.commitUse(false, "patch failed");
    }

    public final void savePublishType(String str) {
        this.sharedPreferences.edit().putString("instantpatch_effective_type", this.mPublishType.name()).putString("instantpatch_effective_version", this.mPublishVersion).putString("patch_from", str).apply();
    }

    public void rollback() {
        try {
            Log.e("InstantPatchUpdater", "rollback patch");
            InstantPatcher instantPatcherCreate = InstantPatcher.create(this.mContext);
            Method declaredMethod = InstantPatcher.class.getDeclaredMethod("clearPatchInfo", new Class[0]);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(instantPatcherCreate, new Object[0]);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
        this.sharedPreferences.edit().putString("instantpatch_effective_version", "").putString("instantpatch_effective_type", "").apply();
    }

    public PatchInfo createPatchInfo(InstantUpdateInfo instantUpdateInfo) {
        PatchInfo patchInfo = new PatchInfo();
        patchInfo.setPatchVersion(Integer.valueOf(instantUpdateInfo.patchVersion).intValue());
        patchInfo.setBaseVersion(instantUpdateInfo.baseVersion);
        patchInfo.setPriority(Integer.valueOf(instantUpdateInfo.priority).intValue());
        return patchInfo;
    }

    @Override // com.taobao.update.datasource.UpdateListener
    public void patchProcessListener(UpdateListener.PatchListener patchListener) {
        this.mPatchListener = patchListener;
    }

    public final void toast(final String str) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.update.instantpatch.InstantPatchUpdater.1
            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(UpdateDataSource.sContext, str, 1).show();
            }
        });
    }

    public final boolean isDebug() {
        try {
            this.DEBUG = (getContext().getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
            this.DEBUG = true;
        }
        return this.DEBUG;
    }

    public final void clearActivityStack() {
        Iterator it = Restarter.getActivities(getContext(), false).iterator();
        while (it.hasNext()) {
            ((Activity) it.next()).finish();
        }
    }
}
