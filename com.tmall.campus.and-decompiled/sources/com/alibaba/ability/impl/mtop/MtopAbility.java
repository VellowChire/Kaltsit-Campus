package com.alibaba.ability.impl.mtop;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.ali.user.open.core.util.ParamsConstants;
import com.alibaba.ability.MegaUtils;
import com.alibaba.ability.base.AbsBaseAbility;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.callback.IOnCallbackListener;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.hub.AbilityHubAdapter;
import com.alibaba.ability.impl.mtop.MtopAbility;
import com.alibaba.ability.impl.utils.OrangeUtil;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.android.schedule.MegaScheduler;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.amap.api.maps.model.MyLocationStyle;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.tao.remotebusiness.IRemoteBaseListener;
import com.taobao.tao.remotebusiness.IRemoteListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.stream.IMtopStreamListener;
import com.taobao.tao.stream.MtopBaseStreamEvent;
import com.taobao.tao.stream.MtopStreamErrorEvent;
import com.taobao.tao.stream.MtopStreamFinishEvent;
import com.taobao.tao.stream.MtopStreamResponse;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.SwitchConfigUtil;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.ApiTypeEnum;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.JsonTypeEnum;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.domain.ProtocolEnum;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopAccountSiteUtils;
import mtopsdk.mtop.intf.MtopPrefetch;
import mtopsdk.mtop.util.MtopStatistics;
import mtopsdk.xstate.XState;
import mtopsdk.xstate.util.XStateConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MtopAbility.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class MtopAbility extends AbsBaseAbility {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final MegaScheduler sParseScheduler = new MegaScheduler("mega-mtop-parse", 3);

    @NotNull
    public static final Lazy streamScheduler$delegate = LazyKt__LazyJVMKt.lazy(new Function0<MegaScheduler>() { // from class: com.alibaba.ability.impl.mtop.MtopAbility$Companion$streamScheduler$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MegaScheduler invoke() {
            return new MegaScheduler("mega-mtop-stream", 1);
        }
    });
    public static final MegaScheduler apiScheduler = new MegaScheduler("mega-mtop-call", 3);

    /* JADX INFO: compiled from: MtopAbility.kt */
    public static final class Companion {
        @NotNull
        public final MegaScheduler getStreamScheduler() {
            return (MegaScheduler) MtopAbility.streamScheduler$delegate.getValue();
        }

        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MegaScheduler getSParseScheduler() {
            return MtopAbility.sParseScheduler;
        }

        public final void postQueueWhileNonMain(Runnable runnable) {
            if (!OrangeUtil.enableMtopPostQ()) {
                runnable.run();
                return;
            }
            Thread threadCurrentThread = Thread.currentThread();
            Looper mainLooper = Looper.getMainLooper();
            Intrinsics.checkNotNullExpressionValue(mainLooper, "Looper.getMainLooper()");
            if (!Intrinsics.areEqual(threadCurrentThread, mainLooper.getThread())) {
                MegaScheduler.submit$default(MtopAbility.apiScheduler, runnable, 0L, null, 6, null);
            } else {
                runnable.run();
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.alibaba.ability.IAbility
    @Nullable
    public ExecuteResult execute(@NotNull String api, @NotNull final IAbilityContext context, @NotNull final Map<String, ? extends Object> params, @NotNull final AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            switch (api.hashCode()) {
                case -1027534271:
                    if (api.equals("prefetchData")) {
                        Companion.postQueueWhileNonMain(new Runnable() { // from class: com.alibaba.ability.impl.mtop.MtopAbility.execute.2
                            @Override // java.lang.Runnable
                            public final void run() {
                                MtopAbility.this.prefetchData(new MtopParam(params), callback, context);
                            }
                        });
                        return null;
                    }
                    break;
                case 3526536:
                    if (api.equals("send")) {
                        return requestData(new MtopParam(params), callback, context);
                    }
                    break;
                case 917836431:
                    if (api.equals("isSupportAccountSite")) {
                        return isSupportAccountSite(new MtopAccountSiteParam(params), callback, context);
                    }
                    break;
                case 1149597401:
                    if (api.equals("requestData")) {
                        Companion.postQueueWhileNonMain(new Runnable() { // from class: com.alibaba.ability.impl.mtop.MtopAbility.execute.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                MtopAbility.this.requestData(new MtopParam(params), callback, context);
                            }
                        });
                        return null;
                    }
                    break;
                case 1403438831:
                    if (api.equals("requestStream")) {
                        Companion.postQueueWhileNonMain(new Runnable() { // from class: com.alibaba.ability.impl.mtop.MtopAbility.execute.3
                            @Override // java.lang.Runnable
                            public final void run() {
                                MtopAbility.this.requestStream(new MtopParam(params), callback, context);
                            }
                        });
                        return null;
                    }
                    break;
            }
            return ErrorResult.StandardError.INSTANCE.apiNotFound("api " + api + " not found");
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            return new ErrorResult("500", message, (Map) null, 4, (DefaultConstructorMarker) null);
        }
    }

    public final ExecuteResult requestData(MtopParam mtopParam, AbilityCallback abilityCallback, IAbilityContext iAbilityContext) {
        if (Intrinsics.areEqual(mtopParam.prefetchEnable, Boolean.TRUE)) {
            return prefetchData(mtopParam, abilityCallback, iAbilityContext);
        }
        return requestData(mtopParam, abilityCallback, iAbilityContext, false);
    }

    public final ExecuteResult requestData(MtopParam mtopParam, AbilityCallback abilityCallback, IAbilityContext iAbilityContext, boolean z) {
        MtopRequest mtopRequestBuildMtopRequest = buildMtopRequest(mtopParam);
        MtopBusiness mtopBusinessBuildMtopBusiness = buildMtopBusiness(mtopRequestBuildMtopRequest, mtopParam, iAbilityContext);
        if (z) {
            mtopBusinessBuildMtopBusiness.prefetchComparator((MtopPrefetch.IPrefetchComparator) new MtopComparator()).prefetch(mtopParam.prefetchTimeout, (MtopPrefetch.IPrefetchCallback) new MtopPrefetch.IPrefetchCallback() { // from class: com.alibaba.ability.impl.mtop.MtopAbility$requestData$callbackPrefetch$1
                @Override // mtopsdk.mtop.intf.MtopPrefetch.IPrefetchCallback
                public final void onPrefetch(String str, HashMap<String, String> map) {
                }
            });
            mtopBusinessBuildMtopBusiness.startRequest();
            return null;
        }
        final MtopListener mtopListener = new MtopListener(mtopBusinessBuildMtopBusiness, mtopRequestBuildMtopRequest, abilityCallback, mtopParam, iAbilityContext);
        mtopBusinessBuildMtopBusiness.registerListener((IRemoteListener) mtopListener);
        mtopBusinessBuildMtopBusiness.startRequest();
        int i = mtopParam.timeout;
        if (i < 0) {
            mtopParam.timeout = 30000;
        } else if (i > 60000) {
            mtopParam.timeout = 60000;
        }
        MegaUtils.runOnMain(new Runnable() { // from class: com.alibaba.ability.impl.mtop.MtopAbility.requestData.1
            @Override // java.lang.Runnable
            public final void run() {
                mtopListener.onTimeOut();
            }
        }, mtopParam.timeout);
        return null;
    }

    public final ExecuteResult requestStream(MtopParam mtopParam, AbilityCallback abilityCallback, IAbilityContext iAbilityContext) {
        MtopRequest mtopRequestBuildMtopRequest = buildMtopRequest(mtopParam);
        MtopBusiness mtopBusinessBuildMtopBusiness = buildMtopBusiness(mtopRequestBuildMtopRequest, mtopParam, iAbilityContext);
        MtopStreamListener mtopStreamListener = new MtopStreamListener(mtopRequestBuildMtopRequest, abilityCallback);
        mtopBusinessBuildMtopBusiness.streamMode(true);
        mtopBusinessBuildMtopBusiness.registerListener((IMtopStreamListener) mtopStreamListener);
        mtopBusinessBuildMtopBusiness.startRequest();
        return null;
    }

    @Nullable
    public final ExecuteResult prefetchData(@NotNull MtopParam param, @NotNull AbilityCallback callback, @NotNull IAbilityContext abilityContext) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
        return requestData(param, callback, abilityContext, true);
    }

    public final ExecuteResult isSupportAccountSite(MtopAccountSiteParam mtopAccountSiteParam, AbilityCallback abilityCallback, IAbilityContext iAbilityContext) {
        if (TextUtils.isEmpty(mtopAccountSiteParam.accountSite)) {
            return new ErrorResult("400", "account参数为空", (Map) null, 4, (DefaultConstructorMarker) null);
        }
        Pair[] pairArr = new Pair[1];
        pairArr[0] = TuplesKt.m86450to("isSupport", Boolean.valueOf(MtopAccountSiteUtils.getInstanceId(mtopAccountSiteParam.accountSite) != null));
        return new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(pairArr)), null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final MtopRequest buildMtopRequest(MtopParam mtopParam) {
        MtopRequest mtopRequest = new MtopRequest();
        mtopRequest.setApiName(mtopParam.api);
        mtopRequest.setVersion(mtopParam.f4326v);
        mtopRequest.setNeedEcode(Intrinsics.areEqual(mtopParam.needLogin, Boolean.TRUE));
        Map map = mtopParam.data;
        if (map != null) {
            mtopRequest.setData(new JSONObject((Map<String, Object>) map).toString());
            boolean zIsMutableMap = TypeIntrinsics.isMutableMap(map);
            Map map2 = map;
            if (!zIsMutableMap) {
                map2 = null;
            }
            mtopRequest.dataParams = map2;
        }
        return mtopRequest;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0606  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fc A[Catch: all -> 0x0125, TryCatch #0 {all -> 0x0125, blocks: (B:46:0x00d9, B:50:0x00ed, B:51:0x00f6, B:52:0x00fb, B:53:0x00fc, B:56:0x0114, B:57:0x011d, B:58:0x0124), top: B:392:0x00d9 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MtopBusiness buildMtopBusiness(MtopRequest mtopRequest, MtopParam mtopParam, IAbilityContext iAbilityContext) {
        MtopBusiness mtopBusiness;
        MethodEnum methodEnum;
        String str;
        HashMap map;
        String str2;
        String str3;
        Map<String, ? extends Object> map2;
        String str4;
        Boolean bool;
        Boolean bool2;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        Boolean bool3;
        Object obj;
        Object userData;
        String str12;
        Object obj2;
        Object userData2;
        String str13;
        Object obj3;
        Object userData3;
        String str14;
        Object obj4;
        Object userData4;
        String str15;
        Object obj5;
        Object userData5;
        String str16;
        Object obj6;
        Object userData6;
        Boolean bool4;
        Object obj7;
        Object userData7;
        String str17;
        String str18;
        Object obj8;
        Object userData8;
        String str19;
        Object obj9;
        Object userData9;
        String str20;
        Object obj10;
        Object userData10;
        String str21;
        Object obj11;
        Object userData11;
        Object userData12;
        int iIndexOf$default;
        String str22 = mtopParam.accountSite;
        String instanceId = str22 != null ? MtopAccountSiteUtils.getInstanceId(str22) : null;
        if (instanceId != null) {
            Context context = iAbilityContext.getAbilityEnv().getContext();
            mtopBusiness = context == null ? null : MtopBusiness.build(Mtop.instance(instanceId, context), mtopRequest);
            if (mtopBusiness == null) {
            }
            mtopBusiness.showLoginUI(!Intrinsics.areEqual(mtopParam.sessionOption, "AUTO_LOGIN_ONLY"));
            if (Intrinsics.areEqual(mtopParam.useWua, Boolean.TRUE)) {
                mtopBusiness.useWua();
            }
            methodEnum = MethodEnum.POST;
            if (!StringsKt__StringsJVMKt.equals(methodEnum.getMethod(), mtopParam.method, true)) {
                methodEnum = MethodEnum.GET;
            }
            mtopBusiness.reqMethod(methodEnum);
            str = mtopParam.dataType;
            if (!Intrinsics.areEqual(str, "json")) {
                mtopBusiness.setJsonType(JsonTypeEnum.JSON);
            } else if (Intrinsics.areEqual(str, "originaljson")) {
                mtopBusiness.setJsonType(JsonTypeEnum.ORIGINALJSON);
            }
            Unit unit = Unit.INSTANCE;
            if (mtopParam.extHeaders == null && (!r4.isEmpty())) {
                map = new HashMap();
                Map<String, ? extends Object> map3 = mtopParam.extHeaders;
                Intrinsics.checkNotNull(map3);
                str2 = null;
                for (Map.Entry<String, ? extends Object> entry : map3.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        map.put(key, value.toString());
                        if (StringsKt__StringsJVMKt.equals("referer", key, true)) {
                            str2 = key;
                        }
                    }
                }
            } else {
                map = null;
                str2 = null;
            }
            str3 = (String) iAbilityContext.getUserData("url");
            if (str3 != null && str3.length() != 0) {
                try {
                    iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str3, "?", 0, false, 6, (Object) null);
                    if (iIndexOf$default != -1) {
                        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str3, "#", 0, false, 6, (Object) null);
                        if (iIndexOf$default2 != -1) {
                            if (str3 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                            }
                            String strSubstring = str3.substring(0, iIndexOf$default2);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            str3 = strSubstring;
                        }
                    } else {
                        if (str3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        String strSubstring2 = str3.substring(0, iIndexOf$default);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        str3 = strSubstring2;
                    }
                } catch (Throwable unused) {
                }
            }
            if (str3 != null && str3.length() != 0) {
                if (map == null) {
                    map = new HashMap();
                }
                if (str2 != null || str2.length() == 0) {
                    map.put("referer", str3);
                } else {
                    map.put(str2, str3);
                }
            }
            if (map != null) {
                mtopBusiness.headers((Map<String, String>) map);
            }
            map2 = mtopParam.extQuerys;
            if (map2 != null) {
                for (Map.Entry<String, ? extends Object> entry2 : map2.entrySet()) {
                    String key2 = entry2.getKey();
                    Object value2 = entry2.getValue();
                    if (value2 != null) {
                        mtopBusiness.addHttpQueryParameter(key2, value2.toString());
                    }
                }
                Unit unit2 = Unit.INSTANCE;
            }
            str4 = mtopParam.ttid;
            if (str4 != null && str4.length() != 0) {
                mtopBusiness.ttid(mtopParam.ttid);
            }
            bool = mtopParam.retryForbidden;
            bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool2)) {
                mtopBusiness.retryTime(0);
            }
            str5 = mtopParam.bizID;
            if (str5 == null && str5.length() != 0) {
                mtopBusiness.setBizId(mtopParam.bizID);
            } else if (iAbilityContext.getUserData("bizId") != null) {
                Object userData13 = iAbilityContext.getUserData("bizId");
                Intrinsics.checkNotNull(userData13);
                mtopBusiness.setBizId(((Number) userData13).intValue());
            }
            str6 = mtopParam.topic;
            if (str6 != null && str6.length() != 0) {
                mtopBusiness.setBizTopic(mtopParam.topic);
            }
            str7 = mtopParam.unit;
            if (str7 != null && str7.length() != 0) {
                mtopBusiness.setUnitStrategy(mtopParam.unit);
            }
            str8 = mtopParam.mpHost;
            if (str8 != null && str8.length() != 0) {
                mtopBusiness.setCustomDomain(mtopParam.mpHost);
            }
            str9 = mtopParam.userAgent;
            if (str9 != null && str9.length() != 0) {
                HashMap map4 = new HashMap();
                String str23 = mtopParam.userAgent;
                Intrinsics.checkNotNull(str23);
                map4.put(HttpHeaderConstant.X_UA, str23);
                mtopBusiness.headers((Map<String, String>) map4);
            }
            str10 = mtopParam.pageUrl;
            if (str10 != null && str10.length() != 0) {
                mtopBusiness.setPageUrl(mtopParam.pageUrl);
            }
            if (Intrinsics.areEqual(mtopParam.useHttps, bool2)) {
                mtopBusiness.protocol(ProtocolEnum.HTTP);
            } else {
                mtopBusiness.protocol(ProtocolEnum.HTTPSECURE);
            }
            if (Intrinsics.areEqual(mtopParam.useCache, bool2)) {
                mtopBusiness.useCache();
            }
            str11 = mtopParam.userInfo;
            if (str11 != null && str11.length() != 0) {
                mtopBusiness.setUserInfo(mtopParam.userInfo);
            }
            mtopBusiness.allowSwitchToPOST(Intrinsics.areEqual(mtopParam.allowSwitchToPOST, bool2));
            bool3 = mtopParam.enableUpCompress;
            if (bool3 != null) {
                mtopBusiness.upstreamCompress(bool3.booleanValue());
                Unit unit3 = Unit.INSTANCE;
            }
            Map<String, ? extends Object> map5 = mtopParam.extParams;
            obj = map5 == null ? map5.get("miniAppKey") : null;
            if ((obj instanceof String) || ((CharSequence) obj).length() <= 0) {
                userData = iAbilityContext.getUserData("miniAppKey");
            } else {
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                userData = Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE)) ? (String) Boolean.valueOf(Boolean.parseBoolean((String) obj)) : Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class)) ? (String) obj : null;
            }
            str12 = (String) userData;
            if (str12 != null) {
                mtopBusiness.setMiniAppKey(str12);
                Unit unit4 = Unit.INSTANCE;
            }
            Map<String, ? extends Object> map6 = mtopParam.extParams;
            obj2 = map6 == null ? map6.get("requestSourceAppKey") : null;
            if ((obj2 instanceof String) || ((CharSequence) obj2).length() <= 0) {
                userData2 = iAbilityContext.getUserData("requestSourceAppKey");
            } else {
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                userData2 = Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE)) ? (String) Boolean.valueOf(Boolean.parseBoolean((String) obj2)) : Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class)) ? (String) obj2 : null;
            }
            str13 = (String) userData2;
            if (str13 != null) {
                mtopBusiness.setRequestSourceAppKey(str13);
                Unit unit5 = Unit.INSTANCE;
            }
            Map<String, ? extends Object> map7 = mtopParam.extParams;
            obj3 = map7 == null ? map7.get("openBizData") : null;
            if ((obj3 instanceof String) || ((CharSequence) obj3).length() <= 0) {
                userData3 = iAbilityContext.getUserData("openBizData");
            } else {
                KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
                userData3 = Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE)) ? (String) Boolean.valueOf(Boolean.parseBoolean((String) obj3)) : Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class)) ? (String) obj3 : null;
            }
            str14 = (String) userData3;
            if (str14 != null) {
                mtopBusiness.setOpenBizData(str14);
                Unit unit6 = Unit.INSTANCE;
            }
            Map<String, ? extends Object> map8 = mtopParam.extParams;
            obj4 = map8 == null ? map8.get("openBiz") : null;
            if ((obj4 instanceof String) || ((CharSequence) obj4).length() <= 0) {
                userData4 = iAbilityContext.getUserData("openBiz");
            } else {
                KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(String.class);
                userData4 = Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Boolean.TYPE)) ? (String) Boolean.valueOf(Boolean.parseBoolean((String) obj4)) : Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(String.class)) ? (String) obj4 : null;
            }
            str15 = (String) userData4;
            if (str15 != null) {
                mtopBusiness.setOpenBiz(str15);
                Unit unit7 = Unit.INSTANCE;
            }
            Map<String, ? extends Object> map9 = mtopParam.extParams;
            obj5 = map9 == null ? map9.get("openAppKey") : null;
            if ((obj5 instanceof String) || ((CharSequence) obj5).length() <= 0) {
                userData5 = iAbilityContext.getUserData("openAppKey");
            } else {
                KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(String.class);
                userData5 = Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Boolean.TYPE)) ? (String) Boolean.valueOf(Boolean.parseBoolean((String) obj5)) : Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(String.class)) ? (String) obj5 : null;
            }
            str16 = (String) userData5;
            if (str16 != null) {
                mtopBusiness.mtopProp.openAppKey = str16;
                Unit unit8 = Unit.INSTANCE;
            }
            Map<String, ? extends Object> map10 = mtopParam.extParams;
            obj6 = map10 == null ? map10.get("isInnerOpen") : null;
            if ((obj6 instanceof String) || ((CharSequence) obj6).length() <= 0) {
                userData6 = iAbilityContext.getUserData("isInnerOpen");
            } else {
                KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Boolean.class);
                userData6 = Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Boolean.TYPE)) ? Boolean.valueOf(Boolean.parseBoolean((String) obj6)) : Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(String.class)) ? (Boolean) obj6 : null;
            }
            bool4 = (Boolean) userData6;
            if (bool4 != null) {
                mtopBusiness.mtopProp.isInnerOpen = bool4.booleanValue();
                Unit unit9 = Unit.INSTANCE;
            }
            Map<String, ? extends Object> map11 = mtopParam.extParams;
            obj7 = map11 == null ? map11.get("apiType") : null;
            if ((obj7 instanceof String) || ((CharSequence) obj7).length() <= 0) {
                userData7 = iAbilityContext.getUserData("apiType");
            } else {
                KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(String.class);
                userData7 = Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(Boolean.TYPE)) ? (String) Boolean.valueOf(Boolean.parseBoolean((String) obj7)) : Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(String.class)) ? (String) obj7 : null;
            }
            str17 = (String) userData7;
            if (str17 != null) {
                ApiTypeEnum apiTypeEnum = ApiTypeEnum.ISV_OPEN_API;
                if (Intrinsics.areEqual(apiTypeEnum.getApiType(), str17)) {
                    mtopBusiness.mtopProp.apiType = apiTypeEnum;
                }
                Unit unit10 = Unit.INSTANCE;
            }
            str18 = mtopBusiness.mtopProp.openAppKey;
            Intrinsics.checkNotNullExpressionValue(str18, "mtopBusiness.mtopProp.openAppKey");
            if (str18.length() > 0) {
                MtopNetworkProp mtopNetworkProp = mtopBusiness.mtopProp;
                if (mtopNetworkProp.isInnerOpen && mtopNetworkProp.apiType == ApiTypeEnum.ISV_OPEN_API) {
                    Map<String, ? extends Object> map12 = mtopParam.extParams;
                    Object obj12 = map12 != null ? map12.get(XStateConstants.KEY_ACCESS_TOKEN) : null;
                    if (!(obj12 instanceof String) || ((CharSequence) obj12).length() <= 0) {
                        userData12 = iAbilityContext.getUserData(XStateConstants.KEY_ACCESS_TOKEN);
                    } else {
                        KClass orCreateKotlinClass8 = Reflection.getOrCreateKotlinClass(String.class);
                        userData12 = Intrinsics.areEqual(orCreateKotlinClass8, Reflection.getOrCreateKotlinClass(Boolean.TYPE)) ? (String) Boolean.valueOf(Boolean.parseBoolean((String) obj12)) : Intrinsics.areEqual(orCreateKotlinClass8, Reflection.getOrCreateKotlinClass(String.class)) ? (String) obj12 : null;
                    }
                    String str24 = (String) userData12;
                    if (str24 == null || str24.length() == 0) {
                        Intrinsics.checkNotNullExpressionValue(mtopBusiness, "mtopBusiness");
                        Mtop mtopInstance = mtopBusiness.getMtopInstance();
                        Intrinsics.checkNotNullExpressionValue(mtopInstance, "mtopBusiness.mtopInstance");
                        XState.removeKey(StringUtils.concatStr(mtopInstance.getInstanceId(), mtopBusiness.mtopProp.openAppKey), XStateConstants.KEY_ACCESS_TOKEN);
                    } else {
                        Intrinsics.checkNotNullExpressionValue(mtopBusiness, "mtopBusiness");
                        Mtop mtopInstance2 = mtopBusiness.getMtopInstance();
                        Intrinsics.checkNotNullExpressionValue(mtopInstance2, "mtopBusiness.mtopInstance");
                        XState.setValue(StringUtils.concatStr(mtopInstance2.getInstanceId(), mtopBusiness.mtopProp.openAppKey), XStateConstants.KEY_ACCESS_TOKEN, str24);
                    }
                }
            }
            Map<String, ? extends Object> map13 = mtopParam.extParams;
            obj8 = map13 == null ? map13.get(ParamsConstants.Key.PARAM_TRACE_ID) : null;
            if ((obj8 instanceof String) || ((CharSequence) obj8).length() <= 0) {
                userData8 = iAbilityContext.getUserData(ParamsConstants.Key.PARAM_TRACE_ID);
            } else {
                KClass orCreateKotlinClass9 = Reflection.getOrCreateKotlinClass(String.class);
                userData8 = Intrinsics.areEqual(orCreateKotlinClass9, Reflection.getOrCreateKotlinClass(Boolean.TYPE)) ? (String) Boolean.valueOf(Boolean.parseBoolean((String) obj8)) : Intrinsics.areEqual(orCreateKotlinClass9, Reflection.getOrCreateKotlinClass(String.class)) ? (String) obj8 : null;
            }
            str19 = (String) userData8;
            if (str19 != null) {
                mtopBusiness.setPTraceId(str19);
                Unit unit11 = Unit.INSTANCE;
            }
            Map<String, ? extends Object> map14 = mtopParam.extParams;
            obj9 = map14 == null ? map14.get("customOnlineDomain") : null;
            if ((obj9 instanceof String) || ((CharSequence) obj9).length() <= 0) {
                userData9 = iAbilityContext.getUserData("customOnlineDomain");
            } else {
                KClass orCreateKotlinClass10 = Reflection.getOrCreateKotlinClass(String.class);
                userData9 = Intrinsics.areEqual(orCreateKotlinClass10, Reflection.getOrCreateKotlinClass(Boolean.TYPE)) ? (String) Boolean.valueOf(Boolean.parseBoolean((String) obj9)) : Intrinsics.areEqual(orCreateKotlinClass10, Reflection.getOrCreateKotlinClass(String.class)) ? (String) obj9 : null;
            }
            str20 = (String) userData9;
            if (str20 == null) {
                str20 = "";
            }
            Map<String, ? extends Object> map15 = mtopParam.extParams;
            obj10 = map15 == null ? map15.get("customPreDomain") : null;
            if ((obj10 instanceof String) || ((CharSequence) obj10).length() <= 0) {
                userData10 = iAbilityContext.getUserData("customPreDomain");
            } else {
                KClass orCreateKotlinClass11 = Reflection.getOrCreateKotlinClass(String.class);
                userData10 = Intrinsics.areEqual(orCreateKotlinClass11, Reflection.getOrCreateKotlinClass(Boolean.TYPE)) ? (String) Boolean.valueOf(Boolean.parseBoolean((String) obj10)) : Intrinsics.areEqual(orCreateKotlinClass11, Reflection.getOrCreateKotlinClass(String.class)) ? (String) obj10 : null;
            }
            str21 = (String) userData10;
            if (str21 == null) {
                str21 = "";
            }
            Map<String, ? extends Object> map16 = mtopParam.extParams;
            obj11 = map16 == null ? map16.get("customTestDomain") : null;
            if ((obj11 instanceof String) || ((CharSequence) obj11).length() <= 0) {
                userData11 = iAbilityContext.getUserData("customTestDomain");
            } else {
                KClass orCreateKotlinClass12 = Reflection.getOrCreateKotlinClass(String.class);
                userData11 = Intrinsics.areEqual(orCreateKotlinClass12, Reflection.getOrCreateKotlinClass(Boolean.TYPE)) ? (String) Boolean.valueOf(Boolean.parseBoolean((String) obj11)) : Intrinsics.areEqual(orCreateKotlinClass12, Reflection.getOrCreateKotlinClass(String.class)) ? (String) obj11 : null;
            }
            String str25 = (String) userData11;
            mtopBusiness.setCustomDomain(str20, str21, str25 != null ? str25 : "");
            Intrinsics.checkNotNullExpressionValue(mtopBusiness, "mtopBusiness");
            return mtopBusiness;
        }
        mtopBusiness = MtopBusiness.build(mtopRequest);
        mtopBusiness.showLoginUI(!Intrinsics.areEqual(mtopParam.sessionOption, "AUTO_LOGIN_ONLY"));
        if (Intrinsics.areEqual(mtopParam.useWua, Boolean.TRUE)) {
        }
        methodEnum = MethodEnum.POST;
        if (!StringsKt__StringsJVMKt.equals(methodEnum.getMethod(), mtopParam.method, true)) {
        }
        mtopBusiness.reqMethod(methodEnum);
        str = mtopParam.dataType;
        if (!Intrinsics.areEqual(str, "json")) {
        }
        Unit unit12 = Unit.INSTANCE;
        if (mtopParam.extHeaders == null) {
            map = null;
            str2 = null;
        }
        str3 = (String) iAbilityContext.getUserData("url");
        if (str3 != null) {
            iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str3, "?", 0, false, 6, (Object) null);
            if (iIndexOf$default != -1) {
            }
        }
        if (str3 != null) {
            if (map == null) {
            }
            if (str2 != null) {
                map.put("referer", str3);
            }
        }
        if (map != null) {
        }
        map2 = mtopParam.extQuerys;
        if (map2 != null) {
        }
        str4 = mtopParam.ttid;
        if (str4 != null) {
            mtopBusiness.ttid(mtopParam.ttid);
        }
        bool = mtopParam.retryForbidden;
        bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
        }
        str5 = mtopParam.bizID;
        if (str5 == null) {
            if (iAbilityContext.getUserData("bizId") != null) {
            }
        }
        str6 = mtopParam.topic;
        if (str6 != null) {
            mtopBusiness.setBizTopic(mtopParam.topic);
        }
        str7 = mtopParam.unit;
        if (str7 != null) {
            mtopBusiness.setUnitStrategy(mtopParam.unit);
        }
        str8 = mtopParam.mpHost;
        if (str8 != null) {
            mtopBusiness.setCustomDomain(mtopParam.mpHost);
        }
        str9 = mtopParam.userAgent;
        if (str9 != null) {
            HashMap map42 = new HashMap();
            String str232 = mtopParam.userAgent;
            Intrinsics.checkNotNull(str232);
            map42.put(HttpHeaderConstant.X_UA, str232);
            mtopBusiness.headers((Map<String, String>) map42);
        }
        str10 = mtopParam.pageUrl;
        if (str10 != null) {
            mtopBusiness.setPageUrl(mtopParam.pageUrl);
        }
        if (Intrinsics.areEqual(mtopParam.useHttps, bool2)) {
        }
        if (Intrinsics.areEqual(mtopParam.useCache, bool2)) {
        }
        str11 = mtopParam.userInfo;
        if (str11 != null) {
            mtopBusiness.setUserInfo(mtopParam.userInfo);
        }
        mtopBusiness.allowSwitchToPOST(Intrinsics.areEqual(mtopParam.allowSwitchToPOST, bool2));
        bool3 = mtopParam.enableUpCompress;
        if (bool3 != null) {
        }
        Map<String, ? extends Object> map52 = mtopParam.extParams;
        if (map52 == null) {
        }
        if (obj instanceof String) {
            userData = iAbilityContext.getUserData("miniAppKey");
        }
        str12 = (String) userData;
        if (str12 != null) {
        }
        Map<String, ? extends Object> map62 = mtopParam.extParams;
        if (map62 == null) {
        }
        if (obj2 instanceof String) {
            userData2 = iAbilityContext.getUserData("requestSourceAppKey");
        }
        str13 = (String) userData2;
        if (str13 != null) {
        }
        Map<String, ? extends Object> map72 = mtopParam.extParams;
        if (map72 == null) {
        }
        if (obj3 instanceof String) {
            userData3 = iAbilityContext.getUserData("openBizData");
        }
        str14 = (String) userData3;
        if (str14 != null) {
        }
        Map<String, ? extends Object> map82 = mtopParam.extParams;
        if (map82 == null) {
        }
        if (obj4 instanceof String) {
            userData4 = iAbilityContext.getUserData("openBiz");
        }
        str15 = (String) userData4;
        if (str15 != null) {
        }
        Map<String, ? extends Object> map92 = mtopParam.extParams;
        if (map92 == null) {
        }
        if (obj5 instanceof String) {
            userData5 = iAbilityContext.getUserData("openAppKey");
        }
        str16 = (String) userData5;
        if (str16 != null) {
        }
        Map<String, ? extends Object> map102 = mtopParam.extParams;
        if (map102 == null) {
        }
        if (obj6 instanceof String) {
            userData6 = iAbilityContext.getUserData("isInnerOpen");
        }
        bool4 = (Boolean) userData6;
        if (bool4 != null) {
        }
        Map<String, ? extends Object> map112 = mtopParam.extParams;
        if (map112 == null) {
        }
        if (obj7 instanceof String) {
            userData7 = iAbilityContext.getUserData("apiType");
        }
        str17 = (String) userData7;
        if (str17 != null) {
        }
        str18 = mtopBusiness.mtopProp.openAppKey;
        Intrinsics.checkNotNullExpressionValue(str18, "mtopBusiness.mtopProp.openAppKey");
        if (str18.length() > 0) {
        }
        Map<String, ? extends Object> map132 = mtopParam.extParams;
        if (map132 == null) {
        }
        if (obj8 instanceof String) {
            userData8 = iAbilityContext.getUserData(ParamsConstants.Key.PARAM_TRACE_ID);
        }
        str19 = (String) userData8;
        if (str19 != null) {
        }
        Map<String, ? extends Object> map142 = mtopParam.extParams;
        if (map142 == null) {
        }
        if (obj9 instanceof String) {
            userData9 = iAbilityContext.getUserData("customOnlineDomain");
        }
        str20 = (String) userData9;
        if (str20 == null) {
        }
        Map<String, ? extends Object> map152 = mtopParam.extParams;
        if (map152 == null) {
        }
        if (obj10 instanceof String) {
            userData10 = iAbilityContext.getUserData("customPreDomain");
        }
        str21 = (String) userData10;
        if (str21 == null) {
        }
        Map<String, ? extends Object> map162 = mtopParam.extParams;
        if (map162 == null) {
        }
        if (obj11 instanceof String) {
            userData11 = iAbilityContext.getUserData("customTestDomain");
        }
        String str252 = (String) userData11;
        mtopBusiness.setCustomDomain(str20, str21, str252 != null ? str252 : "");
        Intrinsics.checkNotNullExpressionValue(mtopBusiness, "mtopBusiness");
        return mtopBusiness;
    }

    /* JADX INFO: compiled from: MtopAbility.kt */
    public static final class MtopListener implements IRemoteBaseListener {
        public final IAbilityContext abilityContext;
        public MtopResponse cachedResponse;
        public final AbilityCallback callback;
        public final AtomicBoolean isFinish;
        public final MtopBusiness mtopBusiness;
        public final MtopRequest mtopRequest;
        public final MtopParam param;

        public MtopListener(@NotNull MtopBusiness mtopBusiness, @NotNull MtopRequest mtopRequest, @NotNull AbilityCallback callback, @NotNull MtopParam param, @NotNull IAbilityContext abilityContext) {
            Intrinsics.checkNotNullParameter(mtopBusiness, "mtopBusiness");
            Intrinsics.checkNotNullParameter(mtopRequest, "mtopRequest");
            Intrinsics.checkNotNullParameter(callback, "callback");
            Intrinsics.checkNotNullParameter(param, "param");
            Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
            this.mtopBusiness = mtopBusiness;
            this.mtopRequest = mtopRequest;
            this.callback = callback;
            this.param = param;
            this.abilityContext = abilityContext;
            showLoading();
            this.isFinish = new AtomicBoolean(false);
        }

        public final void showLoading() {
            AbilityHubAdapter adapter;
            Map<String, ? extends Object> map = this.param.loadingConfig;
            if (map == null || (adapter = this.abilityContext.getAbilityEnv().getAdapter()) == null) {
                return;
            }
            adapter.syncCall(DXRecyclerLayout.LOAD_MORE_LOADING_STRING, "show", this.abilityContext, map, new IOnCallbackListener() { // from class: com.alibaba.ability.impl.mtop.MtopAbility$MtopListener$showLoading$1$1$1
                @Override // com.alibaba.ability.callback.IOnCallbackListener
                public void onCallback(@NotNull ExecuteResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                }
            });
        }

        public final void hideLoading() {
            AbilityHubAdapter adapter;
            Map<String, ? extends Object> map = this.param.loadingConfig;
            if (map == null || (adapter = this.abilityContext.getAbilityEnv().getAdapter()) == null) {
                return;
            }
            adapter.syncCall(DXRecyclerLayout.LOAD_MORE_LOADING_STRING, AKConst.API_HIDE, this.abilityContext, map, new IOnCallbackListener() { // from class: com.alibaba.ability.impl.mtop.MtopAbility$MtopListener$hideLoading$1$1$1
                @Override // com.alibaba.ability.callback.IOnCallbackListener
                public void onCallback(@NotNull ExecuteResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                }
            });
        }

        public final void onTimeOut() {
            if (this.isFinish.compareAndSet(false, true)) {
                this.mtopBusiness.cancelRequest();
                try {
                    MtopResponse mtopResponse = this.cachedResponse;
                    if (mtopResponse != null) {
                        handleSuccessResult(mtopResponse);
                    } else {
                        handleErrorResult(null);
                    }
                } catch (Exception unused) {
                }
            }
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteListener
        public void onSuccess(int i, @Nullable MtopResponse mtopResponse, @Nullable BaseOutDo baseOutDo, @Nullable Object obj) {
            if (this.isFinish.compareAndSet(false, true)) {
                handleSuccessResult(mtopResponse);
            }
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteListener
        public void onError(int i, @Nullable MtopResponse mtopResponse, @Nullable Object obj) {
            if (this.isFinish.compareAndSet(false, true)) {
                handleErrorResult(mtopResponse);
            }
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteBaseListener
        public void onSystemError(int i, @Nullable MtopResponse mtopResponse, @Nullable Object obj) {
            if (this.isFinish.compareAndSet(false, true)) {
                handleErrorResult(mtopResponse);
            }
        }

        public final void handleSuccessResult(MtopResponse mtopResponse) {
            hideLoading();
            if (Intrinsics.areEqual(this.param.droidParseAsync, Boolean.TRUE)) {
                MegaScheduler.submit$default(MtopAbility.Companion.getSParseScheduler(), new MtopAbility$MtopListener$handleSuccessResult$1(this, mtopResponse), 0L, null, 6, null);
                return;
            }
            if (mtopResponse != null) {
                byte[] bytedata = mtopResponse.getBytedata();
                Intrinsics.checkNotNullExpressionValue(bytedata, "response.bytedata");
                JSONObject object = JSON.parseObject(new String(bytedata, Charsets.UTF_8));
                addHeaderForResult(mtopResponse, object);
                addStatInfo(mtopResponse, object);
                this.callback.callback(new FinishResult(object, "onReceiveData"));
            }
        }

        public final void handleErrorResult(MtopResponse mtopResponse) {
            hideLoading();
            JSONObject jSONObjectProduceErrorResponseJson = produceErrorResponseJson(mtopResponse, this.mtopRequest);
            addHeaderForResult(mtopResponse, jSONObjectProduceErrorResponseJson);
            addStatInfo(mtopResponse, jSONObjectProduceErrorResponseJson);
            this.callback.callback(new FinishResult(jSONObjectProduceErrorResponseJson, "onFailure"));
        }

        public final void addHeaderForResult(MtopResponse mtopResponse, JSONObject jSONObject) {
            Map<String, List<String>> headerFields;
            String strJoin;
            if (mtopResponse == null || jSONObject == null || (headerFields = mtopResponse.getHeaderFields()) == null) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (value == null) {
                    strJoin = "";
                } else {
                    strJoin = TextUtils.join(SymbolExpUtil.SYMBOL_COMMA, value);
                }
                if (key != null) {
                    jSONObject2.put(key, strJoin);
                }
            }
            jSONObject.put(SwitchConfigUtil.ENABLE_RESPONSE_HEADER, jSONObject2);
        }

        public final void addStatInfo(MtopResponse mtopResponse, JSONObject jSONObject) {
            if (mtopResponse == null || jSONObject == null) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            MtopStatistics mtopStat = mtopResponse.getMtopStat();
            if (mtopStat != null) {
                jSONObject2.put("falcoId", mtopStat.falcoId);
                jSONObject2.put("eagleEyeTraceId", mtopStat.eagleEyeTraceId);
                jSONObject2.put("isPrefetch", Boolean.valueOf(mtopStat.isPrefetch));
            }
            jSONObject.put("statInfo", jSONObject2);
        }

        public final JSONObject produceErrorResponseJson(MtopResponse mtopResponse, MtopRequest mtopRequest) {
            JSONObject jSONObject;
            String retCode;
            String retMsg;
            if (mtopResponse == null || mtopResponse.getBytedata() == null) {
                jSONObject = null;
            } else {
                try {
                    byte[] bytedata = mtopResponse.getBytedata();
                    Intrinsics.checkNotNullExpressionValue(bytedata, "mtopResponse.bytedata");
                    jSONObject = JSON.parseObject(new String(bytedata, Charsets.UTF_8));
                } catch (Throwable unused) {
                    jSONObject = null;
                }
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
                String version = "";
                jSONObject.put("api", mtopRequest != null ? mtopRequest.getApiName() : "");
                if (mtopRequest != null) {
                    version = mtopRequest.getVersion();
                }
                jSONObject.put("v", version);
                jSONObject.put("data", new JSONObject());
                JSONArray jSONArray = new JSONArray();
                jSONObject.put("ret", jSONArray);
                if (mtopResponse == null) {
                    retCode = "FAIL_TIME_OUT";
                    retMsg = "请求超时";
                } else if (mtopResponse.getRetCode() == null) {
                    retCode = "FAIL_SYS_REQUEST_EXPIRED";
                    retMsg = "请求失效";
                } else {
                    retCode = mtopResponse.getRetCode();
                    retMsg = mtopResponse.getRetMsg();
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%s::%s", Arrays.copyOf(new Object[]{retCode, retMsg}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
                jSONArray.add(str);
            }
            if (mtopResponse != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("responseCode", Integer.valueOf(mtopResponse.getResponseCode()));
                jSONObject2.put("mappingCode", mtopResponse.getMappingCode());
                jSONObject2.put(MediationConstant.KEY_ERROR_MSG, mtopResponse.getRetMsg());
                jSONObject2.put("retCode", mtopResponse.getRetCode());
                jSONObject2.put("apiName", mtopResponse.getApi());
                jSONObject.put(MyLocationStyle.ERROR_INFO, jSONObject2);
            }
            return jSONObject;
        }
    }

    /* JADX INFO: compiled from: MtopAbility.kt */
    public static final class MtopStreamListener implements IMtopStreamListener {
        public final AbilityCallback callback;
        public final MtopRequest mtopRequest;

        public MtopStreamListener(@NotNull MtopRequest mtopRequest, @NotNull AbilityCallback callback) {
            Intrinsics.checkNotNullParameter(mtopRequest, "mtopRequest");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.mtopRequest = mtopRequest;
            this.callback = callback;
        }

        @Override // com.taobao.tao.stream.IMtopStreamListener
        public void onReceiveData(@Nullable MtopStreamResponse mtopStreamResponse, @Nullable BaseOutDo baseOutDo, int i, @Nullable Object obj) {
            MegaScheduler.submit$default(MtopAbility.Companion.getStreamScheduler(), new MtopAbility$MtopStreamListener$onReceiveData$1(this, mtopStreamResponse), 0L, null, 6, null);
        }

        public final void addHeaderForResult(Map<String, ? extends List<String>> map, JSONObject jSONObject) {
            if (map == null || jSONObject == null) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, ? extends List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                String strJoin = TextUtils.join(SymbolExpUtil.SYMBOL_COMMA, entry.getValue());
                if (key != null) {
                    jSONObject2.put(key, strJoin);
                }
            }
            jSONObject.put(SwitchConfigUtil.ENABLE_RESPONSE_HEADER, jSONObject2);
        }

        @Override // com.taobao.tao.stream.IMtopStreamListener
        public void onError(@Nullable MtopStreamErrorEvent mtopStreamErrorEvent, int i, @Nullable Object obj) {
            JSONObject jSONObjectProduceErrorResponseJson = produceErrorResponseJson(this.mtopRequest, mtopStreamErrorEvent);
            addHeaderForResult(mtopStreamErrorEvent != null ? mtopStreamErrorEvent.headerFields : null, jSONObjectProduceErrorResponseJson);
            this.callback.callback(new FinishResult(jSONObjectProduceErrorResponseJson, "onFailure"));
        }

        @Override // com.taobao.tao.stream.IMtopStreamListener
        public void onFinish(@Nullable final MtopStreamFinishEvent mtopStreamFinishEvent, int i, @Nullable Object obj) {
            MegaScheduler.submit$default(MtopAbility.Companion.getStreamScheduler(), new Runnable() { // from class: com.alibaba.ability.impl.mtop.MtopAbility$MtopStreamListener$onFinish$1
                @Override // java.lang.Runnable
                public final void run() {
                    MtopAbility.MtopStreamListener mtopStreamListener = this.this$0;
                    final JSONObject jSONObjectProduceErrorResponseJson = mtopStreamListener.produceErrorResponseJson(mtopStreamListener.mtopRequest, mtopStreamFinishEvent);
                    MtopAbility.MtopStreamListener mtopStreamListener2 = this.this$0;
                    MtopStreamFinishEvent mtopStreamFinishEvent2 = mtopStreamFinishEvent;
                    mtopStreamListener2.addHeaderForResult(mtopStreamFinishEvent2 != null ? mtopStreamFinishEvent2.headerFields : null, jSONObjectProduceErrorResponseJson);
                    MegaUtils.runOnMain$default(new Runnable() { // from class: com.alibaba.ability.impl.mtop.MtopAbility$MtopStreamListener$onFinish$1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            MtopAbility$MtopStreamListener$onFinish$1.this.this$0.callback.callback(new FinishResult(jSONObjectProduceErrorResponseJson, DAttrConstant.VIEW_EVENT_FINISH));
                        }
                    }, 0L, 2, null);
                }
            }, 0L, null, 6, null);
        }

        public final JSONObject produceErrorResponseJson(MtopRequest mtopRequest, MtopBaseStreamEvent mtopBaseStreamEvent) {
            String str;
            String str2;
            JSONObject jSONObject = new JSONObject();
            String version = "";
            jSONObject.put("api", mtopRequest != null ? mtopRequest.getApiName() : "");
            if (mtopRequest != null) {
                version = mtopRequest.getVersion();
            }
            jSONObject.put("v", version);
            jSONObject.put("data", new JSONObject());
            JSONArray jSONArray = new JSONArray();
            jSONObject.put("ret", jSONArray);
            if (mtopBaseStreamEvent == null) {
                str = "FAIL_SYS_REQUEST_EXPIRED";
                str2 = "请求失效";
            } else {
                str = mtopBaseStreamEvent.retCode;
                str2 = mtopBaseStreamEvent.retMsg;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str3 = String.format("%s::%s", Arrays.copyOf(new Object[]{str, str2}, 2));
            Intrinsics.checkNotNullExpressionValue(str3, "java.lang.String.format(format, *args)");
            jSONArray.add(str3);
            return jSONObject;
        }
    }
}
