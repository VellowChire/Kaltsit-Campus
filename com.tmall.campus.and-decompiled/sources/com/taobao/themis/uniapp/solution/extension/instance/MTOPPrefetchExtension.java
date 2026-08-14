package com.taobao.themis.uniapp.solution.extension.instance;

import android.net.Uri;
import android.os.SystemClock;
import com.ali.user.open.core.util.ParamsConstants;
import com.alibaba.fastjson.JSONObject;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.ability.TMSAbilityManager;
import com.taobao.themis.kernel.ability.callback.AbilityCallback;
import com.taobao.themis.kernel.ability.callback.AbilityResponse;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.logger.TMSRemoteLogger;
import com.taobao.themis.kernel.logger.TMSRemoteLoggerKt;
import com.taobao.themis.kernel.metaInfo.TMSMetaInfoWrapper;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.taobao.themis.kernel.metaInfo.manifest.DataPrefetch;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.uniapp.solution.extension.instance.IMTOPPrefetchExtension;
import com.taobao.themis.uniapp.solution.extension.instance.MTOPPrefetchExtension;
import com.taobao.themis.utils.TMSJsonExtKt;
import com.taobao.themis.utils.TMSUrlUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IMTOPPrefetchExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 22\u00020\u0001:\u0003234B\u0007¢\u0006\u0004\b1\u0010\u0015J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\n\u0010\u000eJ3\u0010\u0012\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R&\u0010/\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00065"}, m86443d2 = {"Lcom/taobao/themis/uniapp/solution/extension/instance/MTOPPrefetchExtension;", "Lcom/taobao/themis/uniapp/solution/extension/instance/IMTOPPrefetchExtension;", "Lcom/taobao/themis/kernel/TMSInstance;", MUSConfig.INSTANCE, "", "onRegister", "(Lcom/taobao/themis/kernel/TMSInstance;)V", "", "pageId", "pageUrl", "prefetch", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/taobao/themis/kernel/page/ITMSPage;", UTDataCollectorNodeColumn.PAGE, "(Lcom/taobao/themis/kernel/page/ITMSPage;)V", "Lcom/taobao/themis/kernel/metaInfo/TMSMetaInfoWrapper;", "manifest", ParamsConstants.Key.PARAM_TRACE_ID, "innerPrefetch", "(Lcom/taobao/themis/kernel/metaInfo/TMSMetaInfoWrapper;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "processQueue", "()V", "", "Lcom/taobao/themis/kernel/metaInfo/manifest/DataPrefetch;", "dataPrefetchList", "url", "Lcom/alibaba/fastjson/JSONObject;", "generateRequestParams", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "dataPrefetch", "", "preCheckDataPrefetch", "(Ljava/lang/String;Lcom/taobao/themis/kernel/metaInfo/manifest/DataPrefetch;)Z", RemoteMessageConst.MessageBody.PARAM, "Lcom/taobao/themis/uniapp/solution/extension/instance/MTOPPrefetchExtension$DataProvider;", "dataProvider", "translateTemplateParam", "(Ljava/lang/String;Lcom/taobao/themis/uniapp/solution/extension/instance/MTOPPrefetchExtension$DataProvider;)Ljava/lang/String;", "Lcom/taobao/themis/kernel/TMSInstance;", "Lkotlin/text/Regex;", "regex", "Lkotlin/text/Regex;", "Ljava/util/concurrent/atomic/AtomicInteger;", "requestCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lkotlin/Pair;", "requestQueue", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "<init>", "Companion", "DataProvider", "PrefetchCallback", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class MTOPPrefetchExtension implements IMTOPPrefetchExtension {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public TMSInstance instance;

    @NotNull
    public final Regex regex = new Regex("\\$\\{([^}]+)\\}");

    @NotNull
    public final AtomicInteger requestCount = new AtomicInteger(0);

    @NotNull
    public final ConcurrentLinkedQueue<Pair<JSONObject, JSONObject>> requestQueue = new ConcurrentLinkedQueue<>();

    /* JADX INFO: compiled from: IMTOPPrefetchExtension.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bb\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¨\u0006\t"}, m86443d2 = {"Lcom/taobao/themis/uniapp/solution/extension/instance/MTOPPrefetchExtension$PrefetchCallback;", "", "onCallback", "", "isSuccess", "", "errorCode", "", MediationConstant.KEY_ERROR_MSG, "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
    public interface PrefetchCallback {
        void onCallback(boolean isSuccess, @Nullable String errorCode, @Nullable String errorMsg);
    }

    @Override // com.taobao.themis.kernel.extension.instance.IExtension
    public void onUnRegister() {
        IMTOPPrefetchExtension.DefaultImpls.onUnRegister(this);
    }

    @Override // com.taobao.themis.kernel.extension.instance.IExtension
    public void onRegister(@NotNull TMSInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        IMTOPPrefetchExtension.DefaultImpls.onRegister(this, instance);
        this.instance = instance;
    }

    public void prefetch(@NotNull String pageId, @NotNull String pageUrl) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        if (TMSConfigUtils.enableUniAppPrefetchV2()) {
            TMSInstance tMSInstance = this.instance;
            innerPrefetch$default(this, tMSInstance == null ? null : tMSInstance.getMetaInfo(), pageId, pageUrl, null, 8, null);
        }
    }

    @Override // com.taobao.themis.uniapp.solution.extension.instance.IMTOPPrefetchExtension
    public void prefetch(@NotNull ITMSPage page) {
        String id;
        String url;
        Intrinsics.checkNotNullParameter(page, "page");
        if (!TMSConfigUtils.enableUniAppPrefetchV2() || (id = page.getPageParams().getPageModel().getId()) == null || (url = page.getPageParams().getPageModel().getUrl()) == null) {
            return;
        }
        TMSInstance tMSInstance = this.instance;
        innerPrefetch(tMSInstance == null ? null : tMSInstance.getMetaInfo(), id, url, TMSRemoteLoggerKt.getLogTraceId(page));
    }

    public static /* synthetic */ void innerPrefetch$default(MTOPPrefetchExtension mTOPPrefetchExtension, TMSMetaInfoWrapper tMSMetaInfoWrapper, String str, String str2, String str3, int i, Object obj) {
        TMSInstance tMSInstance;
        if ((i & 8) != 0 && ((tMSInstance = mTOPPrefetchExtension.instance) == null || (str3 = TMSRemoteLoggerKt.getLogTraceId(tMSInstance)) == null)) {
            str3 = "TMS_Global";
        }
        mTOPPrefetchExtension.innerPrefetch(tMSMetaInfoWrapper, str, str2, str3);
    }

    public final void innerPrefetch(TMSMetaInfoWrapper manifest, String pageId, String pageUrl, String traceId) {
        AppManifest manifest2;
        AppManifest.Container container;
        AppManifest.Performance performance;
        List<DataPrefetch> dataPrefetch = null;
        if (manifest != null && (manifest2 = manifest.getManifest()) != null && (container = manifest2.getContainer()) != null && (performance = container.getPerformance()) != null) {
            dataPrefetch = performance.getDataPrefetch();
        }
        if (dataPrefetch == null) {
            return;
        }
        for (JSONObject jSONObject : generateRequestParams(dataPrefetch, pageId, pageUrl)) {
            ConcurrentLinkedQueue<Pair<JSONObject, JSONObject>> concurrentLinkedQueue = this.requestQueue;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("pageTraceId", traceId);
            jSONObject2.put("requestTraceId", TMSRemoteLogger.generateSubTraceId(traceId));
            concurrentLinkedQueue.add(new Pair<>(jSONObject2, jSONObject));
            processQueue();
        }
    }

    public final void processQueue() {
        while (this.requestCount.get() < 3 && (!this.requestQueue.isEmpty())) {
            final Pair<JSONObject, JSONObject> pairPoll = this.requestQueue.poll();
            if (pairPoll != null) {
                final JSONObject first = pairPoll.getFirst();
                JSONObject second = pairPoll.getSecond();
                String string = first.getString("pageTraceId");
                if (string == null) {
                    string = "";
                }
                String string2 = first.getString("requestTraceId");
                String str = string2 != null ? string2 : "";
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("requestParam", pairPoll.getSecond());
                Unit unit = Unit.INSTANCE;
                TMSRemoteLogger.m78617i("Themis/Performance/Prefetch", "Send_Prefetch", string, str, jSONObject);
                final long jUptimeMillis = SystemClock.uptimeMillis();
                INSTANCE.prefetch(this.instance, second, new PrefetchCallback() { // from class: com.taobao.themis.uniapp.solution.extension.instance.MTOPPrefetchExtension.processQueue.2
                    @Override // com.taobao.themis.uniapp.solution.extension.instance.MTOPPrefetchExtension.PrefetchCallback
                    public void onCallback(boolean isSuccess, @Nullable String errorCode, @Nullable String errorMsg) {
                        String string3 = first.getString("pageTraceId");
                        if (string3 == null) {
                            string3 = "";
                        }
                        String string4 = first.getString("requestTraceId");
                        String str2 = string4 != null ? string4 : "";
                        JSONObject jSONObject2 = new JSONObject();
                        Pair<JSONObject, JSONObject> pair = pairPoll;
                        long j = jUptimeMillis;
                        jSONObject2.put("isSuccess", Boolean.valueOf(isSuccess));
                        jSONObject2.put("request", pair.getSecond());
                        jSONObject2.put("cost", Long.valueOf(SystemClock.uptimeMillis() - j));
                        if (!isSuccess) {
                            jSONObject2.put("errorCode", errorCode);
                            jSONObject2.put(MediationConstant.KEY_ERROR_MSG, errorMsg);
                        }
                        Unit unit2 = Unit.INSTANCE;
                        TMSRemoteLogger.m78617i("Themis/Performance/Prefetch", "On_Prefetch_Result", string3, str2, jSONObject2);
                        this.requestCount.decrementAndGet();
                        this.processQueue();
                    }
                });
            }
        }
    }

    public final List<JSONObject> generateRequestParams(List<DataPrefetch> dataPrefetchList, String pageId, String url) {
        Object obj;
        final DataProvider dataProvider = new DataProvider(url);
        ArrayList<DataPrefetch> arrayList = new ArrayList();
        for (Object obj2 : dataPrefetchList) {
            if (preCheckDataPrefetch(pageId, (DataPrefetch) obj2)) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (DataPrefetch dataPrefetch : arrayList) {
            JSONObject jSONObject = null;
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("api", dataPrefetch.getApi());
                jSONObject2.put("v", dataPrefetch.getV());
                jSONObject2.put("needLogin", Boolean.valueOf(Intrinsics.areEqual(dataPrefetch.getNeedLogin(), "true")));
                JSONObject data = dataPrefetch.getData();
                jSONObject2.put("data", data == null ? null : TMSJsonExtKt.processJsonObject(data, new Function1<String, String>() { // from class: com.taobao.themis.uniapp.solution.extension.instance.MTOPPrefetchExtension$generateRequestParams$2$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull String originData) {
                        Intrinsics.checkNotNullParameter(originData, "originData");
                        return this.this$0.translateTemplateParam(originData, dataProvider);
                    }
                }));
                JSONObject extHeaders = dataPrefetch.getExtHeaders();
                if (extHeaders != null && extHeaders.containsKey("prefetchTimeout")) {
                    obj = extHeaders.get("prefetchTimeout");
                } else {
                    obj = 10000;
                }
                jSONObject2.put("prefetchTimeout", obj);
                JSONObject extHeaders2 = dataPrefetch.getExtHeaders();
                jSONObject2.put("extHeaders", extHeaders2 == null ? null : TMSJsonExtKt.processJsonObject(extHeaders2, new Function1<String, String>() { // from class: com.taobao.themis.uniapp.solution.extension.instance.MTOPPrefetchExtension$generateRequestParams$2$1$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull String originData) {
                        Intrinsics.checkNotNullParameter(originData, "originData");
                        return this.this$0.translateTemplateParam(originData, dataProvider);
                    }
                }));
                jSONObject = jSONObject2;
            } catch (Throwable th) {
                TMSLogger.m78604e("MTOPPrefetchExtension", th.getMessage(), th);
            }
            if (jSONObject != null) {
                arrayList2.add(jSONObject);
            }
        }
        return arrayList2;
    }

    public final boolean preCheckDataPrefetch(String pageId, DataPrefetch dataPrefetch) {
        if (!Intrinsics.areEqual(dataPrefetch.getType(), "mtop")) {
            TMSLogger.m78603e("MTOPPrefetchExtension", "type is not mtop");
            return false;
        }
        if (dataPrefetch.getV() == null) {
            TMSLogger.m78603e("MTOPPrefetchExtension", "v is null");
            return false;
        }
        if (dataPrefetch.getApi() == null) {
            TMSLogger.m78603e("MTOPPrefetchExtension", "api is null");
            return false;
        }
        if (dataPrefetch.getPageId() == null) {
            TMSLogger.m78603e("MTOPPrefetchExtension", "pageId is null");
            return false;
        }
        String pageId2 = dataPrefetch.getPageId();
        if (pageId2 != null) {
            Iterator it = StringsKt__StringsKt.split$default((CharSequence) pageId2, new String[]{"&"}, false, 0, 6, (Object) null).iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(pageId, (String) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String translateTemplateParam(final String param, final DataProvider dataProvider) throws UnsupportedOperationException {
        return !StringsKt__StringsKt.contains$default((CharSequence) param, (CharSequence) "${", false, 2, (Object) null) ? param : this.regex.replace(param, new Function1<MatchResult, CharSequence>() { // from class: com.taobao.themis.uniapp.solution.extension.instance.MTOPPrefetchExtension.translateTemplateParam.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final CharSequence invoke(@NotNull MatchResult match) {
                Intrinsics.checkNotNullParameter(match, "match");
                if (match.getGroupValues().size() < 2) {
                    return "";
                }
                String str = match.getGroupValues().get(1);
                if (StringsKt__StringsJVMKt.startsWith$default(str, "queryParams", false, 2, null) || Intrinsics.areEqual(str, "url")) {
                    return dataProvider.getData(str);
                }
                throw new UnsupportedOperationException("unsupported parameter: " + str + ", originParam: " + param);
            }
        });
    }

    /* JADX INFO: compiled from: IMTOPPrefetchExtension.kt */
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m86443d2 = {"Lcom/taobao/themis/uniapp/solution/extension/instance/MTOPPrefetchExtension$Companion;", "", "()V", "PREFETCH_CONCURRENT_MAX", "", "PREFETCH_TIMEOUT_KEY", "", "TAG", "prefetch", "", MUSConfig.INSTANCE, "Lcom/taobao/themis/kernel/TMSInstance;", "request", "Lcom/alibaba/fastjson/JSONObject;", "callback", "Lcom/taobao/themis/uniapp/solution/extension/instance/MTOPPrefetchExtension$PrefetchCallback;", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void prefetch(TMSInstance instance, JSONObject request, final PrefetchCallback callback) {
            if (instance != null) {
                TMSAbilityManager.getInstance().callMegaAsync(instance, "themis", null, null, "mtop", "prefetchData", request, new AbilityCallback() { // from class: com.taobao.themis.uniapp.solution.extension.instance.MTOPPrefetchExtension$Companion$prefetch$1
                    @Override // com.taobao.themis.kernel.ability.callback.AbilityCallback
                    public final void onCallback(AbilityResponse abilityResponse, boolean z) {
                        MTOPPrefetchExtension.PrefetchCallback prefetchCallback = callback;
                        boolean z2 = false;
                        if (abilityResponse != null && abilityResponse.isSuccess()) {
                            z2 = true;
                        }
                        prefetchCallback.onCallback(z2, abilityResponse == null ? null : abilityResponse.getErrorCode(), abilityResponse != null ? abilityResponse.getErrorMsg() : null);
                    }
                });
            } else {
                TMSAbilityManager.getInstance().callMegaAsyncV2("themis", null, "mtop", "prefetchData", request, new AbilityCallback() { // from class: com.taobao.themis.uniapp.solution.extension.instance.MTOPPrefetchExtension$Companion$prefetch$2
                    @Override // com.taobao.themis.kernel.ability.callback.AbilityCallback
                    public final void onCallback(AbilityResponse abilityResponse, boolean z) {
                        MTOPPrefetchExtension.PrefetchCallback prefetchCallback = callback;
                        boolean z2 = false;
                        if (abilityResponse != null && abilityResponse.isSuccess()) {
                            z2 = true;
                        }
                        prefetchCallback.onCallback(z2, abilityResponse == null ? null : abilityResponse.getErrorCode(), abilityResponse != null ? abilityResponse.getErrorMsg() : null);
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: IMTOPPrefetchExtension.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tRT\u0010\r\u001aB\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00020\u0002 \u000b* \u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m86443d2 = {"Lcom/taobao/themis/uniapp/solution/extension/instance/MTOPPrefetchExtension$DataProvider;", "", "", "key", "getData", "(Ljava/lang/String;)Ljava/lang/String;", "url", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "", "kotlin.jvm.PlatformType", "", "queryMap", "Ljava/util/Map;", "Landroid/net/Uri;", ContentProviderManager.PROVIDER_URI, "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "setUri", "(Landroid/net/Uri;)V", "<init>", "(Ljava/lang/String;)V", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0})
    public static final class DataProvider {
        public final Map<String, String> queryMap;

        @NotNull
        public Uri uri;

        @NotNull
        public final String url;

        public DataProvider(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.queryMap = TMSUrlUtils.getUrlParams(url, true);
            Uri url2 = TMSUrlUtils.parseUrl(url);
            Intrinsics.checkNotNullExpressionValue(url2, "parseUrl(url)");
            this.uri = url2;
        }

        @NotNull
        public final String getData(@NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (Intrinsics.areEqual(key, "url")) {
                return this.url;
            }
            if (Intrinsics.areEqual(key, "queryParams")) {
                String query = this.uri.getQuery();
                return query == null ? "" : query;
            }
            if (!StringsKt__StringsJVMKt.startsWith$default(key, "queryParams.", false, 2, null)) {
                return "";
            }
            Map<String, String> map = this.queryMap;
            String strSubstring = key.substring(12);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            String str = map.get(strSubstring);
            return str == null ? "" : str;
        }
    }
}
