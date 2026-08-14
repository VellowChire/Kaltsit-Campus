package com.huawei.hms.availableupdate;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.common.util.AGCUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtils;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.p859ui.UpdateBean;
import com.huawei.hms.utils.NetWorkUtil;
import com.huawei.hms.utils.PackageManagerHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.huawei.hms.availableupdate.n */
/* JADX INFO: compiled from: AbsUpdateWizard.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12517n implements IBridgeActivityDelegate {

    /* JADX INFO: renamed from: a */
    public WeakReference<Activity> f53069a;

    /* JADX INFO: renamed from: b */
    public IBridgeActivityDelegate f53070b;

    /* JADX INFO: renamed from: c */
    public UpdateBean f53071c = null;

    /* JADX INFO: renamed from: d */
    public AbstractC12518o f53072d = null;

    /* JADX INFO: renamed from: e */
    public boolean f53073e = false;

    /* JADX INFO: renamed from: f */
    public int f53074f = -1;

    /* JADX INFO: renamed from: g */
    public String f53075g = null;

    /* JADX INFO: renamed from: h */
    public String f53076h = null;

    /* JADX INFO: renamed from: i */
    public int f53077i = 0;

    /* JADX INFO: renamed from: a */
    public static String m56354a(int i) {
        return i != 0 ? i != 5 ? i != 6 ? i != 7 ? "" : C12519p.class.getName() : C12509f0.class.getName() : C12527x.class.getName() : C12507e0.class.getName();
    }

    /* JADX INFO: renamed from: a */
    public void mo56330a(AbstractC12518o abstractC12518o) {
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo56316a(Class<? extends AbstractC12518o> cls);

    /* JADX INFO: renamed from: b */
    public Activity m56361b() {
        WeakReference<Activity> weakReference = this.f53069a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* JADX INFO: renamed from: b */
    public void mo56333b(AbstractC12518o abstractC12518o) {
    }

    /* JADX INFO: renamed from: c */
    public void m56363c(int i, int i2) {
        Activity activityM56361b = m56361b();
        if (activityM56361b == null || activityM56361b.isFinishing()) {
            return;
        }
        m56356a(i, i2);
        Intent intent = new Intent();
        intent.putExtra(BridgeActivity.EXTRA_DELEGATE_CLASS_NAME, getClass().getName());
        intent.putExtra(BridgeActivity.EXTRA_RESULT, i);
        activityM56361b.setResult(-1, intent);
        activityM56361b.finish();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity activity) {
        this.f53069a = new WeakReference<>(activity);
        if (this.f53071c == null) {
            Intent intent = activity.getIntent();
            if (intent == null) {
                return;
            }
            UpdateBean updateBean = (UpdateBean) intent.getSerializableExtra(BridgeActivity.EXTRA_DELEGATE_UPDATE_INFO);
            this.f53071c = updateBean;
            if (updateBean == null) {
                return;
            }
        }
        this.f53075g = this.f53071c.m57357b();
        this.f53076h = this.f53071c.getClientAppName();
        this.f53077i = this.f53071c.m57358c();
        this.f53071c.m57356a();
        this.f53070b = null;
        this.f53073e = false;
        this.f53074f = -1;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        IBridgeActivityDelegate iBridgeActivityDelegate;
        this.f53069a = null;
        m56355a();
        if (!this.f53073e || (iBridgeActivityDelegate = this.f53070b) == null) {
            return;
        }
        iBridgeActivityDelegate.onBridgeActivityDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
        IBridgeActivityDelegate iBridgeActivityDelegate;
        if (this.f53073e && (iBridgeActivityDelegate = this.f53070b) != null) {
            iBridgeActivityDelegate.onBridgeConfigurationChanged();
            return;
        }
        AbstractC12518o abstractC12518o = this.f53072d;
        if (abstractC12518o == null) {
            return;
        }
        Class<?> cls = abstractC12518o.getClass();
        this.f53072d.m56367b();
        this.f53072d = null;
        mo56316a((Class<? extends AbstractC12518o>) cls);
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int i, KeyEvent keyEvent) {
        IBridgeActivityDelegate iBridgeActivityDelegate;
        if (!this.f53073e || (iBridgeActivityDelegate = this.f53070b) == null) {
            return;
        }
        iBridgeActivityDelegate.onKeyUp(i, keyEvent);
    }

    /* JADX INFO: renamed from: b */
    public final String m56362b(int i, int i2) {
        String strValueOf = String.valueOf(i);
        if (i2 == 0) {
            return "0000" + strValueOf;
        }
        if (i2 == 5) {
            return "5000" + strValueOf;
        }
        if (i2 != 6) {
            return strValueOf;
        }
        return "4000" + strValueOf;
    }

    /* JADX INFO: renamed from: a */
    public void m56355a() {
        AbstractC12518o abstractC12518o = this.f53072d;
        if (abstractC12518o == null) {
            return;
        }
        try {
            abstractC12518o.m56367b();
            this.f53072d = null;
        } catch (IllegalStateException e) {
            HMSLog.m57337e("AbsUpdateWizard", "In dismissDialog, Failed to dismiss the dialog." + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m56356a(int i, int i2) {
        if (!SystemUtils.isChinaROM()) {
            HMSLog.m57339i("AbsUpdateWizard", "not ChinaROM ");
            return;
        }
        Activity activityM56361b = m56361b();
        if (activityM56361b == null || activityM56361b.isFinishing()) {
            return;
        }
        int packageVersionCode = new PackageManagerHelper(activityM56361b).getPackageVersionCode(this.f53075g);
        HashMap map = new HashMap();
        map.put("package", activityM56361b.getPackageName());
        map.put(HiAnalyticsConstant.BI_KEY_TARGET_PACKAGE, this.f53075g);
        map.put(HiAnalyticsConstant.BI_KEY_TARGET_VER, String.valueOf(packageVersionCode));
        map.put("sdk_ver", String.valueOf(50200300));
        map.put("app_id", AGCUtils.getAppId(activityM56361b));
        map.put(HiAnalyticsConstant.BI_KEY_TRIGGER_API, "core.connnect");
        map.put(HiAnalyticsConstant.BI_KEY_UPDATE_TYPE, String.valueOf(i2));
        map.put(HiAnalyticsConstant.BI_KEY_NET_TYPE, String.valueOf(NetWorkUtil.getNetworkType(activityM56361b)));
        map.put("result", m56362b(i, i2));
        HiAnalyticsUtils.getInstance().onEvent(activityM56361b, HiAnalyticsConstant.BI_TYPE_UPDATE, map);
    }

    /* JADX INFO: renamed from: a */
    public boolean m56360a(boolean z) {
        Activity activityM56361b = m56361b();
        boolean z2 = false;
        if (activityM56361b == null) {
            return false;
        }
        ArrayList typeList = this.f53071c.getTypeList();
        if (typeList.size() > 0) {
            typeList.remove(0);
        }
        if (this.f53070b == null) {
            m56358a(typeList);
        }
        if (this.f53070b != null) {
            z2 = true;
            this.f53073e = true;
            this.f53071c.setTypeList(typeList);
            this.f53071c.setNeedConfirm(z);
            IBridgeActivityDelegate iBridgeActivityDelegate = this.f53070b;
            if (iBridgeActivityDelegate instanceof AbstractC12517n) {
                ((AbstractC12517n) iBridgeActivityDelegate).m56357a(this.f53071c);
            }
            this.f53070b.onBridgeActivityCreate(activityM56361b);
        }
        return z2;
    }

    /* JADX INFO: renamed from: a */
    public final void m56358a(ArrayList arrayList) {
        String strM56354a = (arrayList == null || arrayList.size() <= 0) ? null : m56354a(((Integer) arrayList.get(0)).intValue());
        if (strM56354a == null) {
            return;
        }
        try {
            this.f53070b = (IBridgeActivityDelegate) Class.forName(strM56354a).asSubclass(IBridgeActivityDelegate.class).newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            HMSLog.m57337e("AbsUpdateWizard", "getBridgeActivityDelegate error" + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m56357a(UpdateBean updateBean) {
        this.f53071c = updateBean;
    }

    /* JADX INFO: renamed from: a */
    public boolean m56359a(String str, int i) {
        Activity activityM56361b;
        return (TextUtils.isEmpty(str) || (activityM56361b = m56361b()) == null || activityM56361b.isFinishing() || new PackageManagerHelper(activityM56361b).getPackageVersionCode(str) < i) ? false : true;
    }
}
