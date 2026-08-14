package com.tmall.campus.p1499ui.task;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.badge.BadgeDrawable;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.dinamicx_v4.animation.util.DXAnimationSpecFactory;
import com.taobao.android.tlog.protocol.Constants;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.UUIDGenerator;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PageBrowseTask.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0001=B3\u0012\u0006\u0010\u000f\u001a\u00020\"\u0012\b\b\u0002\u0010%\u001a\u00020$\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010(¢\u0006\u0004\b;\u0010<J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\fJ\u000f\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\fJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001f\u0010\u001aJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b \u0010\u001aJ\u0017\u0010!\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b!\u0010\u001aR\u0014\u0010\u000f\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010'R*\u0010)\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010&R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006>"}, m86443d2 = {"Lcom/tmall/campus/ui/task/PageBrowseTask;", "Lcom/tmall/campus/ui/task/ITask;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "isRootPage", "(Landroid/content/Context;)Z", "", "showPopupWindow", "(Landroid/content/Context;)V", "onTaskComplete", "()V", "Landroid/app/Activity;", "Landroid/view/ViewGroup;", "rootView", "initPopupWindow", "(Landroid/app/Activity;Landroid/view/ViewGroup;)V", "startCountdown", "", "taskId", "triggerTask", "(Ljava/lang/String;)V", "Landroidx/lifecycle/LifecycleOwner;", "owner", "onFragmentPaused", "(Landroidx/lifecycle/LifecycleOwner;)V", "onFragmentResumed", Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_RESUMED, "startTask", "stopTask", "onResume", MessageID.onPause, MessageID.onDestroy, "Landroid/view/View;", "Landroid/view/View;", "", DXAnimationSpecFactory.DURATION_MILLIS, "I", "Ljava/lang/String;", "Lkotlin/Function0;", "onComplete", "Lkotlin/jvm/functions/Function0;", "getOnComplete", "()Lkotlin/jvm/functions/Function0;", "setOnComplete", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlinx/coroutines/Job;", "job", "Lkotlinx/coroutines/Job;", "isResumed", "Z", "Lcom/tmall/campus/ui/task/PageBrowsePopWindow;", "popupWindow", "Lcom/tmall/campus/ui/task/PageBrowsePopWindow;", "remainingTime", "Lkotlinx/coroutines/CoroutineScope;", "mainScope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Landroid/view/View;ILjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPageBrowseTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageBrowseTask.kt\ncom/tmall/campus/ui/task/PageBrowseTask\n+ 2 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n*L\n1#1,187:1\n27#2:188\n*S KotlinDebug\n*F\n+ 1 PageBrowseTask.kt\ncom/tmall/campus/ui/task/PageBrowseTask\n*L\n88#1:188\n*E\n"})
public final class PageBrowseTask implements ITask, DefaultLifecycleObserver {
    public static final int offsetX = (int) Resource.getDimens(R$dimen.dp_12);
    public static final int offsetY = (int) Resource.getDimens(R$dimen.dp_98);
    public final int durationMillis;
    public boolean isResumed;

    @Nullable
    public Job job;

    @NotNull
    public final CoroutineScope mainScope;

    @Nullable
    public Function0<Unit> onComplete;

    @Nullable
    public PageBrowsePopWindow popupWindow;
    public int remainingTime;

    @NotNull
    public final View rootView;

    @NotNull
    public final String taskId;

    public PageBrowseTask(@NotNull View rootView, int i, @NotNull String taskId, @Nullable Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.rootView = rootView;
        this.durationMillis = i;
        this.taskId = taskId;
        this.onComplete = function0;
        this.isResumed = true;
        this.remainingTime = i;
        this.mainScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(JobKt__JobKt.Job$default(null, 1, null)));
    }

    public /* synthetic */ PageBrowseTask(View view, int i, String str, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, (i2 & 2) != 0 ? 15 : i, str, (i2 & 8) != 0 ? null : function0);
    }

    public final void setOnComplete(@Nullable Function0<Unit> function0) {
        this.onComplete = function0;
    }

    public final boolean isRootPage(Context context) {
        return Intrinsics.areEqual(context.getClass().getSimpleName(), "MainActivity");
    }

    @SuppressLint({"SetTextI18n"})
    public final void showPopupWindow(final Context context) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.isFinishing() || !(this.rootView instanceof ViewGroup)) {
                return;
            }
            activity.runOnUiThread(new Runnable() { // from class: com.tmall.campus.ui.task.PageBrowseTask$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PageBrowseTask.showPopupWindow$lambda$0(this.f$0, context);
                }
            });
        }
    }

    public static final void showPopupWindow$lambda$0(PageBrowseTask this$0, Context context) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(context, "$context");
        try {
            this$0.initPopupWindow((Activity) context, (ViewGroup) this$0.rootView);
            this$0.job = BuildersKt__Builders_commonKt.launch$default(this$0.mainScope, null, null, new PageBrowseTask$showPopupWindow$1$1(this$0, null), 3, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void onTaskComplete() {
        triggerTask(this.taskId);
        Function0<Unit> function0 = this.onComplete;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void initPopupWindow(final Activity context, ViewGroup rootView) {
        PageBrowsePopWindow pageBrowsePopWindow = this.popupWindow;
        if (pageBrowsePopWindow != null) {
            pageBrowsePopWindow.dismiss();
        }
        PageBrowsePopWindow pageBrowsePopWindow2 = new PageBrowsePopWindow(context, rootView, isRootPage(context));
        pageBrowsePopWindow2.setBackgroundDrawable(new ColorDrawable(0));
        pageBrowsePopWindow2.setOutsideTouchable(false);
        pageBrowsePopWindow2.setFocusable(false);
        pageBrowsePopWindow2.setOnClickListener(new Function0<Unit>() { // from class: com.tmall.campus.ui.task.PageBrowseTask$initPopupWindow$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                context.onBackPressed();
            }
        });
        this.popupWindow = pageBrowsePopWindow2;
        pageBrowsePopWindow2.showAtLocation(rootView, BadgeDrawable.BOTTOM_END, offsetX, offsetY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startCountdown() {
        Job job = this.job;
        if (job != null) {
            job.start();
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ui.task.PageBrowseTask$triggerTask$1 */
    /* JADX INFO: compiled from: PageBrowseTask.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ui.task.PageBrowseTask$triggerTask$1", m86453f = "PageBrowseTask.kt", m86454i = {}, m86455l = {110}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C228651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $taskId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C228651(String str, Continuation<? super C228651> continuation) {
            super(2, continuation);
            this.$taskId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C228651(this.$taskId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C228651) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$taskId, null);
                    this.label = 1;
                    if (BuildersKt.withContext(io2, anonymousClass1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                Log.d("PageBrowseTask", "triggerTask: " + e.getMessage());
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.tmall.campus.ui.task.PageBrowseTask$triggerTask$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: PageBrowseTask.kt */
        @Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/apicenter/APIResponse;", "Lcom/tmall/campus/ui/task/TaskTriggerResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.ui.task.PageBrowseTask$triggerTask$1$1", m86453f = "PageBrowseTask.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super APIResponse<TaskTriggerResult>>, Object> {
            final /* synthetic */ String $taskId;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$taskId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.$taskId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super APIResponse<TaskTriggerResult>> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                APICall<TaskTriggerResult> aPICallTriggerTask = ((TaskAPIService) APICenter.get().create(TaskAPIService.class)).triggerTask(this.$taskId, UUIDGenerator.INSTANCE.newOne());
                if (aPICallTriggerTask != null) {
                    return aPICallTriggerTask.execute();
                }
                return null;
            }
        }
    }

    public final void triggerTask(String taskId) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C228651(taskId, null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.ui.task.PageBrowseTask$startTask$1 */
    /* JADX INFO: compiled from: PageBrowseTask.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ui.task.PageBrowseTask$startTask$1", m86453f = "PageBrowseTask.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C228641 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C228641(Continuation<? super C228641> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PageBrowseTask.this.new C228641(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C228641) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PageBrowseTask pageBrowseTask = PageBrowseTask.this;
            Context context = pageBrowseTask.rootView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            pageBrowseTask.showPopupWindow(context);
            PageBrowseTask.this.startCountdown();
            return Unit.INSTANCE;
        }
    }

    @Override // com.tmall.campus.p1499ui.task.ITask
    public void startTask() {
        Context context = this.rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new C228641(null), 2, (Object) null);
    }

    @Override // com.tmall.campus.p1499ui.task.ITask
    public void stopTask() {
        JobKt__JobKt.cancelChildren$default(this.mainScope.getCoroutineContext(), null, 1, null);
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        PageBrowsePopWindow pageBrowsePopWindow = this.popupWindow;
        if (pageBrowsePopWindow != null) {
            pageBrowsePopWindow.dismiss();
        }
        this.popupWindow = null;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onResume(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onResume(owner);
        onActivityResumed(owner);
        onFragmentResumed(owner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onPause(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPause(owner);
        onFragmentPaused(owner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onDestroy(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onDestroy(owner);
        stopTask();
        Function0<Unit> function0 = this.onComplete;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void onFragmentPaused(LifecycleOwner owner) {
        if (owner instanceof Fragment) {
            this.isResumed = false;
            PageBrowsePopWindow pageBrowsePopWindow = this.popupWindow;
            if (pageBrowsePopWindow != null) {
                pageBrowsePopWindow.dismiss();
            }
        }
    }

    public final void onFragmentResumed(LifecycleOwner owner) {
        PageBrowsePopWindow pageBrowsePopWindow;
        if (owner instanceof Fragment) {
            this.isResumed = true;
            PageBrowsePopWindow pageBrowsePopWindow2 = this.popupWindow;
            if (pageBrowsePopWindow2 != null) {
                Intrinsics.checkNotNull(pageBrowsePopWindow2);
                if (pageBrowsePopWindow2.isShowing() || (pageBrowsePopWindow = this.popupWindow) == null) {
                    return;
                }
                pageBrowsePopWindow.showAtLocation(this.rootView, BadgeDrawable.BOTTOM_END, offsetX, offsetY);
            }
        }
    }

    public final void onActivityResumed(LifecycleOwner owner) {
        if (owner instanceof Activity) {
            this.isResumed = true;
            startTask();
        }
    }
}
