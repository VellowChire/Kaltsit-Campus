package com.tmall.campus.asr.token;

import androidx.annotation.Keep;
import com.alibaba.fastjson.JSON;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import mtopsdk.xstate.util.XStateConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TokenRefresher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u001c\u001dB\t\b\u0002¢\u0006\u0004\b\u001b\u0010\u0012J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/asr/token/TokenRefresher;", "", "", "initToken", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrToken", "()Ljava/lang/String;", "", "loadTokenAuto", "message", "debugToast", "(Ljava/lang/String;)V", "nextRetry", "", "isTokenExpired", "()Z", "isTokenExpireSoon", "ensureTokenInitChecked", "()V", "Ljava/util/concurrent/atomic/AtomicInteger;", "retryTimes", "Ljava/util/concurrent/atomic/AtomicInteger;", "currToken", "Ljava/lang/String;", "", "currTokenExpireTime", "Ljava/lang/Long;", "<init>", "ASRToken", "TokenApiService", "campus_asr_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class TokenRefresher {

    @Nullable
    public static String currToken;

    @Nullable
    public static Long currTokenExpireTime;

    @NotNull
    public static final TokenRefresher INSTANCE = new TokenRefresher();

    @NotNull
    public static AtomicInteger retryTimes = new AtomicInteger(0);

    /* JADX INFO: compiled from: TokenRefresher.kt */
    @Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H'¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/asr/token/TokenRefresher$TokenApiService;", "", "refreshToken", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/asr/token/TokenRefresher$ASRToken;", "campus_asr_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface TokenApiService {
        @API(value = "mtop.tmall.campus.ai.agent.client.voice.token", version = "1.0")
        @Nullable
        APICall<ASRToken> refreshToken();
    }

    /* JADX INFO: renamed from: com.tmall.campus.asr.token.TokenRefresher$initToken$1 */
    /* JADX INFO: compiled from: TokenRefresher.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.asr.token.TokenRefresher", m86453f = "TokenRefresher.kt", m86454i = {}, m86455l = {34}, m86456m = "initToken", m86457n = {}, m86458s = {})
    public static final class C213411 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C213411(Continuation<? super C213411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TokenRefresher.this.initToken(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.asr.token.TokenRefresher$loadTokenAuto$1 */
    /* JADX INFO: compiled from: TokenRefresher.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.asr.token.TokenRefresher", m86453f = "TokenRefresher.kt", m86454i = {0}, m86455l = {40, 44, 45, 46}, m86456m = "loadTokenAuto", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C213421 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C213421(Continuation<? super C213421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TokenRefresher.this.loadTokenAuto(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.asr.token.TokenRefresher$nextRetry$1 */
    /* JADX INFO: compiled from: TokenRefresher.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.asr.token.TokenRefresher", m86453f = "TokenRefresher.kt", m86454i = {0}, m86455l = {59, 60}, m86456m = "nextRetry", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C213431 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C213431(Continuation<? super C213431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TokenRefresher.this.nextRetry(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object initToken(@NotNull Continuation<? super String> continuation) {
        C213411 c213411;
        if (continuation instanceof C213411) {
            c213411 = (C213411) continuation;
            int i = c213411.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c213411.label = i - Integer.MIN_VALUE;
            } else {
                c213411 = new C213411(continuation);
            }
        }
        Object obj = c213411.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c213411.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Logger.d$default(Logger.INSTANCE, "ASRTokenRefresher", "start init asr token", null, 4, null);
            ensureTokenInitChecked();
            if (isTokenExpired() || isTokenExpireSoon()) {
                c213411.label = 1;
                if (loadTokenAuto(c213411) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return currToken;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadTokenAuto(Continuation<? super Unit> continuation) {
        C213421 c213421;
        TokenRefresher tokenRefresher;
        BaseResponse baseResponse;
        ASRToken aSRToken;
        if (continuation instanceof C213421) {
            c213421 = (C213421) continuation;
            int i = c213421.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c213421.label = i - Integer.MIN_VALUE;
            } else {
                c213421 = new C213421(continuation);
            }
        }
        Object objExecuteImpl = c213421.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c213421.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objExecuteImpl);
            APICall<ASRToken> aPICallRefreshToken = ((TokenApiService) APICenter.get().create(TokenApiService.class)).refreshToken();
            if (aPICallRefreshToken == null) {
                tokenRefresher = this;
                baseResponse = null;
                Logger.d$default(Logger.INSTANCE, "ASRTokenRefresher", "load token result: " + JSON.toJSONString(baseResponse), null, 4, null);
                aSRToken = baseResponse == null ? (ASRToken) baseResponse.getData() : null;
                if (aSRToken == null) {
                    tokenRefresher.debugToast("获取语音token失败! " + JSON.toJSONString(baseResponse));
                }
                if (aSRToken != null) {
                    c213421.L$0 = null;
                    c213421.label = 2;
                    if (tokenRefresher.nextRetry(c213421) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                Long expireIn = aSRToken.getExpireIn();
                if (expireIn == null) {
                    c213421.L$0 = null;
                    c213421.label = 3;
                    if (tokenRefresher.nextRetry(c213421) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                long jLongValue = expireIn.longValue();
                String accessToken = aSRToken.getAccessToken();
                if (accessToken == null) {
                    c213421.L$0 = null;
                    c213421.label = 4;
                    if (tokenRefresher.nextRetry(c213421) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                currToken = accessToken;
                currTokenExpireTime = Boxing.boxLong(jLongValue);
                KVPreferences kVPreferences = KVPreferences.INSTANCE;
                kVPreferences.put("asr_token", currToken);
                kVPreferences.put("asr_token_expire_time", currTokenExpireTime);
                return Unit.INSTANCE;
            }
            c213421.L$0 = this;
            c213421.label = 1;
            objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallRefreshToken, c213421);
            if (objExecuteImpl == coroutine_suspended) {
                return coroutine_suspended;
            }
            tokenRefresher = this;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    ResultKt.throwOnFailure(objExecuteImpl);
                    return Unit.INSTANCE;
                }
                if (i2 == 3) {
                    ResultKt.throwOnFailure(objExecuteImpl);
                    return Unit.INSTANCE;
                }
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objExecuteImpl);
                return Unit.INSTANCE;
            }
            tokenRefresher = (TokenRefresher) c213421.L$0;
            ResultKt.throwOnFailure(objExecuteImpl);
        }
        baseResponse = (BaseResponse) objExecuteImpl;
        Logger.d$default(Logger.INSTANCE, "ASRTokenRefresher", "load token result: " + JSON.toJSONString(baseResponse), null, 4, null);
        if (baseResponse == null) {
        }
        if (aSRToken == null) {
        }
        if (aSRToken != null) {
        }
    }

    public final void debugToast(String message) {
        if (AppInfo.INSTANCE.isDebug()) {
            ToastUtils.showToast$default(message, 0, 2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object nextRetry(Continuation<? super Unit> continuation) {
        C213431 c213431;
        TokenRefresher tokenRefresher;
        if (continuation instanceof C213431) {
            c213431 = (C213431) continuation;
            int i = c213431.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c213431.label = i - Integer.MIN_VALUE;
            } else {
                c213431 = new C213431(continuation);
            }
        }
        Object obj = c213431.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c213431.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (retryTimes.getAndIncrement() >= 3) {
                return Unit.INSTANCE;
            }
            Logger.d$default(Logger.INSTANCE, "ASRTokenRefresher", "token refresh will retry after 1s", null, 4, null);
            c213431.L$0 = this;
            c213431.label = 1;
            if (DelayKt.delay(1000L, c213431) == coroutine_suspended) {
                return coroutine_suspended;
            }
            tokenRefresher = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            tokenRefresher = (TokenRefresher) c213431.L$0;
            ResultKt.throwOnFailure(obj);
        }
        c213431.L$0 = null;
        c213431.label = 2;
        if (tokenRefresher.loadTokenAuto(c213431) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.asr.token.TokenRefresher$getCurrToken$1 */
    /* JADX INFO: compiled from: TokenRefresher.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.asr.token.TokenRefresher$getCurrToken$1", m86453f = "TokenRefresher.kt", m86454i = {}, m86455l = {65}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C213401 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C213401(Continuation<? super C213401> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C213401(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C213401) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TokenRefresher tokenRefresher = TokenRefresher.INSTANCE;
                this.label = 1;
                if (tokenRefresher.loadTokenAuto(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public final String getCurrToken() {
        if (isTokenExpired() || isTokenExpireSoon()) {
            CoroutineExtensionsKt.launch$default(AppInfo.INSTANCE.getApplication(), Dispatchers.getIO(), (CoroutineStart) null, new C213401(null), 2, (Object) null);
        }
        return currToken;
    }

    public final boolean isTokenExpired() {
        if (currTokenExpireTime != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = currTokenExpireTime;
            if (jCurrentTimeMillis <= (l != null ? l.longValue() : 0L)) {
                return false;
            }
        }
        return true;
    }

    public final boolean isTokenExpireSoon() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = currTokenExpireTime;
        return jCurrentTimeMillis > (l != null ? l.longValue() : 0L) - ((long) 600000);
    }

    public final void ensureTokenInitChecked() {
        if (currToken == null || currTokenExpireTime == null) {
            KVPreferences kVPreferences = KVPreferences.INSTANCE;
            String str = (String) kVPreferences.get("asr_token", "");
            long jLongValue = ((Number) kVPreferences.get("asr_token_expire_time", 0L)).longValue();
            if (str.length() <= 0 || System.currentTimeMillis() >= jLongValue) {
                return;
            }
            currToken = str;
            currTokenExpireTime = Long.valueOf(jLongValue);
            Logger.d$default(Logger.INSTANCE, "ASRTokenRefresher", "load valid token from cache, util time: " + jLongValue, null, 4, null);
        }
    }

    /* JADX INFO: compiled from: TokenRefresher.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/asr/token/TokenRefresher$ASRToken;", "", XStateConstants.KEY_ACCESS_TOKEN, "", "expireIn", "", "(Ljava/lang/String;Ljava/lang/Long;)V", "getAccessToken", "()Ljava/lang/String;", "getExpireIn", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Long;)Lcom/tmall/campus/asr/token/TokenRefresher$ASRToken;", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_asr_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ASRToken {

        @Nullable
        private final String accessToken;

        @Nullable
        private final Long expireIn;

        public static /* synthetic */ ASRToken copy$default(ASRToken aSRToken, String str, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aSRToken.accessToken;
            }
            if ((i & 2) != 0) {
                l = aSRToken.expireIn;
            }
            return aSRToken.copy(str, l);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAccessToken() {
            return this.accessToken;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Long getExpireIn() {
            return this.expireIn;
        }

        @NotNull
        public final ASRToken copy(@Nullable String accessToken, @Nullable Long expireIn) {
            return new ASRToken(accessToken, expireIn);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ASRToken)) {
                return false;
            }
            ASRToken aSRToken = (ASRToken) other;
            return Intrinsics.areEqual(this.accessToken, aSRToken.accessToken) && Intrinsics.areEqual(this.expireIn, aSRToken.expireIn);
        }

        public int hashCode() {
            String str = this.accessToken;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Long l = this.expireIn;
            return iHashCode + (l != null ? l.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ASRToken(accessToken=" + this.accessToken + ", expireIn=" + this.expireIn + DinamicTokenizer.TokenRPR;
        }

        public ASRToken(@Nullable String str, @Nullable Long l) {
            this.accessToken = str;
            this.expireIn = l;
        }

        @Nullable
        public final String getAccessToken() {
            return this.accessToken;
        }

        @Nullable
        public final Long getExpireIn() {
            return this.expireIn;
        }
    }
}
