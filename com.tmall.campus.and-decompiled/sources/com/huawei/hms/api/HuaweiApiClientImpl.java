package com.huawei.hms.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiClient;
import com.huawei.hms.common.api.ConnectionPostProcessor;
import com.huawei.hms.common.internal.AutoLifecycleFragment;
import com.huawei.hms.core.aidl.C12548a;
import com.huawei.hms.core.aidl.C12549b;
import com.huawei.hms.core.aidl.C12552e;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.InterfaceC12550c;
import com.huawei.hms.core.aidl.InterfaceC12551d;
import com.huawei.hms.core.aidl.RequestHeader;
import com.huawei.hms.core.aidl.ResponseHeader;
import com.huawei.hms.support.api.PendingResultImpl;
import com.huawei.hms.support.api.ResolveResult;
import com.huawei.hms.support.api.client.ApiClient;
import com.huawei.hms.support.api.client.BundleResult;
import com.huawei.hms.support.api.client.InnerApiClient;
import com.huawei.hms.support.api.client.PendingResult;
import com.huawei.hms.support.api.client.ResultCallback;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.api.core.ConnectService;
import com.huawei.hms.support.api.entity.auth.PermissionInfo;
import com.huawei.hms.support.api.entity.auth.Scope;
import com.huawei.hms.support.api.entity.core.CheckConnectInfo;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.api.entity.core.ConnectInfo;
import com.huawei.hms.support.api.entity.core.ConnectResp;
import com.huawei.hms.support.api.entity.core.DisconnectInfo;
import com.huawei.hms.support.api.entity.core.DisconnectResp;
import com.huawei.hms.support.api.entity.core.JosGetNoticeResp;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Checker;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.UIUtil;
import com.huawei.hms.utils.Util;
import com.huawei.updatesdk.UpdateSdkAPI;
import com.huawei.updatesdk.service.appmgr.bean.ApkUpgradeInfo;
import com.huawei.updatesdk.service.otaupdate.CheckUpdateCallBack;
import com.huawei.updatesdk.service.otaupdate.UpdateKey;
import com.p1574uc.webview.export.media.MessageID;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes5.dex */
public class HuaweiApiClientImpl extends HuaweiApiClient implements InnerApiClient, ServiceConnection {

    /* JADX INFO: renamed from: B */
    private static final Object f52960B = new Object();

    /* JADX INFO: renamed from: C */
    private static final Object f52961C = new Object();
    public static final String DEFAULT_ACCOUNT = "<<default account>>";
    public static final int SIGN_IN_MODE_OPTIONAL = 2;
    public static final int SIGN_IN_MODE_REQUIRED = 1;

    /* JADX INFO: renamed from: A */
    private CheckUpdateCallBack f52962A;

    /* JADX INFO: renamed from: b */
    private final Context f52964b;

    /* JADX INFO: renamed from: c */
    private final String f52965c;

    /* JADX INFO: renamed from: d */
    private String f52966d;

    /* JADX INFO: renamed from: e */
    private String f52967e;

    /* JADX INFO: renamed from: f */
    private volatile InterfaceC12551d f52968f;

    /* JADX INFO: renamed from: g */
    private String f52969g;

    /* JADX INFO: renamed from: h */
    private WeakReference<Activity> f52970h;

    /* JADX INFO: renamed from: i */
    private WeakReference<Activity> f52971i;

    /* JADX INFO: renamed from: l */
    private List<Scope> f52974l;

    /* JADX INFO: renamed from: m */
    private List<PermissionInfo> f52975m;

    /* JADX INFO: renamed from: n */
    private Map<Api<?>, Api.ApiOptions> f52976n;

    /* JADX INFO: renamed from: o */
    private SubAppInfo f52977o;

    /* JADX INFO: renamed from: s */
    private final ReentrantLock f52981s;

    /* JADX INFO: renamed from: t */
    private final Condition f52982t;

    /* JADX INFO: renamed from: u */
    private ConnectionResult f52983u;

    /* JADX INFO: renamed from: v */
    private HuaweiApiClient.ConnectionCallbacks f52984v;

    /* JADX INFO: renamed from: w */
    private HuaweiApiClient.OnConnectionFailedListener f52985w;

    /* JADX INFO: renamed from: x */
    private Handler f52986x;

    /* JADX INFO: renamed from: y */
    private Handler f52987y;

    /* JADX INFO: renamed from: z */
    private CheckUpdatelistener f52988z;

    /* JADX INFO: renamed from: a */
    private int f52963a = -1;

    /* JADX INFO: renamed from: j */
    private boolean f52972j = false;

    /* JADX INFO: renamed from: k */
    private AtomicInteger f52973k = new AtomicInteger(1);

    /* JADX INFO: renamed from: p */
    private long f52978p = 0;

    /* JADX INFO: renamed from: q */
    private int f52979q = 0;

    /* JADX INFO: renamed from: r */
    private final Object f52980r = new Object();

    /* JADX INFO: renamed from: com.huawei.hms.api.HuaweiApiClientImpl$a */
    public class C12488a implements CheckUpdateCallBack {
        public C12488a() {
        }

        @Override // com.huawei.updatesdk.service.otaupdate.CheckUpdateCallBack
        public void onMarketInstallInfo(Intent intent) {
            if (intent != null) {
                int intExtra = intent.getIntExtra(UpdateKey.MARKET_DLD_STATUS, -99);
                HMSLog.m57339i("HuaweiApiClientImpl", "onMarketInstallInfo installState: " + intent.getIntExtra(UpdateKey.MARKET_INSTALL_STATE, -99) + ",installType: " + intent.getIntExtra(UpdateKey.MARKET_INSTALL_TYPE, -99) + ",downloadCode: " + intExtra);
            }
        }

        @Override // com.huawei.updatesdk.service.otaupdate.CheckUpdateCallBack
        public void onMarketStoreError(int i) {
            HMSLog.m57337e("HuaweiApiClientImpl", "onMarketStoreError responseCode: " + i);
        }

        @Override // com.huawei.updatesdk.service.otaupdate.CheckUpdateCallBack
        public void onUpdateInfo(Intent intent) {
            if (intent == null || HuaweiApiClientImpl.this.f52988z == null) {
                return;
            }
            try {
                int intExtra = intent.getIntExtra("status", -99);
                HMSLog.m57339i("HuaweiApiClientImpl", "onUpdateInfo status: " + intExtra + ",failcause: " + intent.getIntExtra(UpdateKey.FAIL_CODE, -99) + ",isExit: " + intent.getBooleanExtra(UpdateKey.MUST_UPDATE, false));
                if (intExtra == 7) {
                    ApkUpgradeInfo apkUpgradeInfo = (ApkUpgradeInfo) intent.getSerializableExtra(UpdateKey.INFO);
                    if (apkUpgradeInfo != null) {
                        HMSLog.m57339i("HuaweiApiClientImpl", "onUpdateInfo: " + apkUpgradeInfo.toString());
                    }
                    HuaweiApiClientImpl.this.f52988z.onResult(1);
                } else if (intExtra == 3) {
                    HuaweiApiClientImpl.this.f52988z.onResult(0);
                } else {
                    HuaweiApiClientImpl.this.f52988z.onResult(-1);
                }
                HuaweiApiClientImpl.this.f52988z = null;
            } catch (Exception e) {
                HMSLog.m57337e("HuaweiApiClientImpl", "intent has some error" + e.getMessage());
                HuaweiApiClientImpl.this.f52988z.onResult(-1);
            }
        }

        @Override // com.huawei.updatesdk.service.otaupdate.CheckUpdateCallBack
        public void onUpdateStoreError(int i) {
            HMSLog.m57337e("HuaweiApiClientImpl", "onUpdateStoreError responseCode: " + i);
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.api.HuaweiApiClientImpl$b */
    public class C12489b implements Handler.Callback {
        public C12489b() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message == null || message.what != 2) {
                return false;
            }
            HMSLog.m57337e("HuaweiApiClientImpl", "In connect, bind core service time out");
            if (HuaweiApiClientImpl.this.f52973k.get() == 5) {
                HuaweiApiClientImpl.this.m56251c(1);
                HuaweiApiClientImpl.this.m56246b();
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.api.HuaweiApiClientImpl$c */
    public class C12490c implements Handler.Callback {
        public C12490c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message == null || message.what != 3) {
                return false;
            }
            HMSLog.m57337e("HuaweiApiClientImpl", "In connect, process time out");
            if (HuaweiApiClientImpl.this.f52973k.get() == 2) {
                HuaweiApiClientImpl.this.m56251c(1);
                HuaweiApiClientImpl.this.m56246b();
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.api.HuaweiApiClientImpl$d */
    public class BinderC12491d extends InterfaceC12550c.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ResultCallback f52992a;

        public BinderC12491d(HuaweiApiClientImpl huaweiApiClientImpl, ResultCallback resultCallback) {
            this.f52992a = resultCallback;
        }

        @Override // com.huawei.hms.core.aidl.InterfaceC12550c
        public void call(C12549b c12549b) {
            if (c12549b == null) {
                HMSLog.m57339i("HuaweiApiClientImpl", "Exit asyncRequest onResult -1");
                this.f52992a.onResult(new BundleResult(-1, null));
                return;
            }
            C12552e c12552eM56409a = C12548a.m56409a(c12549b.m56415c());
            ResponseHeader responseHeader = new ResponseHeader();
            c12552eM56409a.m56425a(c12549b.f53108b, responseHeader);
            BundleResult bundleResult = new BundleResult(responseHeader.getStatusCode(), c12549b.m56412a());
            HMSLog.m57339i("HuaweiApiClientImpl", "Exit asyncRequest onResult");
            this.f52992a.onResult(bundleResult);
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.api.HuaweiApiClientImpl$e */
    public static class C12492e extends PendingResultImpl<Status, IMessageEntity> {
        public C12492e(ApiClient apiClient, String str, IMessageEntity iMessageEntity) {
            super(apiClient, str, iMessageEntity);
        }

        @Override // com.huawei.hms.support.api.PendingResultImpl
        public Status onComplete(IMessageEntity iMessageEntity) {
            return new Status(0);
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.api.HuaweiApiClientImpl$f */
    public class C12493f implements ResultCallback<ResolveResult<ConnectResp>> {

        /* JADX INFO: renamed from: com.huawei.hms.api.HuaweiApiClientImpl$f$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ ResolveResult f52994a;

            public a(ResolveResult resolveResult) {
                this.f52994a = resolveResult;
            }

            @Override // java.lang.Runnable
            public void run() {
                HuaweiApiClientImpl.this.m56243a((ResolveResult<ConnectResp>) this.f52994a);
            }
        }

        private C12493f() {
        }

        @Override // com.huawei.hms.support.api.client.ResultCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(ResolveResult<ConnectResp> resolveResult) {
            new Handler(Looper.getMainLooper()).post(new a(resolveResult));
        }

        public /* synthetic */ C12493f(HuaweiApiClientImpl huaweiApiClientImpl, C12488a c12488a) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.api.HuaweiApiClientImpl$g */
    public class C12494g implements ResultCallback<ResolveResult<DisconnectResp>> {

        /* JADX INFO: renamed from: com.huawei.hms.api.HuaweiApiClientImpl$g$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ ResolveResult f52997a;

            public a(ResolveResult resolveResult) {
                this.f52997a = resolveResult;
            }

            @Override // java.lang.Runnable
            public void run() {
                HuaweiApiClientImpl.this.m56249b((ResolveResult<DisconnectResp>) this.f52997a);
            }
        }

        private C12494g() {
        }

        @Override // com.huawei.hms.support.api.client.ResultCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(ResolveResult<DisconnectResp> resolveResult) {
            new Handler(Looper.getMainLooper()).post(new a(resolveResult));
        }

        public /* synthetic */ C12494g(HuaweiApiClientImpl huaweiApiClientImpl, C12488a c12488a) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.api.HuaweiApiClientImpl$h */
    public class C12495h implements ResultCallback<ResolveResult<JosGetNoticeResp>> {
        private C12495h() {
        }

        @Override // com.huawei.hms.support.api.client.ResultCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(ResolveResult<JosGetNoticeResp> resolveResult) {
            JosGetNoticeResp value;
            Intent noticeIntent;
            if (resolveResult == null || !resolveResult.getStatus().isSuccess() || (noticeIntent = (value = resolveResult.getValue()).getNoticeIntent()) == null || value.getStatusCode() != 0) {
                return;
            }
            HMSLog.m57339i("HuaweiApiClientImpl", "get notice has intent.");
            Activity validActivity = Util.getValidActivity((Activity) HuaweiApiClientImpl.this.f52970h.get(), HuaweiApiClientImpl.this.getTopActivity());
            if (validActivity == null) {
                HMSLog.m57337e("HuaweiApiClientImpl", "showNotice no valid activity!");
            } else {
                HuaweiApiClientImpl.this.f52972j = true;
                validActivity.startActivity(noticeIntent);
            }
        }

        public /* synthetic */ C12495h(HuaweiApiClientImpl huaweiApiClientImpl, C12488a c12488a) {
            this();
        }
    }

    public HuaweiApiClientImpl(Context context) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f52981s = reentrantLock;
        this.f52982t = reentrantLock.newCondition();
        this.f52986x = null;
        this.f52987y = null;
        this.f52988z = null;
        this.f52964b = context;
        String appId = Util.getAppId(context);
        this.f52965c = appId;
        this.f52966d = appId;
        this.f52967e = Util.getCpId(context);
    }

    /* JADX INFO: renamed from: e */
    private int m56255e() {
        int hmsVersion = Util.getHmsVersion(this.f52964b);
        if (hmsVersion != 0 && hmsVersion >= 20503000) {
            return hmsVersion;
        }
        int iM56256f = m56256f();
        if (m56258h()) {
            if (iM56256f < 20503000) {
                return 20503000;
            }
            return iM56256f;
        }
        if (iM56256f < 20600000) {
            return 20600000;
        }
        return iM56256f;
    }

    /* JADX INFO: renamed from: f */
    private int m56256f() {
        Integer num;
        int iIntValue;
        Map<Api<?>, Api.ApiOptions> apiMap = getApiMap();
        int i = 0;
        if (apiMap == null) {
            return 0;
        }
        Iterator<Api<?>> it = apiMap.keySet().iterator();
        while (it.hasNext()) {
            String apiName = it.next().getApiName();
            if (!TextUtils.isEmpty(apiName) && (num = HuaweiApiAvailability.getApiMap().get(apiName)) != null && (iIntValue = num.intValue()) > i) {
                i = iIntValue;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: g */
    private void m56257g() {
        this.f52962A = new C12488a();
    }

    /* JADX INFO: renamed from: h */
    private boolean m56258h() {
        Map<Api<?>, Api.ApiOptions> map = this.f52976n;
        if (map == null) {
            return false;
        }
        Iterator<Api<?>> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (HuaweiApiAvailability.HMS_API_NAME_GAME.equals(it.next().getApiName())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    private void m56259i() {
        Handler handler = this.f52986x;
        if (handler != null) {
            handler.removeMessages(2);
        } else {
            this.f52986x = new Handler(Looper.getMainLooper(), new C12489b());
        }
        this.f52986x.sendEmptyMessageDelayed(2, 5000L);
    }

    /* JADX INFO: renamed from: j */
    private void m56260j() {
        synchronized (f52961C) {
            try {
                Handler handler = this.f52987y;
                if (handler != null) {
                    handler.removeMessages(3);
                } else {
                    this.f52987y = new Handler(Looper.getMainLooper(), new C12490c());
                }
                HMSLog.m57334d("HuaweiApiClientImpl", "sendEmptyMessageDelayed for onConnectionResult 3 seconds. the result is : " + this.f52987y.sendEmptyMessageDelayed(3, C3774b.f5560a));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private void m56261k() {
        HMSLog.m57339i("HuaweiApiClientImpl", "Enter sendConnectApiServceRequest.");
        ConnectService.connect(this, m56250c()).setResultCallback(new C12493f(this, null));
    }

    /* JADX INFO: renamed from: l */
    private void m56262l() {
        ConnectService.disconnect(this, m56253d()).setResultCallback(new C12494g(this, null));
    }

    /* JADX INFO: renamed from: m */
    private void m56263m() {
        HMSLog.m57339i("HuaweiApiClientImpl", "Enter sendForceConnectApiServceRequest.");
        ConnectService.forceConnect(this, m56250c()).setResultCallback(new C12493f(this, null));
    }

    /* JADX INFO: renamed from: n */
    private void m56264n() {
        if (this.f52972j) {
            HMSLog.m57339i("HuaweiApiClientImpl", "Connect notice has been shown.");
        } else if (HuaweiApiAvailability.getInstance().isHuaweiMobileNoticeAvailable(this.f52964b) == 0) {
            ConnectService.getNotice(this, 0, "5.2.0.300").setResultCallback(new C12495h(this, null));
        }
    }

    /* JADX INFO: renamed from: o */
    private void m56265o() {
        Util.unBindServiceCatchException(this.f52964b, this);
        this.f52968f = null;
    }

    public int asyncRequest(Bundle bundle, String str, int i, ResultCallback<BundleResult> resultCallback) {
        HMSLog.m57339i("HuaweiApiClientImpl", "Enter asyncRequest.");
        if (resultCallback == null || str == null || bundle == null) {
            HMSLog.m57337e("HuaweiApiClientImpl", "arguments is invalid.");
            return CommonCode.ErrorCode.ARGUMENTS_INVALID;
        }
        if (!innerIsConnected()) {
            HMSLog.m57337e("HuaweiApiClientImpl", "client is unConnect.");
            return CommonCode.ErrorCode.CLIENT_API_INVALID;
        }
        C12549b c12549b = new C12549b(str, i);
        C12552e c12552eM56409a = C12548a.m56409a(c12549b.m56415c());
        c12549b.m56413a(bundle);
        RequestHeader requestHeader = new RequestHeader(getAppID(), getPackageName(), 50200300, getSessionId());
        requestHeader.setApiNameList(getApiNameList());
        c12549b.f53108b = c12552eM56409a.m56424a(requestHeader, new Bundle());
        try {
            getService().mo56416a(c12549b, new BinderC12491d(this, resultCallback));
            return 0;
        } catch (RemoteException e) {
            HMSLog.m57337e("HuaweiApiClientImpl", "remote exception:" + e.getMessage());
            return CommonCode.ErrorCode.INTERNAL_ERROR;
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void checkUpdate(Activity activity, CheckUpdatelistener checkUpdatelistener) {
        if (!Util.isAvailableLibExist(this.f52964b)) {
            HMSLog.m57339i("HuaweiApiClientImpl", "available lib does not exist.");
            return;
        }
        HMSLog.m57339i("HuaweiApiClientImpl", "Enter checkUpdate");
        if (checkUpdatelistener == null) {
            HMSLog.m57337e("HuaweiApiClientImpl", "listener is null!");
            return;
        }
        if (activity != null && !activity.isFinishing()) {
            this.f52988z = checkUpdatelistener;
            if (this.f52962A == null) {
                m56257g();
            }
            UpdateSdkAPI.checkClientOTAUpdate(activity, this.f52962A, true, 0, true);
            return;
        }
        HMSLog.m57337e("HuaweiApiClientImpl", "checkUpdate, activity is illegal: " + activity);
        checkUpdatelistener.onResult(-1);
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void connect(Activity activity) {
        HMSLog.m57339i("HuaweiApiClientImpl", "====== HMSSDK version: 50200300 ======");
        int i = this.f52973k.get();
        HMSLog.m57339i("HuaweiApiClientImpl", "Enter connect, Connection Status: " + i);
        if (i == 3 || i == 5 || i == 2 || i == 4) {
            return;
        }
        if (activity != null) {
            this.f52970h = new WeakReference<>(activity);
            this.f52971i = new WeakReference<>(activity);
        }
        this.f52966d = TextUtils.isEmpty(this.f52965c) ? Util.getAppId(this.f52964b) : this.f52965c;
        int iM56255e = m56255e();
        HMSLog.m57339i("HuaweiApiClientImpl", "connect minVersion:" + iM56255e);
        HuaweiApiAvailability.setServicesVersionCode(iM56255e);
        int iIsHuaweiMobileServicesAvailable = HuaweiMobileServicesUtil.isHuaweiMobileServicesAvailable(this.f52964b, iM56255e);
        HMSLog.m57339i("HuaweiApiClientImpl", "In connect, isHuaweiMobileServicesAvailable result: " + iIsHuaweiMobileServicesAvailable);
        this.f52979q = HMSPackageManager.getInstance(this.f52964b).getHmsVersionCode();
        if (iIsHuaweiMobileServicesAvailable != 0) {
            if (this.f52985w != null) {
                m56247b(iIsHuaweiMobileServicesAvailable);
                return;
            }
            return;
        }
        m56251c(5);
        if (this.f52968f == null) {
            m56239a();
            return;
        }
        m56251c(2);
        m56261k();
        m56260j();
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void connectForeground() {
        HMSLog.m57339i("HuaweiApiClientImpl", "====== HMSSDK version: 50200300 ======");
        int i = this.f52973k.get();
        HMSLog.m57339i("HuaweiApiClientImpl", "Enter forceConnect, Connection Status: " + i);
        if (i == 3 || i == 5 || i == 2 || i == 4) {
            return;
        }
        this.f52966d = TextUtils.isEmpty(this.f52965c) ? Util.getAppId(this.f52964b) : this.f52965c;
        m56263m();
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void disableLifeCycleManagement(Activity activity) {
        if (this.f52963a < 0) {
            throw new IllegalStateException("disableLifeCycleManagement failed");
        }
        AutoLifecycleFragment autoLifecycleFragment = AutoLifecycleFragment.getInstance(activity);
        if (autoLifecycleFragment == null) {
            return;
        }
        autoLifecycleFragment.stopAutoManage(this.f52963a);
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public PendingResult<Status> discardAndReconnect() {
        return new C12492e(this, null, null);
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void disconnect() {
        int i = this.f52973k.get();
        HMSLog.m57339i("HuaweiApiClientImpl", "Enter disconnect, Connection Status: " + i);
        if (i == 2) {
            m56251c(4);
            return;
        }
        if (i == 3) {
            m56251c(4);
            m56262l();
        } else {
            if (i != 5) {
                return;
            }
            m56240a(2);
            m56251c(4);
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public Map<Api<?>, Api.ApiOptions> getApiMap() {
        return this.f52976n;
    }

    @Override // com.huawei.hms.support.api.client.AidlApiClient
    public List<String> getApiNameList() {
        ArrayList arrayList = new ArrayList();
        Map<Api<?>, Api.ApiOptions> map = this.f52976n;
        if (map != null) {
            Iterator<Api<?>> it = map.keySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getApiName());
            }
        }
        return arrayList;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getAppID() {
        return this.f52966d;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public ConnectionResult getConnectionResult(Api<?> api) {
        if (isConnected()) {
            this.f52983u = null;
            return new ConnectionResult(0, (PendingIntent) null);
        }
        ConnectionResult connectionResult = this.f52983u;
        return connectionResult != null ? connectionResult : new ConnectionResult(13, (PendingIntent) null);
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public Context getContext() {
        return this.f52964b;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getCpID() {
        return this.f52967e;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getPackageName() {
        return this.f52964b.getPackageName();
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public List<PermissionInfo> getPermissionInfos() {
        return this.f52975m;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public List<Scope> getScopes() {
        return this.f52974l;
    }

    @Override // com.huawei.hms.support.api.client.AidlApiClient
    public InterfaceC12551d getService() {
        return this.f52968f;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getSessionId() {
        return this.f52969g;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public final SubAppInfo getSubAppInfo() {
        return this.f52977o;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public Activity getTopActivity() {
        WeakReference<Activity> weakReference = this.f52971i;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getTransportName() {
        return IPCTransport.class.getName();
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public boolean hasConnectedApi(Api<?> api) {
        return isConnected();
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public boolean hasConnectionFailureListener(HuaweiApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        Checker.checkNonNull(onConnectionFailedListener, "onConnectionFailedListener should not be null");
        synchronized (this.f52980r) {
            try {
                return this.f52985w == onConnectionFailedListener;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public boolean hasConnectionSuccessListener(HuaweiApiClient.ConnectionCallbacks connectionCallbacks) {
        Checker.checkNonNull(connectionCallbacks, "connectionCallbacksListener should not be null");
        synchronized (this.f52980r) {
            try {
                return this.f52984v == connectionCallbacks;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public ConnectionResult holdUpConnect() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("blockingConnect must not be called on the UI thread");
        }
        this.f52981s.lock();
        try {
            connect((Activity) null);
            while (isConnecting()) {
                this.f52982t.await();
            }
            if (isConnected()) {
                this.f52983u = null;
                return new ConnectionResult(0, (PendingIntent) null);
            }
            ConnectionResult connectionResult = this.f52983u;
            return connectionResult != null ? connectionResult : new ConnectionResult(13, (PendingIntent) null);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return new ConnectionResult(15, (PendingIntent) null);
        } finally {
            this.f52981s.unlock();
        }
    }

    @Override // com.huawei.hms.support.api.client.InnerApiClient
    public boolean innerIsConnected() {
        return this.f52973k.get() == 3 || this.f52973k.get() == 4;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient, com.huawei.hms.support.api.client.ApiClient
    public boolean isConnected() {
        if (this.f52979q == 0) {
            this.f52979q = HMSPackageManager.getInstance(this.f52964b).getHmsVersionCode();
        }
        if (this.f52979q >= 20504000) {
            return innerIsConnected();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f52978p;
        if (jCurrentTimeMillis > 0 && jCurrentTimeMillis < 300000) {
            return innerIsConnected();
        }
        if (!innerIsConnected()) {
            return false;
        }
        Status status = ((ResolveResult) ConnectService.checkconnect(this, new CheckConnectInfo()).awaitOnAnyThread(2000L, TimeUnit.MILLISECONDS)).getStatus();
        if (status.isSuccess()) {
            this.f52978p = System.currentTimeMillis();
            return true;
        }
        int statusCode = status.getStatusCode();
        HMSLog.m57339i("HuaweiApiClientImpl", "isConnected is false, statuscode:" + statusCode);
        if (statusCode == 907135004) {
            return false;
        }
        m56265o();
        m56251c(1);
        this.f52978p = System.currentTimeMillis();
        return false;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public boolean isConnecting() {
        int i = this.f52973k.get();
        return i == 2 || i == 5;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void onPause(Activity activity) {
        HMSLog.m57339i("HuaweiApiClientImpl", MessageID.onPause);
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void onResume(Activity activity) {
        if (activity != null) {
            HMSLog.m57339i("HuaweiApiClientImpl", "onResume");
            this.f52971i = new WeakReference<>(activity);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HMSLog.m57339i("HuaweiApiClientImpl", "Enter onServiceConnected.");
        m56240a(2);
        this.f52968f = InterfaceC12551d.a.m56418a(iBinder);
        if (this.f52968f != null) {
            if (this.f52973k.get() == 5) {
                m56251c(2);
                m56261k();
                m56260j();
                return;
            } else {
                if (this.f52973k.get() != 3) {
                    m56265o();
                    return;
                }
                return;
            }
        }
        HMSLog.m57337e("HuaweiApiClientImpl", "In onServiceConnected, mCoreService must not be null.");
        m56265o();
        m56251c(1);
        if (this.f52985w != null) {
            WeakReference<Activity> weakReference = this.f52970h;
            ConnectionResult connectionResult = new ConnectionResult(10, (weakReference == null || weakReference.get() == null) ? null : HuaweiApiAvailability.getInstance().getResolveErrorPendingIntent(this.f52970h.get(), 10));
            this.f52985w.onConnectionFailed(connectionResult);
            this.f52983u = connectionResult;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        HMSLog.m57339i("HuaweiApiClientImpl", "Enter onServiceDisconnected.");
        this.f52968f = null;
        m56251c(1);
        HuaweiApiClient.ConnectionCallbacks connectionCallbacks = this.f52984v;
        if (connectionCallbacks != null) {
            connectionCallbacks.onConnectionSuspended(1);
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void print(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void reconnect() {
        disconnect();
        connect((Activity) null);
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void removeConnectionFailureListener(HuaweiApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        Checker.checkNonNull(onConnectionFailedListener, "onConnectionFailedListener should not be null");
        synchronized (this.f52980r) {
            try {
                if (this.f52985w != onConnectionFailedListener) {
                    HMSLog.m57340w("HuaweiApiClientImpl", "unregisterConnectionFailedListener: this onConnectionFailedListener has not been registered");
                } else {
                    this.f52985w = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void removeConnectionSuccessListener(HuaweiApiClient.ConnectionCallbacks connectionCallbacks) {
        Checker.checkNonNull(connectionCallbacks, "connectionCallbacksListener should not be null");
        synchronized (this.f52980r) {
            try {
                if (this.f52984v != connectionCallbacks) {
                    HMSLog.m57340w("HuaweiApiClientImpl", "unregisterConnectionCallback: this connectionCallbacksListener has not been registered");
                } else {
                    this.f52984v = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setApiMap(Map<Api<?>, Api.ApiOptions> map) {
        this.f52976n = map;
    }

    public void setAutoLifecycleClientId(int i) {
        this.f52963a = i;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void setConnectionCallbacks(HuaweiApiClient.ConnectionCallbacks connectionCallbacks) {
        this.f52984v = connectionCallbacks;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void setConnectionFailedListener(HuaweiApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this.f52985w = onConnectionFailedListener;
    }

    public void setHasShowNotice(boolean z) {
        this.f52972j = z;
    }

    public void setPermissionInfos(List<PermissionInfo> list) {
        this.f52975m = list;
    }

    public void setScopes(List<Scope> list) {
        this.f52974l = list;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public boolean setSubAppInfo(SubAppInfo subAppInfo) {
        HMSLog.m57339i("HuaweiApiClientImpl", "Enter setSubAppInfo");
        if (subAppInfo == null) {
            HMSLog.m57337e("HuaweiApiClientImpl", "subAppInfo is null");
            return false;
        }
        String subAppID = subAppInfo.getSubAppID();
        if (TextUtils.isEmpty(subAppID)) {
            HMSLog.m57337e("HuaweiApiClientImpl", "subAppId is empty");
            return false;
        }
        if (subAppID.equals(TextUtils.isEmpty(this.f52965c) ? Util.getAppId(this.f52964b) : this.f52965c)) {
            HMSLog.m57337e("HuaweiApiClientImpl", "subAppId is host appid");
            return false;
        }
        this.f52977o = new SubAppInfo(subAppInfo);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m56251c(int i) {
        this.f52973k.set(i);
        if (i == 1 || i == 3 || i == 2) {
            this.f52981s.lock();
            try {
                this.f52982t.signalAll();
            } finally {
                this.f52981s.unlock();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private DisconnectInfo m56253d() {
        ArrayList arrayList = new ArrayList();
        Map<Api<?>, Api.ApiOptions> map = this.f52976n;
        if (map != null) {
            Iterator<Api<?>> it = map.keySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getApiName());
            }
        }
        return new DisconnectInfo(this.f52974l, arrayList);
    }

    /* JADX INFO: renamed from: b */
    private void m56247b(int i) {
        PendingIntent resolveErrorPendingIntent;
        WeakReference<Activity> weakReference = this.f52970h;
        if (weakReference == null || weakReference.get() == null) {
            resolveErrorPendingIntent = null;
        } else {
            resolveErrorPendingIntent = HuaweiApiAvailability.getInstance().getResolveErrorPendingIntent(this.f52970h.get(), i);
            HMSLog.m57339i("HuaweiApiClientImpl", "connect 2.0 fail: " + i);
        }
        ConnectionResult connectionResult = new ConnectionResult(i, resolveErrorPendingIntent);
        this.f52985w.onConnectionFailed(connectionResult);
        this.f52983u = connectionResult;
    }

    /* JADX INFO: renamed from: a */
    private void m56239a() {
        Intent intent = new Intent("com.huawei.hms.core.aidlservice");
        HMSPackageManager.getInstance(this.f52964b).refresh();
        intent.setPackage(HMSPackageManager.getInstance(this.f52964b).getHMSPackageName());
        synchronized (f52960B) {
            try {
                if (this.f52964b.bindService(intent, this, 1)) {
                    m56259i();
                    return;
                }
                m56251c(1);
                HMSLog.m57337e("HuaweiApiClientImpl", "In connect, bind core service fail");
                m56246b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private ConnectInfo m56250c() {
        String packageSignature = new PackageManagerHelper(this.f52964b).getPackageSignature(this.f52964b.getPackageName());
        if (packageSignature == null) {
            packageSignature = "";
        }
        SubAppInfo subAppInfo = this.f52977o;
        return new ConnectInfo(getApiNameList(), this.f52974l, packageSignature, subAppInfo == null ? null : subAppInfo.getSubAppID());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m56246b() {
        m56265o();
        if (this.f52985w != null) {
            int i = UIUtil.isBackground(this.f52964b) ? 7 : 6;
            WeakReference<Activity> weakReference = this.f52970h;
            ConnectionResult connectionResult = new ConnectionResult(i, (weakReference == null || weakReference.get() == null) ? null : HuaweiApiAvailability.getInstance().getResolveErrorPendingIntent(this.f52970h.get(), i));
            this.f52985w.onConnectionFailed(connectionResult);
            this.f52983u = connectionResult;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m56240a(int i) {
        if (i == 2) {
            synchronized (f52960B) {
                try {
                    Handler handler = this.f52986x;
                    if (handler != null) {
                        handler.removeMessages(i);
                        this.f52986x = null;
                    }
                } finally {
                }
            }
        }
        if (i == 3) {
            synchronized (f52961C) {
                try {
                    Handler handler2 = this.f52987y;
                    if (handler2 != null) {
                        handler2.removeMessages(i);
                        this.f52987y = null;
                    }
                } finally {
                }
            }
        }
        synchronized (f52960B) {
            try {
                Handler handler3 = this.f52986x;
                if (handler3 != null) {
                    handler3.removeMessages(2);
                    this.f52986x = null;
                }
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m56249b(ResolveResult<DisconnectResp> resolveResult) {
        HMSLog.m57339i("HuaweiApiClientImpl", "Enter onDisconnectionResult, disconnect from server result: " + resolveResult.getStatus().getStatusCode());
        m56265o();
        m56251c(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m56243a(ResolveResult<ConnectResp> resolveResult) {
        HMSLog.m57339i("HuaweiApiClientImpl", "Enter onConnectionResult");
        if (this.f52968f != null && this.f52973k.get() == 2) {
            m56240a(3);
            ConnectResp value = resolveResult.getValue();
            if (value != null) {
                this.f52969g = value.sessionId;
            }
            SubAppInfo subAppInfo = this.f52977o;
            PendingIntent resolveErrorPendingIntent = null;
            String subAppID = subAppInfo == null ? null : subAppInfo.getSubAppID();
            if (!TextUtils.isEmpty(subAppID)) {
                this.f52966d = subAppID;
            }
            int statusCode = resolveResult.getStatus().getStatusCode();
            HMSLog.m57339i("HuaweiApiClientImpl", "Enter onConnectionResult, connect to server result: " + statusCode);
            if (Status.SUCCESS.equals(resolveResult.getStatus())) {
                if (resolveResult.getValue() != null) {
                    ProtocolNegotiate.getInstance().negotiate(resolveResult.getValue().protocolVersion);
                }
                m56251c(3);
                this.f52983u = null;
                HuaweiApiClient.ConnectionCallbacks connectionCallbacks = this.f52984v;
                if (connectionCallbacks != null) {
                    connectionCallbacks.onConnected();
                }
                if (this.f52970h != null) {
                    m56264n();
                }
                for (Map.Entry<Api<?>, Api.ApiOptions> entry : getApiMap().entrySet()) {
                    if (entry.getKey().getmConnetctPostList() != null && !entry.getKey().getmConnetctPostList().isEmpty()) {
                        HMSLog.m57339i("HuaweiApiClientImpl", "Enter onConnectionResult, get the ConnetctPostList ");
                        for (ConnectionPostProcessor connectionPostProcessor : entry.getKey().getmConnetctPostList()) {
                            HMSLog.m57339i("HuaweiApiClientImpl", "Enter onConnectionResult, processor.run");
                            connectionPostProcessor.run(this, this.f52970h);
                        }
                    }
                }
                return;
            }
            if (resolveResult.getStatus() != null && resolveResult.getStatus().getStatusCode() == 1001) {
                m56265o();
                m56251c(1);
                HuaweiApiClient.ConnectionCallbacks connectionCallbacks2 = this.f52984v;
                if (connectionCallbacks2 != null) {
                    connectionCallbacks2.onConnectionSuspended(3);
                    return;
                }
                return;
            }
            m56265o();
            m56251c(1);
            if (this.f52985w != null) {
                WeakReference<Activity> weakReference = this.f52970h;
                if (weakReference != null && weakReference.get() != null) {
                    resolveErrorPendingIntent = HuaweiApiAvailability.getInstance().getResolveErrorPendingIntent(this.f52970h.get(), statusCode);
                }
                ConnectionResult connectionResult = new ConnectionResult(statusCode, resolveErrorPendingIntent);
                this.f52985w.onConnectionFailed(connectionResult);
                this.f52983u = connectionResult;
                return;
            }
            return;
        }
        HMSLog.m57337e("HuaweiApiClientImpl", "Invalid onConnectionResult");
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void connect(int i) {
        connect((Activity) null);
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public ConnectionResult holdUpConnect(long j, TimeUnit timeUnit) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.f52981s.lock();
            try {
                connect((Activity) null);
                long nanos = timeUnit.toNanos(j);
                while (isConnecting()) {
                    if (nanos <= 0) {
                        disconnect();
                        return new ConnectionResult(14, (PendingIntent) null);
                    }
                    nanos = this.f52982t.awaitNanos(nanos);
                }
                if (isConnected()) {
                    this.f52983u = null;
                    return new ConnectionResult(0, (PendingIntent) null);
                }
                ConnectionResult connectionResult = this.f52983u;
                return connectionResult != null ? connectionResult : new ConnectionResult(13, (PendingIntent) null);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, (PendingIntent) null);
            } finally {
                this.f52981s.unlock();
            }
        }
        throw new IllegalStateException("blockingConnect must not be called on the UI thread");
    }
}
