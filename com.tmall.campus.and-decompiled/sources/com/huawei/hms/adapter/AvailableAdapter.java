package com.huawei.hms.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.adapter.p847ui.UpdateAdapter;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.adapter.sysobs.SystemObserver;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Checker;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.UIUtil;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class AvailableAdapter {

    /* JADX INFO: renamed from: d */
    public static AtomicBoolean f52917d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e */
    public static int f52918e = 0;

    /* JADX INFO: renamed from: a */
    public final int f52919a;

    /* JADX INFO: renamed from: b */
    public AvailableCallBack f52920b;

    /* JADX INFO: renamed from: c */
    public SystemObserver f52921c = new C12479a();

    public interface AvailableCallBack {
        void onComplete(int i);
    }

    /* JADX INFO: renamed from: com.huawei.hms.adapter.AvailableAdapter$a */
    public class C12479a implements SystemObserver {
        public C12479a() {
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemObserver
        public boolean onSolutionResult(Intent intent, String str) {
            return false;
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemObserver
        public boolean onUpdateResult(int i) {
            AvailableCallBack availableCallBackM56210a = AvailableAdapter.this.m56210a();
            if (availableCallBackM56210a == null) {
                HMSLog.m57337e("AvailableAdapter", "onUpdateResult baseCallBack null");
                return true;
            }
            availableCallBackM56210a.onComplete(i);
            int unused = AvailableAdapter.f52918e = i;
            HMSLog.m57339i("AvailableAdapter", "user response " + AvailableAdapter.f52918e);
            AvailableAdapter.f52917d.set(false);
            return true;
        }
    }

    public AvailableAdapter(int i) {
        this.f52919a = i;
    }

    public int isHuaweiMobileServicesAvailable(Context context) {
        Checker.checkNonNull(context, "context must not be null.");
        HMSPackageManager hMSPackageManager = HMSPackageManager.getInstance(context);
        PackageManagerHelper.PackageStates hMSPackageStates = hMSPackageManager.getHMSPackageStates();
        if (PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(hMSPackageStates)) {
            HMSLog.m57339i("AvailableAdapter", "HMS is not installed");
            return 1;
        }
        if (PackageManagerHelper.PackageStates.DISABLED.equals(hMSPackageStates)) {
            HMSLog.m57339i("AvailableAdapter", "HMS is disabled");
            return 3;
        }
        if (!hMSPackageManager.isApkUpdateNecessary(this.f52919a)) {
            return 0;
        }
        HMSLog.m57339i("AvailableAdapter", "The current version does not meet the minimum version requirements");
        return 2;
    }

    public boolean isUserResolvableError(int i) {
        return i == 1 || i == 2;
    }

    public void startResolution(Activity activity, AvailableCallBack availableCallBack) {
        if (activity == null || availableCallBack == null) {
            return;
        }
        if (UIUtil.isBackground(activity)) {
            HMSLog.m57339i("AvailableAdapter", "current app is in Background");
            availableCallBack.onComplete(28);
            return;
        }
        if (f52917d.get() && Looper.getMainLooper() != Looper.myLooper()) {
            HMSLog.m57339i("AvailableAdapter", "Another thread start to resolution.");
            m56211a(availableCallBack);
            return;
        }
        if (f52917d.compareAndSet(false, true)) {
            HMSLog.m57339i("AvailableAdapter", "Start to resolution for the 1st time.");
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            HMSLog.m57339i("AvailableAdapter", "main thread invokes resolution.");
        }
        HMSLog.m57339i("AvailableAdapter", "startResolution");
        this.f52920b = availableCallBack;
        SystemManager.getSystemNotifier().registerObserver(this.f52921c);
        Intent intentStartBridgeActivity = BridgeActivity.getIntentStartBridgeActivity(activity, UpdateAdapter.class.getName());
        intentStartBridgeActivity.putExtra(CommonCode.MapKey.UPDATE_VERSION, this.f52919a);
        intentStartBridgeActivity.putExtra(CommonCode.MapKey.NEW_UPDATE, m56212a(activity));
        activity.startActivity(intentStartBridgeActivity);
    }

    /* JADX INFO: renamed from: a */
    public final void m56211a(AvailableCallBack availableCallBack) {
        int i = 0;
        while (f52917d.get()) {
            if (i >= 300) {
                HMSLog.m57339i("AvailableAdapter", "Previous popup is not handled by user or download has not finished within 1min.");
                if (availableCallBack != null) {
                    availableCallBack.onComplete(27);
                    return;
                }
                return;
            }
            try {
                HMSLog.m57334d("AvailableAdapter", "Concurrent startResolution thread is waiting.");
                Thread.sleep(200L);
                i++;
            } catch (InterruptedException unused) {
                HMSLog.m57334d("AvailableAdapter", "Concurrent startResolution thread waiting is interrupted.");
            }
        }
        HMSLog.m57339i("AvailableAdapter", "Concurrent startResolution thread waiting finished.");
        if (availableCallBack != null) {
            availableCallBack.onComplete(f52918e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m56212a(Activity activity) {
        if (HMSPackageManager.getInstance(activity).getHmsVersionCode() < 40000000) {
            return false;
        }
        HMSLog.m57339i("AvailableAdapter", "enter 4.0 HmsCore upgrade process");
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final AvailableCallBack m56210a() {
        return this.f52920b;
    }
}
