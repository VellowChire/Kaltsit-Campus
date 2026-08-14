package com.tmall.campus.apicenter;

import android.content.Context;
import android.util.Log;
import com.anythink.core.common.p115b.C4541e;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.NetworkUtils;
import com.tmall.campus.utils.ToastUtils;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MtopResponseExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001H\u0002\u001a\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u001a$\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\rH\u0086@¢\u0006\u0002\u0010\u000e\u001a$\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\rH\u0086@¢\u0006\u0002\u0010\u000e\u001a\u0016\u0010\u0010\u001a\u00020\u0011*\u00020\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005¨\u0006\u0013"}, m86443d2 = {"getErrorCode", "Lcom/tmall/campus/apicenter/bean/ErrorCode;", C4541e.f11120a, "Lcom/tmall/campus/apicenter/ResponseException;", "getErrorMessage", "", "code", "getFailServErrorMessage", "isBizError", "", "executeImpl", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "T", "Lcom/tmall/campus/apicenter/APICall;", "(Lcom/tmall/campus/apicenter/APICall;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeImplUseFailServMessage", "handleResponseException", "", "specialCode", "campus_apicenter_release"}, m86444k = 2, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MtopResponseExtensionsKt {

    /* JADX INFO: compiled from: MtopResponseExtensions.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ErrorCode.values().length];
            try {
                iArr[ErrorCode.TIMEOUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ErrorCode.NO_NETWORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.apicenter.MtopResponseExtensionsKt$executeImpl$1 */
    /* JADX INFO: compiled from: MtopResponseExtensions.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.apicenter.MtopResponseExtensionsKt", m86453f = "MtopResponseExtensions.kt", m86454i = {}, m86455l = {15}, m86456m = "executeImpl", m86457n = {}, m86458s = {})
    public static final class C213311<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C213311(Continuation<? super C213311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MtopResponseExtensionsKt.executeImpl(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.apicenter.MtopResponseExtensionsKt$executeImplUseFailServMessage$1 */
    /* JADX INFO: compiled from: MtopResponseExtensions.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.apicenter.MtopResponseExtensionsKt", m86453f = "MtopResponseExtensions.kt", m86454i = {}, m86455l = {28}, m86456m = "executeImplUseFailServMessage", m86457n = {}, m86458s = {})
    public static final class C213331<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C213331(Continuation<? super C213331> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MtopResponseExtensionsKt.executeImplUseFailServMessage(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object executeImpl(@NotNull APICall<T> aPICall, @NotNull Continuation<? super BaseResponse<T>> continuation) {
        C213311 c213311;
        Object obj;
        ErrorCode errorCode;
        if (continuation instanceof C213311) {
            c213311 = (C213311) continuation;
            int i = c213311.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c213311.label = i - Integer.MIN_VALUE;
            } else {
                c213311 = new C213311(continuation);
            }
        }
        Object obj2 = c213311.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c213311.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj2);
                ErrorCode errorCode2 = ErrorCode.f71445OK;
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C213322 c213322 = new C213322(aPICall, null);
                c213311.L$0 = errorCode2;
                c213311.label = 1;
                Object objWithContext = BuildersKt.withContext(io2, c213322, c213311);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objWithContext;
                errorCode = errorCode2;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ErrorCode errorCode3 = (ErrorCode) c213311.L$0;
                ResultKt.throwOnFailure(obj2);
                errorCode = errorCode3;
                obj = obj2;
            }
            return new BaseResponse(errorCode, null, obj, false, 8, null);
        } catch (ResponseException e) {
            ErrorCode errorCode4 = getErrorCode(e);
            return new BaseResponse(errorCode4, getErrorMessage(errorCode4), null, false, 8, null);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.tmall.campus.apicenter.MtopResponseExtensionsKt$executeImpl$2 */
    /* JADX INFO: compiled from: MtopResponseExtensions.kt */
    @Metadata(m86442d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "T", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.apicenter.MtopResponseExtensionsKt$executeImpl$2", m86453f = "MtopResponseExtensions.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C213322<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ APICall<T> $this_executeImpl;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C213322(APICall<T> aPICall, Continuation<? super C213322> continuation) {
            super(2, continuation);
            this.$this_executeImpl = aPICall;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C213322(this.$this_executeImpl, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super T> continuation) {
            return ((C213322) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws ResponseException {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            APIResponse<T> aPIResponseExecute = this.$this_executeImpl.execute();
            if (aPIResponseExecute != null) {
                return aPIResponseExecute.body();
            }
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object executeImplUseFailServMessage(@NotNull APICall<T> aPICall, @NotNull Continuation<? super BaseResponse<T>> continuation) {
        C213331 c213331;
        Object obj;
        ErrorCode errorCode;
        if (continuation instanceof C213331) {
            c213331 = (C213331) continuation;
            int i = c213331.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c213331.label = i - Integer.MIN_VALUE;
            } else {
                c213331 = new C213331(continuation);
            }
        }
        Object obj2 = c213331.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c213331.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj2);
                ErrorCode errorCode2 = ErrorCode.f71445OK;
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C213342 c213342 = new C213342(aPICall, null);
                c213331.L$0 = errorCode2;
                c213331.label = 1;
                Object objWithContext = BuildersKt.withContext(io2, c213342, c213331);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objWithContext;
                errorCode = errorCode2;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ErrorCode errorCode3 = (ErrorCode) c213331.L$0;
                ResultKt.throwOnFailure(obj2);
                errorCode = errorCode3;
                obj = obj2;
            }
            return new BaseResponse(errorCode, null, obj, false, 8, null);
        } catch (ResponseException e) {
            ErrorCode errorCode4 = getErrorCode(e);
            return new BaseResponse(errorCode4, getFailServErrorMessage(errorCode4, e), null, false, 8, null);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.tmall.campus.apicenter.MtopResponseExtensionsKt$executeImplUseFailServMessage$2 */
    /* JADX INFO: compiled from: MtopResponseExtensions.kt */
    @Metadata(m86442d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "T", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.apicenter.MtopResponseExtensionsKt$executeImplUseFailServMessage$2", m86453f = "MtopResponseExtensions.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C213342<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ APICall<T> $this_executeImplUseFailServMessage;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C213342(APICall<T> aPICall, Continuation<? super C213342> continuation) {
            super(2, continuation);
            this.$this_executeImplUseFailServMessage = aPICall;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C213342(this.$this_executeImplUseFailServMessage, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super T> continuation) {
            return ((C213342) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws ResponseException {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            APIResponse<T> aPIResponseExecute = this.$this_executeImplUseFailServMessage.execute();
            if (aPIResponseExecute != null) {
                return aPIResponseExecute.body();
            }
            return null;
        }
    }

    public static final ErrorCode getErrorCode(ResponseException responseException) {
        Context appContext = AppInfo.getAppContext();
        Log.d("getErrorCode", "getErrorCode: " + responseException.code() + ", " + responseException.message());
        String strCode = responseException.code();
        if (Intrinsics.areEqual(strCode, appContext.getResources().getString(R$string.error_no_network))) {
            return ErrorCode.NO_NETWORK;
        }
        if (Intrinsics.areEqual(strCode, appContext.getResources().getString(R$string.error_network_timeout)) || Intrinsics.areEqual(strCode, appContext.getResources().getString(R$string.error_network_async_timeout))) {
            if (NetworkUtils.INSTANCE.isNetworkConnected()) {
                return ErrorCode.TIMEOUT;
            }
            return ErrorCode.NO_NETWORK;
        }
        ErrorCode errorCode = ErrorCode.UNKNOWN;
        errorCode.setValue(responseException.code());
        return errorCode;
    }

    public static final String getErrorMessage(ErrorCode errorCode) {
        Context appContext = AppInfo.getAppContext();
        int i = WhenMappings.$EnumSwitchMapping$0[errorCode.ordinal()];
        if (i == 1 || i == 2) {
            String string = appContext.getResources().getString(R$string.network_error_toast);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = appContext.getResources().getString(R$string.common_server_error_toast);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    public static final boolean isBizError(String str) {
        String string = AppInfo.getAppContext().getResources().getString(R$string.error_server_failed_prefix);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return StringsKt__StringsJVMKt.startsWith$default(str, string, false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "FAIL_BIZ", false, 2, null);
    }

    public static final String getFailServErrorMessage(ErrorCode errorCode, ResponseException responseException) {
        Context appContext = AppInfo.getAppContext();
        if (errorCode == ErrorCode.TIMEOUT || errorCode == ErrorCode.NO_NETWORK) {
            String string = appContext.getResources().getString(R$string.network_error_toast);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String strCode = responseException.code();
        Intrinsics.checkNotNullExpressionValue(strCode, "code(...)");
        if (isBizError(strCode)) {
            Intrinsics.checkNotNullExpressionValue(responseException.message(), "message(...)");
            if (!StringsKt__StringsJVMKt.isBlank(r3)) {
                String strMessage = responseException.message();
                Intrinsics.checkNotNullExpressionValue(strMessage, "message(...)");
                return strMessage;
            }
        }
        String string2 = appContext.getResources().getString(R$string.common_server_error_toast);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    public static /* synthetic */ void handleResponseException$default(ResponseException responseException, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        handleResponseException(responseException, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void handleResponseException(@NotNull ResponseException responseException, @Nullable String str) {
        Intrinsics.checkNotNullParameter(responseException, "<this>");
        Context appContext = AppInfo.getAppContext();
        String strCode = responseException.code();
        if (SetsKt__SetsKt.setOf((Object[]) new String[]{appContext.getResources().getString(R$string.error_no_network), appContext.getResources().getString(R$string.error_network_timeout), appContext.getResources().getString(R$string.error_network_async_timeout)}).contains(strCode)) {
            String string = appContext.getResources().getString(R$string.network_error_toast);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ToastUtils.showToast$default(string, 0, 2, null);
            return;
        }
        if (!Intrinsics.areEqual(strCode, str)) {
            Intrinsics.checkNotNull(strCode);
            if (isBizError(strCode)) {
                Intrinsics.checkNotNullExpressionValue(responseException.message(), "message(...)");
                if (!StringsKt__StringsJVMKt.isBlank(r8)) {
                    String strMessage = responseException.message();
                    Intrinsics.checkNotNullExpressionValue(strMessage, "message(...)");
                    ToastUtils.showToast$default(strMessage, 0, 2, null);
                    return;
                }
            }
        }
        String string2 = appContext.getResources().getString(R$string.common_server_error_toast);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        ToastUtils.showToast$default(string2, 0, 2, null);
    }
}
