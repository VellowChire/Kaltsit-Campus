package com.tmall.campus.p1499ui.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: LoadingView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 92\u00020\u0001:\u00019B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010'\u001a\u00020\u0013H\u0002J\u0006\u0010(\u001a\u00020\u0013J\u0010\u0010)\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010*\u001a\u00020\u0013H\u0014J\u0018\u0010+\u001a\u00020\u00132\u0006\u0010,\u001a\u00020!2\u0006\u0010-\u001a\u00020\tH\u0014J\b\u0010.\u001a\u00020\u0013H\u0002JU\u0010/\u001a\u00020\u00132\b\u00100\u001a\u0004\u0018\u00010\u001f2\b\u00101\u001a\u0004\u0018\u00010\u001f2\n\b\u0001\u00102\u001a\u0004\u0018\u00010\t2\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\u00103\u001a\u0004\u0018\u00010\t2\b\u00104\u001a\u0004\u0018\u00010\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\u0002\u00105J\u000e\u00106\u001a\u00020\u00132\u0006\u00107\u001a\u00020\tJ\b\u00108\u001a\u00020\u0013H\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/LoadingView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "autoCloseJob", "Lkotlinx/coroutines/Job;", "backToSchoolBar", "Landroid/widget/ProgressBar;", "bgColor", "Ljava/lang/Integer;", "hideSelfAction", "Lkotlin/Function0;", "", "getHideSelfAction", "()Lkotlin/jvm/functions/Function0;", "setHideSelfAction", "(Lkotlin/jvm/functions/Function0;)V", "isAnimationFinished", "", "isFrontendClosed", "isProgressRunning", "ivLoading", "Landroid/widget/ImageView;", "loadType", "", "mRootView", "Landroid/view/View;", "pagLoading", "Lorg/libpag/PAGView;", "pagPath", "tvLoading", "Landroid/widget/TextView;", "handleBackToSchoolAnimationEnd", "hideBackToSchool", "initView", "onDetachedFromWindow", "onVisibilityChanged", "changedView", "visibility", "playAnim", "setLoadingConfig", FileProvider.ATTR_PATH, "content", "textColor", "pagWidth", "pagHeight", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "setLoadingViewBackground", "resId", "showBackToSchoolProgressBar", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nLoadingView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoadingView.kt\ncom/tmall/campus/ui/widget/LoadingView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,213:1\n1#2:214\n*E\n"})
public final class LoadingView extends ConstraintLayout {

    @Nullable
    public Job autoCloseJob;

    @Nullable
    public ProgressBar backToSchoolBar;

    @Nullable
    public Integer bgColor;

    @Nullable
    public Function0<Unit> hideSelfAction;
    public boolean isAnimationFinished;
    public boolean isFrontendClosed;
    public boolean isProgressRunning;

    @Nullable
    public ImageView ivLoading;

    @NotNull
    public String loadType;

    @Nullable
    public View mRootView;

    @Nullable
    public PAGView pagLoading;

    @NotNull
    public String pagPath;

    @Nullable
    public TextView tvLoading;

    @Nullable
    public final Function0<Unit> getHideSelfAction() {
        return this.hideSelfAction;
    }

    public final void setHideSelfAction(@Nullable Function0<Unit> function0) {
        this.hideSelfAction = function0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadingView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadingView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.pagPath = "assets://pag/loading.pag";
        this.loadType = "normal";
        initView(context);
    }

    public final void setLoadingConfig(@Nullable String path, @Nullable String content, @ColorRes @Nullable Integer textColor, @ColorRes @Nullable Integer bgColor, @Nullable Integer pagWidth, @Nullable Integer pagHeight, @Nullable String loadType) {
        TextView textView;
        TextView textView2;
        if (loadType != null) {
            this.loadType = loadType;
        }
        if (Intrinsics.areEqual(loadType, "flower")) {
            ImageView imageView = this.ivLoading;
            if (imageView != null) {
                ImageViewExtensionsKt.load(imageView, R$drawable.flower_loading, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            ImageView imageView2 = this.ivLoading;
            if (imageView2 != null) {
                ViewExtensionsKt.visible(imageView2);
            }
            PAGView pAGView = this.pagLoading;
            if (pAGView != null) {
                ViewExtensionsKt.gone(pAGView);
            }
            ProgressBar progressBar = this.backToSchoolBar;
            if (progressBar != null) {
                ViewExtensionsKt.gone(progressBar);
            }
        } else if (Intrinsics.areEqual(loadType, "backToSchool")) {
            ImageView imageView3 = this.ivLoading;
            if (imageView3 != null) {
                ViewExtensionsKt.gone(imageView3);
            }
            PAGView pAGView2 = this.pagLoading;
            if (pAGView2 != null) {
                ViewExtensionsKt.visible(pAGView2);
            }
            ProgressBar progressBar2 = this.backToSchoolBar;
            if (progressBar2 != null) {
                ViewExtensionsKt.gone(progressBar2);
            }
            this.pagPath = "assets://pag/back_to_school.pag";
            this.isAnimationFinished = false;
            this.isFrontendClosed = false;
            this.isProgressRunning = false;
            Job job = this.autoCloseJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, null, 1, null);
            }
        } else {
            ImageView imageView4 = this.ivLoading;
            if (imageView4 != null) {
                ViewExtensionsKt.gone(imageView4);
            }
            PAGView pAGView3 = this.pagLoading;
            if (pAGView3 != null) {
                ViewExtensionsKt.visible(pAGView3);
            }
            ProgressBar progressBar3 = this.backToSchoolBar;
            if (progressBar3 != null) {
                ViewExtensionsKt.gone(progressBar3);
            }
            this.pagPath = "assets://pag/loading.pag";
        }
        if (path != null) {
            this.pagPath = path;
        }
        if (content != null && (textView2 = this.tvLoading) != null) {
            textView2.setText(content);
        }
        if (textColor != null && (textView = this.tvLoading) != null) {
            textView.setTextColor(Resource.INSTANCE.getColor(textColor.intValue()));
        }
        PAGView pAGView4 = this.pagLoading;
        ViewGroup.LayoutParams layoutParams = pAGView4 != null ? pAGView4.getLayoutParams() : null;
        if (pagWidth != null) {
            int iIntValue = pagWidth.intValue();
            if (layoutParams != null) {
                layoutParams.width = iIntValue;
            }
        }
        if (pagHeight != null) {
            int iIntValue2 = pagHeight.intValue();
            if (layoutParams != null) {
                layoutParams.height = iIntValue2;
            }
        }
        if (bgColor != null) {
            this.bgColor = Integer.valueOf(bgColor.intValue());
            View view = this.mRootView;
            if (view != null) {
                view.setBackground(new ColorDrawable(Resource.INSTANCE.getColor(bgColor.intValue())));
            }
        }
        PAGView pAGView5 = this.pagLoading;
        if (pAGView5 != null) {
            pAGView5.setLayoutParams(layoutParams);
        }
        try {
            playAnim();
        } catch (Exception unused) {
        }
    }

    private final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_fullscreen_loading, (ViewGroup) this, true);
        this.mRootView = viewInflate;
        if (viewInflate != null) {
            viewInflate.setBackground(new ColorDrawable(Resource.INSTANCE.getColor(R$color.cb_loading_bg)));
        }
        View view = this.mRootView;
        PAGView pAGView = view != null ? (PAGView) view.findViewById(R$id.pag_loading) : null;
        this.pagLoading = pAGView;
        if (pAGView != null) {
            pAGView.setScaleMode(3);
        }
        View view2 = this.mRootView;
        this.tvLoading = view2 != null ? (TextView) view2.findViewById(R$id.tv_loading) : null;
        View view3 = this.mRootView;
        this.ivLoading = view3 != null ? (ImageView) view3.findViewById(R$id.iv_loading) : null;
        View view4 = this.mRootView;
        this.backToSchoolBar = view4 != null ? (ProgressBar) view4.findViewById(R$id.progress_seekbar) : null;
        try {
            playAnim();
        } catch (Exception unused) {
        }
    }

    public final void playAnim() {
        PAGView pAGView = this.pagLoading;
        if (pAGView != null) {
            pAGView.setPath(this.pagPath);
        }
        if (Intrinsics.areEqual(this.loadType, "backToSchool")) {
            PAGView pAGView2 = this.pagLoading;
            if (pAGView2 != null) {
                pAGView2.setRepeatCount(1);
            }
            PAGView pAGView3 = this.pagLoading;
            if (pAGView3 != null) {
                pAGView3.addListener(new PAGView.PAGViewListener() { // from class: com.tmall.campus.ui.widget.LoadingView.playAnim.1
                    @Override // org.libpag.PAGView.PAGViewListener
                    public void onAnimationCancel(@Nullable PAGView pagView) {
                    }

                    @Override // org.libpag.PAGView.PAGViewListener
                    public void onAnimationRepeat(@Nullable PAGView pagView) {
                    }

                    @Override // org.libpag.PAGView.PAGViewListener
                    public void onAnimationStart(@Nullable PAGView pagView) {
                    }

                    @Override // org.libpag.PAGView.PAGViewListener
                    public void onAnimationUpdate(@Nullable PAGView pagView) {
                    }

                    @Override // org.libpag.PAGView.PAGViewListener
                    public void onAnimationEnd(@Nullable PAGView pagView) {
                        LoadingView.this.isAnimationFinished = true;
                        LoadingView.this.handleBackToSchoolAnimationEnd();
                    }
                });
            }
        } else {
            PAGView pAGView4 = this.pagLoading;
            if (pAGView4 != null) {
                pAGView4.setRepeatCount(-1);
            }
        }
        PAGView pAGView5 = this.pagLoading;
        if (pAGView5 != null) {
            PAGViewExtensionsKt.safePlay(pAGView5);
        }
    }

    public final void handleBackToSchoolAnimationEnd() {
        if (Intrinsics.areEqual(this.loadType, "backToSchool")) {
            if (this.isFrontendClosed) {
                Function0<Unit> function0 = this.hideSelfAction;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            }
            showBackToSchoolProgressBar();
        }
    }

    public final void showBackToSchoolProgressBar() {
        ProgressBar progressBar = this.backToSchoolBar;
        if (progressBar != null) {
            ViewExtensionsKt.visible(progressBar);
        }
        this.isProgressRunning = true;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.autoCloseJob = CoroutineExtensionsKt.launch$default(context, (CoroutineContext) null, (CoroutineStart) null, new C228801(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.ui.widget.LoadingView$showBackToSchoolProgressBar$1 */
    /* JADX INFO: compiled from: LoadingView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ui.widget.LoadingView$showBackToSchoolProgressBar$1", m86453f = "LoadingView.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ABR_SWITCH_COUNT}, m86456m = "invokeSuspend", m86457n = {"startTime"}, m86458s = {"J$0"})
    public static final class C228801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        long J$0;
        int label;

        public C228801(Continuation<? super C228801> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoadingView.this.new C228801(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C228801) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            long jCurrentTimeMillis;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jCurrentTimeMillis = this.J$0;
                ResultKt.throwOnFailure(obj);
            }
            do {
                if (LoadingView.this.isProgressRunning && !LoadingView.this.isFrontendClosed) {
                    int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost((int) (((System.currentTimeMillis() - jCurrentTimeMillis) * ((long) 100)) / 5000), 100);
                    ProgressBar progressBar = LoadingView.this.backToSchoolBar;
                    if (progressBar != null) {
                        progressBar.setProgress(iCoerceAtMost);
                    }
                    if (iCoerceAtMost >= 100) {
                        Function0<Unit> hideSelfAction = LoadingView.this.getHideSelfAction();
                        if (hideSelfAction != null) {
                            hideSelfAction.invoke();
                        }
                        LoadingView.this.isProgressRunning = false;
                        ProgressBar progressBar2 = LoadingView.this.backToSchoolBar;
                        if (progressBar2 != null) {
                            ViewExtensionsKt.gone(progressBar2);
                        }
                        ProgressBar progressBar3 = LoadingView.this.backToSchoolBar;
                        if (progressBar3 != null) {
                            progressBar3.setProgress(0);
                        }
                    } else {
                        this.J$0 = jCurrentTimeMillis;
                        this.label = 1;
                    }
                }
                return Unit.INSTANCE;
            } while (DelayKt.delay(50L, this) != coroutine_suspended);
            return coroutine_suspended;
        }
    }

    public final void hideBackToSchool() {
        Function0<Unit> function0;
        if (Intrinsics.areEqual(this.loadType, "backToSchool")) {
            this.isFrontendClosed = true;
            if (this.isAnimationFinished && (function0 = this.hideSelfAction) != null) {
                function0.invoke();
            }
            Job job = this.autoCloseJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, null, 1, null);
            }
            this.isProgressRunning = false;
            ProgressBar progressBar = this.backToSchoolBar;
            if (progressBar != null) {
                ViewExtensionsKt.gone(progressBar);
            }
            ProgressBar progressBar2 = this.backToSchoolBar;
            if (progressBar2 == null) {
                return;
            }
            progressBar2.setProgress(0);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NotNull View changedView, int visibility) {
        PAGView pAGView;
        PAGView pAGView2;
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        if ((visibility == 4 || visibility == 8) && (pAGView = this.pagLoading) != null) {
            PAGViewExtensionsKt.stopAndReset(pAGView);
        }
        if (visibility != 0 || (pAGView2 = this.pagLoading) == null) {
            return;
        }
        PAGViewExtensionsKt.safePlay(pAGView2);
    }

    public final void setLoadingViewBackground(int resId) {
        try {
            View view = this.mRootView;
            if (view == null) {
                return;
            }
            view.setBackground(new ColorDrawable(Resource.INSTANCE.getColor(resId)));
        } catch (Exception unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        PAGView pAGView = this.pagLoading;
        if (pAGView != null) {
            PAGViewExtensionsKt.stopAndReset(pAGView);
        }
        Job job = this.autoCloseJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
    }
}
