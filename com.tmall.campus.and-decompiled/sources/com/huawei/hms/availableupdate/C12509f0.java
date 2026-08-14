package com.huawei.hms.availableupdate;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.amap.api.services.core.AMapException;
import com.byazt.p439il.AdBaseConstants;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.provider.UpdateProvider;
import com.huawei.hms.utils.FileUtil;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.ResourceLoaderUtil;
import com.huawei.updatesdk.UpdateSdkAPI;
import com.huawei.updatesdk.service.appmgr.bean.ApkUpgradeInfo;
import com.huawei.updatesdk.service.otaupdate.CheckUpdateCallBack;
import com.huawei.updatesdk.service.otaupdate.UpdateKey;
import java.io.File;
import java.io.Serializable;

/* JADX INFO: renamed from: com.huawei.hms.availableupdate.f0 */
/* JADX INFO: compiled from: UpdateWizard.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12509f0 extends AbstractC12517n implements InterfaceC12508f {

    /* JADX INFO: renamed from: j */
    public InterfaceC12506e f53051j;

    /* JADX INFO: renamed from: k */
    public C12510g f53052k;

    /* JADX INFO: renamed from: l */
    public int f53053l = 0;

    /* JADX INFO: renamed from: com.huawei.hms.availableupdate.f0$a */
    /* JADX INFO: compiled from: UpdateWizard.java */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC12508f f53054a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f53055b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C12510g f53056c;

        public a(InterfaceC12508f interfaceC12508f, int i, C12510g c12510g) {
            this.f53054a = interfaceC12508f;
            this.f53055b = i;
            this.f53056c = c12510g;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f53054a.mo56302a(this.f53055b, this.f53056c);
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.availableupdate.f0$b */
    /* JADX INFO: compiled from: UpdateWizard.java */
    public class b implements CheckUpdateCallBack {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC12508f f53057a;

        public b(InterfaceC12508f interfaceC12508f) {
            this.f53057a = interfaceC12508f;
        }

        @Override // com.huawei.updatesdk.service.otaupdate.CheckUpdateCallBack
        public void onMarketInstallInfo(Intent intent) {
        }

        @Override // com.huawei.updatesdk.service.otaupdate.CheckUpdateCallBack
        public void onMarketStoreError(int i) {
            HMSLog.m57337e("UpdateWizard", "onMarketStoreError responseCode: " + i);
        }

        @Override // com.huawei.updatesdk.service.otaupdate.CheckUpdateCallBack
        public void onUpdateInfo(Intent intent) {
            if (intent != null) {
                C12509f0.this.m56328a(intent, this.f53057a);
            }
        }

        @Override // com.huawei.updatesdk.service.otaupdate.CheckUpdateCallBack
        public void onUpdateStoreError(int i) {
            HMSLog.m57337e("UpdateWizard", "onUpdateStoreError responseCode: " + i);
        }
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12517n
    /* JADX INFO: renamed from: b */
    public void mo56333b(AbstractC12518o abstractC12518o) {
        HMSLog.m57339i("UpdateWizard", "Enter onDoWork.");
        if (abstractC12518o instanceof C12528y) {
            abstractC12518o.m56367b();
            mo56316a(C12520q.class);
            m56329a(this);
            return;
        }
        if (abstractC12518o instanceof C12525v) {
            abstractC12518o.m56367b();
            m56338g();
            return;
        }
        if (abstractC12518o instanceof C12524u) {
            mo56316a(C12526w.class);
            m56337f();
            return;
        }
        if (abstractC12518o instanceof C12523t) {
            mo56316a(C12526w.class);
            m56337f();
        } else if (abstractC12518o instanceof C12501b0) {
            m56336e();
        } else if (abstractC12518o instanceof C12503c0) {
            m56336e();
        } else if (abstractC12518o instanceof C12505d0) {
            m56336e();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m56334c() {
        InterfaceC12506e interfaceC12506e = this.f53051j;
        if (interfaceC12506e != null) {
            interfaceC12506e.mo56299a();
            this.f53051j = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m56335d() {
        Activity activityM56361b = m56361b();
        String netType = activityM56361b != null ? SystemUtils.getNetType(activityM56361b.getBaseContext()) : "";
        HMSLog.m57339i("UpdateWizard", "current network is " + netType);
        if (!"WIFI".equals(netType)) {
            mo56316a(C12523t.class);
            HMSLog.m57339i("UpdateWizard", "current network is not wifi");
        } else {
            mo56316a(C12526w.class);
            m56337f();
            HMSLog.m57339i("UpdateWizard", "current network is wifi");
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m56336e() {
        if (m56360a(false)) {
            m56356a(8, this.f53074f);
        } else {
            m56363c(8, this.f53074f);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m56337f() {
        Activity activityM56361b = m56361b();
        if (activityM56361b == null || activityM56361b.isFinishing()) {
            mo56316a(C12503c0.class);
        } else if (m56332a(activityM56361b)) {
            m56334c();
            C12502c c12502c = new C12502c(new C12504d(activityM56361b));
            this.f53051j = c12502c;
            c12502c.mo56300a(this, this.f53052k);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m56338g() {
        m56363c(13, this.f53074f);
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return 2006;
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12517n, com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity activity) {
        super.onBridgeActivityCreate(activity);
        if (this.f53071c == null) {
            return;
        }
        this.f53074f = 6;
        if (m56332a(activity)) {
            if (this.f53071c.isNeedConfirm() && !TextUtils.isEmpty(this.f53076h)) {
                mo56316a(C12528y.class);
            } else {
                mo56316a(C12520q.class);
                m56329a(this);
            }
        }
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12517n, com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        m56334c();
        super.onBridgeActivityDestroy();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int i, int i2, Intent intent) {
        IBridgeActivityDelegate iBridgeActivityDelegate;
        if (this.f53073e && (iBridgeActivityDelegate = this.f53070b) != null) {
            return iBridgeActivityDelegate.onBridgeActivityResult(i, i2, intent);
        }
        if (this.f53074f != 6 || i != getRequestCode()) {
            return false;
        }
        if (m56359a(this.f53075g, this.f53077i)) {
            m56363c(0, this.f53074f);
            return true;
        }
        m56336e();
        return true;
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12517n, com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int i, KeyEvent keyEvent) {
        IBridgeActivityDelegate iBridgeActivityDelegate;
        if (this.f53073e && (iBridgeActivityDelegate = this.f53070b) != null) {
            iBridgeActivityDelegate.onKeyUp(i, keyEvent);
            return;
        }
        if (4 == i) {
            HMSLog.m57339i("UpdateWizard", "In onKeyUp, Call finish.");
            Activity activityM56361b = m56361b();
            if (activityM56361b == null || activityM56361b.isFinishing()) {
                return;
            }
            activityM56361b.setResult(0, null);
            activityM56361b.finish();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Uri m56325a(Context context, File file) {
        PackageManagerHelper packageManagerHelper = new PackageManagerHelper(context);
        String packageName = context.getPackageName();
        String str = packageName + UpdateProvider.AUTHORITIES_SUFFIX;
        return (context.getApplicationInfo().targetSdkVersion <= 23 && !packageManagerHelper.hasProvider(packageName, str)) ? Uri.fromFile(file) : UpdateProvider.getUriForFile(context, str, file);
    }

    /* JADX INFO: renamed from: a */
    public static void m56327a(InterfaceC12508f interfaceC12508f, int i, C12510g c12510g) {
        if (interfaceC12508f != null) {
            new Handler(Looper.getMainLooper()).post(new a(interfaceC12508f, i, c12510g));
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m56332a(Activity activity) {
        if (HMSPackageManager.getInstance(activity).isApkUpdateNecessary(this.f53071c.m57358c())) {
            return true;
        }
        m56355a();
        SystemManager.getInstance().notifyUpdateResult(0);
        return false;
    }

    @Override // com.huawei.hms.availableupdate.InterfaceC12508f
    /* JADX INFO: renamed from: a */
    public void mo56302a(int i, C12510g c12510g) {
        HMSLog.m57339i("UpdateWizard", "Enter onCheckUpdate, status: " + C12511h.m56340a(i));
        if (i != 1000) {
            switch (i) {
                case AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS /* 1201 */:
                case AMapException.CODE_AMAP_SERVICE_ILLEGAL_REQUEST /* 1202 */:
                case AMapException.CODE_AMAP_SERVICE_UNKNOWN_ERROR /* 1203 */:
                    mo56316a(C12501b0.class);
                    break;
                default:
                    mo56316a(C12501b0.class);
                    break;
            }
        }
        this.f53052k = c12510g;
        m56335d();
    }

    @Override // com.huawei.hms.availableupdate.InterfaceC12508f
    /* JADX INFO: renamed from: a */
    public void mo56301a(int i, int i2, int i3, File file) {
        HMSLog.m57339i("UpdateWizard", "Enter onDownloadPackage, status: " + C12511h.m56340a(i) + ", reveived: " + i2 + ", total: " + i3);
        if (i == 2000) {
            m56355a();
            if (file == null) {
                m56336e();
                return;
            } else if (FileUtil.verifyHash(this.f53052k.f53063e, file)) {
                m56331a(file);
                return;
            } else {
                HMSLog.m57339i("UpdateWizard", "Hash value mismatch for download file");
            }
        }
        if (i == 2100) {
            AbstractC12518o abstractC12518o = this.f53072d;
            if (abstractC12518o == null || !(abstractC12518o instanceof C12526w)) {
                return;
            }
            int i4 = (i2 < 0 || i3 <= 0) ? 0 : (int) ((((long) i2) * 100) / ((long) i3));
            this.f53053l = i4;
            ((C12526w) abstractC12518o).m56379b(i4);
            return;
        }
        if (i != 2101) {
            switch (i) {
                case 2201:
                    mo56316a(C12503c0.class);
                    break;
                case 2202:
                    mo56316a(C12524u.class);
                    break;
                case 2203:
                case 2204:
                    mo56316a(C12505d0.class);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m56331a(File file) {
        Activity activityM56361b = m56361b();
        if (activityM56361b == null || activityM56361b.isFinishing()) {
            return;
        }
        Uri uriM56325a = m56325a(activityM56361b, file);
        if (uriM56325a == null) {
            HMSLog.m57337e("UpdateWizard", "In startInstaller, Failed to creates a Uri from a file.");
            m56336e();
            return;
        }
        if (m56332a(activityM56361b)) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uriM56325a, AdBaseConstants.MIME_APK);
            intent.setFlags(3);
            intent.putExtra("android.intent.extra.NOT_UNKNOWN_SOURCE", true);
            try {
                activityM56361b.startActivityForResult(intent, getRequestCode());
            } catch (ActivityNotFoundException e) {
                HMSLog.m57337e("UpdateWizard", "In startInstaller, Failed to start package installer." + e.getMessage());
                m56336e();
            }
        }
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12517n
    /* JADX INFO: renamed from: a */
    public void mo56330a(AbstractC12518o abstractC12518o) {
        HMSLog.m57339i("UpdateWizard", "Enter onCancel.");
        if (abstractC12518o instanceof C12528y) {
            m56338g();
            return;
        }
        if (abstractC12518o instanceof C12520q) {
            m56334c();
            m56338g();
            return;
        }
        if (abstractC12518o instanceof C12526w) {
            m56334c();
            mo56316a(C12525v.class);
            return;
        }
        if (abstractC12518o instanceof C12525v) {
            mo56316a(C12526w.class);
            m56337f();
        } else if (abstractC12518o instanceof C12524u) {
            m56338g();
        } else if (abstractC12518o instanceof C12523t) {
            m56338g();
        } else {
            m56336e();
        }
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12517n
    /* JADX INFO: renamed from: a */
    public void mo56316a(Class<? extends AbstractC12518o> cls) {
        if (m56332a(m56361b())) {
            m56355a();
            try {
                AbstractC12518o abstractC12518oNewInstance = cls.newInstance();
                if (!TextUtils.isEmpty(this.f53076h) && (abstractC12518oNewInstance instanceof C12528y)) {
                    String string = ResourceLoaderUtil.getString("hms_update_title");
                    this.f53076h = string;
                    ((C12528y) abstractC12518oNewInstance).m56383a(string);
                }
                int i = this.f53053l;
                if (i > 0 && (abstractC12518oNewInstance instanceof C12526w)) {
                    ((C12526w) abstractC12518oNewInstance).m56378a(i);
                }
                abstractC12518oNewInstance.m56366a(this);
                this.f53072d = abstractC12518oNewInstance;
            } catch (IllegalAccessException e) {
                e = e;
                HMSLog.m57337e("UpdateWizard", "In showDialog, Failed to show the dialog." + e.getMessage());
            } catch (IllegalStateException e2) {
                e = e2;
                HMSLog.m57337e("UpdateWizard", "In showDialog, Failed to show the dialog." + e.getMessage());
            } catch (InstantiationException e3) {
                e = e3;
                HMSLog.m57337e("UpdateWizard", "In showDialog, Failed to show the dialog." + e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m56329a(InterfaceC12508f interfaceC12508f) {
        if (interfaceC12508f == null) {
            return;
        }
        Activity activityM56361b = m56361b();
        if (activityM56361b != null && !activityM56361b.isFinishing()) {
            if (m56332a(activityM56361b)) {
                UpdateSdkAPI.checkTargetAppUpdate(activityM56361b, this.f53071c.m57357b(), new b(interfaceC12508f));
                return;
            }
            return;
        }
        m56327a(interfaceC12508f, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, (C12510g) null);
    }

    /* JADX INFO: renamed from: a */
    public final void m56328a(Intent intent, InterfaceC12508f interfaceC12508f) {
        try {
            int intExtra = intent.getIntExtra("status", -99);
            HMSLog.m57339i("UpdateWizard", "CheckUpdateCallBack status is " + intExtra);
            String stringExtra = intent.getStringExtra(UpdateKey.FAIL_REASON);
            if (!TextUtils.isEmpty(stringExtra)) {
                HMSLog.m57337e("UpdateWizard", "checkTargetAppUpdate reason is " + stringExtra);
            }
            if (intExtra != 7) {
                if (intExtra == 3) {
                    m56327a(interfaceC12508f, AMapException.CODE_AMAP_SERVICE_ILLEGAL_REQUEST, (C12510g) null);
                    return;
                } else {
                    m56327a(interfaceC12508f, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, (C12510g) null);
                    return;
                }
            }
            Serializable serializableExtra = intent.getSerializableExtra(UpdateKey.INFO);
            if (serializableExtra instanceof ApkUpgradeInfo) {
                ApkUpgradeInfo apkUpgradeInfo = (ApkUpgradeInfo) serializableExtra;
                String package_ = apkUpgradeInfo.getPackage_();
                int versionCode_ = apkUpgradeInfo.getVersionCode_();
                String downurl_ = apkUpgradeInfo.getDownurl_();
                int size_ = apkUpgradeInfo.getSize_();
                String sha256_ = apkUpgradeInfo.getSha256_();
                if (!TextUtils.isEmpty(package_) && package_.equals(this.f53071c.m57357b())) {
                    if (versionCode_ < this.f53071c.m57358c()) {
                        HMSLog.m57337e("UpdateWizard", "CheckUpdateCallBack versionCode is " + versionCode_ + "bean.getClientVersionCode() is " + this.f53071c.m57358c());
                        m56327a(interfaceC12508f, AMapException.CODE_AMAP_SERVICE_UNKNOWN_ERROR, (C12510g) null);
                        return;
                    }
                    if (!TextUtils.isEmpty(downurl_) && !TextUtils.isEmpty(sha256_)) {
                        m56327a(interfaceC12508f, 1000, new C12510g(package_, versionCode_, downurl_, size_, sha256_));
                        return;
                    } else {
                        m56327a(interfaceC12508f, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, (C12510g) null);
                        return;
                    }
                }
                m56327a(interfaceC12508f, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, (C12510g) null);
            }
        } catch (Exception e) {
            HMSLog.m57337e("UpdateWizard", "intent has some error" + e.getMessage());
            m56327a(interfaceC12508f, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, (C12510g) null);
        }
    }
}
