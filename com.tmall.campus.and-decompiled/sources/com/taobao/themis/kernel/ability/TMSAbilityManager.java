package com.taobao.themis.kernel.ability;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.ability.callback.IOnCallbackListener;
import com.alibaba.ability.env.AbilityContext;
import com.alibaba.ability.env.AbilityEnv;
import com.alibaba.ability.hub.AbilityHubAdapter;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.themis.kernel.Node;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.ability.base.ApiContext;
import com.taobao.themis.kernel.ability.base.TMSAbility;
import com.taobao.themis.kernel.ability.callback.AbilityCallback;
import com.taobao.themis.kernel.ability.callback.AbilityResponse;
import com.taobao.themis.kernel.ability.register.AbilityMeta;
import com.taobao.themis.kernel.ability.register.AbilityType;
import com.taobao.themis.kernel.ability.register.ApiMeta;
import com.taobao.themis.kernel.ability.register.TMSAbilityRegister;
import com.taobao.themis.kernel.adapter.IApiInvokerChainFactory;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.executor.ExecutorType;
import com.taobao.themis.kernel.executor.IExecutorService;
import com.taobao.themis.kernel.logger.TMSRemoteLogger;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.PageExtKt;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class TMSAbilityManager {
    public static volatile TMSAbilityManager mInstance;
    public static Map<String, Map<String, TMSAbility>> nodeAbilityMap = new ConcurrentHashMap();
    public static Map<String, TMSAbility> globalAbilityMap = new ConcurrentHashMap();
    public static Map<String, AbilityHubAdapter> megAdapterMap = new ConcurrentHashMap();

    public static synchronized TMSAbilityManager getInstance() {
        try {
            if (mInstance == null) {
                mInstance = new TMSAbilityManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return mInstance;
    }

    public void callAsync(@NonNull final Node node, @NonNull final String str, @NonNull final JSONObject jSONObject, @NonNull final ApiContext apiContext, @NonNull final AbilityCallback abilityCallback) {
        ((IExecutorService) TMSAdapterManager.getNotNull(IExecutorService.class)).getExecutor(ExecutorType.JSAPI).execute(new Runnable() { // from class: com.taobao.themis.kernel.ability.TMSAbilityManager.1
            @Override // java.lang.Runnable
            public void run() {
                TMSAbilityManager.this.call(node, str, jSONObject, apiContext, abilityCallback);
            }
        });
    }

    public final void call(@NonNull Node node, @NonNull String str, @NonNull JSONObject jSONObject, @NonNull ApiContext apiContext, @NonNull AbilityCallback abilityCallback) {
        ApiMeta apiMetaFindApiMeta = TMSAbilityRegister.findApiMeta(str, apiContext.getActivity());
        if (apiMetaFindApiMeta == null) {
            TMSLogger.m78603e("TMSAbilityManager", "cannot find ApiMeta " + str);
            abilityCallback.onCallback(AbilityResponse.newError("1", "Api meta not found"), false);
            return;
        }
        TMSAbility tMSAbilityFindAbilityInstance = findAbilityInstance(node, apiMetaFindApiMeta.abilityMeta);
        if (tMSAbilityFindAbilityInstance == null) {
            TMSLogger.m78603e("TMSAbilityManager", "cannot create AbilityInstance");
            abilityCallback.onCallback(AbilityResponse.newError("1", "cannot create AbilityInstance"), false);
        } else {
            ((IApiInvokerChainFactory) TMSAdapterManager.getNotNull(IApiInvokerChainFactory.class)).createApiInvokerChain(node, tMSAbilityFindAbilityInstance, apiMetaFindApiMeta, jSONObject);
            throw null;
        }
    }

    @NonNull
    public AbilityResponse callSync(@NonNull Node node, @NonNull String str, @NonNull JSONObject jSONObject, @NonNull ApiContext apiContext, long j) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final AbilityResponse[] abilityResponseArr = new AbilityResponse[1];
        try {
            call(node, str, jSONObject, apiContext, new AbilityCallback() { // from class: com.taobao.themis.kernel.ability.TMSAbilityManager.2
                @Override // com.taobao.themis.kernel.ability.callback.AbilityCallback
                public void onCallback(AbilityResponse abilityResponse, boolean z) {
                    abilityResponseArr[0] = abilityResponse;
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch.await(j, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused) {
                TMSLogger.m78603e("TMSAbilityManager", "sync lock await error!");
            }
            AbilityResponse abilityResponse = abilityResponseArr[0];
            if (abilityResponse != null) {
                return abilityResponse;
            }
            TMSLogger.m78603e("TMSAbilityManager", "callSync api TimeOut!");
            return AbilityResponse.newError("9", "callSync timeout");
        } catch (Throwable th) {
            TMSLogger.m78604e("TMSAbilityManager", "call Sync exception", th);
            countDownLatch.countDown();
            return AbilityResponse.newError("6", Arrays.toString(th.getStackTrace()));
        }
    }

    public void callMegaAsyncV2(@Nullable final String str, @Nullable String str2, @NonNull String str3, @NonNull final String str4, @NonNull JSONObject jSONObject, @NonNull final AbilityCallback abilityCallback) {
        try {
            AbilityEnv abilityEnv = new AbilityEnv("", "themis");
            AbilityHubAdapter abilityHubAdapter = new AbilityHubAdapter(abilityEnv);
            AbilityContext abilityContext = new AbilityContext(abilityEnv);
            abilityContext.setUserDataMap(new HashMap());
            abilityContext.setBindingID(str2);
            abilityHubAdapter.asyncCall(str3, str4, abilityContext, jSONObject, new IOnCallbackListener() { // from class: com.taobao.themis.kernel.ability.TMSAbilityManager.3
                @Override // com.alibaba.ability.callback.IOnCallbackListener
                public void onCallback(@NonNull ExecuteResult executeResult) {
                    TMSRemoteLogger.m78615d("Themis/Mega", str4, str, TMSRemoteLogger.generateSubTraceId("Mega"), new JSONObject(executeResult.toFormattedData()));
                    if (executeResult.getMStatusCode() == 0) {
                        abilityCallback.onCallback(new AbilityResponse(true, new JSONObject(executeResult.toFormattedData())), false);
                        return;
                    }
                    if (executeResult.getMStatusCode() == 1) {
                        if ("result".equals(executeResult.getType()) && executeResult.getData() == null) {
                            return;
                        }
                        abilityCallback.onCallback(new AbilityResponse(true, new JSONObject(executeResult.toFormattedData())), true);
                        return;
                    }
                    if (executeResult.getMStatusCode() != 99 && executeResult.getMStatusCode() > 100) {
                        abilityCallback.onCallback(AbilityResponse.newError("meg_error", JSON.toJSONString(executeResult.toFormattedData())), false);
                    }
                }
            });
        } catch (Throwable th) {
            try {
                abilityCallback.onCallback(AbilityResponse.newError("meg_error", JSON.toJSONString(ErrorResult.StandardError.megaException(th.getMessage()).toFormattedData())), true);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    public void callMegaAsync(@NonNull TMSInstance tMSInstance, @NonNull String str, @Nullable final String str2, @Nullable String str3, @NonNull String str4, @NonNull final String str5, @NonNull JSONObject jSONObject, @NonNull final AbilityCallback abilityCallback) {
        if (TMSConfigUtils.enableAbilityHubDestroy() && tMSInstance.mIsDestroy) {
            return;
        }
        AbilityHubAdapter abilityHubAdapter = megAdapterMap.get(tMSInstance.getToken());
        ITMSPage topPage = tMSInstance.getPageManager().getMPageInstance();
        String strGenerateBusinessId = topPage != null ? PageExtKt.generateBusinessId(topPage) : null;
        if (TextUtils.isEmpty(strGenerateBusinessId)) {
            strGenerateBusinessId = tMSInstance.getAppId();
        }
        AbilityEnv abilityEnv = new AbilityEnv(strGenerateBusinessId, "themis");
        abilityEnv.setContextRef(new WeakReference<>(tMSInstance.getActivity()));
        if (abilityHubAdapter == null) {
            abilityHubAdapter = new AbilityHubAdapter(abilityEnv);
            megAdapterMap.put(tMSInstance.getToken(), abilityHubAdapter);
        }
        AbilityHubAdapter abilityHubAdapter2 = abilityHubAdapter;
        HashMap map = new HashMap();
        AbilityContext abilityContext = new AbilityContext(abilityEnv);
        abilityContext.setUserDataMap(map);
        abilityContext.setPageId(tMSInstance.getAppId());
        abilityContext.setBindingID(str3);
        try {
            try {
                abilityHubAdapter2.asyncCall(str4, str5, abilityContext, jSONObject, new IOnCallbackListener() { // from class: com.taobao.themis.kernel.ability.TMSAbilityManager.4
                    @Override // com.alibaba.ability.callback.IOnCallbackListener
                    public void onCallback(@NonNull ExecuteResult executeResult) {
                        TMSRemoteLogger.m78615d("Themis/Mega", str5, str2, TMSRemoteLogger.generateSubTraceId("Mega"), new JSONObject(executeResult.toFormattedData()));
                        if (executeResult.getMStatusCode() == 0) {
                            abilityCallback.onCallback(new AbilityResponse(true, new JSONObject(executeResult.toFormattedData())), false);
                            return;
                        }
                        if (executeResult.getMStatusCode() == 1) {
                            if ("result".equals(executeResult.getType()) && executeResult.getData() == null) {
                                return;
                            }
                            abilityCallback.onCallback(new AbilityResponse(true, new JSONObject(executeResult.toFormattedData())), true);
                            return;
                        }
                        if (executeResult.getMStatusCode() != 99 && executeResult.getMStatusCode() > 100) {
                            abilityCallback.onCallback(AbilityResponse.newError("meg_error", JSON.toJSONString(executeResult.toFormattedData())), false);
                        }
                    }
                });
            } catch (Throwable th) {
                th = th;
                try {
                    abilityCallback.onCallback(AbilityResponse.newError("meg_error", JSON.toJSONString(ErrorResult.StandardError.megaException(th.getMessage()).toFormattedData())), true);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0042 A[Catch: all -> 0x004e, TryCatch #1 {, blocks: (B:11:0x001f, B:13:0x002d, B:16:0x0034, B:17:0x003c, B:19:0x0042, B:21:0x004a, B:10:0x001a, B:3:0x0001, B:5:0x000f, B:7:0x0015), top: B:31:0x0001, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void onNodeExit(@NonNull Node node) {
        Map<String, TMSAbility> mapRemove;
        AbilityHubAdapter abilityHubAdapterRemove;
        try {
            abilityHubAdapterRemove = megAdapterMap.remove(node.getToken());
        } catch (Throwable th) {
            TMSLogger.m78605e("TMSAbilityManager", th);
        }
        if (abilityHubAdapterRemove != null && TMSConfigUtils.enableAbilityHubDestroy()) {
            abilityHubAdapterRemove.destroy();
            mapRemove = nodeAbilityMap.remove(node.getToken());
            if (mapRemove != null) {
                while (r3.hasNext()) {
                }
                return;
            }
            return;
        }
        mapRemove = nodeAbilityMap.remove(node.getToken());
        if (mapRemove != null && !mapRemove.isEmpty()) {
            for (TMSAbility tMSAbility : mapRemove.values()) {
                if (tMSAbility != null) {
                    tMSAbility.onFinalized();
                }
            }
            return;
        }
        return;
    }

    @Nullable
    public final synchronized TMSAbility findAbilityInstance(@NonNull Node node, @NonNull AbilityMeta abilityMeta) {
        try {
            String name = abilityMeta.clazz.getName();
            Map<String, TMSAbility> map = new HashMap<>();
            int i = C209456.$SwitchMap$com$taobao$themis$kernel$ability$register$AbilityType[abilityMeta.type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                    }
                } else if (node instanceof ITMSPage) {
                    node = ((ITMSPage) node).getInstance();
                }
                if (node == null) {
                    TMSLogger.m78603e("TMSAbilityManager", "findAbilityInstance but node is null");
                } else {
                    Map<String, TMSAbility> map2 = nodeAbilityMap.get(node.getToken());
                    if (map2 != null) {
                        map = map2;
                    } else {
                        nodeAbilityMap.put(node.getToken(), map);
                    }
                }
            } else {
                map = globalAbilityMap;
            }
            if (map.containsKey(name)) {
                return map.get(name);
            }
            TMSAbility tMSAbilityCreateAbilityInstance = createAbilityInstance(abilityMeta.clazz);
            if (tMSAbilityCreateAbilityInstance != null) {
                map.put(name, tMSAbilityCreateAbilityInstance);
            }
            return tMSAbilityCreateAbilityInstance;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.taobao.themis.kernel.ability.TMSAbilityManager$6 */
    public static /* synthetic */ class C209456 {
        public static final /* synthetic */ int[] $SwitchMap$com$taobao$themis$kernel$ability$register$AbilityType;

        static {
            int[] iArr = new int[AbilityType.values().length];
            $SwitchMap$com$taobao$themis$kernel$ability$register$AbilityType = iArr;
            try {
                iArr[AbilityType.GLOBAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$taobao$themis$kernel$ability$register$AbilityType[AbilityType.INSTANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$taobao$themis$kernel$ability$register$AbilityType[AbilityType.SUBPAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Nullable
    public final TMSAbility createAbilityInstance(@NonNull Class<? extends TMSAbility> cls) {
        try {
            TMSAbility tMSAbilityNewInstance = cls.newInstance();
            tMSAbilityNewInstance.onInitialized();
            return tMSAbilityNewInstance;
        } catch (Throwable th) {
            TMSLogger.m78604e("TMSAbilityManager", "createAbilityInstance failed", th);
            return null;
        }
    }
}
