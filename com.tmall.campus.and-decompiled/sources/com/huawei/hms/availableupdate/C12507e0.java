package com.huawei.hms.availableupdate;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.common.PackageConstants;
import com.huawei.hms.p858ui.SafeBundle;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.ResourceLoaderUtil;
import com.vivo.push.PushClientConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.availableupdate.e0 */
/* JADX INFO: compiled from: SilentUpdateWizard.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12507e0 extends AbstractC12517n {

    /* JADX INFO: renamed from: j */
    public BroadcastReceiver f53045j;

    /* JADX INFO: renamed from: k */
    public Handler f53046k = new Handler();

    /* JADX INFO: renamed from: l */
    public int f53047l = 0;

    /* JADX INFO: renamed from: m */
    public Handler f53048m = new a();

    /* JADX INFO: renamed from: com.huawei.hms.availableupdate.e0$a */
    /* JADX INFO: compiled from: SilentUpdateWizard.java */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            SafeBundle safeBundle = new SafeBundle((Bundle) message.obj);
            switch (message.what) {
                case 101:
                    C12507e0.this.m56315a(safeBundle);
                    break;
                case 102:
                    C12507e0.this.m56319b(safeBundle);
                    break;
                case 103:
                    C12507e0.this.m56322c(safeBundle);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.availableupdate.e0$b */
    /* JADX INFO: compiled from: SilentUpdateWizard.java */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C12507e0.this.m56321c(14);
        }

        public /* synthetic */ b(C12507e0 c12507e0, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m56323d() {
        BroadcastReceiver broadcastReceiver;
        Activity activityM56361b = m56361b();
        if (activityM56361b == null || (broadcastReceiver = this.f53045j) == null) {
            return;
        }
        activityM56361b.unregisterReceiver(broadcastReceiver);
        this.f53045j = null;
    }

    /* JADX INFO: renamed from: e */
    public void m56324e() {
        m56363c(13, this.f53074f);
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return 2000;
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12517n, com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity activity) {
        super.onBridgeActivityCreate(activity);
        if (this.f53071c == null) {
            return;
        }
        this.f53074f = 0;
        if (m56317a(activity)) {
            return;
        }
        if (m56360a(true)) {
            m56356a(8, this.f53074f);
        } else {
            m56363c(8, this.f53074f);
        }
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12517n, com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        this.f53046k.removeCallbacksAndMessages(null);
        m56323d();
        super.onBridgeActivityDestroy();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int i, int i2, Intent intent) {
        IBridgeActivityDelegate iBridgeActivityDelegate;
        if (this.f53073e && (iBridgeActivityDelegate = this.f53070b) != null) {
            return iBridgeActivityDelegate.onBridgeActivityResult(i, i2, intent);
        }
        HMSLog.m57339i("SilentUpdateWizard", "onBridgeActivityResult requestCode is " + i + "resultCode is " + i2);
        if (i != getRequestCode()) {
            return false;
        }
        if (i2 == 0) {
            m56320c();
            m56318b(20000);
            return true;
        }
        if (i2 == 4) {
            m56324e();
            return true;
        }
        if (m56360a(true)) {
            m56356a(i2, this.f53074f);
        } else {
            m56363c(i2, this.f53074f);
        }
        return true;
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12517n, com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
        super.onBridgeConfigurationChanged();
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12517n, com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int i, KeyEvent keyEvent) {
        super.onKeyUp(i, keyEvent);
    }

    /* JADX INFO: renamed from: b */
    public final void m56318b(int i) {
        this.f53046k.removeCallbacksAndMessages(null);
        this.f53046k.postDelayed(new b(this, null), i);
    }

    /* JADX INFO: renamed from: c */
    public final void m56320c() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.huawei.appmarket.service.downloadservice.Receiver");
        intentFilter.addAction("com.huawei.appmarket.service.downloadservice.progress.Receiver");
        intentFilter.addAction("com.huawei.appmarket.service.installerservice.Receiver");
        this.f53045j = new C12516m(this.f53048m);
        Activity activityM56361b = m56361b();
        if (activityM56361b != null) {
            activityM56361b.registerReceiver(this.f53045j, intentFilter);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m56317a(Activity activity) {
        if (TextUtils.isEmpty(this.f53075g)) {
            return false;
        }
        Intent intent = new Intent("com.huawei.appmarket.intent.action.ThirdUpdateAction");
        intent.setPackage(PackageConstants.SERVICES_PACKAGE_APPMARKET);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(PushClientConstants.TAG_PKG_NAME, this.f53075g);
            jSONObject.put("versioncode", this.f53077i);
            jSONArray.put(jSONObject);
            intent.putExtra("params", jSONArray.toString());
            intent.putExtra("isHmsOrApkUpgrade", this.f53071c.m57359d());
            intent.putExtra("buttonDlgY", ResourceLoaderUtil.getString("hms_install"));
            intent.putExtra("buttonDlgN", ResourceLoaderUtil.getString("hms_cancel"));
            intent.putExtra("upgradeDlgContent", ResourceLoaderUtil.getString("hms_update_message_new", "%P"));
            try {
                HMSLog.m57339i("SilentUpdateWizard", "start silent activity of AppMarket");
                activity.startActivityForResult(intent, getRequestCode());
                HMSLog.m57339i("SilentUpdateWizard", "start silent activity finished");
                return true;
            } catch (ActivityNotFoundException unused) {
                HMSLog.m57337e("SilentUpdateWizard", "ActivityNotFoundException");
                return false;
            }
        } catch (JSONException e) {
            HMSLog.m57337e("SilentUpdateWizard", "create hmsJsonObject fail" + e.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m56319b(SafeBundle safeBundle) {
        String string = safeBundle.containsKey("UpgradePkgName") ? safeBundle.getString("UpgradePkgName") : null;
        if (string != null && string.equals(this.f53075g) && safeBundle.containsKey("UpgradeDownloadProgress") && safeBundle.containsKey("UpgradeAppName")) {
            int i = safeBundle.getInt("UpgradeDownloadProgress");
            HMSLog.m57339i("SilentUpdateWizard", "handlerDownloadProgress-progress is " + i);
            m56318b(20000);
            if (i >= 99) {
                i = 99;
            }
            this.f53047l = i;
            if (this.f53072d == null) {
                mo56316a(C12526w.class);
            }
            AbstractC12518o abstractC12518o = this.f53072d;
            if (abstractC12518o != null) {
                ((C12526w) abstractC12518o).m56379b(i);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m56321c(int i) {
        this.f53046k.removeCallbacksAndMessages(null);
        m56323d();
        m56355a();
        if (!m56360a(false)) {
            m56363c(i, this.f53074f);
        } else {
            m56356a(i, this.f53074f);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m56322c(SafeBundle safeBundle) {
        if (safeBundle.containsKey("packagename") && safeBundle.containsKey("status")) {
            String string = safeBundle.getString("packagename");
            int i = safeBundle.getInt("status");
            HMSLog.m57339i("SilentUpdateWizard", "handlerInstallStatus-status is " + i);
            if (string == null || !string.equals(this.f53075g)) {
                return;
            }
            if (i == 2) {
                this.f53046k.removeCallbacksAndMessages(null);
                AbstractC12518o abstractC12518o = this.f53072d;
                if (abstractC12518o != null) {
                    ((C12526w) abstractC12518o).m56379b(100);
                }
                m56363c(0, this.f53074f);
                return;
            }
            if (i != -1 && i != -2) {
                m56318b(60000);
            } else {
                m56321c(i);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m56315a(SafeBundle safeBundle) {
        String string = safeBundle.containsKey("UpgradePkgName") ? safeBundle.getString("UpgradePkgName") : null;
        if (string != null && string.equals(this.f53075g) && safeBundle.containsKey("downloadtask.status")) {
            int i = safeBundle.getInt("downloadtask.status");
            HMSLog.m57339i("SilentUpdateWizard", "handleDownloadStatus-status is " + i);
            if (i == 3 || i == 5 || i == 6 || i == 8) {
                m56321c(i);
            } else if (i == 4) {
                m56318b(60000);
            } else {
                m56318b(20000);
            }
        }
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12517n
    /* JADX INFO: renamed from: a */
    public void mo56316a(Class<? extends AbstractC12518o> cls) {
        try {
            AbstractC12518o abstractC12518oNewInstance = cls.newInstance();
            int i = this.f53047l;
            if (i > 0 && (abstractC12518oNewInstance instanceof C12526w)) {
                ((C12526w) abstractC12518oNewInstance).m56378a(i);
            }
            abstractC12518oNewInstance.m56366a(this);
            this.f53072d = abstractC12518oNewInstance;
        } catch (IllegalAccessException e) {
            e = e;
            HMSLog.m57337e("SilentUpdateWizard", "In showDialog, Failed to show the dialog." + e.getMessage());
        } catch (IllegalStateException e2) {
            e = e2;
            HMSLog.m57337e("SilentUpdateWizard", "In showDialog, Failed to show the dialog." + e.getMessage());
        } catch (InstantiationException e3) {
            e = e3;
            HMSLog.m57337e("SilentUpdateWizard", "In showDialog, Failed to show the dialog." + e.getMessage());
        }
    }
}
