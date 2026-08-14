package com.tmall.common.community;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.fastjson.JSON;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.VibratorUtil;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.permission.PermissionManager;
import com.tmall.campus.permission.PermissionState;
import com.tmall.campus.permission.RTPermissions;
import com.tmall.campus.route.JumpPathUtils;
import com.tmall.campus.utils.ActivityStack;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.common.community.VoiceRecorder;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;

/* JADX INFO: compiled from: PostAudioBoard.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 M2\u00020\u0001:\u0002MNB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010/\u001a\u000200H\u0002J\u0010\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u000bH\u0002J\u0006\u00103\u001a\u000200J\b\u00104\u001a\u000200H\u0002J\b\u00105\u001a\u000200H\u0002J\u0006\u00106\u001a\u00020\u0011J\u0018\u00107\u001a\u00020\u00112\u0006\u00108\u001a\u00020$2\u0006\u00109\u001a\u00020:H\u0002J\b\u0010;\u001a\u000200H\u0014J\b\u0010<\u001a\u000200H\u0003J\b\u0010=\u001a\u000200H\u0002J\u000e\u0010>\u001a\u0002002\u0006\u0010?\u001a\u00020 J\u0006\u0010@\u001a\u000200J\b\u0010A\u001a\u000200H\u0002J\b\u0010B\u001a\u000200H\u0002J\b\u0010C\u001a\u000200H\u0002J\b\u0010D\u001a\u000200H\u0002J\b\u0010E\u001a\u000200H\u0002J\b\u0010F\u001a\u000200H\u0002J\b\u0010G\u001a\u000200H\u0002J\b\u0010H\u001a\u000200H\u0002J\b\u0010I\u001a\u000200H\u0002J\u0012\u0010J\u001a\u0002002\b\u00102\u001a\u0004\u0018\u00010\u000bH\u0002J\b\u0010K\u001a\u000200H\u0002J\b\u0010L\u001a\u000200H\u0003R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010)\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b+\u0010,¨\u0006O"}, m86443d2 = {"Lcom/tmall/common/community/PostAudioBoard;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "audioGuideText", "", "", "countdownRunnable", "Ljava/lang/Runnable;", "handler", "Landroid/os/Handler;", AtomString.ATOM_EXT_initial, "", "isInCancelState", "isRecording", "ivMicrophone", "Landroid/widget/ImageView;", "ivStopWave", "llDynamicText", "Landroid/widget/LinearLayout;", "pagAudioWave", "Lorg/libpag/PAGView;", "pagRecordTip", "recordButton", "Landroidx/cardview/widget/CardView;", "recordFile", "recordListener", "Lcom/tmall/common/community/PostAudioBoard$RecordListener;", "recordTipRunnable", "remainingSeconds", "stopView", "Landroid/view/View;", "tvDynamicText", "Landroid/widget/TextView;", "tvGestureTip", "tvRecordTime", "voiceRecorder", "Lcom/tmall/common/community/VoiceRecorder;", "getVoiceRecorder", "()Lcom/tmall/common/community/VoiceRecorder;", "voiceRecorder$delegate", "Lkotlin/Lazy;", "cancelRecordTipTimer", "", "checkFileDuration", "filePath", AKConst.API_HIDE, WeexContainerFragment.KEY_INIT_DATA, "initView", "isShowing", "isTouchInsideView", "view", "event", "Landroid/view/MotionEvent;", "onDetachedFromWindow", "registerListener", "resetState", "setRecordListener", "listener", "show", "showCancelRecordingState", "showInitialState", "showRecordTipAnimation", "showRecordingState", "startCountdown", "startRecordTipTimer", "startRecording", "startRecordingInternal", "stopCountdown", "stopRecordingAt60s", "stopRecordingWithin60s", "updateCountdownDisplay", "Companion", "RecordListener", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPostAudioBoard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostAudioBoard.kt\ncom/tmall/common/community/PostAudioBoard\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,444:1\n252#2:445\n1#3:446\n*S KotlinDebug\n*F\n+ 1 PostAudioBoard.kt\ncom/tmall/common/community/PostAudioBoard\n*L\n109#1:445\n*E\n"})
public final class PostAudioBoard extends ConstraintLayout {

    @NotNull
    public List<String> audioGuideText;

    @Nullable
    public Runnable countdownRunnable;

    @NotNull
    public final Handler handler;
    public boolean initial;
    public boolean isInCancelState;
    public boolean isRecording;

    @NotNull
    public ImageView ivMicrophone;

    @NotNull
    public ImageView ivStopWave;

    @NotNull
    public LinearLayout llDynamicText;

    @NotNull
    public PAGView pagAudioWave;

    @NotNull
    public PAGView pagRecordTip;

    @NotNull
    public CardView recordButton;

    @Nullable
    public String recordFile;

    @Nullable
    public RecordListener recordListener;

    @Nullable
    public Runnable recordTipRunnable;
    public int remainingSeconds;

    @NotNull
    public View stopView;

    @NotNull
    public TextView tvDynamicText;

    @NotNull
    public TextView tvGestureTip;

    @NotNull
    public TextView tvRecordTime;

    /* JADX INFO: renamed from: voiceRecorder$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy voiceRecorder;

    /* JADX INFO: compiled from: PostAudioBoard.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/common/community/PostAudioBoard$RecordListener;", "", "onRecordFailed", "", "onRecordSuccess", FileSchemeHandler.SCHEME, "", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface RecordListener {
        void onRecordFailed();

        void onRecordSuccess(@NotNull String file);
    }

    /* JADX INFO: compiled from: PostAudioBoard.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PermissionState.values().length];
            try {
                iArr[PermissionState.ALLOWED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PermissionState.UNKNOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PermissionState.DENY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PostAudioBoard(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PostAudioBoard(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PostAudioBoard(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.initial = true;
        this.audioGuideText = new ArrayList();
        this.handler = new Handler(Looper.getMainLooper());
        this.remainingSeconds = 60;
        this.voiceRecorder = LazyKt__LazyJVMKt.lazy(new Function0<VoiceRecorder>() { // from class: com.tmall.common.community.PostAudioBoard$voiceRecorder$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final VoiceRecorder invoke() {
                return new VoiceRecorder();
            }
        });
        View viewInflate = View.inflate(context, R$layout.view_post_audio_board, this);
        View viewFindViewById = viewInflate.findViewById(R$id.ll_dynamic_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.llDynamicText = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_dynamic_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvDynamicText = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.tv_record_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvRecordTime = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.tv_gesture_tip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvGestureTip = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.pag_audio_wave);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.pagAudioWave = (PAGView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R$id.pag_record_tip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.pagRecordTip = (PAGView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R$id.cv_record);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.recordButton = (CardView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R$id.view_stop);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.stopView = viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R$id.iv_microphone);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.ivMicrophone = (ImageView) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R$id.iv_stop_wave);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.ivStopWave = (ImageView) viewFindViewById10;
        initData();
        initView();
        registerListener();
    }

    public /* synthetic */ PostAudioBoard(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VoiceRecorder getVoiceRecorder() {
        return (VoiceRecorder) this.voiceRecorder.getValue();
    }

    public final void setRecordListener(@NotNull RecordListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.recordListener = listener;
    }

    public final void show() {
        ViewExtensionsKt.visible(this);
        showInitialState();
    }

    public final void hide() {
        ViewExtensionsKt.gone(this);
        resetState();
        showInitialState();
    }

    private final void initData() {
        try {
            String stringConfig = ConfigUtils.readStringConfig("config_audio_guide_text", "");
            this.audioGuideText.clear();
            List<String> list = this.audioGuideText;
            List array = JSON.parseArray(stringConfig, String.class);
            Intrinsics.checkNotNullExpressionValue(array, "parseArray(...)");
            list.addAll(array);
        } catch (Exception unused) {
        }
    }

    private final void initView() {
        this.pagRecordTip.setPath("assets://pag/post_press_to_record.pag");
        this.pagRecordTip.setRepeatCount(-1);
        this.pagAudioWave.setPath("assets://pag/post_audio_wave.pag");
        this.pagAudioWave.setRepeatCount(-1);
        if (Build.VERSION.SDK_INT >= 28) {
            int color = Resource.INSTANCE.getColor(R$color.translate_black_70);
            this.recordButton.setOutlineSpotShadowColor(color);
            this.recordButton.setOutlineAmbientShadowColor(color);
        }
    }

    public final void showInitialState() {
        ViewExtensionsKt.visible(this.llDynamicText);
        ViewExtensionsKt.visible(this.ivMicrophone);
        ViewExtensionsKt.gone(this.tvRecordTime);
        ViewExtensionsKt.gone(this.tvGestureTip);
        ViewExtensionsKt.gone(this.stopView);
        ViewExtensionsKt.gone(this.pagAudioWave);
        ViewExtensionsKt.gone(this.ivStopWave);
        ViewExtensionsKt.visible(this.pagRecordTip);
        this.pagRecordTip.stop();
        if (this.initial) {
            this.tvDynamicText.setText((CharSequence) CollectionsKt___CollectionsKt.random(this.audioGuideText, Random.INSTANCE));
            startRecordTipTimer();
        }
        this.initial = false;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void registerListener() {
        this.recordButton.setOnTouchListener(new View.OnTouchListener() { // from class: com.tmall.common.community.PostAudioBoard$$ExternalSyntheticLambda2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return PostAudioBoard.registerListener$lambda$1(this.f$0, view, motionEvent);
            }
        });
    }

    public static final boolean registerListener$lambda$1(PostAudioBoard this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int action = motionEvent.getAction();
        if (action == 0) {
            this$0.startRecording();
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                if (!this$0.isRecording) {
                    return true;
                }
                Intrinsics.checkNotNull(view);
                Intrinsics.checkNotNull(motionEvent);
                boolean zIsTouchInsideView = this$0.isTouchInsideView(view, motionEvent);
                if (!zIsTouchInsideView && !this$0.isInCancelState) {
                    this$0.isInCancelState = true;
                    this$0.showCancelRecordingState();
                    return true;
                }
                if (!zIsTouchInsideView || !this$0.isInCancelState) {
                    return true;
                }
                this$0.isInCancelState = false;
                this$0.showRecordingState();
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        this$0.stopRecordingWithin60s();
        return true;
    }

    public final void startRecording() {
        Context context = getContext();
        final FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity == null) {
            Activity top2 = ActivityStack.INSTANCE.getTop();
            fragmentActivity = top2 instanceof FragmentActivity ? (FragmentActivity) top2 : null;
        }
        if (fragmentActivity != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[RTPermissions.getPermissionState(fragmentActivity, PermissionManager.INSTANCE.getRecordAudioPermissions()).ordinal()];
            if (i == 1) {
                startRecordingInternal();
                return;
            }
            if (i == 2) {
                RTPermissions.requestRecordAudio(new Function1<Boolean, Unit>() { // from class: com.tmall.common.community.PostAudioBoard.startRecording.1
                    public final void invoke(boolean z) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        invoke(bool.booleanValue());
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            if (i != 3) {
                return;
            }
            NormalConfirmDialog normalConfirmDialogNewInstance$default = NormalConfirmDialog.Companion.newInstance$default(NormalConfirmDialog.INSTANCE, Resource.getString(com.tmall.campus.permission.R$string.audio_guide_title), Resource.getString(com.tmall.campus.permission.R$string.permission_record_audio_content), null, null, 12, null);
            normalConfirmDialogNewInstance$default.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.common.community.PostAudioBoard$startRecording$2$1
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
                        JumpPathUtils.openSettings(fragmentActivity);
                    }
                }
            });
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            normalConfirmDialogNewInstance$default.show(supportFragmentManager, (String) null);
            return;
        }
        if (!getVoiceRecorder().checkMicrophonePermission()) {
            RTPermissions.requestRecordAudio(new Function1<Boolean, Unit>() { // from class: com.tmall.common.community.PostAudioBoard.startRecording.3
                public final void invoke(boolean z) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }
            });
        } else {
            startRecordingInternal();
        }
    }

    public final void startRecordingInternal() {
        if (this.isRecording) {
            return;
        }
        this.isRecording = true;
        this.isInCancelState = false;
        cancelRecordTipTimer();
        VibratorUtil.performVibration$default(VibratorUtil.INSTANCE, 0L, 1, null);
        getVoiceRecorder().setRecordingListener(new VoiceRecorder.RecordingListener() { // from class: com.tmall.common.community.PostAudioBoard.startRecordingInternal.1
            @Override // com.tmall.common.community.VoiceRecorder.RecordingListener
            public void onPermissionDenied() {
            }

            @Override // com.tmall.common.community.VoiceRecorder.RecordingListener
            public void onRecordingStart(@NotNull String filePath) {
                Intrinsics.checkNotNullParameter(filePath, "filePath");
            }

            @Override // com.tmall.common.community.VoiceRecorder.RecordingListener
            public void onRecordingError(@NotNull String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                RecordListener recordListener = PostAudioBoard.this.recordListener;
                if (recordListener != null) {
                    recordListener.onRecordFailed();
                }
                PostAudioBoard.this.getVoiceRecorder().cancelRecording();
            }

            @Override // com.tmall.common.community.VoiceRecorder.RecordingListener
            public void onRecordingStop(@Nullable String filePath, boolean success, boolean isAutoStop) {
                if (isAutoStop && success) {
                    PostAudioBoard.this.stopRecordingAt60s(filePath);
                }
            }
        });
        startCountdown();
        getVoiceRecorder().startRecording(60000L);
        showRecordingState();
    }

    public final boolean isShowing() {
        return getVisibility() == 0;
    }

    public final void stopRecordingAt60s(String filePath) {
        if (this.isRecording) {
            this.recordFile = filePath;
            if (filePath != null) {
                checkFileDuration(filePath);
            } else {
                RecordListener recordListener = this.recordListener;
                if (recordListener != null) {
                    recordListener.onRecordFailed();
                }
            }
            resetState();
        }
    }

    public final void stopRecordingWithin60s() {
        if (this.isRecording) {
            if (this.isInCancelState) {
                getVoiceRecorder().cancelRecording();
                this.recordFile = null;
            } else {
                String strStopRecording = getVoiceRecorder().stopRecording();
                this.recordFile = strStopRecording;
                if (strStopRecording != null) {
                    checkFileDuration(strStopRecording);
                } else {
                    RecordListener recordListener = this.recordListener;
                    if (recordListener != null) {
                        recordListener.onRecordFailed();
                    }
                }
            }
            resetState();
        }
    }

    public final void resetState() {
        this.isRecording = false;
        this.isInCancelState = false;
        stopCountdown();
        cancelRecordTipTimer();
        showInitialState();
    }

    public final void checkFileDuration(String filePath) {
        int audioDuration = MediaPlayer.INSTANCE.getAudioDuration(filePath);
        Log.d("PostAudioBoard", "checkFileDuration: duration: " + audioDuration);
        if (audioDuration <= 2) {
            ToastUtils.showToast$default(Resource.getString(R$string.recording_too_short), 0, 2, null);
            FileUtils.INSTANCE.deleteFile(filePath);
            this.recordFile = null;
        } else {
            RecordListener recordListener = this.recordListener;
            if (recordListener != null) {
                recordListener.onRecordSuccess(filePath);
            }
        }
    }

    public final void showRecordingState() {
        ViewExtensionsKt.gone(this.llDynamicText);
        ViewExtensionsKt.gone(this.ivMicrophone);
        ViewExtensionsKt.gone(this.ivStopWave);
        this.pagRecordTip.stop();
        ViewExtensionsKt.gone(this.pagRecordTip);
        ViewExtensionsKt.visible(this.tvRecordTime);
        ViewExtensionsKt.visible(this.tvGestureTip);
        ViewExtensionsKt.visible(this.stopView);
        ViewExtensionsKt.visible(this.pagAudioWave);
        PAGViewExtensionsKt.safePlay(this.pagAudioWave);
        this.tvGestureTip.setTextColor(Resource.INSTANCE.getColor(R$color.color_999999));
        this.tvGestureTip.setText(Resource.getString(com.tmall.campus.p1499ui.R$string.release_to_save));
    }

    public final void showCancelRecordingState() {
        VibratorUtil.performVibration$default(VibratorUtil.INSTANCE, 0L, 1, null);
        ViewExtensionsKt.gone(this.llDynamicText);
        ViewExtensionsKt.gone(this.ivMicrophone);
        ViewExtensionsKt.gone(this.tvRecordTime);
        this.pagAudioWave.stop();
        ViewExtensionsKt.gone(this.pagAudioWave);
        ViewExtensionsKt.visible(this.tvGestureTip);
        ViewExtensionsKt.visible(this.stopView);
        ViewExtensionsKt.visible(this.tvRecordTime);
        ViewExtensionsKt.visible(this.ivStopWave);
        this.tvGestureTip.setTextColor(Resource.INSTANCE.getColor(R$color.color_FF485E));
        this.tvGestureTip.setText(Resource.getString(com.tmall.campus.p1499ui.R$string.release_to_cancel));
    }

    private final boolean isTouchInsideView(View view, MotionEvent event) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        float rawX = event.getRawX();
        float rawY = event.getRawY();
        return rawX >= ((float) i) && rawX <= ((float) (i + view.getWidth())) && rawY >= ((float) i2) && rawY <= ((float) (i2 + view.getHeight()));
    }

    public final void startRecordTipTimer() {
        cancelRecordTipTimer();
        Runnable runnable = new Runnable() { // from class: com.tmall.common.community.PostAudioBoard$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                PostAudioBoard.startRecordTipTimer$lambda$5(this.f$0);
            }
        };
        this.recordTipRunnable = runnable;
        this.handler.postDelayed(runnable, C3774b.f5560a);
    }

    public static final void startRecordTipTimer$lambda$5(PostAudioBoard this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isRecording) {
            return;
        }
        this$0.showRecordTipAnimation();
    }

    public final void cancelRecordTipTimer() {
        Runnable runnable = this.recordTipRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
            this.recordTipRunnable = null;
        }
    }

    public final void showRecordTipAnimation() {
        PAGViewExtensionsKt.safePlay(this.pagRecordTip);
    }

    public final void startCountdown() {
        this.remainingSeconds = 60;
        updateCountdownDisplay();
        Runnable runnable = new Runnable() { // from class: com.tmall.common.community.PostAudioBoard.startCountdown.1
            @Override // java.lang.Runnable
            public void run() {
                PostAudioBoard postAudioBoard = PostAudioBoard.this;
                postAudioBoard.remainingSeconds--;
                PostAudioBoard.this.updateCountdownDisplay();
                if (PostAudioBoard.this.remainingSeconds <= 0) {
                    PostAudioBoard.this.showInitialState();
                    PostAudioBoard.this.stopCountdown();
                } else {
                    PostAudioBoard.this.handler.postDelayed(this, 1000L);
                }
            }
        };
        this.countdownRunnable = runnable;
        this.handler.postDelayed(runnable, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopCountdown() {
        Runnable runnable = this.countdownRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
            this.countdownRunnable = null;
        }
    }

    @SuppressLint({"SetTextI18n"})
    public final void updateCountdownDisplay() {
        TextView textView = this.tvRecordTime;
        StringBuilder sb = new StringBuilder();
        sb.append(this.remainingSeconds);
        sb.append('s');
        textView.setText(sb.toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.handler.removeCallbacksAndMessages(null);
    }
}
