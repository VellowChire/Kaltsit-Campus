package com.huawei.hms.availableupdate;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.common.PackageConstants;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.p859ui.UpdateBean;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.ResourceLoaderUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.huawei.hms.availableupdate.x */
/* JADX INFO: compiled from: HiappWizard.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12527x extends AbstractC12517n {
    @Override // com.huawei.hms.availableupdate.AbstractC12517n
    /* JADX INFO: renamed from: a */
    public void mo56330a(AbstractC12518o abstractC12518o) {
        HMSLog.m57339i("HiappWizard", "Enter onCancel.");
        if (abstractC12518o instanceof C12528y) {
            m56382d();
        }
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12517n
    /* JADX INFO: renamed from: b */
    public void mo56333b(AbstractC12518o abstractC12518o) {
        HMSLog.m57339i("HiappWizard", "Enter onDoWork.");
        if (abstractC12518o instanceof C12528y) {
            abstractC12518o.m56367b();
            if (m56381c()) {
                return;
            }
            if (m56360a(false)) {
                m56356a(8, this.f53074f);
            } else {
                m56363c(8, this.f53074f);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m56381c() {
        Activity activityM56361b = m56361b();
        if (activityM56361b == null || activityM56361b.isFinishing() || TextUtils.isEmpty(this.f53075g)) {
            return false;
        }
        try {
            Intent intent = new Intent();
            intent.setAction("com.huawei.appmarket.intent.action.AppDetail");
            intent.putExtra("APP_PACKAGENAME", this.f53075g);
            if (SystemUtils.isTVDevice()) {
                int packageVersionCode = new PackageManagerHelper(activityM56361b).getPackageVersionCode("com.hisilicon.android.hiRMService");
                HMSLog.m57339i("HiappWizard", "version " + packageVersionCode);
                if (packageVersionCode == 1) {
                    HMSLog.m57339i("HiappWizard", "startActivity");
                    intent.addFlags(268435456);
                    m56380a(intent);
                    activityM56361b.startActivity(intent);
                    return true;
                }
            }
            HMSLog.m57339i("HiappWizard", "startActivityForResult");
            m56380a(intent);
            activityM56361b.startActivityForResult(intent, getRequestCode());
            return true;
        } catch (ActivityNotFoundException unused) {
            HMSLog.m57337e("HiappWizard", "can not open hiapp");
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m56382d() {
        m56363c(13, this.f53074f);
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return 2005;
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12517n, com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity activity) {
        super.onBridgeActivityCreate(activity);
        UpdateBean updateBean = this.f53071c;
        if (updateBean == null) {
            return;
        }
        this.f53074f = 5;
        if (updateBean.isNeedConfirm() && !TextUtils.isEmpty(this.f53076h)) {
            mo56316a(C12528y.class);
        } else {
            if (m56381c()) {
                return;
            }
            if (m56360a(false)) {
                m56356a(8, this.f53074f);
            } else {
                m56363c(8, this.f53074f);
            }
        }
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12517n, com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        super.onBridgeActivityDestroy();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int i, int i2, Intent intent) {
        IBridgeActivityDelegate iBridgeActivityDelegate;
        if (this.f53073e && (iBridgeActivityDelegate = this.f53070b) != null) {
            return iBridgeActivityDelegate.onBridgeActivityResult(i, i2, intent);
        }
        if (this.f53074f != 5 || i != getRequestCode()) {
            return false;
        }
        if (m56359a(this.f53075g, this.f53077i)) {
            m56363c(0, this.f53074f);
            return true;
        }
        m56363c(8, this.f53074f);
        return true;
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12517n, com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
        super.onBridgeConfigurationChanged();
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12517n, com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int i, KeyEvent keyEvent) {
        IBridgeActivityDelegate iBridgeActivityDelegate;
        if (this.f53073e && (iBridgeActivityDelegate = this.f53070b) != null) {
            iBridgeActivityDelegate.onKeyUp(i, keyEvent);
            return;
        }
        if (4 == i) {
            HMSLog.m57339i("HiappWizard", "In onKeyUp, Call finish.");
            Activity activityM56361b = m56361b();
            if (activityM56361b == null || activityM56361b.isFinishing()) {
                return;
            }
            activityM56361b.setResult(0, null);
            activityM56361b.finish();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m56380a(Intent intent) {
        List<ResolveInfo> listQueryIntentActivities = m56361b().getPackageManager().queryIntentActivities(intent, 65536);
        if (listQueryIntentActivities == null || listQueryIntentActivities.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(PackageConstants.SERVICES_PACKAGE_APPMARKET_TV);
        arrayList.add(PackageConstants.SERVICES_PACKAGE_APPMARKET_CAR);
        arrayList.add(PackageConstants.SERVICES_PACKAGE_APPMARKET);
        if (listQueryIntentActivities.size() == 1) {
            return;
        }
        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
            if (arrayList.contains(resolveInfo.activityInfo.packageName)) {
                intent.setPackage(resolveInfo.activityInfo.packageName);
                return;
            }
        }
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12517n
    /* JADX INFO: renamed from: a */
    public void mo56316a(Class<? extends AbstractC12518o> cls) {
        m56355a();
        try {
            AbstractC12518o abstractC12518oNewInstance = cls.newInstance();
            if (!TextUtils.isEmpty(this.f53076h) && (abstractC12518oNewInstance instanceof C12528y)) {
                String string = ResourceLoaderUtil.getString("hms_update_title");
                this.f53076h = string;
                ((C12528y) abstractC12518oNewInstance).m56383a(string);
            }
            abstractC12518oNewInstance.m56366a(this);
            this.f53072d = abstractC12518oNewInstance;
        } catch (IllegalAccessException e) {
            e = e;
            HMSLog.m57337e("HiappWizard", "In showDialog, Failed to show the dialog." + e.getMessage());
        } catch (IllegalStateException e2) {
            e = e2;
            HMSLog.m57337e("HiappWizard", "In showDialog, Failed to show the dialog." + e.getMessage());
        } catch (InstantiationException e3) {
            e = e3;
            HMSLog.m57337e("HiappWizard", "In showDialog, Failed to show the dialog." + e.getMessage());
        }
    }
}
