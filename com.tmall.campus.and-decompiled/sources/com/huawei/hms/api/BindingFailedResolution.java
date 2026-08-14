package com.huawei.hms.api;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.view.KeyEvent;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.common.internal.BindResolveClients;
import com.huawei.hms.p858ui.AbstractDialog;
import com.huawei.hms.p858ui.AbstractPromptDialog;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.ResourceLoaderUtil;
import com.huawei.hms.utils.Util;

/* JADX INFO: loaded from: classes5.dex */
public class BindingFailedResolution implements IBridgeActivityDelegate, ServiceConnection {

    /* JADX INFO: renamed from: f */
    private static final Object f52938f = new Object();

    /* JADX INFO: renamed from: a */
    private Activity f52939a;

    /* JADX INFO: renamed from: c */
    private C12486d f52941c;

    /* JADX INFO: renamed from: b */
    private boolean f52940b = true;

    /* JADX INFO: renamed from: d */
    private Handler f52942d = null;

    /* JADX INFO: renamed from: e */
    private Handler f52943e = null;

    /* JADX INFO: renamed from: com.huawei.hms.api.BindingFailedResolution$a */
    public class C12483a implements Handler.Callback {
        public C12483a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message == null || message.what != 3) {
                return false;
            }
            BindingFailedResolution.this.m56225a(8);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.api.BindingFailedResolution$b */
    public class C12484b implements Handler.Callback {
        public C12484b() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message == null || message.what != 2) {
                return false;
            }
            HMSLog.m57337e("BindingFailedResolution", "In connect, bind core try timeout");
            BindingFailedResolution.this.m56229a(false);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.api.BindingFailedResolution$c */
    public class C12485c implements AbstractDialog.Callback {
        public C12485c() {
        }

        @Override // com.huawei.hms.ui.AbstractDialog.Callback
        public void onCancel(AbstractDialog abstractDialog) {
            BindingFailedResolution.this.f52941c = null;
            BindResolveClients.getInstance().unRegisterAll();
            BindingFailedResolution.this.m56225a(8);
        }

        @Override // com.huawei.hms.ui.AbstractDialog.Callback
        public void onDoWork(AbstractDialog abstractDialog) {
            BindingFailedResolution.this.f52941c = null;
            BindResolveClients.getInstance().unRegisterAll();
            BindingFailedResolution.this.m56225a(8);
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.api.BindingFailedResolution$d */
    public static class C12486d extends AbstractPromptDialog {
        private C12486d() {
        }

        @Override // com.huawei.hms.p858ui.AbstractDialog
        public String onGetMessageString(Context context) {
            return ResourceLoaderUtil.getString("hms_bindfaildlg_message", Util.getAppName(context, null), Util.getAppName(context, HMSPackageManager.getInstance(context).getHMSPackageName()));
        }

        @Override // com.huawei.hms.p858ui.AbstractDialog
        public String onGetPositiveButtonString(Context context) {
            return ResourceLoaderUtil.getString("hms_confirm");
        }

        public /* synthetic */ C12486d(C12483a c12483a) {
            this();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m56230b() {
        synchronized (f52938f) {
            try {
                Handler handler = this.f52942d;
                if (handler != null) {
                    handler.removeMessages(2);
                    this.f52942d = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m56231c() {
        Handler handler = this.f52942d;
        if (handler != null) {
            handler.removeMessages(2);
        } else {
            this.f52942d = new Handler(Looper.getMainLooper(), new C12484b());
        }
        this.f52942d.sendEmptyMessageDelayed(2, 5000L);
    }

    /* JADX INFO: renamed from: d */
    private void m56232d() {
        Handler handler = this.f52943e;
        if (handler != null) {
            handler.removeMessages(3);
        } else {
            this.f52943e = new Handler(Looper.getMainLooper(), new C12483a());
        }
        this.f52943e.sendEmptyMessageDelayed(3, 4000L);
    }

    /* JADX INFO: renamed from: e */
    private void m56233e() {
        Activity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        C12486d c12486d = this.f52941c;
        if (c12486d == null) {
            this.f52941c = new C12486d(null);
        } else {
            c12486d.dismiss();
        }
        HMSLog.m57339i("BindingFailedResolution", "showPromptdlg to resolve conn error");
        this.f52941c.show(activity, new C12485c());
    }

    public Activity getActivity() {
        return this.f52939a;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return 2003;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity activity) {
        this.f52939a = activity;
        C12496a.f53011b.m56273a(activity);
        m56232d();
        m56226a(activity);
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        m56230b();
        C12496a.f53011b.m56274b(this.f52939a);
        this.f52939a = null;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int i, int i2, Intent intent) {
        if (i != getRequestCode()) {
            return false;
        }
        HMSLog.m57339i("BindingFailedResolution", "onBridgeActivityResult");
        Handler handler = this.f52943e;
        if (handler != null) {
            handler.removeMessages(3);
            this.f52943e = null;
        }
        m56224a();
        return true;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
        if (this.f52941c == null) {
            return;
        }
        HMSLog.m57339i("BindingFailedResolution", "re show prompt dialog");
        m56233e();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int i, KeyEvent keyEvent) {
        HMSLog.m57339i("BindingFailedResolution", "On key up when resolve conn error");
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        m56230b();
        m56229a(true);
        Activity activity = getActivity();
        if (activity == null) {
            return;
        }
        Util.unBindServiceCatchException(activity, this);
        HMSLog.m57339i("BindingFailedResolution", "test connect success, try to reConnect and reply message");
        BindResolveClients.getInstance().notifyClientReconnect();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }

    public void onStartResult(boolean z) {
        if (getActivity() == null) {
            return;
        }
        if (z) {
            m56225a(0);
        } else {
            m56233e();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m56226a(Activity activity) {
        Intent intent = new Intent();
        intent.setClassName(HMSPackageManager.getInstance(activity.getApplicationContext()).getHMSPackageName(), HuaweiApiAvailability.ACTIVITY_NAME);
        HMSLog.m57339i("BindingFailedResolution", "onBridgeActivityCreate：try to start HMS");
        try {
            activity.startActivityForResult(intent, getRequestCode());
        } catch (Throwable th) {
            HMSLog.m57337e("BindingFailedResolution", "ActivityNotFoundException：" + th.getMessage());
            Handler handler = this.f52943e;
            if (handler != null) {
                handler.removeMessages(3);
                this.f52943e = null;
            }
            m56224a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m56229a(boolean z) {
        if (this.f52940b) {
            this.f52940b = false;
            onStartResult(z);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m56224a() {
        Activity activity = getActivity();
        if (activity == null) {
            HMSLog.m57337e("BindingFailedResolution", "In connect, bind core try fail");
            m56229a(false);
            return;
        }
        Intent intent = new Intent("com.huawei.hms.core.aidlservice");
        intent.setPackage(HMSPackageManager.getInstance(activity.getApplicationContext()).getHMSPackageName());
        synchronized (f52938f) {
            try {
                if (activity.bindService(intent, this, 1)) {
                    m56231c();
                } else {
                    HMSLog.m57337e("BindingFailedResolution", "In connect, bind core try fail");
                    m56229a(false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m56225a(int i) {
        Activity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        HMSLog.m57339i("BindingFailedResolution", "finishBridgeActivity：" + i);
        Intent intent = new Intent();
        intent.putExtra(BridgeActivity.EXTRA_RESULT, i);
        activity.setResult(-1, intent);
        activity.finish();
    }
}
