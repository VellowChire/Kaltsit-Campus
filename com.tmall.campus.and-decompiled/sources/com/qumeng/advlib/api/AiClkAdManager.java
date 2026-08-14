package com.qumeng.advlib.api;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.qumeng.advlib.common.C17418e;
import com.qumeng.advlib.core.C17423a;
import com.qumeng.advlib.core.C17425c;
import com.qumeng.advlib.core.IMultiAdObject;
import com.qumeng.advlib.core.IMultiAdRequest;
import com.qumeng.advlib.core.QMConfig;
import com.qumeng.advlib.open.JFIdentifierManager;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p1609qm.p1610qm.p1611qm.qma.C25844a;
import p1609qm.p1610qm.qma.C25849e;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class AiClkAdManager {
    private static volatile AiClkAdManager sManager;
    private final AtomicBoolean isInit = new AtomicBoolean(false);
    private final AtomicBoolean isInitialized = new AtomicBoolean(false);
    private C17423a mFactory;
    private QMConfig mQmConfig;

    /* JADX INFO: renamed from: com.qumeng.advlib.api.AiClkAdManager$a */
    public class RunnableC17412a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ QMConfig f64871a;

        public RunnableC17412a(QMConfig qMConfig) {
            this.f64871a = qMConfig;
        }

        @Override // java.lang.Runnable
        public void run() {
            AiClkAdManager.this.executeInit(this.f64871a, false);
        }
    }

    /* JADX INFO: renamed from: com.qumeng.advlib.api.AiClkAdManager$b */
    public class C17413b implements C25849e.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ QMConfig f64873a;

        public C17413b(QMConfig qMConfig) {
            this.f64873a = qMConfig;
        }

        @Override // p1609qm.p1610qm.qma.C25849e.b
        /* JADX INFO: renamed from: a */
        public void mo76294a() {
            AiClkAdManager.this.mFactory = C17423a.m76382a(this.f64873a);
            C25844a.m86792a().m86803c(this.f64873a.getContext());
            AiClkAdManager.this.performInitSuccess(this.f64873a);
        }
    }

    private AiClkAdManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeInit(QMConfig qMConfig, boolean z) {
        new C25849e().m86829a(qMConfig, new C17413b(qMConfig), z);
    }

    public static AiClkAdManager getInstance() {
        if (sManager == null) {
            synchronized (AiClkAdManager.class) {
                try {
                    if (sManager == null) {
                        sManager = new AiClkAdManager();
                    }
                } finally {
                }
            }
        }
        return sManager;
    }

    public static String getSdkVersion() {
        return "3.481.10.447";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void performInitSuccess(QMConfig qMConfig) {
        this.isInitialized.set(true);
        if (qMConfig == null || qMConfig.getSdkInitListener() == null) {
            return;
        }
        qMConfig.getSdkInitListener().onSdkInitCompleted();
    }

    private void setCanUseOaid(QMConfig qMConfig) {
        try {
            JFIdentifierManager.getInstance().setIsCanUseOaid(qMConfig.getContext(), qMConfig.getCustomControl() == null || qMConfig.getCustomControl().isCanUseOaid());
        } catch (Throwable unused) {
        }
    }

    @Deprecated
    public void appListFromClientNotice() {
        C17423a c17423a = this.mFactory;
        if (c17423a == null) {
            Log.i("aiclk", "aiclk ad not init");
        } else {
            c17423a.appListFromClientNotice();
        }
    }

    public void asyncInit(QMConfig qMConfig) {
        if (this.isInit.getAndSet(true)) {
            return;
        }
        C25844a.m86792a().m86801a(false, qMConfig.isDebug());
        this.mQmConfig = qMConfig;
        JFIdentifierManager.getInstance().setOaid(qMConfig.getCustomControl() != null ? qMConfig.getCustomControl().getOaid() : "");
        setCanUseOaid(qMConfig);
        C17418e.m76351a(new RunnableC17412a(qMConfig));
    }

    public void closeInteractionAd(IMultiAdObject iMultiAdObject) {
        C17425c.m76389a(iMultiAdObject);
    }

    public IMultiAdRequest createAdRequest() {
        if (this.mFactory == null) {
            Log.i("aiclk", "aiclk ad not init");
            return null;
        }
        JFIdentifierManager.getInstance().acquireOAID(this.mQmConfig.getContext());
        return this.mFactory.createNativeMultiAdRequest();
    }

    @Deprecated
    public void init(Context context, String str) {
        init(new QMConfig.Builder().build(context));
    }

    public boolean isInitialized() {
        return this.isInitialized.get();
    }

    public void setAppList(List<PackageInfo> list) {
        C17423a c17423a = this.mFactory;
        if (c17423a == null) {
            Log.i("aiclk", "aiclk ad not init");
        } else {
            c17423a.setAppList(list);
        }
    }

    public void setOaid(String str) {
        JFIdentifierManager.getInstance().setOaid(str);
    }

    public void setPersonalRecommend(boolean z) {
        C17425c.m76390a(z);
    }

    public void setTwistSwitch(boolean z) {
        C17425c.m76393b(z);
    }

    public void init(@NonNull QMConfig qMConfig) {
        if (this.isInit.getAndSet(true)) {
            return;
        }
        C25844a.m86792a().m86801a(true, qMConfig.isDebug());
        this.mQmConfig = qMConfig;
        JFIdentifierManager.getInstance().setOaid(qMConfig.getCustomControl() != null ? qMConfig.getCustomControl().getOaid() : "");
        setCanUseOaid(qMConfig);
        executeInit(qMConfig, true);
    }
}
