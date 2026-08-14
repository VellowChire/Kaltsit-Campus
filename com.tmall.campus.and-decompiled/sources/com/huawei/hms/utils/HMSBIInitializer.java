package com.huawei.hms.utils;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.huawei.hianalytics.process.HiAnalyticsConfig;
import com.huawei.hianalytics.process.HiAnalyticsInstance;
import com.huawei.hianalytics.process.HiAnalyticsManager;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.GrsClient;
import com.huawei.hms.framework.network.grs.IQueryUrlCallBack;
import com.huawei.hms.hatool.HmsHiAnalyticsUtils;
import com.huawei.hms.stats.C12726a;
import com.huawei.hms.stats.C12728c;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.log.HMSLog;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class HMSBIInitializer {

    /* JADX INFO: renamed from: d */
    public static final Object f53686d = new Object();

    /* JADX INFO: renamed from: e */
    public static HMSBIInitializer f53687e;

    /* JADX INFO: renamed from: f */
    public static HiAnalyticsInstance f53688f;

    /* JADX INFO: renamed from: a */
    public final Context f53689a;

    /* JADX INFO: renamed from: b */
    public AtomicBoolean f53690b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public boolean f53691c = C12728c.m57305a();

    /* JADX INFO: renamed from: com.huawei.hms.utils.HMSBIInitializer$a */
    public class C12751a implements IQueryUrlCallBack {
        public C12751a() {
        }

        @Override // com.huawei.hms.framework.network.grs.IQueryUrlCallBack
        public void onCallBackFail(int i) {
            HMSLog.m57337e("HMSBIInitializer", "get grs failed, the errorcode is " + i);
            HMSBIInitializer.this.f53690b.set(false);
        }

        @Override // com.huawei.hms.framework.network.grs.IQueryUrlCallBack
        public void onCallBackSuccess(String str) {
            if (!TextUtils.isEmpty(str)) {
                if (HMSBIInitializer.this.f53691c) {
                    HiAnalyticsConfig hiAnalyticsConfigBuild = new HiAnalyticsConfig.Builder().setEnableImei(false).setEnableUDID(false).setEnableSN(false).setCollectURL(str).build();
                    HiAnalyticsInstance unused = HMSBIInitializer.f53688f = new HiAnalyticsInstance.Builder(HMSBIInitializer.this.f53689a).setOperConf(hiAnalyticsConfigBuild).setMaintConf(new HiAnalyticsConfig.Builder().setEnableImei(false).setEnableUDID(false).setEnableSN(false).setCollectURL(str).build()).create(HiAnalyticsConstant.HA_SERVICE_TAG);
                    HMSBIInitializer.f53688f.setAppid("com.huawei.hwid");
                } else {
                    HmsHiAnalyticsUtils.init(HMSBIInitializer.this.f53689a, false, false, false, str, "com.huawei.hwid");
                }
                HMSLog.m57339i("HMSBIInitializer", "BI URL acquired successfully");
            }
            HMSBIInitializer.this.f53690b.set(false);
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.utils.HMSBIInitializer$b */
    public class AsyncTaskC12752b extends AsyncTask<String, Integer, Void> {
        public AsyncTaskC12752b() {
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(String... strArr) {
            HMSBIInitializer.this.m57367a(strArr[0]);
            return null;
        }

        public /* synthetic */ AsyncTaskC12752b(HMSBIInitializer hMSBIInitializer, C12751a c12751a) {
            this();
        }
    }

    public HMSBIInitializer(Context context) {
        this.f53689a = context;
    }

    public static HMSBIInitializer getInstance(Context context) {
        synchronized (f53686d) {
            try {
                if (f53687e == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        f53687e = new HMSBIInitializer(applicationContext);
                    } else {
                        f53687e = new HMSBIInitializer(context);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f53687e;
    }

    public HiAnalyticsInstance getAnalyticsInstance() {
        return f53688f;
    }

    public void initBI() {
        boolean initFlag = !this.f53691c ? HmsHiAnalyticsUtils.getInitFlag() : HiAnalyticsManager.getInitFlag(HiAnalyticsConstant.HA_SERVICE_TAG);
        HMSLog.m57339i("HMSBIInitializer", "Builder->biInitFlag :" + initFlag);
        if (initFlag || C12726a.m57300c(this.f53689a) || !this.f53690b.compareAndSet(false, true)) {
            return;
        }
        String issueCountryCode = GrsApp.getInstance().getIssueCountryCode(this.f53689a);
        if (!TextUtils.isEmpty(issueCountryCode)) {
            issueCountryCode = issueCountryCode.toUpperCase(Locale.ENGLISH);
        }
        if (!"UNKNOWN".equalsIgnoreCase(issueCountryCode) && !TextUtils.isEmpty(issueCountryCode)) {
            new AsyncTaskC12752b(this, null).execute(issueCountryCode);
        } else {
            HMSLog.m57337e("HMSBIInitializer", "Failed to get device issue country");
            this.f53690b.set(false);
        }
    }

    public boolean isInit() {
        return !this.f53691c ? HmsHiAnalyticsUtils.getInitFlag() : HiAnalyticsManager.getInitFlag(HiAnalyticsConstant.HA_SERVICE_TAG);
    }

    /* JADX INFO: renamed from: a */
    public final void m57367a(String str) {
        HMSLog.m57339i("HMSBIInitializer", "Start to query GRS");
        GrsBaseInfo grsBaseInfo = new GrsBaseInfo();
        grsBaseInfo.setIssueCountry(str);
        new GrsClient(this.f53689a, grsBaseInfo).ayncGetGrsUrl("com.huawei.cloud.opensdkhianalytics", "ROOT", new C12751a());
    }
}
