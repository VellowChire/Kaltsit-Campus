package com.tmall.campus.ainote.audio;

import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.annotation.Router;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.ainote.AINoteViewModel;
import com.tmall.campus.ainote.GroupFilterDialog;
import com.tmall.campus.ainote.R$drawable;
import com.tmall.campus.ainote.R$id;
import com.tmall.campus.ainote.R$layout;
import com.tmall.campus.ainote.R$string;
import com.tmall.campus.ainote.audio.AudioTransService;
import com.tmall.campus.ainote.detail.NoteDetailActivity;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.ToastUtils;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;

/* JADX INFO: compiled from: AudioTransActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/ainote/recording")
@Metadata(m86442d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001:B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010*\u001a\u00020+H\u0002J\u0010\u0010,\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020.H\u0002J\b\u0010/\u001a\u00020\u001eH\u0016J\b\u00100\u001a\u00020\u000fH\u0016J\b\u00101\u001a\u00020+H\u0016J\b\u00102\u001a\u00020+H\u0016J\b\u00103\u001a\u00020+H\u0002J\b\u00104\u001a\u00020+H\u0002J\u0010\u00105\u001a\u00020+2\u0006\u00106\u001a\u000207H\u0002J\b\u00108\u001a\u00020+H\u0002J\b\u00109\u001a\u00020+H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010%\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\b\u001a\u0004\b'\u0010(¨\u0006;"}, m86443d2 = {"Lcom/tmall/campus/ainote/audio/AudioTransActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "audioTransAdapter", "Lcom/tmall/campus/ainote/audio/AudioTransAdapter;", "getAudioTransAdapter", "()Lcom/tmall/campus/ainote/audio/AudioTransAdapter;", "audioTransAdapter$delegate", "Lkotlin/Lazy;", "autoScrollEnabled", "", "flPlay", "Landroid/widget/FrameLayout;", "flStop", "groupName", "", "ivBack", "Landroid/widget/ImageView;", "ivCourseArrow", "ivLoading", "ivPlay", "llBackBottom", "Landroid/widget/LinearLayout;", "llCourseSelect", "Landroidx/appcompat/widget/LinearLayoutCompat;", "pagWave", "Lorg/libpag/PAGView;", "rvAudioTrans", "Landroidx/recyclerview/widget/RecyclerView;", "totalScrolledDistance", "", "tvGroupName", "Landroid/widget/TextView;", "tvRecordDuration", "tvStatus", "vStop", "Landroid/view/View;", "viewModel", "Lcom/tmall/campus/ainote/AINoteViewModel;", "getViewModel", "()Lcom/tmall/campus/ainote/AINoteViewModel;", "viewModel$delegate", "checkCourseBound", "", "formatDuration", "elapsedMs", "", "getLayoutId", "getTrackPageName", WeexContainerFragment.KEY_INIT_DATA, "initView", "observeAudioTransSession", "registerListeners", "renderRecordingState", "state", "Lcom/tmall/campus/ainote/audio/AudioTransState;", "showGroupFilterDialog", "startAudioTrans", "Companion", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AudioTransActivity extends BaseActivity {
    public FrameLayout flPlay;
    public FrameLayout flStop;

    @Nullable
    public String groupName;
    public ImageView ivBack;
    public ImageView ivCourseArrow;
    public ImageView ivLoading;
    public ImageView ivPlay;
    public LinearLayout llBackBottom;
    public LinearLayoutCompat llCourseSelect;
    public PAGView pagWave;
    public RecyclerView rvAudioTrans;
    public int totalScrolledDistance;
    public TextView tvGroupName;
    public TextView tvRecordDuration;
    public TextView tvStatus;
    public View vStop;

    /* JADX INFO: renamed from: audioTransAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy audioTransAdapter = LazyKt__LazyJVMKt.lazy(new Function0<AudioTransAdapter>() { // from class: com.tmall.campus.ainote.audio.AudioTransActivity$audioTransAdapter$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final AudioTransAdapter invoke() {
            return new AudioTransAdapter();
        }
    });
    public boolean autoScrollEnabled = true;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<AINoteViewModel>() { // from class: com.tmall.campus.ainote.audio.AudioTransActivity$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final AINoteViewModel invoke() {
            return (AINoteViewModel) new ViewModelProvider(this.this$0).get(AINoteViewModel.class);
        }
    });

    public final AudioTransAdapter getAudioTransAdapter() {
        return (AudioTransAdapter) this.audioTransAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AINoteViewModel getViewModel() {
        return (AINoteViewModel) this.viewModel.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        String stringExtra;
        AudioTransRepository audioTransRepository = AudioTransRepository.INSTANCE;
        if (audioTransRepository.isSessionActive()) {
            stringExtra = audioTransRepository.getState().getValue().getGroupName();
        } else {
            stringExtra = getIntent().getStringExtra("group_name");
        }
        this.groupName = stringExtra;
        Log.d("AudioTransActivity", "initData: groupName: " + this.groupName);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
        View viewFindViewById = findViewById(R$id.iv_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivBack = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.ll_group_select);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.llCourseSelect = (LinearLayoutCompat) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.tv_course_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvGroupName = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.iv_course_arrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivCourseArrow = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.tv_status);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvStatus = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.rv_audio_trans);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.rvAudioTrans = (RecyclerView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.tv_record_duration);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.tvRecordDuration = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R$id.fl_play);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.flPlay = (FrameLayout) viewFindViewById8;
        View viewFindViewById9 = findViewById(R$id.iv_play);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.ivPlay = (ImageView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R$id.fl_stop);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.flStop = (FrameLayout) viewFindViewById10;
        View viewFindViewById11 = findViewById(R$id.v_stop);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.vStop = viewFindViewById11;
        View viewFindViewById12 = findViewById(R$id.iv_loading);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.ivLoading = (ImageView) viewFindViewById12;
        View viewFindViewById13 = findViewById(R$id.pag_wave);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.pagWave = (PAGView) viewFindViewById13;
        View viewFindViewById14 = findViewById(R$id.ll_back_bottom);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.llBackBottom = (LinearLayout) viewFindViewById14;
        TextView textView = this.tvGroupName;
        PAGView pAGView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvGroupName");
            textView = null;
        }
        String string = this.groupName;
        if (string == null) {
            string = Resource.getString(R$string.course_others);
        }
        textView.setText(string);
        ImageView imageView = this.ivCourseArrow;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCourseArrow");
            imageView = null;
        }
        ViewExtensionsKt.gone(imageView);
        RecyclerView recyclerView = this.rvAudioTrans;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvAudioTrans");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView2 = this.rvAudioTrans;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvAudioTrans");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(getAudioTransAdapter());
        RecyclerView recyclerView3 = this.rvAudioTrans;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvAudioTrans");
            recyclerView3 = null;
        }
        recyclerView3.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.ainote.audio.AudioTransActivity.initView.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NotNull RecyclerView recyclerView4, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView4, "recyclerView");
                if (dy < 0) {
                    AudioTransActivity.this.totalScrolledDistance += -dy;
                } else if (dy > 0) {
                    AudioTransActivity audioTransActivity = AudioTransActivity.this;
                    audioTransActivity.totalScrolledDistance = RangesKt___RangesKt.coerceAtLeast(audioTransActivity.totalScrolledDistance - dy, 0);
                }
                RecyclerView.LayoutManager layoutManager = recyclerView4.getLayoutManager();
                LinearLayout linearLayout = null;
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if ((linearLayoutManager != null ? linearLayoutManager.findLastCompletelyVisibleItemPosition() : -1) >= AudioTransActivity.this.getAudioTransAdapter().getItemCount() - 1) {
                    AudioTransActivity.this.totalScrolledDistance = 0;
                }
                boolean z = AudioTransActivity.this.getAudioTransAdapter().getItemCount() > 0;
                if (AudioTransActivity.this.totalScrolledDistance < 500 || !z) {
                    AudioTransActivity.this.autoScrollEnabled = true;
                    LinearLayout linearLayout2 = AudioTransActivity.this.llBackBottom;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("llBackBottom");
                    } else {
                        linearLayout = linearLayout2;
                    }
                    ViewExtensionsKt.gone(linearLayout);
                    return;
                }
                AudioTransActivity.this.autoScrollEnabled = false;
                LinearLayout linearLayout3 = AudioTransActivity.this.llBackBottom;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llBackBottom");
                } else {
                    linearLayout = linearLayout3;
                }
                ViewExtensionsKt.visible(linearLayout);
            }
        });
        PAGView pAGView2 = this.pagWave;
        if (pAGView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagWave");
            pAGView2 = null;
        }
        pAGView2.setPath("assets://pag/ai_audio_trans_wave.pag");
        PAGView pAGView3 = this.pagWave;
        if (pAGView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagWave");
        } else {
            pAGView = pAGView3;
        }
        pAGView.setRepeatCount(-1);
        registerListeners();
        checkCourseBound();
        observeAudioTransSession();
        startAudioTrans();
    }

    private final void registerListeners() {
        ImageView imageView = this.ivBack;
        LinearLayout linearLayout = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
            imageView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.ainote.audio.AudioTransActivity.registerListeners.1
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
                AudioTransActivity.this.finish();
            }
        });
        FrameLayout frameLayout = this.flPlay;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flPlay");
            frameLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout, new Function0<Unit>() { // from class: com.tmall.campus.ainote.audio.AudioTransActivity.registerListeners.2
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
                AudioTransState value = AudioTransRepository.INSTANCE.getState().getValue();
                if (value.getIsRecording()) {
                    if (value.getIsPaused()) {
                        AudioTransService.INSTANCE.resume(AudioTransActivity.this);
                    } else {
                        AudioTransService.INSTANCE.pause(AudioTransActivity.this);
                    }
                }
            }
        });
        FrameLayout frameLayout2 = this.flStop;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flStop");
            frameLayout2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout2, new Function0<Unit>() { // from class: com.tmall.campus.ainote.audio.AudioTransActivity.registerListeners.3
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
                Logger.viewClick$default(Logger.INSTANCE, "page_note_recording", BlockEnum.NOTE_FINISH_RECORD_BUTTON.getBlock(), null, 4, null);
                AudioTransService.Companion companion = AudioTransService.INSTANCE;
                AudioTransActivity audioTransActivity = AudioTransActivity.this;
                companion.stop(audioTransActivity, audioTransActivity.groupName);
            }
        });
        LinearLayout linearLayout2 = this.llBackBottom;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llBackBottom");
        } else {
            linearLayout = linearLayout2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.ainote.audio.AudioTransActivity.registerListeners.4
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
                RecyclerView recyclerView = AudioTransActivity.this.rvAudioTrans;
                LinearLayout linearLayout3 = null;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvAudioTrans");
                    recyclerView = null;
                }
                recyclerView.stopScroll();
                int itemCount = AudioTransActivity.this.getAudioTransAdapter().getItemCount();
                if (itemCount > 0) {
                    RecyclerView recyclerView2 = AudioTransActivity.this.rvAudioTrans;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvAudioTrans");
                        recyclerView2 = null;
                    }
                    recyclerView2.scrollToPosition(itemCount - 1);
                }
                AudioTransActivity.this.totalScrolledDistance = 0;
                AudioTransActivity.this.autoScrollEnabled = true;
                LinearLayout linearLayout4 = AudioTransActivity.this.llBackBottom;
                if (linearLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llBackBottom");
                } else {
                    linearLayout3 = linearLayout4;
                }
                ViewExtensionsKt.gone(linearLayout3);
            }
        });
    }

    public final void startAudioTrans() {
        if (AudioTransRepository.INSTANCE.isSessionActive()) {
            Log.d("AudioTransActivity", "session already active, skip start");
            return;
        }
        String stringExtra = getIntent().getStringExtra("meeting_url");
        long longExtra = getIntent().getLongExtra("note_id", -1L);
        if (stringExtra == null || stringExtra.length() == 0 || longExtra <= 0) {
            return;
        }
        NoteDetailActivity.INSTANCE.setNeedRefreshList(true);
        AudioTransService.INSTANCE.start(this, this.groupName, stringExtra, longExtra);
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.audio.AudioTransActivity$observeAudioTransSession$1 */
    /* JADX INFO: compiled from: AudioTransActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.audio.AudioTransActivity$observeAudioTransSession$1", m86453f = "AudioTransActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C211671(Continuation<? super C211671> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AudioTransActivity.this.new C211671(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211671) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.tmall.campus.ainote.audio.AudioTransActivity$observeAudioTransSession$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: AudioTransActivity.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.ainote.audio.AudioTransActivity$observeAudioTransSession$1$1", m86453f = "AudioTransActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AudioTransActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AudioTransActivity audioTransActivity, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = audioTransActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: renamed from: com.tmall.campus.ainote.audio.AudioTransActivity$observeAudioTransSession$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: AudioTransActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.ainote.audio.AudioTransActivity$observeAudioTransSession$1$1$1", m86453f = "AudioTransActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_PRE_DECODE_AUTO_PAUSE}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class C262841 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ AudioTransActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C262841(AudioTransActivity audioTransActivity, Continuation<? super C262841> continuation) {
                    super(2, continuation);
                    this.this$0 = audioTransActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new C262841(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((C262841) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<List<TranscriptSegment>> segments = AudioTransRepository.INSTANCE.getSegments();
                        final AudioTransActivity audioTransActivity = this.this$0;
                        FlowCollector<? super List<TranscriptSegment>> flowCollector = new FlowCollector() { // from class: com.tmall.campus.ainote.audio.AudioTransActivity.observeAudioTransSession.1.1.1.1
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                                return emit((List<TranscriptSegment>) obj2, (Continuation<? super Unit>) continuation);
                            }

                            @Nullable
                            public final Object emit(@NotNull List<TranscriptSegment> list, @NotNull Continuation<? super Unit> continuation) {
                                audioTransActivity.getAudioTransAdapter().submitList(list);
                                if ((!list.isEmpty()) && audioTransActivity.autoScrollEnabled) {
                                    RecyclerView recyclerView = audioTransActivity.rvAudioTrans;
                                    if (recyclerView == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("rvAudioTrans");
                                        recyclerView = null;
                                    }
                                    recyclerView.scrollToPosition(list.size() - 1);
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        this.label = 1;
                        if (segments.collect(flowCollector, this) == coroutine_suspended) {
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

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C262841(this.this$0, null), 3, null);
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.this$0, null), 3, null);
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.this$0, null), 3, null);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /* JADX INFO: renamed from: com.tmall.campus.ainote.audio.AudioTransActivity$observeAudioTransSession$1$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: AudioTransActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.ainote.audio.AudioTransActivity$observeAudioTransSession$1$1$2", m86453f = "AudioTransActivity.kt", m86454i = {}, m86455l = {205}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ AudioTransActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(AudioTransActivity audioTransActivity, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.this$0 = audioTransActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass2(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        StateFlow<AudioTransState> state = AudioTransRepository.INSTANCE.getState();
                        final AudioTransActivity audioTransActivity = this.this$0;
                        FlowCollector<? super AudioTransState> flowCollector = new FlowCollector() { // from class: com.tmall.campus.ainote.audio.AudioTransActivity.observeAudioTransSession.1.1.2.1
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                                return emit((AudioTransState) obj2, (Continuation<? super Unit>) continuation);
                            }

                            @Nullable
                            public final Object emit(@NotNull AudioTransState audioTransState, @NotNull Continuation<? super Unit> continuation) {
                                Log.d("AudioTransActivity", "observeAudioTransSession: " + audioTransState);
                                if (booleanRef.element && !audioTransState.getIsRecording() && AudioTransRepository.INSTANCE.getSegments().getValue().isEmpty()) {
                                    ToastUtils.showToast$default(Resource.getString(R$string.audio_trans_no_text_recognized), 0, 2, null);
                                }
                                booleanRef.element = audioTransState.getIsRecording();
                                audioTransActivity.renderRecordingState(audioTransState);
                                if (audioTransState.getCompletedNoteId() >= 0) {
                                    AudioTransRepository.INSTANCE.updateState(new Function1<AudioTransState, AudioTransState>() { // from class: com.tmall.campus.ainote.audio.AudioTransActivity.observeAudioTransSession.1.1.2.1.1
                                        @Override // kotlin.jvm.functions.Function1
                                        @NotNull
                                        public final AudioTransState invoke(@NotNull AudioTransState it) {
                                            Intrinsics.checkNotNullParameter(it, "it");
                                            return it.copy((MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 1) != 0 ? it.isRecording : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 2) != 0 ? it.isPaused : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 4) != 0 ? it.isStopping : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 8) != 0 ? it.startTimeMs : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 16) != 0 ? it.pausedElapsedMs : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 32) != 0 ? it.groupName : null, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 64) != 0 ? it.completedNoteId : -1L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 128) != 0 ? it.pendingEndTask : null);
                                        }
                                    });
                                    NoteDetailActivity.INSTANCE.setNeedRefreshList(true);
                                    com.tmall.campus.route.Router.navigation$default(com.tmall.campus.route.Router.INSTANCE, audioTransActivity, "/ainote/detail", BundleKt.bundleOf(TuplesKt.m86450to("noteId", String.valueOf(audioTransState.getCompletedNoteId())), TuplesKt.m86450to("title", audioTransActivity.groupName)), null, 8, null);
                                    audioTransActivity.finish();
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

            /* JADX INFO: renamed from: com.tmall.campus.ainote.audio.AudioTransActivity$observeAudioTransSession$1$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: AudioTransActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.ainote.audio.AudioTransActivity$observeAudioTransSession$1$1$3", m86453f = "AudioTransActivity.kt", m86454i = {}, m86455l = {234}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ AudioTransActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(AudioTransActivity audioTransActivity, Continuation<? super AnonymousClass3> continuation) {
                    super(2, continuation);
                    this.this$0 = audioTransActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass3(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                            TextView textView = this.this$0.tvRecordDuration;
                            if (textView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvRecordDuration");
                                textView = null;
                            }
                            textView.setText(this.this$0.formatDuration(SystemClock.elapsedRealtime() - value.getStartTimeMs()));
                        }
                        this.label = 1;
                    } while (DelayKt.delay(1000L, this) != coroutine_suspended);
                    return coroutine_suspended;
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AudioTransActivity audioTransActivity = AudioTransActivity.this;
                Lifecycle.State state = Lifecycle.State.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(audioTransActivity, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(audioTransActivity, state, anonymousClass1, this) == coroutine_suspended) {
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

    public final void observeAudioTransSession() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C211671(null), 3, null);
    }

    public final void renderRecordingState(AudioTransState state) {
        String string;
        TextView textView = this.tvStatus;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
            textView = null;
        }
        if (state.getIsPaused()) {
            string = Resource.getString(R$string.audio_trans_status_paused);
        } else {
            string = state.getIsRecording() ? Resource.getString(R$string.audio_trans_status_recognizing) : Resource.getString(R$string.audio_trans_status_stopped);
        }
        textView.setText(string);
        boolean z = state.getIsRecording() && !state.getIsPaused();
        ImageView imageView = this.ivPlay;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPlay");
            imageView = null;
        }
        imageView.setImageResource(z ? R$drawable.ic_audio_trans_pause : R$drawable.ic_audio_trans_play);
        if (z) {
            PAGView pAGView = this.pagWave;
            if (pAGView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagWave");
                pAGView = null;
            }
            PAGViewExtensionsKt.safePlay(pAGView);
        } else {
            PAGView pAGView2 = this.pagWave;
            if (pAGView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagWave");
                pAGView2 = null;
            }
            PAGViewExtensionsKt.stopAndReset(pAGView2);
        }
        FrameLayout frameLayout = this.flStop;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flStop");
            frameLayout = null;
        }
        frameLayout.setEnabled(state.getIsRecording() || state.getPendingEndTask() != null);
        if (state.getIsStopping()) {
            View view = this.vStop;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vStop");
                view = null;
            }
            ViewExtensionsKt.gone(view);
            ImageView imageView2 = this.ivLoading;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivLoading");
                imageView2 = null;
            }
            ViewExtensionsKt.visible(imageView2);
            ImageView imageView3 = this.ivLoading;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivLoading");
                imageView3 = null;
            }
            if (imageView3.getAnimation() == null) {
                RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                rotateAnimation.setDuration(1000L);
                rotateAnimation.setRepeatCount(-1);
                rotateAnimation.setInterpolator(new LinearInterpolator());
                ImageView imageView4 = this.ivLoading;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivLoading");
                    imageView4 = null;
                }
                imageView4.startAnimation(rotateAnimation);
            }
        } else {
            ImageView imageView5 = this.ivLoading;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivLoading");
                imageView5 = null;
            }
            imageView5.clearAnimation();
            ImageView imageView6 = this.ivLoading;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivLoading");
                imageView6 = null;
            }
            ViewExtensionsKt.gone(imageView6);
            View view2 = this.vStop;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vStop");
                view2 = null;
            }
            ViewExtensionsKt.visible(view2);
        }
        if (state.getIsPaused()) {
            TextView textView3 = this.tvRecordDuration;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRecordDuration");
            } else {
                textView2 = textView3;
            }
            textView2.setText(formatDuration(state.getPausedElapsedMs()));
            return;
        }
        if (state.getIsRecording() || state.getStartTimeMs() != 0) {
            return;
        }
        TextView textView4 = this.tvRecordDuration;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRecordDuration");
        } else {
            textView2 = textView4;
        }
        textView2.setText(formatDuration(0L));
    }

    public final String formatDuration(long elapsedMs) {
        return TranscriptSegmentKt.formatTranscriptDuration(elapsedMs);
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.audio.AudioTransActivity$checkCourseBound$1 */
    /* JADX INFO: compiled from: AudioTransActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.audio.AudioTransActivity$checkCourseBound$1", m86453f = "AudioTransActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C211651(Continuation<? super C211651> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AudioTransActivity.this.new C211651(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211651) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AINoteViewModel viewModel = AudioTransActivity.this.getViewModel();
                this.label = 1;
                if (AINoteViewModel.loadCourseData$default(viewModel, AtomString.ATOM_EXT_create, null, this, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String string = Resource.getString(R$string.course_others);
            TextView textView = null;
            LinearLayoutCompat linearLayoutCompat = null;
            if (AudioTransActivity.this.getViewModel().getCourseData().isEmpty() || (AudioTransActivity.this.getViewModel().getCourseData().size() == 1 && Intrinsics.areEqual(AudioTransActivity.this.getViewModel().getCourseData().get(0), string))) {
                TextView textView2 = AudioTransActivity.this.tvGroupName;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvGroupName");
                } else {
                    textView = textView2;
                }
                textView.setText(string);
                return Unit.INSTANCE;
            }
            ImageView imageView = AudioTransActivity.this.ivCourseArrow;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivCourseArrow");
                imageView = null;
            }
            ViewExtensionsKt.visible(imageView);
            LinearLayoutCompat linearLayoutCompat2 = AudioTransActivity.this.llCourseSelect;
            if (linearLayoutCompat2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llCourseSelect");
            } else {
                linearLayoutCompat = linearLayoutCompat2;
            }
            final AudioTransActivity audioTransActivity = AudioTransActivity.this;
            ViewExtensionsKt.setOnThrottleClickListener(linearLayoutCompat, new Function0<Unit>() { // from class: com.tmall.campus.ainote.audio.AudioTransActivity.checkCourseBound.1.1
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
                    audioTransActivity.showGroupFilterDialog();
                }
            });
            return Unit.INSTANCE;
        }
    }

    public final void checkCourseBound() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C211651(null), 3, null);
    }

    public final void showGroupFilterDialog() {
        GroupFilterDialog courses = GroupFilterDialog.Companion.newInstance$default(GroupFilterDialog.INSTANCE, AtomString.ATOM_EXT_create, null, 2, null).setCourses(getViewModel().getCourseData());
        TextView textView = this.tvGroupName;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvGroupName");
            textView = null;
        }
        CharSequence text = textView.getText();
        GroupFilterDialog onConfirmListener = courses.setInitialSelected(text != null ? text.toString() : null).setOnConfirmListener(new Function1<String, Unit>() { // from class: com.tmall.campus.ainote.audio.AudioTransActivity.showGroupFilterDialog.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull final String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                TextView textView2 = AudioTransActivity.this.tvGroupName;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvGroupName");
                    textView2 = null;
                }
                textView2.setText(it);
                AudioTransActivity.this.groupName = it;
                AudioTransRepository.INSTANCE.updateState(new Function1<AudioTransState, AudioTransState>() { // from class: com.tmall.campus.ainote.audio.AudioTransActivity.showGroupFilterDialog.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final AudioTransState invoke(@NotNull AudioTransState state) {
                        Intrinsics.checkNotNullParameter(state, "state");
                        return state.copy((MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 1) != 0 ? state.isRecording : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 2) != 0 ? state.isPaused : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 4) != 0 ? state.isStopping : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 8) != 0 ? state.startTimeMs : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 16) != 0 ? state.pausedElapsedMs : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 32) != 0 ? state.groupName : it, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 64) != 0 ? state.completedNoteId : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 128) != 0 ? state.pendingEndTask : null);
                    }
                });
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        onConfirmListener.show(supportFragmentManager, (String) null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_audio_trans;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_note_recording";
    }
}
