package com.tmall.campus.ainote.audio;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.ainote.R$drawable;
import com.tmall.campus.ainote.R$id;
import com.tmall.campus.ainote.R$layout;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.route.Router;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;

/* JADX INFO: compiled from: AudioTransFloatingWindow.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000_\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\b\u0005*\u00014\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b7\u0010\bJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\bJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\bJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\bJ\u001f\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0012H\u0003¢\u0006\u0004\b \u0010!R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010&\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00101R\u0016\u00103\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u00068"}, m86443d2 = {"Lcom/tmall/campus/ainote/audio/AudioTransFloatingWindow;", "", "Landroid/app/Application;", "app", "", "attach", "(Landroid/app/Application;)V", "detach", "()V", "Landroid/app/Activity;", "activity", "", "isBlacklisted", "(Landroid/app/Activity;)Z", "startObserving", "attachTo", "(Landroid/app/Activity;)V", "detachFromCurrent", "Landroid/view/View;", "createFloatingView", "(Landroid/app/Activity;)Landroid/view/View;", "view", "Lcom/tmall/campus/ainote/audio/AudioTransState;", "state", "renderState", "(Landroid/view/View;Lcom/tmall/campus/ainote/audio/AudioTransState;)V", "onTogglePauseResume", "onClickJumpToTrans", "Landroid/widget/FrameLayout$LayoutParams;", "lp", "snapToNearestHorizontalEdge", "(Landroid/view/View;Landroid/widget/FrameLayout$LayoutParams;)V", "bindRootTouch", "(Landroid/view/View;)V", "", "", "blacklistActivities", "Ljava/util/Set;", "application", "Landroid/app/Application;", "floatingView", "Landroid/view/View;", "attachedActivity", "Landroid/app/Activity;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "", "dragMarginLeft", "I", "dragMarginTop", "dragSlopPx", "com/tmall/campus/ainote/audio/AudioTransFloatingWindow$lifecycleCallbacks$1", "lifecycleCallbacks", "Lcom/tmall/campus/ainote/audio/AudioTransFloatingWindow$lifecycleCallbacks$1;", "<init>", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SuppressLint({"StaticFieldLeak"})
@SourceDebugExtension({"SMAP\nAudioTransFloatingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudioTransFloatingWindow.kt\ncom/tmall/campus/ainote/audio/AudioTransFloatingWindow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,333:1\n1#2:334\n*E\n"})
public final class AudioTransFloatingWindow {

    @Nullable
    public static Application application;

    @Nullable
    public static Activity attachedActivity;
    public static int dragSlopPx;

    @Nullable
    public static View floatingView;

    @Nullable
    public static CoroutineScope scope;

    @NotNull
    public static final AudioTransFloatingWindow INSTANCE = new AudioTransFloatingWindow();

    @NotNull
    public static final Set<String> blacklistActivities = SetsKt__SetsKt.setOf((Object[]) new String[]{"com.tmall.campus.user.ui.CUserLoginActivity", "com.tmall.campus.launcher.SplashActivity", "com.tmall.campus.launcher.HotSplashActivity"});
    public static int dragMarginLeft = -1;
    public static int dragMarginTop = -1;

    @NotNull
    public static final AudioTransFloatingWindow$lifecycleCallbacks$1 lifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: com.tmall.campus.ainote.audio.AudioTransFloatingWindow$lifecycleCallbacks$1
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (!(activity instanceof AudioTransActivity)) {
                AudioTransFloatingWindow audioTransFloatingWindow = AudioTransFloatingWindow.INSTANCE;
                if (!audioTransFloatingWindow.isBlacklisted(activity)) {
                    audioTransFloatingWindow.attachTo(activity);
                    return;
                }
            }
            AudioTransFloatingWindow.INSTANCE.detachFromCurrent();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (activity == AudioTransFloatingWindow.attachedActivity) {
                AudioTransFloatingWindow.INSTANCE.detachFromCurrent();
            }
        }
    };

    public final void attach(@NotNull Application app) {
        Intrinsics.checkNotNullParameter(app, "app");
        if (application != null) {
            return;
        }
        application = app;
        dragSlopPx = (int) (8 * app.getResources().getDisplayMetrics().density);
        app.registerActivityLifecycleCallbacks(lifecycleCallbacks);
        startObserving();
        Logger.d$default(Logger.INSTANCE, "AudioTransFloating", "attach", null, 4, null);
    }

    public final void detach() {
        Application application2 = application;
        if (application2 == null) {
            return;
        }
        application2.unregisterActivityLifecycleCallbacks(lifecycleCallbacks);
        detachFromCurrent();
        CoroutineScope coroutineScope = scope;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        scope = null;
        floatingView = null;
        application = null;
        dragMarginLeft = -1;
        dragMarginTop = -1;
        Logger.d$default(Logger.INSTANCE, "AudioTransFloating", "detach", null, 4, null);
    }

    public final boolean isBlacklisted(Activity activity) {
        return blacklistActivities.contains(activity.getClass().getName());
    }

    public final void startObserving() {
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getMain()));
        scope = CoroutineScope;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new C211781(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new C211792(null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.audio.AudioTransFloatingWindow$startObserving$1 */
    /* JADX INFO: compiled from: AudioTransFloatingWindow.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.audio.AudioTransFloatingWindow$startObserving$1", m86453f = "AudioTransFloatingWindow.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C211781(Continuation<? super C211781> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C211781(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211781) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<AudioTransState> state = AudioTransRepository.INSTANCE.getState();
                FlowCollector<? super AudioTransState> flowCollector = new FlowCollector() { // from class: com.tmall.campus.ainote.audio.AudioTransFloatingWindow.startObserving.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((AudioTransState) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@NotNull AudioTransState audioTransState, @NotNull Continuation<? super Unit> continuation) {
                        View view = AudioTransFloatingWindow.floatingView;
                        if (view != null) {
                            AudioTransFloatingWindow.INSTANCE.renderState(view, audioTransState);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (state.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.audio.AudioTransFloatingWindow$startObserving$2 */
    /* JADX INFO: compiled from: AudioTransFloatingWindow.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.audio.AudioTransFloatingWindow$startObserving$2", m86453f = "AudioTransFloatingWindow.kt", m86454i = {}, m86455l = {148}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211792 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C211792(Continuation<? super C211792> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C211792(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211792) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0 && i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            do {
                AudioTransState value = AudioTransRepository.INSTANCE.getState().getValue();
                if (value.getIsRecording() && !value.getIsPaused()) {
                    View view = AudioTransFloatingWindow.floatingView;
                    TextView textView = view != null ? (TextView) view.findViewById(R$id.tv_floating_duration) : null;
                    if (textView != null) {
                        textView.setText(TranscriptSegmentKt.formatTranscriptDuration(SystemClock.elapsedRealtime() - value.getStartTimeMs()));
                    }
                }
                this.label = 1;
            } while (DelayKt.delay(1000L, this) != coroutine_suspended);
            return coroutine_suspended;
        }
    }

    public final void attachTo(Activity activity) {
        TextView textView;
        if (attachedActivity == activity) {
            View view = floatingView;
            if ((view != null ? view.getParent() : null) != null) {
                return;
            }
        }
        detachFromCurrent();
        View viewCreateFloatingView = createFloatingView(activity);
        floatingView = viewCreateFloatingView;
        Window window = activity.getWindow();
        View decorView = window != null ? window.getDecorView() : null;
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup == null) {
            return;
        }
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        int i = (int) (75 * displayMetrics.density);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, -2);
        if (dragMarginLeft < 0 || dragMarginTop < 0) {
            dragMarginLeft = displayMetrics.widthPixels - i;
            dragMarginTop = (displayMetrics.heightPixels - i) / 2;
        }
        layoutParams.leftMargin = dragMarginLeft;
        layoutParams.topMargin = dragMarginTop;
        viewGroup.addView(viewCreateFloatingView, layoutParams);
        attachedActivity = activity;
        AudioTransRepository audioTransRepository = AudioTransRepository.INSTANCE;
        renderState(viewCreateFloatingView, audioTransRepository.getState().getValue());
        AudioTransState value = audioTransRepository.getState().getValue();
        if (!value.getIsRecording() || value.getIsPaused() || (textView = (TextView) viewCreateFloatingView.findViewById(R$id.tv_floating_duration)) == null) {
            return;
        }
        textView.setText(TranscriptSegmentKt.formatTranscriptDuration(SystemClock.elapsedRealtime() - value.getStartTimeMs()));
    }

    public final void detachFromCurrent() {
        View view = floatingView;
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        floatingView = null;
        attachedActivity = null;
    }

    public final View createFloatingView(Activity activity) {
        View viewInflate = LayoutInflater.from(activity).inflate(R$layout.view_audio_trans_floating, (ViewGroup) null, false);
        ((FrameLayout) viewInflate.findViewById(R$id.btn_floating_toggle)).setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.ainote.audio.AudioTransFloatingWindow$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AudioTransFloatingWindow.createFloatingView$lambda$1(view);
            }
        });
        Intrinsics.checkNotNull(viewInflate);
        bindRootTouch(viewInflate);
        return viewInflate;
    }

    public static final void createFloatingView$lambda$1(View view) {
        INSTANCE.onTogglePauseResume();
    }

    public final void renderState(View view, AudioTransState state) {
        TextView textView;
        ImageView imageView = (ImageView) view.findViewById(R$id.iv_floating_toggle);
        PAGView pAGView = (PAGView) view.findViewById(R$id.pag_floating_wave);
        pAGView.setPath("assets://pag/ai_audio_trans_wave.pag");
        pAGView.setRepeatCount(-1);
        boolean z = state.getIsRecording() && !state.getIsPaused();
        imageView.setImageResource(z ? R$drawable.ic_purple_pause : R$drawable.ic_purple_play);
        Intrinsics.checkNotNull(pAGView);
        if (z) {
            PAGViewExtensionsKt.safePlay(pAGView);
        } else {
            PAGViewExtensionsKt.stopAndReset(pAGView);
        }
        if (state.getIsPaused()) {
            TextView textView2 = (TextView) view.findViewById(R$id.tv_floating_duration);
            if (textView2 == null) {
                return;
            }
            textView2.setText(TranscriptSegmentKt.formatTranscriptDuration(state.getPausedElapsedMs()));
            return;
        }
        if (state.getIsRecording() || (textView = (TextView) view.findViewById(R$id.tv_floating_duration)) == null) {
            return;
        }
        textView.setText(TranscriptSegmentKt.formatTranscriptDuration(state.getStartTimeMs() != 0 ? SystemClock.elapsedRealtime() - state.getStartTimeMs() : 0L));
    }

    public final void onTogglePauseResume() {
        Application application2 = application;
        if (application2 == null) {
            return;
        }
        AudioTransState value = AudioTransRepository.INSTANCE.getState().getValue();
        if (value.getIsPaused()) {
            AudioTransService.INSTANCE.resume(application2);
        } else if (value.getIsRecording()) {
            AudioTransService.INSTANCE.pause(application2);
        }
    }

    public final void onClickJumpToTrans() {
        Activity activity = attachedActivity;
        if (activity == null) {
            return;
        }
        Router.INSTANCE.navigation(activity, "/ainote/recording", new Pair[0]);
    }

    public final void snapToNearestHorizontalEdge(final View view, final FrameLayout.LayoutParams lp) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return;
        }
        int width = viewGroup.getWidth();
        if (width <= 0 || view.getWidth() <= 0) {
            dragMarginLeft = lp.leftMargin;
            return;
        }
        int width2 = (int) (0 * view.getResources().getDisplayMetrics().density);
        if (lp.leftMargin + (view.getWidth() / 2) >= width / 2) {
            width2 = (width - view.getWidth()) - width2;
        }
        int i = lp.leftMargin;
        if (width2 == i) {
            dragMarginLeft = i;
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, width2);
        valueAnimatorOfInt.setDuration(220L);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tmall.campus.ainote.audio.AudioTransFloatingWindow$$ExternalSyntheticLambda2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AudioTransFloatingWindow.snapToNearestHorizontalEdge$lambda$3$lambda$2(lp, view, valueAnimator);
            }
        });
        valueAnimatorOfInt.start();
    }

    public static final void snapToNearestHorizontalEdge$lambda$3$lambda$2(FrameLayout.LayoutParams lp, View view, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(lp, "$lp");
        Intrinsics.checkNotNullParameter(view, "$view");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        lp.leftMargin = iIntValue;
        view.setLayoutParams(lp);
        dragMarginLeft = iIntValue;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, int[]] */
    @SuppressLint({"ClickableViewAccessibility"})
    public final void bindRootTouch(View view) {
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new int[]{0, 0};
        final Ref.LongRef longRef = new Ref.LongRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.tmall.campus.ainote.audio.AudioTransFloatingWindow$$ExternalSyntheticLambda1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return AudioTransFloatingWindow.bindRootTouch$lambda$4(floatRef, floatRef2, objectRef, longRef, booleanRef, view2, motionEvent);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean bindRootTouch$lambda$4(Ref.FloatRef downRawX, Ref.FloatRef downRawY, Ref.ObjectRef startMargin, Ref.LongRef downTime, Ref.BooleanRef dragging, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(downRawX, "$downRawX");
        Intrinsics.checkNotNullParameter(downRawY, "$downRawY");
        Intrinsics.checkNotNullParameter(startMargin, "$startMargin");
        Intrinsics.checkNotNullParameter(downTime, "$downTime");
        Intrinsics.checkNotNullParameter(dragging, "$dragging");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            downRawX.element = motionEvent.getRawX();
            downRawY.element = motionEvent.getRawY();
            T t = startMargin.element;
            ((int[]) t)[0] = layoutParams2.leftMargin;
            ((int[]) t)[1] = layoutParams2.topMargin;
            downTime.element = SystemClock.uptimeMillis();
            dragging.element = false;
        } else if (action == 1) {
            long jUptimeMillis = SystemClock.uptimeMillis() - downTime.element;
            if (dragging.element && jUptimeMillis < 200) {
                INSTANCE.onClickJumpToTrans();
            } else {
                dragMarginTop = layoutParams2.topMargin;
                AudioTransFloatingWindow audioTransFloatingWindow = INSTANCE;
                Intrinsics.checkNotNull(view);
                audioTransFloatingWindow.snapToNearestHorizontalEdge(view, layoutParams2);
            }
        } else if (action == 2) {
            int rawX = (int) (motionEvent.getRawX() - downRawX.element);
            int rawY = (int) (motionEvent.getRawY() - downRawY.element);
            if (!dragging.element && (Math.abs(rawX) > dragSlopPx || Math.abs(rawY) > dragSlopPx)) {
                dragging.element = true;
            }
            if (dragging.element) {
                ViewParent parent = view.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                int width = (viewGroup != null ? viewGroup.getWidth() : 0) - view.getWidth();
                int height = (viewGroup != null ? viewGroup.getHeight() : 0) - view.getHeight();
                layoutParams2.leftMargin = RangesKt___RangesKt.coerceIn(((int[]) startMargin.element)[0] + rawX, 0, RangesKt___RangesKt.coerceAtLeast(width, 0));
                layoutParams2.topMargin = RangesKt___RangesKt.coerceIn(((int[]) startMargin.element)[1] + rawY, 0, RangesKt___RangesKt.coerceAtLeast(height, 0));
                view.setLayoutParams(layoutParams2);
            }
        } else {
            if (action != 3) {
                return false;
            }
            long jUptimeMillis2 = SystemClock.uptimeMillis() - downTime.element;
            if (dragging.element) {
                dragMarginTop = layoutParams2.topMargin;
                AudioTransFloatingWindow audioTransFloatingWindow2 = INSTANCE;
                Intrinsics.checkNotNull(view);
                audioTransFloatingWindow2.snapToNearestHorizontalEdge(view, layoutParams2);
            }
        }
        return true;
    }
}
