package com.huawei.hms.availableupdate;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.p859ui.UpdateBean;
import com.huawei.hms.utils.ResourceLoaderUtil;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.huawei.hms.availableupdate.p */
/* JADX INFO: compiled from: AppTouchWizard.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12519p extends AbstractC12517n {
    @Override // com.huawei.hms.availableupdate.AbstractC12517n
    /* JADX INFO: renamed from: a */
    public void mo56330a(AbstractC12518o abstractC12518o) {
        HMSLog.m57339i("AppTouchWizard", "Enter onCancel.");
        if (abstractC12518o instanceof C12528y) {
            m56374d();
        }
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12517n
    /* JADX INFO: renamed from: b */
    public void mo56333b(AbstractC12518o abstractC12518o) {
        HMSLog.m57339i("AppTouchWizard", "Enter onDoWork.");
        if (abstractC12518o instanceof C12528y) {
            abstractC12518o.m56367b();
            if (m56373c()) {
                return;
            }
            m56356a(8, this.f53074f);
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m56373c() {
        Activity activityM56361b = m56361b();
        if (activityM56361b == null || activityM56361b.isFinishing() || TextUtils.isEmpty(this.f53075g)) {
            return false;
        }
        try {
            Intent intent = new Intent();
            intent.setAction("com.huawei.appmarket.intent.action.AppDetail");
            intent.putExtra("APP_PACKAGENAME", this.f53075g);
            m56372a(intent);
            activityM56361b.startActivityForResult(intent, getRequestCode());
            return true;
        } catch (ActivityNotFoundException unused) {
            HMSLog.m57337e("AppTouchWizard", "can not open AppTouch detail page");
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m56374d() {
        m56363c(13, this.f53074f);
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return 2007;
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12517n, com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity activity) {
        super.onBridgeActivityCreate(activity);
        UpdateBean updateBean = this.f53071c;
        if (updateBean == null) {
            return;
        }
        this.f53074f = 7;
        if (updateBean.isNeedConfirm() && !TextUtils.isEmpty(this.f53076h)) {
            mo56316a(C12528y.class);
        } else {
            if (m56373c()) {
                return;
            }
            m56356a(8, this.f53074f);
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
        if (this.f53074f != 7 || i != getRequestCode()) {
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
            HMSLog.m57339i("AppTouchWizard", "In onKeyUp, Call finish.");
            Activity activityM56361b = m56361b();
            if (activityM56361b == null || activityM56361b.isFinishing()) {
                return;
            }
            activityM56361b.setResult(0, null);
            activityM56361b.finish();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m56372a(Intent intent) {
        String str;
        List<ResolveInfo> listQueryIntentServices = m56361b().getPackageManager().queryIntentServices(new Intent("com.apptouch.intent.action.update_hms"), 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            str = null;
        } else {
            Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
            while (it.hasNext()) {
                ServiceInfo serviceInfo = it.next().serviceInfo;
                if (serviceInfo != null) {
                    str = serviceInfo.packageName;
                    if (!TextUtils.isEmpty(str)) {
                        break;
                    }
                }
            }
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        intent.setPackage(str);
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
            HMSLog.m57337e("AppTouchWizard", "In showDialog, Failed to show the dialog." + e.getMessage());
        } catch (IllegalStateException e2) {
            e = e2;
            HMSLog.m57337e("AppTouchWizard", "In showDialog, Failed to show the dialog." + e.getMessage());
        } catch (InstantiationException e3) {
            e = e3;
            HMSLog.m57337e("AppTouchWizard", "In showDialog, Failed to show the dialog." + e.getMessage());
        }
    }
}
