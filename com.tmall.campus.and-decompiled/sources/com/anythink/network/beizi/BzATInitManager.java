package com.anythink.network.beizi;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATDeviceUtils;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.api.MediationInitCallback;
import com.beizi.fusion.BeiZiCustomController;
import com.beizi.fusion.BeiZiInitCallBack;
import com.beizi.fusion.BeiZis;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class BzATInitManager extends ATInitMediation {

    /* JADX INFO: renamed from: e */
    private static final String f19261e = "BzATInitManager";

    /* JADX INFO: renamed from: f */
    private static BzATInitManager f19262f;

    /* JADX INFO: renamed from: b */
    private List<MediationInitCallback> f19264b;

    /* JADX INFO: renamed from: d */
    private BeiZiCustomController f19266d;
    public boolean mHasInit;

    /* JADX INFO: renamed from: a */
    private final Object f19263a = new Object();

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f19265c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.anythink.network.beizi.BzATInitManager$a */
    public class C5366a extends BeiZiCustomController {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f19267a;

        public C5366a(boolean z) {
            this.f19267a = z;
        }

        @Override // com.beizi.fusion.BeiZiCustomController
        public boolean forbidSensor() {
            return this.f19267a;
        }

        @Override // com.beizi.fusion.BeiZiCustomController
        public String getDevOaid() {
            return ATDeviceUtils.getOaid();
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.beizi.BzATInitManager$b */
    public class C5367b implements BeiZiInitCallBack {

        /* JADX INFO: renamed from: com.anythink.network.beizi.BzATInitManager$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                BzATInitManager.this.m16136a(true, null, null);
            }
        }

        /* JADX INFO: renamed from: com.anythink.network.beizi.BzATInitManager$b$b */
        public class b implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ int f19271a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ String f19272b;

            public b(int i, String str) {
                this.f19271a = i;
                this.f19272b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                BzATInitManager.this.m16136a(false, this.f19271a + "", this.f19272b);
            }
        }

        public C5367b() {
        }

        @Override // com.beizi.fusion.BeiZiInitCallBack
        public void fail(int i, String str) {
            String unused = BzATInitManager.f19261e;
            BzATInitManager.this.runOnThreadPool(new b(i, str));
        }

        @Override // com.beizi.fusion.BeiZiInitCallBack
        public void success() {
            String unused = BzATInitManager.f19261e;
            BzATInitManager bzATInitManager = BzATInitManager.this;
            bzATInitManager.mHasInit = true;
            bzATInitManager.runOnThreadPool(new a());
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.beizi.BzATInitManager$c */
    public class RunnableC5368c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Throwable f19274a;

        public RunnableC5368c(Throwable th) {
            this.f19274a = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            BzATInitManager.this.m16136a(false, "", this.f19274a.getMessage());
        }
    }

    private BzATInitManager() {
    }

    public static BzATInitManager getInstance() {
        if (f19262f == null) {
            synchronized (BzATInitManager.class) {
                try {
                    if (f19262f == null) {
                        f19262f = new BzATInitManager();
                    }
                } finally {
                }
            }
        }
        return f19262f;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public int getAdapterBridgeVersion() {
        return 1;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getAdapterVersion() {
        return "5.5.0.3.1.0";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkName() {
        return "BeiZi";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkSDKClass() {
        return "com.beizi.fusion.BeiZis";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkVersion() {
        return BeiZis.getSdkVersion();
    }

    @Override // com.anythink.core.api.ATInitMediation
    public List getServiceStatus() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("com.beizi.ad.DownloadService");
        return arrayList;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public void initSDK(Context context, Map<String, Object> map, MediationInitCallback mediationInitCallback) {
        if (this.mHasInit) {
            if (mediationInitCallback != null) {
                mediationInitCallback.onSuccess();
                return;
            }
            return;
        }
        synchronized (this.f19263a) {
            try {
                if (this.f19265c.get()) {
                    if (mediationInitCallback != null) {
                        this.f19264b.add(mediationInitCallback);
                    }
                    return;
                }
                if (this.f19264b == null) {
                    this.f19264b = new ArrayList();
                }
                this.f19265c.set(true);
                if (mediationInitCallback != null) {
                    this.f19264b.add(mediationInitCallback);
                }
                String stringFromMap = ATInitMediation.getStringFromMap(map, "app_id");
                Thread.currentThread().getName();
                if (TextUtils.isEmpty(stringFromMap)) {
                    m16136a(false, "", "beizi init failed: app_id is empty");
                    return;
                }
                Boolean boolIsShakeEnabled = ATSDKGlobalSetting.isShakeEnabled(95);
                boolean z = (boolIsShakeEnabled == null || boolIsShakeEnabled.booleanValue()) ? false : true;
                try {
                    if (this.f19266d == null) {
                        this.f19266d = new C5366a(z);
                    }
                    BeiZis.asyncInit(context, stringFromMap, this.f19266d, new C5367b());
                } catch (Throwable th) {
                    runOnThreadPool(new RunnableC5368c(th));
                }
            } finally {
            }
        }
    }

    public void setBeiZiCustomController(BeiZiCustomController beiZiCustomController) {
        this.f19266d = beiZiCustomController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16136a(boolean z, String str, String str2) {
        synchronized (this.f19263a) {
            try {
                int size = this.f19264b.size();
                for (int i = 0; i < size; i++) {
                    MediationInitCallback mediationInitCallback = this.f19264b.get(i);
                    if (mediationInitCallback != null) {
                        if (z) {
                            mediationInitCallback.onSuccess();
                        } else {
                            mediationInitCallback.onFail(str + " | " + str2);
                        }
                    }
                }
                this.f19264b.clear();
                this.f19265c.set(false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public Map<String, Object> m16138a(String str, Map<String, Object> map) {
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    String strOptString = new JSONObject(str).optString(BzATConst.BZ_REQUEST_ID);
                    if (!strOptString.isEmpty()) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("request_id", strOptString);
                        map.put("nw_extra_info", jSONObject);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return map;
    }
}
