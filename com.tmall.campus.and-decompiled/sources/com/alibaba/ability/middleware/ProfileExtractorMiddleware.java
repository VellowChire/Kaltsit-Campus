package com.alibaba.ability.middleware;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.alibaba.ability.InterfaceInjection;
import com.alibaba.ability.MegaUtils;
import com.alibaba.ability.callback.IOnCallbackListener;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.env.IAbilityEnv;
import com.alibaba.ability.inject.ILogging;
import com.alibaba.ability.inject.ISwitcher;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.utils.LoggingUtils;
import com.alibaba.android.schedule.MegaScheduler;
import com.alibaba.fastjson.JSONObject;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.messager.chat.bean.ErrorMessageInfo;
import java.util.Map;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileExtractorMiddleware.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00122\u00020\u0001:\u0003\u0012\u0013\u0014B\u0005¢\u0006\u0002\u0010\u0002JL\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bj\u0002`\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¨\u0006\u0015"}, m86443d2 = {"Lcom/alibaba/ability/middleware/ProfileExtractorMiddleware;", "Lcom/alibaba/ability/middleware/IAbilityMiddleware;", "()V", "invoke", "Lcom/alibaba/ability/result/ExecuteResult;", MUSMonitor.MODULE_DIM_ABILITY, "", "api", AtomString.ATOM_EXT_context, "Lcom/alibaba/ability/env/IAbilityContext;", "params", "", "", "Lcom/alibaba/ability/AbilityData;", "callback", "Lcom/alibaba/ability/callback/IOnCallbackListener;", "next", "Lcom/alibaba/ability/middleware/IAbilityInvoker;", "Companion", "ProfileExtractorCallbackListener", "ProfileExtractorTask", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class ProfileExtractorMiddleware implements IAbilityMiddleware {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final MegaScheduler profileExtractorScheduler = new MegaScheduler("profileExtractor", 1);
    public static final Lazy isGrayVersion$delegate = LazyKt__LazyJVMKt.lazy(new Function0<Boolean>() { // from class: com.alibaba.ability.middleware.ProfileExtractorMiddleware$Companion$isGrayVersion$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2() {
            Context appContext = MegaUtils.getAppContext();
            if (appContext == null) {
                return true;
            }
            try {
                String version = appContext.getPackageManager().getPackageInfo(appContext.getPackageName(), 0).versionName;
                if (TextUtils.isEmpty(version)) {
                    return true;
                }
                Intrinsics.checkNotNullExpressionValue(version, "version");
                return StringsKt__StringsKt.split$default((CharSequence) version, new String[]{"."}, false, 0, 6, (Object) null).size() > 3;
            } catch (PackageManager.NameNotFoundException e) {
                LoggingUtils.INSTANCE.logE("Megability", "获取版本信息失败，错误原因：" + ExceptionsKt__ExceptionsKt.stackTraceToString(e));
                return true;
            }
        }
    });

    @Override // com.alibaba.ability.middleware.IAbilityMiddleware
    @Nullable
    public ExecuteResult invoke(@NotNull String ability, @NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull IOnCallbackListener callback, @NotNull IAbilityInvoker next) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(next, "next");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ExecuteResult executeResultInvoke = next.invoke(ability, api, context, params, new ProfileExtractorCallbackListener(callback, new ProfileExtractorTask(ability, api, context, params, jCurrentTimeMillis, -1L)));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        MegaScheduler megaScheduler = profileExtractorScheduler;
        ProfileExtractorTask profileExtractorTask = new ProfileExtractorTask(ability, api, context, params, jCurrentTimeMillis, jCurrentTimeMillis2);
        profileExtractorTask.setResult(executeResultInvoke);
        Unit unit = Unit.INSTANCE;
        MegaScheduler.submit$default(megaScheduler, profileExtractorTask, 0L, null, 6, null);
        return executeResultInvoke;
    }

    /* JADX INFO: compiled from: ProfileExtractorMiddleware.kt */
    @Metadata(m86442d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u001d\u001a\u00020\u0005\u0012\u0006\u0010\u001f\u001a\u00020\u0005\u0012\u0006\u0010!\u001a\u00020 \u0012\u0018\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t0#j\u0002`$\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010*\u001a\u00020'¢\u0006\u0004\b/\u00100J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0010R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R&\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t0#j\u0002`$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\"\u0010*\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010)\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00061"}, m86443d2 = {"Lcom/alibaba/ability/middleware/ProfileExtractorMiddleware$ProfileExtractorTask;", "Ljava/lang/Runnable;", "", "run", "()V", "", "pageId", "nameSpace", Constants.KEY_BUSINESSID, "", "url", "uploadAppDevtools", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "Lcom/alibaba/ability/result/ExecuteResult;", "result", "uploadRiverLog", "(Lcom/alibaba/ability/result/ExecuteResult;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "uploadTrace", "", "isCallback", "Z", "()Z", "setCallback", "(Z)V", "Lcom/alibaba/ability/result/ExecuteResult;", "getResult", "()Lcom/alibaba/ability/result/ExecuteResult;", "setResult", "(Lcom/alibaba/ability/result/ExecuteResult;)V", MUSMonitor.MODULE_DIM_ABILITY, "Ljava/lang/String;", "api", "Lcom/alibaba/ability/env/IAbilityContext;", AtomString.ATOM_EXT_context, "Lcom/alibaba/ability/env/IAbilityContext;", "", "Lcom/alibaba/ability/AbilityData;", "params", "Ljava/util/Map;", "", "startTime", "J", "endTime", "getEndTime", "()J", "setEndTime", "(J)V", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/alibaba/ability/env/IAbilityContext;Ljava/util/Map;JJ)V", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static final class ProfileExtractorTask implements Runnable {
        public final String ability;
        public final String api;
        public final IAbilityContext context;
        public long endTime;
        public boolean isCallback;
        public final Map<String, Object> params;

        @Nullable
        public ExecuteResult result;
        public long startTime;

        public ProfileExtractorTask(@NotNull String ability, @NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, long j, long j2) {
            Intrinsics.checkNotNullParameter(ability, "ability");
            Intrinsics.checkNotNullParameter(api, "api");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
            this.ability = ability;
            this.api = api;
            this.context = context;
            this.params = params;
            this.startTime = j;
            this.endTime = j2;
        }

        public final void setEndTime(long j) {
            this.endTime = j;
        }

        public final void setCallback(boolean z) {
            this.isCallback = z;
        }

        public final void setResult(@Nullable ExecuteResult executeResult) {
            this.result = executeResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            String str = (String) this.context.getUserData("pageId");
            if (str == null) {
                str = "";
            }
            Map<String, Object> userDataMap = this.context.getUserDataMap();
            if (userDataMap == null || (obj = userDataMap.get("url")) == null) {
                obj = "unknown";
            }
            IAbilityEnv abilityEnv = this.context.getAbilityEnv();
            String namespace = TextUtils.isEmpty(abilityEnv.getNamespace()) ? "unknown" : abilityEnv.getNamespace();
            String businessID = TextUtils.isEmpty(abilityEnv.getBusinessID()) ? "unknown" : abilityEnv.getBusinessID();
            ISwitcher switcher = InterfaceInjection.INSTANCE.getSwitcher();
            if (switcher != null && switcher.isConnectedAppDevTools()) {
                uploadAppDevtools(str, namespace, businessID, obj);
            }
            ExecuteResult executeResult = this.result;
            if (executeResult != null) {
                uploadRiverLog(executeResult, namespace, businessID, str);
                uploadTrace(executeResult, namespace, businessID, obj.toString());
            }
        }

        public final void uploadAppDevtools(String pageId, String nameSpace, String businessId, Object url) {
            Map<String, Object> mapEmptyMap;
            String str = this.ability + '.' + this.api;
            String str2 = (String) this.context.getUserData("callType");
            if (str2 == null) {
                str2 = "";
            }
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("url", url), TuplesKt.m86450to("pageId", pageId), TuplesKt.m86450to("callType", str2), TuplesKt.m86450to("namespace", nameSpace), TuplesKt.m86450to(Constants.KEY_BUSINESSID, businessId));
            ExecuteResult executeResult = this.result;
            if (executeResult == null || (mapEmptyMap = executeResult.toFormattedData()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            JSONObject jSONObject = new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("api", str), TuplesKt.m86450to("startTime", Long.valueOf(this.startTime)), TuplesKt.m86450to("endTime", Long.valueOf(this.endTime)), TuplesKt.m86450to("params", this.params), TuplesKt.m86450to("result", mapEmptyMap), TuplesKt.m86450to(MediationConstant.KEY_EXTRA_INFO, mapMutableMapOf)));
            ILogging logging = InterfaceInjection.INSTANCE.getLogging();
            if (logging != null) {
                logging.rvLog(5, "AppDevTools/Megability", str, String.valueOf(this.startTime), null, jSONObject);
            }
        }

        public final void uploadRiverLog(ExecuteResult result, String nameSpace, String businessId, String pageId) {
            String str;
            JSONObject jSONObject = new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("statusCode", Integer.valueOf(result.getMStatusCode())), TuplesKt.m86450to("type", result.getType())));
            if (this.isCallback) {
                str = "callback";
            } else {
                jSONObject.put("namespace", nameSpace);
                jSONObject.put(Constants.KEY_BUSINESSID, businessId);
                jSONObject.put("startTime", String.valueOf(this.startTime));
                jSONObject.put("name", this.ability);
                jSONObject.put("api", this.api);
                ISwitcher switcher = InterfaceInjection.INSTANCE.getSwitcher();
                if (switcher != null && switcher.enableParametersLog()) {
                    jSONObject.put("params", this.params);
                }
                str = "invoke";
            }
            String str2 = str;
            if (result instanceof ErrorResult) {
                ErrorResult errorResult = (ErrorResult) result;
                jSONObject.put("errorCode", errorResult.getCode());
                jSONObject.put(ErrorMessageInfo.KEY, errorResult.getMsg());
            }
            int i = result.getMStatusCode() <= 99 ? 3 : 1;
            ILogging logging = InterfaceInjection.INSTANCE.getLogging();
            if (logging != null) {
                logging.rvLog(i, "Megability/Invoke", str2, String.valueOf(this.startTime), pageId, jSONObject);
            }
        }

        public final void uploadTrace(ExecuteResult result, String nameSpace, String businessId, String url) {
            Object obj;
            Map<String, Object> userDataMap = this.context.getUserDataMap();
            if (userDataMap == null || (obj = userDataMap.get("syncCallForceMain")) == null) {
                obj = Boolean.FALSE;
            }
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("namespace", nameSpace), TuplesKt.m86450to(Constants.KEY_BUSINESSID, businessId), TuplesKt.m86450to(MUSMonitor.MODULE_DIM_ABILITY, this.ability), TuplesKt.m86450to("api", this.api), TuplesKt.m86450to("url", url), TuplesKt.m86450to("syncCallForceMain", obj.toString()));
            int mStatusCode = result.getMStatusCode();
            mapMutableMapOf.put("statusCode", String.valueOf(mStatusCode));
            if (result instanceof ErrorResult) {
                ErrorResult errorResult = (ErrorResult) result;
                mapMutableMapOf.put("errorCode", errorResult.getCode());
                mapMutableMapOf.put(ErrorMessageInfo.KEY, errorResult.getMsg());
            }
            Companion companion = ProfileExtractorMiddleware.INSTANCE;
            mapMutableMapOf.put("isBetaVersion", String.valueOf(companion.isGrayVersion()));
            MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("status", Double.valueOf(mStatusCode > 99 ? 0 : 1)));
            if (this.isCallback) {
                if (mStatusCode > 99) {
                    InterfaceInjection.INSTANCE.getMonitor();
                }
            } else {
                if (companion.isGrayVersion()) {
                    InterfaceInjection.INSTANCE.getMonitor();
                    return;
                }
                if (mStatusCode > 99) {
                    InterfaceInjection.INSTANCE.getMonitor();
                }
                InterfaceInjection.INSTANCE.getMonitor();
            }
        }
    }

    /* JADX INFO: compiled from: ProfileExtractorMiddleware.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m86443d2 = {"Lcom/alibaba/ability/middleware/ProfileExtractorMiddleware$ProfileExtractorCallbackListener;", "Lcom/alibaba/ability/callback/IOnCallbackListener;", "callback", "profileExtractor", "Lcom/alibaba/ability/middleware/ProfileExtractorMiddleware$ProfileExtractorTask;", "(Lcom/alibaba/ability/callback/IOnCallbackListener;Lcom/alibaba/ability/middleware/ProfileExtractorMiddleware$ProfileExtractorTask;)V", "onCallback", "", "result", "Lcom/alibaba/ability/result/ExecuteResult;", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static final class ProfileExtractorCallbackListener implements IOnCallbackListener {
        public final IOnCallbackListener callback;
        public final ProfileExtractorTask profileExtractor;

        public ProfileExtractorCallbackListener(@NotNull IOnCallbackListener callback, @NotNull ProfileExtractorTask profileExtractor) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            Intrinsics.checkNotNullParameter(profileExtractor, "profileExtractor");
            this.callback = callback;
            this.profileExtractor = profileExtractor;
        }

        @Override // com.alibaba.ability.callback.IOnCallbackListener
        public void onCallback(@NotNull ExecuteResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.callback.onCallback(result);
            MegaScheduler profileExtractorScheduler = ProfileExtractorMiddleware.INSTANCE.getProfileExtractorScheduler();
            ProfileExtractorTask profileExtractorTask = this.profileExtractor;
            profileExtractorTask.setResult(result);
            profileExtractorTask.setCallback(true);
            profileExtractorTask.setEndTime(System.currentTimeMillis());
            Unit unit = Unit.INSTANCE;
            MegaScheduler.submit$default(profileExtractorScheduler, profileExtractorTask, 0L, null, 6, null);
        }
    }

    /* JADX INFO: compiled from: ProfileExtractorMiddleware.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000b\u0010\rR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m86443d2 = {"Lcom/alibaba/ability/middleware/ProfileExtractorMiddleware$Companion;", "", "()V", "ABILITY_MODULE", "", "ABILITY_POINT_BETA", "ABILITY_POINT_CALLBACK_FAILED", "ABILITY_POINT_FAILED", "ABILITY_POINT_SUCC_RATE", "LOG_MODULE_DEV_TOOLS", "LOG_MODULE_INVOKE", "isGrayVersion", "", "()Z", "isGrayVersion$delegate", "Lkotlin/Lazy;", "profileExtractorScheduler", "Lcom/alibaba/android/schedule/MegaScheduler;", "getProfileExtractorScheduler", "()Lcom/alibaba/android/schedule/MegaScheduler;", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static final class Companion {
        public final boolean isGrayVersion() {
            return ((Boolean) ProfileExtractorMiddleware.isGrayVersion$delegate.getValue()).booleanValue();
        }

        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MegaScheduler getProfileExtractorScheduler() {
            return ProfileExtractorMiddleware.profileExtractorScheduler;
        }
    }
}
