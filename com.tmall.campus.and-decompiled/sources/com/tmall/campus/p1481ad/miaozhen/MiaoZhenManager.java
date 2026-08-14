package com.tmall.campus.p1481ad.miaozhen;

import com.kwad.sdk.api.core.RequestParamsUtils;
import com.p1274qq.p1275e.comm.constants.Constants;
import com.tmall.campus.configcenter.ConfigUtils;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MiaoZhenManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\u0007R\u001b\u0010\u0010\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0013\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/ad/miaozhen/MiaoZhenManager;", "", "", "caid", "spid", "", "reportExposure", "(Ljava/lang/String;Ljava/lang/String;)V", "reportClick", "urlString", "type", "sendRequest", "exposureUrl$delegate", "Lkotlin/Lazy;", "getExposureUrl", "()Ljava/lang/String;", "exposureUrl", "clickUrl$delegate", "getClickUrl", Constants.KEYS.EXPOSED_CLICK_URL_KEY, "<init>", "()V", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class MiaoZhenManager {

    @NotNull
    public static final MiaoZhenManager INSTANCE = new MiaoZhenManager();

    /* JADX INFO: renamed from: exposureUrl$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy exposureUrl = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.tmall.campus.ad.miaozhen.MiaoZhenManager$exposureUrl$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return ConfigUtils.readStringConfig("mz_exposure_url", "");
        }
    });

    /* JADX INFO: renamed from: clickUrl$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy clickUrl = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.tmall.campus.ad.miaozhen.MiaoZhenManager$clickUrl$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return ConfigUtils.readStringConfig("mz_click_url", "");
        }
    });

    public final String getExposureUrl() {
        return (String) exposureUrl.getValue();
    }

    public final String getClickUrl() {
        return (String) clickUrl.getValue();
    }

    public final void reportExposure(@NotNull String caid, @NotNull String spid) {
        String str;
        Intrinsics.checkNotNullParameter(caid, "caid");
        Intrinsics.checkNotNullParameter(spid, "spid");
        String str2 = null;
        try {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format(getExposureUrl(), Arrays.copyOf(new Object[]{caid, spid}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } catch (Exception unused) {
        }
        try {
            sendRequest(str, ReportType.EXPOSURE.getType());
        } catch (Exception unused2) {
            str2 = str;
            MiaozhenTracker miaozhenTracker = MiaozhenTracker.INSTANCE;
            String[] strArr = new String[2];
            strArr[0] = "秒针曝光数据上报异常";
            if (str2 == null) {
                str2 = "";
            }
            strArr[1] = str2;
            miaozhenTracker.httpError(strArr);
        }
    }

    public final void reportClick(@NotNull String caid, @NotNull String spid) {
        String str;
        Intrinsics.checkNotNullParameter(caid, "caid");
        Intrinsics.checkNotNullParameter(spid, "spid");
        String str2 = null;
        try {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format(getClickUrl(), Arrays.copyOf(new Object[]{caid, spid}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } catch (Exception unused) {
        }
        try {
            sendRequest(str, ReportType.CLICK.getType());
        } catch (Exception unused2) {
            str2 = str;
            MiaozhenTracker miaozhenTracker = MiaozhenTracker.INSTANCE;
            String[] strArr = new String[2];
            strArr[0] = "秒针点击数据上报异常";
            if (str2 == null) {
                str2 = "";
            }
            strArr[1] = str2;
            miaozhenTracker.httpError(strArr);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ad.miaozhen.MiaoZhenManager$sendRequest$1 */
    /* JADX INFO: compiled from: MiaoZhenManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ad.miaozhen.MiaoZhenManager$sendRequest$1", m86453f = "MiaoZhenManager.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C210981 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $type;
        final /* synthetic */ String $urlString;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C210981(String str, String str2, Continuation<? super C210981> continuation) {
            super(2, continuation);
            this.$urlString = str;
            this.$type = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C210981(this.$urlString, this.$type, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C210981) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            HttpURLConnection httpURLConnection;
            Exception e;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HttpURLConnection httpURLConnection2 = null;
            try {
                URLConnection uRLConnectionOpenConnection = new URL(this.$urlString).openConnection();
                Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                try {
                    try {
                        httpURLConnection.setRequestMethod("GET");
                        httpURLConnection.setConnectTimeout(5000);
                        httpURLConnection.setReadTimeout(5000);
                        httpURLConnection.setRequestProperty(RequestParamsUtils.USER_AGENT_KEY, "TmallCampus/Android");
                        if (httpURLConnection.getResponseCode() != 200) {
                            MiaozhenTracker.INSTANCE.httpError(this.$urlString, "请求类型：" + this.$type + ",请求失败：" + httpURLConnection.getResponseCode());
                        }
                    } catch (Exception e2) {
                        e = e2;
                        MiaozhenTracker miaozhenTracker = MiaozhenTracker.INSTANCE;
                        String[] strArr = new String[2];
                        strArr[0] = this.$urlString;
                        String message = e.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        strArr[1] = message;
                        miaozhenTracker.httpError(strArr);
                        if (httpURLConnection != null) {
                        }
                        return Unit.INSTANCE;
                    }
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection2 = httpURLConnection;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    throw th;
                }
            } catch (Exception e3) {
                httpURLConnection = null;
                e = e3;
            } catch (Throwable th2) {
                th = th2;
                if (httpURLConnection2 != null) {
                }
                throw th;
            }
            httpURLConnection.disconnect();
            return Unit.INSTANCE;
        }
    }

    public final void sendRequest(String urlString, String type) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C210981(urlString, type, null), 3, null);
    }
}
