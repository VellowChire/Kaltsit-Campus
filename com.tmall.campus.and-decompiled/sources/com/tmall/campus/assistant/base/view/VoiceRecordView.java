package com.tmall.campus.assistant.base.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.asr.CampusASR;
import com.tmall.campus.asr.nui.ASRResultCallback;
import com.tmall.campus.asr.nui.CampusASRResult;
import com.tmall.campus.asr.record.VoiceRecorder;
import com.tmall.campus.assistant.R$id;
import com.tmall.campus.assistant.R$layout;
import com.tmall.campus.assistant.base.view.VoiceRecordView;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.FixedPAGView;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.permission.PermissionManager;
import com.tmall.campus.permission.PermissionState;
import com.tmall.campus.permission.R$string;
import com.tmall.campus.permission.RTPermissions;
import com.tmall.campus.route.JumpPathUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VoiceRecordView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u00102\u001a\u00020\u001c2\u0006\u00103\u001a\u000201H\u0002J\u0012\u00104\u001a\u00020\u00152\b\u00105\u001a\u0004\u0018\u000106H\u0016J\u0010\u00107\u001a\u00020\u00152\u0006\u00108\u001a\u000206H\u0002J\b\u00109\u001a\u00020\u001cH\u0002J\u0006\u0010:\u001a\u00020\u001cJ\b\u0010;\u001a\u00020\u001cH\u0002J\u0006\u0010\u0017\u001a\u00020\u0015J\b\u0010<\u001a\u00020\u001cH\u0014J\u0010\u0010=\u001a\u00020\u001c2\u0006\u0010>\u001a\u00020?H\u0002J\b\u0010@\u001a\u00020\u001cH\u0002J\b\u0010A\u001a\u00020\u001cH\u0002J\b\u0010B\u001a\u00020\u001cH\u0002J\b\u0010C\u001a\u00020\u001cH\u0002J\b\u0010D\u001a\u00020\u001cH\u0002J\b\u0010E\u001a\u00020\u001cH\u0002J\b\u0010F\u001a\u00020\u001cH\u0002J\b\u0010G\u001a\u00020\u0015H\u0002J\b\u0010H\u001a\u00020\u001cH\u0002J\u0006\u0010I\u001a\u00020\u0015J\u0006\u0010J\u001a\u00020\u001cJ\b\u0010K\u001a\u00020\u001cH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R(\u0010!\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001c\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u000e\u0010(\u001a\u00020)X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082D¢\u0006\u0002\n\u0000¨\u0006L"}, m86443d2 = {"Lcom/tmall/campus/assistant/base/view/VoiceRecordView;", "Landroid/widget/FrameLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "campusASR", "Lcom/tmall/campus/asr/CampusASR;", "cancelThreshold", "", "contentView", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "setContentView", "(Landroid/view/View;)V", "currentY", "hasAudioInput", "", "isCancelMode", "isRecording", "lastVolumeCheckTime", "", "onRecordCancelListener", "Lkotlin/Function0;", "", "getOnRecordCancelListener", "()Lkotlin/jvm/functions/Function0;", "setOnRecordCancelListener", "(Lkotlin/jvm/functions/Function0;)V", "onRecordSendListener", "Lkotlin/Function1;", "Lcom/tmall/campus/asr/nui/CampusASRResult;", "getOnRecordSendListener", "()Lkotlin/jvm/functions/Function1;", "setOnRecordSendListener", "(Lkotlin/jvm/functions/Function1;)V", "pagWave", "Lcom/tmall/campus/ui/widget/FixedPAGView;", "silenceTimeout", "startY", "tvRecordHint", "Landroid/widget/TextView;", "voiceRecorder", "Lcom/tmall/campus/asr/record/VoiceRecorder;", "volumeThreshold", "", "checkAudioInputByVolume", "volume", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "handleTouchEvent", "event", "handleTouchUp", "hideRecordView", "initView", "onDetachedFromWindow", "onVoiceRecordAutoStop", "filePath", "", "onVoiceRecordCancel", "onVoiceRecordStop", "requestRecordAudioPermission", "setupTouchListener", "setupVolumeListener", "setupWaveAnimation", "showPermissionGuideDialog", "showSendingState", "showSilentState", "startRecord", "startRecording", "updateHintText", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nVoiceRecordView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoiceRecordView.kt\ncom/tmall/campus/assistant/base/view/VoiceRecordView\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,413:1\n441#2:414\n441#2:415\n441#2:416\n*S KotlinDebug\n*F\n+ 1 VoiceRecordView.kt\ncom/tmall/campus/assistant/base/view/VoiceRecordView\n*L\n219#1:414\n222#1:415\n231#1:416\n*E\n"})
public final class VoiceRecordView extends FrameLayout {

    @NotNull
    public CampusASR campusASR;
    public final float cancelThreshold;
    public View contentView;
    public float currentY;
    public boolean hasAudioInput;
    public boolean isCancelMode;
    public boolean isRecording;
    public long lastVolumeCheckTime;

    @Nullable
    public Function0<Unit> onRecordCancelListener;

    @Nullable
    public Function1<? super CampusASRResult, Unit> onRecordSendListener;
    public FixedPAGView pagWave;
    public final int silenceTimeout;
    public float startY;
    public TextView tvRecordHint;

    @NotNull
    public VoiceRecorder voiceRecorder;
    public final double volumeThreshold;

    /* JADX INFO: compiled from: VoiceRecordView.kt */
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
                iArr[PermissionState.DENY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PermissionState.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VoiceRecordView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VoiceRecordView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ VoiceRecordView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VoiceRecordView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cancelThreshold = 100.0f;
        this.volumeThreshold = 500.0d;
        this.silenceTimeout = 500;
        initView();
        setupTouchListener();
        this.campusASR = new CampusASR();
        this.voiceRecorder = new VoiceRecorder();
        setupVolumeListener();
    }

    @NotNull
    public final View getContentView() {
        View view = this.contentView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentView");
        return null;
    }

    public final void setContentView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.contentView = view;
    }

    @Nullable
    public final Function1<CampusASRResult, Unit> getOnRecordSendListener() {
        return this.onRecordSendListener;
    }

    public final void setOnRecordSendListener(@Nullable Function1<? super CampusASRResult, Unit> function1) {
        this.onRecordSendListener = function1;
    }

    @Nullable
    public final Function0<Unit> getOnRecordCancelListener() {
        return this.onRecordCancelListener;
    }

    public final void setOnRecordCancelListener(@Nullable Function0<Unit> function0) {
        this.onRecordCancelListener = function0;
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(R$layout.view_chat_send_panel_voice, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.ll_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setContentView(viewFindViewById);
        View viewFindViewById2 = findViewById(R$id.tv_record_hint);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvRecordHint = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.pag_wave);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.pagWave = (FixedPAGView) viewFindViewById3;
        setVisibility(8);
        setupWaveAnimation();
    }

    public final void setupWaveAnimation() {
        FixedPAGView fixedPAGView = this.pagWave;
        FixedPAGView fixedPAGView2 = null;
        if (fixedPAGView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagWave");
            fixedPAGView = null;
        }
        fixedPAGView.setPath("assets://pag/voice_record.pag");
        FixedPAGView fixedPAGView3 = this.pagWave;
        if (fixedPAGView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagWave");
        } else {
            fixedPAGView2 = fixedPAGView3;
        }
        fixedPAGView2.setRepeatCount(-1);
    }

    public final void setupVolumeListener() {
        this.voiceRecorder.setRecordingListener(new VoiceRecorder.RecordingListener() { // from class: com.tmall.campus.assistant.base.view.VoiceRecordView.setupVolumeListener.1
            @Override // com.tmall.campus.asr.record.VoiceRecorder.RecordingListener
            public void onPermissionDenied() {
            }

            @Override // com.tmall.campus.asr.record.VoiceRecorder.RecordingListener
            public void onRecordingError(@NotNull String error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // com.tmall.campus.asr.record.VoiceRecorder.RecordingListener
            public void onRecordingStart(@NotNull String filePath) {
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                VoiceRecordView.this.hasAudioInput = false;
                VoiceRecordView.this.lastVolumeCheckTime = System.currentTimeMillis();
                VoiceRecordView.this.showSilentState();
            }

            @Override // com.tmall.campus.asr.record.VoiceRecorder.RecordingListener
            public void onRecordingStop(@Nullable String filePath, boolean success, boolean isAutoStop) {
                if (!isAutoStop || filePath == null) {
                    return;
                }
                VoiceRecordView.this.onVoiceRecordAutoStop(filePath);
            }

            @Override // com.tmall.campus.asr.record.VoiceRecorder.RecordingListener
            public void onVolumeChanged(double volume) {
                VoiceRecordView.this.checkAudioInputByVolume(volume);
            }
        });
    }

    public final void setupTouchListener() {
        setOnTouchListener(new View.OnTouchListener() { // from class: com.tmall.campus.assistant.base.view.VoiceRecordView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return VoiceRecordView.setupTouchListener$lambda$0(this.f$0, view, motionEvent);
            }
        });
    }

    public static final boolean setupTouchListener$lambda$0(VoiceRecordView this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(motionEvent);
        return this$0.handleTouchEvent(motionEvent);
    }

    public final boolean handleTouchEvent(MotionEvent event) {
        int action = event.getAction();
        if (action == 0) {
            this.startY = event.getY();
            this.currentY = event.getY();
            this.isCancelMode = false;
            updateHintText();
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                if (this.startY == 0.0f) {
                    this.startY = event.getY();
                }
                float y = event.getY();
                this.currentY = y;
                if (this.startY - y > this.cancelThreshold) {
                    if (!this.isCancelMode) {
                        this.isCancelMode = true;
                        updateHintText();
                    }
                } else if (this.isCancelMode) {
                    this.isCancelMode = false;
                    updateHintText();
                }
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        handleTouchUp();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent ev) {
        if (ev != null && this.isRecording) {
            return handleTouchEvent(ev);
        }
        return super.dispatchTouchEvent(ev);
    }

    public final void handleTouchUp() {
        if (this.isCancelMode) {
            onVoiceRecordCancel();
        } else {
            onVoiceRecordStop();
        }
        this.isCancelMode = false;
    }

    public final void updateHintText() {
        TextView textView = null;
        if (this.isCancelMode) {
            TextView textView2 = this.tvRecordHint;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRecordHint");
                textView2 = null;
            }
            textView2.setText("松开取消");
            TextView textView3 = this.tvRecordHint;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRecordHint");
            } else {
                textView = textView3;
            }
            textView.setTextColor(Color.parseColor("#ffFF2842"));
            return;
        }
        TextView textView4 = this.tvRecordHint;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRecordHint");
            textView4 = null;
        }
        textView4.setText("松开发送，上滑取消");
        TextView textView5 = this.tvRecordHint;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRecordHint");
        } else {
            textView = textView5;
        }
        textView.setTextColor(Color.parseColor("#ff999999"));
    }

    public final boolean showSendingState() {
        return post(new Runnable() { // from class: com.tmall.campus.assistant.base.view.VoiceRecordView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                VoiceRecordView.showSendingState$lambda$2(this.f$0);
            }
        });
    }

    public static final void showSendingState$lambda$2(VoiceRecordView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        TextView textView = this$0.tvRecordHint;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRecordHint");
            textView = null;
        }
        textView.setText("正在发送中，请稍候...");
        TextView textView3 = this$0.tvRecordHint;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRecordHint");
        } else {
            textView2 = textView3;
        }
        textView2.setTextColor(Color.parseColor("#ff999999"));
        this$0.showSilentState();
    }

    public final boolean startRecord() {
        if (this.isRecording) {
            return true;
        }
        this.isRecording = true;
        setVisibility(0);
        this.hasAudioInput = false;
        updateHintText();
        showSilentState();
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return false;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[RTPermissions.getPermissionState(activity, PermissionManager.INSTANCE.getRecordAudioPermissions()).ordinal()];
        if (i == 1) {
            startRecording();
            return true;
        }
        if (i == 2) {
            showPermissionGuideDialog();
        } else if (i == 3) {
            requestRecordAudioPermission();
        }
        return false;
    }

    public final void requestRecordAudioPermission() {
        RTPermissions.requestRecordAudio(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.assistant.base.view.VoiceRecordView.requestRecordAudioPermission.1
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
                    VoiceRecordView.this.startRecording();
                }
            }
        });
    }

    public final void showPermissionGuideDialog() {
        Context context = getContext();
        final AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity == null) {
            return;
        }
        NormalConfirmDialog normalConfirmDialogNewInstance = NormalConfirmDialog.INSTANCE.newInstance(Resource.getString(R$string.permission_record_audio_title), Resource.getString(R$string.permission_record_audio_content), Resource.getString(com.tmall.campus.p1499ui.R$string.dialog_confirm), Resource.getString(com.tmall.campus.p1499ui.R$string.dialog_cancel));
        normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.assistant.base.view.VoiceRecordView.showPermissionGuideDialog.1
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
                    JumpPathUtils.openSettings(appCompatActivity);
                }
            }
        });
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        normalConfirmDialogNewInstance.show(supportFragmentManager, (String) null);
    }

    public final void hideRecordView() {
        if (this.isRecording) {
            this.isRecording = false;
            setVisibility(8);
            FixedPAGView fixedPAGView = this.pagWave;
            if (fixedPAGView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagWave");
                fixedPAGView = null;
            }
            fixedPAGView.stop();
        }
    }

    /* JADX INFO: renamed from: isRecording, reason: from getter */
    public final boolean getIsRecording() {
        return this.isRecording;
    }

    public final void startRecording() {
        this.campusASR.startRecord();
        this.voiceRecorder.startRecording();
    }

    public final void showSilentState() {
        try {
            FixedPAGView fixedPAGView = this.pagWave;
            FixedPAGView fixedPAGView2 = null;
            if (fixedPAGView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagWave");
                fixedPAGView = null;
            }
            fixedPAGView.setProgress(0.0d);
            FixedPAGView fixedPAGView3 = this.pagWave;
            if (fixedPAGView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagWave");
            } else {
                fixedPAGView2 = fixedPAGView3;
            }
            fixedPAGView2.stop();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void checkAudioInputByVolume(double volume) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (volume > this.volumeThreshold) {
            this.lastVolumeCheckTime = jCurrentTimeMillis;
            if (this.hasAudioInput) {
                return;
            }
            this.hasAudioInput = true;
            FixedPAGView fixedPAGView = this.pagWave;
            FixedPAGView fixedPAGView2 = null;
            if (fixedPAGView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagWave");
                fixedPAGView = null;
            }
            if (fixedPAGView.isPlaying()) {
                return;
            }
            FixedPAGView fixedPAGView3 = this.pagWave;
            if (fixedPAGView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagWave");
            } else {
                fixedPAGView2 = fixedPAGView3;
            }
            fixedPAGView2.play();
            return;
        }
        if (!this.hasAudioInput || jCurrentTimeMillis - this.lastVolumeCheckTime <= this.silenceTimeout) {
            return;
        }
        this.hasAudioInput = false;
        showSilentState();
    }

    public final void onVoiceRecordStop() {
        if (this.isRecording) {
            showSendingState();
            this.voiceRecorder.stopRecording();
            this.campusASR.stopRecordNTransfer(new C213611());
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.base.view.VoiceRecordView$onVoiceRecordStop$1 */
    /* JADX INFO: compiled from: VoiceRecordView.kt */
    @Metadata(m86442d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m86443d2 = {"com/tmall/campus/assistant/base/view/VoiceRecordView$onVoiceRecordStop$1", "Lcom/tmall/campus/asr/nui/ASRResultCallback;", "onResult", "", "result", "Lcom/tmall/campus/asr/nui/CampusASRResult;", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class C213611 implements ASRResultCallback {
        public C213611() {
        }

        @Override // com.tmall.campus.asr.nui.ASRResultCallback
        public void onResult(@NotNull final CampusASRResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            final VoiceRecordView voiceRecordView = VoiceRecordView.this;
            voiceRecordView.post(new Runnable() { // from class: com.tmall.campus.assistant.base.view.VoiceRecordView$onVoiceRecordStop$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    VoiceRecordView.C213611.onResult$lambda$0(voiceRecordView, result);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onResult$lambda$0(VoiceRecordView this$0, CampusASRResult result) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(result, "$result");
            this$0.hideRecordView();
            Function1<CampusASRResult, Unit> onRecordSendListener = this$0.getOnRecordSendListener();
            if (onRecordSendListener != null) {
                onRecordSendListener.invoke(result);
            }
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.base.view.VoiceRecordView$onVoiceRecordAutoStop$1 */
    /* JADX INFO: compiled from: VoiceRecordView.kt */
    @Metadata(m86442d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m86443d2 = {"com/tmall/campus/assistant/base/view/VoiceRecordView$onVoiceRecordAutoStop$1", "Lcom/tmall/campus/asr/nui/ASRResultCallback;", "onResult", "", "result", "Lcom/tmall/campus/asr/nui/CampusASRResult;", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class C213591 implements ASRResultCallback {
        public C213591() {
        }

        @Override // com.tmall.campus.asr.nui.ASRResultCallback
        public void onResult(@NotNull final CampusASRResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            final VoiceRecordView voiceRecordView = VoiceRecordView.this;
            voiceRecordView.post(new Runnable() { // from class: com.tmall.campus.assistant.base.view.VoiceRecordView$onVoiceRecordAutoStop$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    VoiceRecordView.C213591.onResult$lambda$0(voiceRecordView, result);
                }
            });
        }

        public static final void onResult$lambda$0(VoiceRecordView this$0, CampusASRResult result) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(result, "$result");
            this$0.hideRecordView();
            Function1<CampusASRResult, Unit> onRecordSendListener = this$0.getOnRecordSendListener();
            if (onRecordSendListener != null) {
                onRecordSendListener.invoke(result);
            }
        }
    }

    public final void onVoiceRecordAutoStop(String filePath) {
        showSendingState();
        this.campusASR.startFileTransfer(filePath, new C213591());
    }

    public final void onVoiceRecordCancel() {
        hideRecordView();
        Function0<Unit> function0 = this.onRecordCancelListener;
        if (function0 != null) {
            function0.invoke();
        }
        this.campusASR.cancelRecord();
        this.voiceRecorder.cancelRecording();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.campusASR.release();
    }
}
