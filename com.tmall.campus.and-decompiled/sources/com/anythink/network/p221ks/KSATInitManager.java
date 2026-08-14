package com.anythink.network.p221ks;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import com.anythink.core.api.ATBidRequestInfo;
import com.anythink.core.api.ATBidRequestInfoListener;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.rewardvideo.api.ATRewardRetryTaskContract;
import com.anythink.rewardvideo.api.ATRewardRetryTaskInfo;
import com.anythink.rewardvideo.api.ATRewardRetryTaskManager;
import com.anythink.rewardvideo.api.ATRewardRetryTaskResult;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.KsInitCallback;
import com.kwad.sdk.api.SdkConfig;
import com.kwad.sdk.api.manager.RewardRetryTaskManager;
import com.kwad.sdk.api.model.KSAdRewardRetryTaskResult;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class KSATInitManager extends ATInitMediation {

    /* JADX INFO: renamed from: j */
    private static final String f19519j = "KSATInitManager";

    /* JADX INFO: renamed from: k */
    private static volatile KSATInitManager f19520k = null;

    /* JADX INFO: renamed from: l */
    static final int f19521l = 0;

    /* JADX INFO: renamed from: m */
    static final int f19522m = 1;

    /* JADX INFO: renamed from: n */
    static final int f19523n = 2;

    /* JADX INFO: renamed from: o */
    static final int f19524o = 3;

    /* JADX INFO: renamed from: p */
    static final int f19525p = 4;

    /* JADX INFO: renamed from: b */
    private boolean f19527b;

    /* JADX INFO: renamed from: d */
    private List<MediationInitCallback> f19529d;

    /* JADX INFO: renamed from: e */
    private KSATCustomController f19530e;

    /* JADX INFO: renamed from: g */
    Boolean f19532g;

    /* JADX INFO: renamed from: h */
    Boolean f19533h;

    /* JADX INFO: renamed from: a */
    private final Object f19526a = new Object();

    /* JADX INFO: renamed from: f */
    private Map<String, WeakReference> f19531f = new ConcurrentHashMap();

    /* JADX INFO: renamed from: i */
    int f19534i = 0;

    /* JADX INFO: renamed from: c */
    private AtomicBoolean f19528c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATInitManager$a */
    public class C5413a implements KsInitCallback {

        /* JADX INFO: renamed from: com.anythink.network.ks.KSATInitManager$a$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                KSATInitManager.this.f19527b = true;
                KSATInitManager.this.m16371c();
                KSATInitManager.this.m16368b();
                KSATInitManager.this.m16366a(true, null, null);
            }
        }

        /* JADX INFO: renamed from: com.anythink.network.ks.KSATInitManager$a$b */
        public class b implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ int f19537a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ String f19538b;

            public b(int i, String str) {
                this.f19537a = i;
                this.f19538b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                KSATInitManager.this.m16366a(false, "" + this.f19537a, this.f19538b);
            }
        }

        public C5413a() {
        }

        @Override // com.kwad.sdk.api.KsInitCallback
        public void onFail(int i, String str) {
            KSATInitManager.this.runOnThreadPool(new b(i, str));
        }

        @Override // com.kwad.sdk.api.KsInitCallback
        public void onSuccess() {
            KSATInitManager.this.runOnThreadPool(new a());
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATInitManager$b */
    public class C5414b implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Map f19540a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19541b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f19542c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ATBidRequestInfoListener f19543d;

        /* JADX INFO: renamed from: com.anythink.network.ks.KSATInitManager$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C5414b c5414b = C5414b.this;
                KSBidRequestInfo kSBidRequestInfo = new KSBidRequestInfo(c5414b.f19540a, c5414b.f19541b, c5414b.f19542c);
                if (kSBidRequestInfo.isValid()) {
                    ATBidRequestInfoListener aTBidRequestInfoListener = C5414b.this.f19543d;
                    if (aTBidRequestInfoListener != null) {
                        aTBidRequestInfoListener.onSuccess(kSBidRequestInfo);
                        return;
                    }
                    return;
                }
                ATBidRequestInfoListener aTBidRequestInfoListener2 = C5414b.this.f19543d;
                if (aTBidRequestInfoListener2 != null) {
                    aTBidRequestInfoListener2.onFailed(ATBidRequestInfo.BIDTOKEN_EMPTY_ERROR_TYPE);
                }
            }
        }

        public C5414b(Map map, Map map2, int i, ATBidRequestInfoListener aTBidRequestInfoListener) {
            this.f19540a = map;
            this.f19541b = map2;
            this.f19542c = i;
            this.f19543d = aTBidRequestInfoListener;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            ATBidRequestInfoListener aTBidRequestInfoListener = this.f19543d;
            if (aTBidRequestInfoListener != null) {
                aTBidRequestInfoListener.onFailed(ATBidRequestInfo.INIT_ERROR_TYPE);
            }
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            KSATInitManager.this.runOnThreadPool(new a());
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATInitManager$c */
    public class C5415c implements ATRewardRetryTaskContract {

        /* JADX INFO: renamed from: com.anythink.network.ks.KSATInitManager$c$a */
        public class a implements RewardRetryTaskManager.RetryRewardConvertResultListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ ATRewardRetryTaskContract.RetryRewardConvertResultListener f19547a;

            public a(ATRewardRetryTaskContract.RetryRewardConvertResultListener retryRewardConvertResultListener) {
                this.f19547a = retryRewardConvertResultListener;
            }

            @Override // com.kwad.sdk.api.manager.RewardRetryTaskManager.RetryRewardConvertResultListener
            public void onError(int i, String str) {
                ATRewardRetryTaskContract.RetryRewardConvertResultListener retryRewardConvertResultListener = this.f19547a;
                if (retryRewardConvertResultListener != null) {
                    retryRewardConvertResultListener.onError(i, str);
                }
            }

            @Override // com.kwad.sdk.api.manager.RewardRetryTaskManager.RetryRewardConvertResultListener
            public void onSuccess() {
                ATRewardRetryTaskContract.RetryRewardConvertResultListener retryRewardConvertResultListener = this.f19547a;
                if (retryRewardConvertResultListener != null) {
                    retryRewardConvertResultListener.onSuccess();
                }
            }
        }

        /* JADX INFO: renamed from: com.anythink.network.ks.KSATInitManager$c$b */
        public class b implements RewardRetryTaskManager.RetryRewardResultListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ ATRewardRetryTaskContract.RetryRewardResultListener f19549a;

            public b(ATRewardRetryTaskContract.RetryRewardResultListener retryRewardResultListener) {
                this.f19549a = retryRewardResultListener;
            }

            @Override // com.kwad.sdk.api.manager.RewardRetryTaskManager.RetryRewardResultListener
            public void onError(int i, String str) {
                ATRewardRetryTaskContract.RetryRewardResultListener retryRewardResultListener = this.f19549a;
                if (retryRewardResultListener != null) {
                    retryRewardResultListener.onError(i, str);
                }
            }

            @Override // com.kwad.sdk.api.manager.RewardRetryTaskManager.RetryRewardResultListener
            public void onSuccess(List<KSAdRewardRetryTaskResult> list) {
                if (this.f19549a == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<KSAdRewardRetryTaskResult> it = list.iterator();
                while (it.hasNext()) {
                    ATRewardRetryTaskResult aTRewardRetryTaskResultConvertFromKSResult = KSATInfoReversion.convertFromKSResult(it.next());
                    if (aTRewardRetryTaskResultConvertFromKSResult != null) {
                        arrayList.add(aTRewardRetryTaskResultConvertFromKSResult);
                    }
                }
                this.f19549a.onSuccess(arrayList);
            }
        }

        public C5415c() {
        }

        @Override // com.anythink.rewardvideo.api.ATRewardRetryTaskContract
        public void rewardAdRetryTaskUpdate(ATRewardRetryTaskInfo aTRewardRetryTaskInfo, ATRewardRetryTaskContract.RetryRewardConvertResultListener retryRewardConvertResultListener) {
            if (aTRewardRetryTaskInfo == null || TextUtils.isEmpty(aTRewardRetryTaskInfo.getRequestId())) {
                if (retryRewardConvertResultListener != null) {
                    retryRewardConvertResultListener.onError(-1, "taskInfo is null or requestId is empty");
                    return;
                }
                return;
            }
            try {
                RewardRetryTaskManager.Builder.build().rewardAdRetryTaskUpdate(KSATInfoReversion.convertToKSAdInfoData(aTRewardRetryTaskInfo), new a(retryRewardConvertResultListener));
            } catch (Throwable th) {
                if (retryRewardConvertResultListener != null) {
                    retryRewardConvertResultListener.onError(-1, "Exception: " + th.getMessage());
                }
            }
        }

        @Override // com.anythink.rewardvideo.api.ATRewardRetryTaskContract
        public void setRetryRewardResultListener(List<ATRewardRetryTaskInfo> list, ATRewardRetryTaskContract.RetryRewardResultListener retryRewardResultListener) {
            if (list == null || list.isEmpty()) {
                if (retryRewardResultListener != null) {
                    retryRewardResultListener.onError(-1, "taskInfoList is null or empty");
                    return;
                }
                return;
            }
            try {
                ArrayList arrayList = new ArrayList();
                Iterator<ATRewardRetryTaskInfo> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(KSATInfoReversion.convertToKSAdInfoData(it.next()));
                }
                if (!arrayList.isEmpty()) {
                    RewardRetryTaskManager.Builder.build().setRetryRewardResultListener(arrayList, new b(retryRewardResultListener));
                } else if (retryRewardResultListener != null) {
                    retryRewardResultListener.onError(-1, "Failed to convert taskInfoList to KSAdInfoData list");
                }
            } catch (Throwable th) {
                if (retryRewardResultListener != null) {
                    retryRewardResultListener.onError(-1, "Exception: " + th.getMessage());
                }
            }
        }
    }

    private KSATInitManager() {
    }

    public static KSATInitManager getInstance() {
        if (f19520k == null) {
            synchronized (KSATInitManager.class) {
                try {
                    if (f19520k == null) {
                        f19520k = new KSATInitManager();
                    }
                } finally {
                }
            }
        }
        return f19520k;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public int getAdapterBridgeVersion() {
        return 1;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getAdapterVersion() {
        return "5.4.10.2.1.0";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkName() {
        return "Kuaishou";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkSDKClass() {
        return "com.kwad.sdk.api.KsAdSDK";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkVersion() {
        return KSATConst.getNetworkVersion();
    }

    public String getPayloadInfo(String str, double d) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.getJSONArray("adBids").getJSONObject(0).put("bidEcpm", d);
            str = jSONObject.toString();
            Log.i(f19519j, jSONObject.toString());
            return str;
        } catch (Throwable unused) {
            return str;
        }
    }

    @Override // com.anythink.core.api.ATInitMediation
    public Map<String, Boolean> getPluginClassStatus() {
        HashMap map = new HashMap();
        map.put("recyclerview-*.aar", Boolean.FALSE);
        try {
            int i = RecyclerView.HORIZONTAL;
            map.put("recyclerview-*.aar", Boolean.TRUE);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            int i2 = RecyclerView.HORIZONTAL;
            map.put("recyclerview-*.aar", Boolean.TRUE);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return map;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public List getResourceStatus() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("ksad_reward_order_end_dialog");
        return arrayList;
    }

    public void initSDK(Context context, Map<String, Object> map) {
        initSDK(context, map, null);
    }

    public void setKSATCustomController(KSATCustomController kSATCustomController) {
        if (kSATCustomController != null) {
            this.f19530e = kSATCustomController;
        }
    }

    public void setPersonalRecommend(boolean z) {
        this.f19532g = Boolean.valueOf(z);
    }

    public void setProgrammaticRecommend(boolean z) {
        this.f19533h = Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m16371c() {
        int i = this.f19534i;
        boolean zBooleanValue = i != 2;
        boolean zBooleanValue2 = i != 2;
        Boolean bool = this.f19532g;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        Boolean bool2 = this.f19533h;
        if (bool2 != null) {
            zBooleanValue2 = bool2.booleanValue();
        }
        KsAdSDK.setPersonalRecommend(zBooleanValue);
        KsAdSDK.setProgrammaticRecommend(zBooleanValue2);
        if (ATSDK.isNetworkLogDebug()) {
            String str = f19519j;
            Log.i(str, "PersonalRecommend: " + zBooleanValue);
            Log.i(str, "ProgrammaticRecommend: " + zBooleanValue2);
        }
    }

    @Override // com.anythink.core.api.ATInitMediation
    public void initSDK(Context context, Map<String, Object> map, MediationInitCallback mediationInitCallback) {
        m16374a();
        String stringFromMap = ATInitMediation.getStringFromMap(map, "app_id");
        Context applicationContext = context.getApplicationContext();
        try {
            this.f19534i = ATSDK.getPersionalizedAdStatus();
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(stringFromMap)) {
            if (mediationInitCallback != null) {
                mediationInitCallback.onFail("Kuaishou init failed with empty app_id");
                return;
            }
            return;
        }
        if (TextUtils.equals(stringFromMap, KsAdSDK.getAppId()) && this.f19527b) {
            m16371c();
            if (mediationInitCallback != null) {
                mediationInitCallback.onSuccess();
                return;
            }
            return;
        }
        synchronized (this.f19526a) {
            try {
                if (this.f19528c.get()) {
                    if (mediationInitCallback != null) {
                        this.f19529d.add(mediationInitCallback);
                    }
                    return;
                }
                if (this.f19529d == null) {
                    this.f19529d = new ArrayList();
                }
                this.f19528c.set(true);
                if (mediationInitCallback != null) {
                    this.f19529d.add(mediationInitCallback);
                }
                SdkConfig.Builder builder = new SdkConfig.Builder();
                builder.appId(stringFromMap);
                KSATCustomController kSATCustomController = this.f19530e;
                if (kSATCustomController != null) {
                    builder.canReadICCID(kSATCustomController.getCanReadICCID());
                    builder.canReadMacAddress(this.f19530e.getCanReadMacAddress());
                    builder.canReadNearbyWifiList(this.f19530e.getCanReadNearbyWifiList());
                    if (this.f19530e.getKsCustomeController() != null) {
                        builder.customController(this.f19530e.getKsCustomeController());
                    }
                }
                builder.setStartCallback(new C5413a());
                this.f19527b = false;
                KsAdSDK.init(applicationContext, builder.build());
                KsAdSDK.start();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m16368b() {
        try {
            ATRewardRetryTaskManager.getInstance().registerContract(String.valueOf(28), new C5415c());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m16376a(String str, WeakReference weakReference) {
        try {
            this.f19531f.put(str, weakReference);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m16374a() {
        try {
            for (Map.Entry<String, WeakReference> entry : this.f19531f.entrySet()) {
                if (entry.getValue().get() == null) {
                    this.f19531f.remove(entry.getKey());
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m16375a(Context context, Map<String, Object> map, Map<String, Object> map2, ATBidRequestInfoListener aTBidRequestInfoListener, int i) {
        initSDK(context, map, new C5414b(map, map2, i, aTBidRequestInfoListener));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16366a(boolean z, String str, String str2) {
        synchronized (this.f19526a) {
            try {
                int size = this.f19529d.size();
                for (int i = 0; i < size; i++) {
                    MediationInitCallback mediationInitCallback = this.f19529d.get(i);
                    if (mediationInitCallback != null) {
                        if (z) {
                            mediationInitCallback.onSuccess();
                        } else {
                            mediationInitCallback.onFail(str + " | " + str2);
                        }
                    }
                }
                this.f19529d.clear();
                this.f19528c.set(false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public Map<String, Object> m16373a(Map<String, Object> map, Map<String, Object> map2) {
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    if (map2 == null) {
                        map2 = new HashMap();
                    }
                    Object obj = map.get(KSATConst.KS_LLS_ID);
                    if (obj != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("request_id", obj.toString());
                        map2.put("nw_extra_info", jSONObject);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return map2;
    }
}
