package com.huawei.hms.adapter.p847ui;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.kpms.KpmsConstant;
import com.huawei.hms.update.manager.UpdateManager;
import com.huawei.hms.update.p859ui.UpdateBean;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.ResourceLoaderUtil;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class UpdateAdapter implements IBridgeActivityDelegate {

    /* JADX INFO: renamed from: a */
    public WeakReference<Activity> f52932a;

    /* JADX INFO: renamed from: b */
    public int f52933b;

    /* JADX INFO: renamed from: c */
    public UpdateBean f52934c;

    /* JADX INFO: renamed from: d */
    public String f52935d;

    /* JADX INFO: renamed from: a */
    public final void m56217a() {
        Activity activityM56219b = m56219b();
        if (activityM56219b == null || activityM56219b.isFinishing()) {
            return;
        }
        activityM56219b.finish();
    }

    /* JADX INFO: renamed from: b */
    public final Activity m56219b() {
        WeakReference<Activity> weakReference = this.f52932a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* JADX INFO: renamed from: c */
    public final void m56220c() {
        SystemManager.getInstance().notifyUpdateResult(8);
        m56217a();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return 1001;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity activity) {
        this.f52932a = new WeakReference<>(activity);
        Intent intent = activity.getIntent();
        if (intent == null) {
            m56220c();
            return;
        }
        int intExtra = intent.getIntExtra(CommonCode.MapKey.UPDATE_VERSION, 0);
        this.f52933b = intExtra;
        if (intExtra == 0) {
            m56220c();
            return;
        }
        if (intent.getBooleanExtra(CommonCode.MapKey.NEW_UPDATE, false)) {
            HMSLog.m57339i("UpdateAdapter", "4.0 framework HMSCore upgrade process");
            String hMSPackageName = HMSPackageManager.getInstance(activity.getApplicationContext()).getHMSPackageName();
            ComponentName componentName = new ComponentName(hMSPackageName, "com.huawei.hms.fwksdk.stub.UpdateStubActivity");
            Intent intent2 = new Intent();
            intent2.putExtra(KpmsConstant.CALLER_PACKAGE_NAME, activity.getApplicationContext().getPackageName());
            intent2.putExtra(KpmsConstant.UPDATE_PACKAGE_NAME, hMSPackageName);
            intent2.setComponent(componentName);
            activity.startActivityForResult(intent2, 1001);
            return;
        }
        this.f52935d = HMSPackageManager.getInstance(activity.getApplicationContext()).getHMSPackageName();
        UpdateBean updateBean = new UpdateBean();
        updateBean.setHmsOrApkUpgrade(true);
        HMSLog.m57339i("UpdateAdapter", "target HMS Core packageName is " + this.f52935d);
        updateBean.setClientPackageName(this.f52935d);
        updateBean.setClientVersionCode(this.f52933b);
        updateBean.setClientAppId("C10132067");
        if (ResourceLoaderUtil.getmContext() == null) {
            ResourceLoaderUtil.setmContext(activity.getApplicationContext());
        }
        updateBean.setClientAppName(ResourceLoaderUtil.getString("hms_update_title"));
        this.f52934c = updateBean;
        HMSLog.m57339i("UpdateAdapter", "old framework HMSCore upgrade process");
        UpdateManager.startUpdate(activity, 1001, updateBean);
        this.f52934c = null;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        HMSLog.m57339i("UpdateAdapter", "onBridgeActivityDestroy");
        this.f52932a = null;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int i, int i2, Intent intent) {
        if (i != getRequestCode()) {
            this.f52934c = null;
            return false;
        }
        HMSLog.m57339i("UpdateAdapter", "onBridgeActivityResult");
        if (i2 == 1214) {
            HMSLog.m57339i("UpdateAdapter", "Enter update escape route");
            Activity activityM56219b = m56219b();
            if (activityM56219b == null) {
                HMSLog.m57337e("UpdateAdapter", "bridgeActivity is null, update escape failed ");
                this.f52934c = null;
                return true;
            }
            UpdateManager.startUpdate(activityM56219b, 1001, this.f52934c);
            this.f52934c = null;
        }
        if (i2 == -1) {
            if (intent != null) {
                if (intent.getIntExtra(KpmsConstant.KIT_UPDATE_RESULT, 0) == 1) {
                    HMSLog.m57339i("UpdateAdapter", "new framework update process,Error resolved successfully!");
                    SystemManager.getInstance().notifyUpdateResult(0);
                    this.f52934c = null;
                    m56217a();
                    return true;
                }
                int intExtra = intent.getIntExtra(BridgeActivity.EXTRA_RESULT, -1);
                if (intExtra == 0) {
                    HMSLog.m57339i("UpdateAdapter", "Error resolved successfully!");
                    SystemManager.getInstance().notifyUpdateResult(0);
                } else if (intExtra == 13) {
                    HMSLog.m57339i("UpdateAdapter", "Resolve error process canceled by user!");
                    SystemManager.getInstance().notifyUpdateResult(13);
                } else if (intExtra == 8) {
                    HMSLog.m57339i("UpdateAdapter", "Internal error occurred, recommended retry.");
                    SystemManager.getInstance().notifyUpdateResult(8);
                } else {
                    HMSLog.m57339i("UpdateAdapter", "Other error codes.");
                    SystemManager.getInstance().notifyUpdateResult(intExtra);
                }
            }
        } else if (i2 == 0) {
            HMSLog.m57339i("UpdateAdapter", "Activity.RESULT_CANCELED");
            this.f52934c = null;
            Activity activityM56219b2 = m56219b();
            if (activityM56219b2 == null) {
                return true;
            }
            if (m56218a(activityM56219b2, HMSPackageManager.getInstance(activityM56219b2.getApplicationContext()).getHMSPackageName(), this.f52933b)) {
                HMSLog.m57339i("UpdateAdapter", "Resolve error, process canceled by user clicking back button!");
                SystemManager.getInstance().notifyUpdateResult(13);
            } else {
                SystemManager.getInstance().notifyUpdateResult(0);
            }
        } else if (i2 == 1) {
            SystemManager.getInstance().notifyUpdateResult(28);
        }
        m56217a();
        return true;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
        HMSLog.m57339i("UpdateAdapter", "onBridgeConfigurationChanged");
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int i, KeyEvent keyEvent) {
        HMSLog.m57339i("UpdateAdapter", "On key up when resolve conn error");
    }

    /* JADX INFO: renamed from: a */
    public final boolean m56218a(Context context, String str, int i) {
        if (context == null || TextUtils.isEmpty(str) || i == 0) {
            return false;
        }
        PackageManagerHelper packageManagerHelper = new PackageManagerHelper(context);
        return PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(packageManagerHelper.getPackageStates(str)) || packageManagerHelper.getPackageVersionCode(str) < i;
    }
}
