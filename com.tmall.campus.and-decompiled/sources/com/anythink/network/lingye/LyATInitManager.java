package com.anythink.network.lingye;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATDeviceUtils;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.api.MediationInitCallback;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.CJMobileAd;
import p007cj.mobile.listener.CJInitListener;

/* JADX INFO: loaded from: classes2.dex */
public class LyATInitManager extends ATInitMediation {

    /* JADX INFO: renamed from: d */
    private static final String f19646d = "LyATInitManager";

    /* JADX INFO: renamed from: e */
    private static volatile LyATInitManager f19647e;

    /* JADX INFO: renamed from: b */
    private List<MediationInitCallback> f19649b;
    public boolean mHasInit;

    /* JADX INFO: renamed from: a */
    private final Object f19648a = new Object();

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f19650c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.anythink.network.lingye.LyATInitManager$a */
    public class RunnableC5438a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ MediationInitCallback f19651a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19652b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Context f19653c;

        /* JADX INFO: renamed from: com.anythink.network.lingye.LyATInitManager$a$a */
        public class a implements CJInitListener {
            public a() {
            }

            @Override // p007cj.mobile.listener.CJInitListener
            public void initFailed(String str) {
                String unused = LyATInitManager.f19646d;
                LyATInitManager.this.m16507a(false, null, str);
            }

            @Override // p007cj.mobile.listener.CJInitListener
            public void initSuccess() {
                String unused = LyATInitManager.f19646d;
                LyATInitManager lyATInitManager = LyATInitManager.this;
                lyATInitManager.mHasInit = true;
                lyATInitManager.m16507a(true, null, null);
            }
        }

        public RunnableC5438a(MediationInitCallback mediationInitCallback, Map map, Context context) {
            this.f19651a = mediationInitCallback;
            this.f19652b = map;
            this.f19653c = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            LyATInitManager lyATInitManager = LyATInitManager.this;
            if (lyATInitManager.mHasInit) {
                MediationInitCallback mediationInitCallback = this.f19651a;
                if (mediationInitCallback != null) {
                    mediationInitCallback.onSuccess();
                    return;
                }
                return;
            }
            synchronized (lyATInitManager.f19648a) {
                try {
                    LyATInitManager lyATInitManager2 = LyATInitManager.this;
                    if (lyATInitManager2.mHasInit) {
                        MediationInitCallback mediationInitCallback2 = this.f19651a;
                        if (mediationInitCallback2 != null) {
                            mediationInitCallback2.onSuccess();
                        }
                        return;
                    }
                    if (lyATInitManager2.f19650c.get()) {
                        if (this.f19651a != null) {
                            LyATInitManager.this.f19649b.add(this.f19651a);
                        }
                        return;
                    }
                    if (LyATInitManager.this.f19649b == null) {
                        LyATInitManager.this.f19649b = new ArrayList();
                    }
                    boolean z = true;
                    LyATInitManager.this.f19650c.set(true);
                    if (this.f19651a != null) {
                        LyATInitManager.this.f19649b.add(this.f19651a);
                    }
                    String stringFromMap = ATInitMediation.getStringFromMap(this.f19652b, "app_id");
                    String unused = LyATInitManager.f19646d;
                    Thread.currentThread().getName();
                    if (TextUtils.isEmpty(stringFromMap)) {
                        LyATInitManager.this.m16507a(false, "", "LingYe init failed: app_id is empty");
                        return;
                    }
                    Boolean boolIsShakeEnabled = ATSDKGlobalSetting.isShakeEnabled(101);
                    if (boolIsShakeEnabled != null && !boolIsShakeEnabled.booleanValue()) {
                        z = false;
                    }
                    try {
                        CJMobileAd.setIsOpenShake(z);
                        CJMobileAd.setAppUserId(LyATInitManager.this.getUserId());
                        CJMobileAd.setOaid(this.f19653c, ATDeviceUtils.getOaid());
                        CJMobileAd.init(this.f19653c, stringFromMap, new a());
                    } catch (Throwable th) {
                        LyATInitManager.this.m16507a(false, "", th.getMessage());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private LyATInitManager() {
    }

    public static LyATInitManager getInstance() {
        if (f19647e == null) {
            synchronized (LyATInitManager.class) {
                try {
                    if (f19647e == null) {
                        f19647e = new LyATInitManager();
                    }
                } finally {
                }
            }
        }
        return f19647e;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public int getAdapterBridgeVersion() {
        return 1;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getAdapterVersion() {
        return "3.5.1.1.0";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkName() {
        return "LingYe";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkSDKClass() {
        return "cj.mobile.CJMobileAd";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkVersion() {
        return CJMobileAd.getSdkVersion();
    }

    @Override // com.anythink.core.api.ATInitMediation
    public List getServiceStatus() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("cj.mobile.fw.download.DownloadService");
        return arrayList;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public void initSDK(Context context, Map<String, Object> map, MediationInitCallback mediationInitCallback) {
        runOnMainThread(new RunnableC5438a(mediationInitCallback, map, context));
    }

    public void isCanUseAppList(boolean z) {
        CJMobileAd.isCanUseAppList(z);
    }

    public void privacyCompliance(Application application, boolean z) {
        CJMobileAd.privacyCompliance(application, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16507a(boolean z, String str, String str2) {
        synchronized (this.f19648a) {
            try {
                int size = this.f19649b.size();
                for (int i = 0; i < size; i++) {
                    MediationInitCallback mediationInitCallback = this.f19649b.get(i);
                    if (mediationInitCallback != null) {
                        if (z) {
                            mediationInitCallback.onSuccess();
                        } else {
                            mediationInitCallback.onFail(str + " | " + str2);
                        }
                    }
                }
                this.f19649b.clear();
                this.f19650c.set(false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
