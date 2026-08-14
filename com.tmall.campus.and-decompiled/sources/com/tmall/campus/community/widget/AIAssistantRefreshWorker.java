package com.tmall.campus.community.widget;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.bean.WidgetType;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIAssistantRefreshWorker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\t\u0010\b¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/community/widget/AIAssistantRefreshWorker;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Lcom/tmall/campus/ui/bean/WidgetType;", "widgetType", "", "refresh", "(Landroid/content/Context;Lcom/tmall/campus/ui/bean/WidgetType;)V", "updateWidgetUI", "<init>", "()V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class AIAssistantRefreshWorker {

    @NotNull
    public static final AIAssistantRefreshWorker INSTANCE = new AIAssistantRefreshWorker();

    /* JADX INFO: renamed from: com.tmall.campus.community.widget.AIAssistantRefreshWorker$refresh$1 */
    /* JADX INFO: compiled from: AIAssistantRefreshWorker.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.widget.AIAssistantRefreshWorker$refresh$1", m86453f = "AIAssistantRefreshWorker.kt", m86454i = {}, m86455l = {22, 25}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ WidgetType $widgetType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C220191(Context context, WidgetType widgetType, Continuation<? super C220191> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$widgetType = widgetType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C220191(this.$context, this.$widgetType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220191) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x004f A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            MainCoroutineDispatcher main;
            AnonymousClass1 anonymousClass1;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AIWidgetManager aIWidgetManager = AIWidgetManager.INSTANCE;
                if (aIWidgetManager.needToPullQuestions()) {
                    this.label = 1;
                    obj = aIWidgetManager.requestAIQuestions(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    AIWidgetManager.INSTANCE.saveQuestionDataToStorage((List) obj);
                    main = Dispatchers.getMain();
                    anonymousClass1 = new AnonymousClass1(this.$context, this.$widgetType, null);
                    this.label = 2;
                    if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    }
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
                AIWidgetManager.INSTANCE.saveQuestionDataToStorage((List) obj);
                main = Dispatchers.getMain();
                anonymousClass1 = new AnonymousClass1(this.$context, this.$widgetType, null);
                this.label = 2;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.tmall.campus.community.widget.AIAssistantRefreshWorker$refresh$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: AIAssistantRefreshWorker.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.community.widget.AIAssistantRefreshWorker$refresh$1$1", m86453f = "AIAssistantRefreshWorker.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Context $context;
            final /* synthetic */ WidgetType $widgetType;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Context context, WidgetType widgetType, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$widgetType = widgetType;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.$context, this.$widgetType, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    AIAssistantRefreshWorker.INSTANCE.updateWidgetUI(this.$context, this.$widgetType);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void refresh(@NotNull Context context, @NotNull WidgetType widgetType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new C220191(context, widgetType, null), 3, null);
    }

    public final void updateWidgetUI(Context context, WidgetType widgetType) {
        if (widgetType == null) {
            return;
        }
        WidgetLogger.INSTANCE.report("AIAssistantWidgetProvider", "updateWidgetUI", widgetType.name());
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        if (widgetType == WidgetType.AI_ASSISTANT_SMALL) {
            int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) AIAssistantWidgetProvider2x2.class));
            AIAssistantWidgetProvider2x2 aIAssistantWidgetProvider2x2 = new AIAssistantWidgetProvider2x2();
            Intrinsics.checkNotNull(appWidgetManager);
            Intrinsics.checkNotNull(appWidgetIds);
            aIAssistantWidgetProvider2x2.updateQuestionsUI(context, appWidgetManager, appWidgetIds);
            return;
        }
        if (widgetType == WidgetType.AI_ASSISTANT_MEDIUM) {
            int[] appWidgetIds2 = appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) AIAssistantWidgetProvider4x2.class));
            AIAssistantWidgetProvider4x2 aIAssistantWidgetProvider4x2 = new AIAssistantWidgetProvider4x2();
            Intrinsics.checkNotNull(appWidgetManager);
            Intrinsics.checkNotNull(appWidgetIds2);
            aIAssistantWidgetProvider4x2.updateQuestionsUI(context, appWidgetManager, appWidgetIds2);
        }
    }
}
