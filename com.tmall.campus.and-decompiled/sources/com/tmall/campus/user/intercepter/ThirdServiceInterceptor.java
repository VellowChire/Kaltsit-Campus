package com.tmall.campus.user.intercepter;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.fastjson.JSON;
import com.didi.drouter.router.IRouterInterceptor;
import com.didi.drouter.router.Request;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.permission.PrivacyInfo;
import com.tmall.campus.permission.R$string;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.user.R$layout;
import com.tmall.campus.utils.Base64Utils;
import com.tmall.campus.utils.ProtocolClickListener;
import com.tmall.campus.utils.ProtocolUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ThirdServiceInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0003\f\r\u000eB\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0082@¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/user/intercepter/ThirdServiceInterceptor;", "Lcom/didi/drouter/router/IRouterInterceptor;", "()V", "getServiceInfo", "Lcom/tmall/campus/user/intercepter/ThirdServiceInterceptor$ThirdServiceInfo;", "serviceName", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handle", "", "request", "Lcom/didi/drouter/router/Request;", "Companion", "ThirdServiceDialog", "ThirdServiceInfo", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ThirdServiceInterceptor implements IRouterInterceptor {
    @Override // com.didi.drouter.router.IRouterInterceptor
    public void handle(@NotNull Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String string = request.extra.getString("url");
        if (string == null || string.length() == 0) {
            request.getInterceptor().onContinue();
            return;
        }
        String queryParameter = Uri.parse(string).getQueryParameter("third_service");
        if (queryParameter == null || queryParameter.length() == 0) {
            request.getInterceptor().onContinue();
            return;
        }
        Context context = request.getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity == null) {
            request.getInterceptor().onContinue();
        } else {
            CoroutineExtensionsKt.launch$default(appCompatActivity, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C230081(queryParameter, request, appCompatActivity, null), 2, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.intercepter.ThirdServiceInterceptor$handle$1 */
    /* JADX INFO: compiled from: ThirdServiceInterceptor.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.intercepter.ThirdServiceInterceptor$handle$1", m86453f = "ThirdServiceInterceptor.kt", m86454i = {1, 1}, m86455l = {48, 51}, m86456m = "invokeSuspend", m86457n = {"thirdServiceInfo", "configKey"}, m86458s = {"L$0", "L$1"})
    public static final class C230081 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AppCompatActivity $activity;
        final /* synthetic */ Request $request;
        final /* synthetic */ String $thirdServiceName;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C230081(String str, Request request, AppCompatActivity appCompatActivity, Continuation<? super C230081> continuation) {
            super(2, continuation);
            this.$thirdServiceName = str;
            this.$request = request;
            this.$activity = appCompatActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ThirdServiceInterceptor.this.new C230081(this.$thirdServiceName, this.$request, this.$activity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C230081) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            final ThirdServiceInfo thirdServiceInfo;
            final String str;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ThirdServiceInterceptor thirdServiceInterceptor = ThirdServiceInterceptor.this;
                String str2 = this.$thirdServiceName;
                this.label = 1;
                obj = thirdServiceInterceptor.getServiceInfo(str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) this.L$1;
                    thirdServiceInfo = (ThirdServiceInfo) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    if (!Intrinsics.areEqual(thirdServiceInfo.getAgreeOnce(), Boxing.boxBoolean(true)) && zBooleanValue) {
                        this.$request.getInterceptor().onContinue();
                        return Unit.INSTANCE;
                    }
                    ThirdServiceDialog thirdServiceDialog = new ThirdServiceDialog(thirdServiceInfo);
                    final Request request = this.$request;
                    thirdServiceDialog.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.user.intercepter.ThirdServiceInterceptor.handle.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                            invoke(bool.booleanValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(boolean z) {
                            if (z) {
                                request.getInterceptor().onContinue();
                                Boolean agreeOnce = thirdServiceInfo.getAgreeOnce();
                                Boolean bool = Boolean.TRUE;
                                if (Intrinsics.areEqual(agreeOnce, bool)) {
                                    KVPreferences.INSTANCE.put(str, bool);
                                    return;
                                }
                                return;
                            }
                            request.getInterceptor().onInterrupt();
                        }
                    });
                    FragmentManager supportFragmentManager = this.$activity.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    thirdServiceDialog.show(supportFragmentManager, "ThirdServiceInterceptor");
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            thirdServiceInfo = (ThirdServiceInfo) obj;
            if (thirdServiceInfo == null) {
                this.$request.getInterceptor().onContinue();
                return Unit.INSTANCE;
            }
            String str3 = "third_service_" + this.$thirdServiceName;
            CoroutineDispatcher io2 = Dispatchers.getIO();
            ThirdServiceInterceptor$handle$1$isAgree$1 thirdServiceInterceptor$handle$1$isAgree$1 = new ThirdServiceInterceptor$handle$1$isAgree$1(str3, null);
            this.L$0 = thirdServiceInfo;
            this.L$1 = str3;
            this.label = 2;
            Object objWithContext = BuildersKt.withContext(io2, thirdServiceInterceptor$handle$1$isAgree$1, this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = str3;
            obj = objWithContext;
            boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
            if (!Intrinsics.areEqual(thirdServiceInfo.getAgreeOnce(), Boxing.boxBoolean(true))) {
            }
            ThirdServiceDialog thirdServiceDialog2 = new ThirdServiceDialog(thirdServiceInfo);
            final Request request2 = this.$request;
            thirdServiceDialog2.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.user.intercepter.ThirdServiceInterceptor.handle.1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z) {
                    if (z) {
                        request2.getInterceptor().onContinue();
                        Boolean agreeOnce = thirdServiceInfo.getAgreeOnce();
                        Boolean bool = Boolean.TRUE;
                        if (Intrinsics.areEqual(agreeOnce, bool)) {
                            KVPreferences.INSTANCE.put(str, bool);
                            return;
                        }
                        return;
                    }
                    request2.getInterceptor().onInterrupt();
                }
            });
            FragmentManager supportFragmentManager2 = this.$activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
            thirdServiceDialog2.show(supportFragmentManager2, "ThirdServiceInterceptor");
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.intercepter.ThirdServiceInterceptor$getServiceInfo$2 */
    /* JADX INFO: compiled from: ThirdServiceInterceptor.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/user/intercepter/ThirdServiceInterceptor$ThirdServiceInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.intercepter.ThirdServiceInterceptor$getServiceInfo$2", m86453f = "ThirdServiceInterceptor.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C230072 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ThirdServiceInfo>, Object> {
        final /* synthetic */ String $serviceName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C230072(String str, Continuation<? super C230072> continuation) {
            super(2, continuation);
            this.$serviceName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C230072(this.$serviceName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super ThirdServiceInfo> continuation) {
            return ((C230072) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                return (ThirdServiceInfo) JSON.parseObject(Base64Utils.INSTANCE.decodeToString(ConfigUtils.readStringConfig("third_service_" + this.$serviceName, "")), ThirdServiceInfo.class);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public final Object getServiceInfo(String str, Continuation<? super ThirdServiceInfo> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C230072(str, null), continuation);
    }

    /* JADX INFO: compiled from: ThirdServiceInterceptor.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\rJb\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006$"}, m86443d2 = {"Lcom/tmall/campus/user/intercepter/ThirdServiceInterceptor$ThirdServiceInfo;", "", "title", "", "content", "key", "link", "agreeText", "deniedText", "agreeOnce", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getAgreeOnce", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAgreeText", "()Ljava/lang/String;", "getContent", "getDeniedText", "getKey", "getLink", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/tmall/campus/user/intercepter/ThirdServiceInterceptor$ThirdServiceInfo;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ThirdServiceInfo {

        @Nullable
        private final Boolean agreeOnce;

        @Nullable
        private final String agreeText;

        @Nullable
        private final String content;

        @Nullable
        private final String deniedText;

        @Nullable
        private final String key;

        @Nullable
        private final String link;

        @Nullable
        private final String title;

        public static /* synthetic */ ThirdServiceInfo copy$default(ThirdServiceInfo thirdServiceInfo, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                str = thirdServiceInfo.title;
            }
            if ((i & 2) != 0) {
                str2 = thirdServiceInfo.content;
            }
            String str7 = str2;
            if ((i & 4) != 0) {
                str3 = thirdServiceInfo.key;
            }
            String str8 = str3;
            if ((i & 8) != 0) {
                str4 = thirdServiceInfo.link;
            }
            String str9 = str4;
            if ((i & 16) != 0) {
                str5 = thirdServiceInfo.agreeText;
            }
            String str10 = str5;
            if ((i & 32) != 0) {
                str6 = thirdServiceInfo.deniedText;
            }
            String str11 = str6;
            if ((i & 64) != 0) {
                bool = thirdServiceInfo.agreeOnce;
            }
            return thirdServiceInfo.copy(str, str7, str8, str9, str10, str11, bool);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getLink() {
            return this.link;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getAgreeText() {
            return this.agreeText;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getDeniedText() {
            return this.deniedText;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Boolean getAgreeOnce() {
            return this.agreeOnce;
        }

        @NotNull
        public final ThirdServiceInfo copy(@Nullable String title, @Nullable String content, @Nullable String key, @Nullable String link, @Nullable String agreeText, @Nullable String deniedText, @Nullable Boolean agreeOnce) {
            return new ThirdServiceInfo(title, content, key, link, agreeText, deniedText, agreeOnce);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ThirdServiceInfo)) {
                return false;
            }
            ThirdServiceInfo thirdServiceInfo = (ThirdServiceInfo) other;
            return Intrinsics.areEqual(this.title, thirdServiceInfo.title) && Intrinsics.areEqual(this.content, thirdServiceInfo.content) && Intrinsics.areEqual(this.key, thirdServiceInfo.key) && Intrinsics.areEqual(this.link, thirdServiceInfo.link) && Intrinsics.areEqual(this.agreeText, thirdServiceInfo.agreeText) && Intrinsics.areEqual(this.deniedText, thirdServiceInfo.deniedText) && Intrinsics.areEqual(this.agreeOnce, thirdServiceInfo.agreeOnce);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.content;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.key;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.link;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.agreeText;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.deniedText;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            Boolean bool = this.agreeOnce;
            return iHashCode6 + (bool != null ? bool.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ThirdServiceInfo(title=" + this.title + ", content=" + this.content + ", key=" + this.key + ", link=" + this.link + ", agreeText=" + this.agreeText + ", deniedText=" + this.deniedText + ", agreeOnce=" + this.agreeOnce + DinamicTokenizer.TokenRPR;
        }

        public ThirdServiceInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Boolean bool) {
            this.title = str;
            this.content = str2;
            this.key = str3;
            this.link = str4;
            this.agreeText = str5;
            this.deniedText = str6;
            this.agreeOnce = bool;
        }

        @Nullable
        public final Boolean getAgreeOnce() {
            return this.agreeOnce;
        }

        @Nullable
        public final String getAgreeText() {
            return this.agreeText;
        }

        @Nullable
        public final String getContent() {
            return this.content;
        }

        @Nullable
        public final String getDeniedText() {
            return this.deniedText;
        }

        @Nullable
        public final String getKey() {
            return this.key;
        }

        @Nullable
        public final String getLink() {
            return this.link;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: compiled from: ThirdServiceInterceptor.kt */
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J0\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/user/intercepter/ThirdServiceInterceptor$ThirdServiceDialog;", "Lcom/tmall/campus/ui/widget/dialog/ConfirmDialog;", "Lcom/tmall/campus/utils/ProtocolClickListener;", "serviceInfo", "Lcom/tmall/campus/user/intercepter/ThirdServiceInterceptor$ThirdServiceInfo;", "(Lcom/tmall/campus/user/intercepter/ThirdServiceInterceptor$ThirdServiceInfo;)V", "getDialogLayoutId", "", "onKeywordClick", "", "url", "", "keyword", "transferToPrivacyInfo", "Lcom/tmall/campus/permission/PrivacyInfo;", "updateView", "title", "content", "positiveBtnText", "negativeBtnText", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class ThirdServiceDialog extends ConfirmDialog implements ProtocolClickListener {

        @NotNull
        public final ThirdServiceInfo serviceInfo;

        public ThirdServiceDialog(@NotNull ThirdServiceInfo serviceInfo) {
            Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
            this.serviceInfo = serviceInfo;
        }

        @Override // com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog
        public void updateView(@Nullable String title, @Nullable String content, @Nullable String positiveBtnText, @Nullable String negativeBtnText) {
            super.updateView(title, content, positiveBtnText, negativeBtnText);
            getTvPositive().setText(this.serviceInfo.getAgreeText());
            getTvNegative().setText(this.serviceInfo.getDeniedText());
            ViewExtensionsKt.visible(getTvPositive());
            ViewExtensionsKt.visible(getTvNegative());
            TextView tvTitle = getTvTitle();
            if (tvTitle != null) {
                tvTitle.setText(this.serviceInfo.getTitle());
            }
            TextView tvTitle2 = getTvTitle();
            if (tvTitle2 != null) {
                ViewExtensionsKt.visible(tvTitle2);
            }
            PrivacyInfo privacyInfoTransferToPrivacyInfo = transferToPrivacyInfo(this.serviceInfo);
            if (privacyInfoTransferToPrivacyInfo != null) {
                ProtocolUtils protocolUtils = ProtocolUtils.INSTANCE;
                TextView tvContent = getTvContent();
                String str = privacyInfoTransferToPrivacyInfo.content;
                Map<String, String> keywords = privacyInfoTransferToPrivacyInfo.keywords;
                Intrinsics.checkNotNullExpressionValue(keywords, "keywords");
                String color = privacyInfoTransferToPrivacyInfo.color;
                Intrinsics.checkNotNullExpressionValue(color, "color");
                protocolUtils.generateProtocol(tvContent, str, keywords, color, false, this);
            }
        }

        @Override // com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog, com.tmall.campus.p1499ui.base.BaseDialogFragment
        public int getDialogLayoutId() {
            return R$layout.user_dialog_third_service;
        }

        public final PrivacyInfo transferToPrivacyInfo(ThirdServiceInfo serviceInfo) {
            try {
                PrivacyInfo privacyInfo = new PrivacyInfo();
                String content = serviceInfo.getContent();
                privacyInfo.content = content != null ? StringsKt__StringsJVMKt.replace$default(content, "$key", String.valueOf(serviceInfo.getKey()), false, 4, (Object) null) : null;
                privacyInfo.keywords = MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to(serviceInfo.getKey(), serviceInfo.getLink()));
                privacyInfo.color = getString(R$string.privacy_keyword);
                return privacyInfo;
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // com.tmall.campus.utils.ProtocolClickListener
        public void onKeywordClick(@NotNull String url, @NotNull String keyword) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(keyword, "keyword");
            RouterExtensionsKt.openWebViewUrl(this, url);
        }
    }
}
