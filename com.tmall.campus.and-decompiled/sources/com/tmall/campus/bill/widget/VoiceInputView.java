package com.tmall.campus.bill.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.asr.CampusASR;
import com.tmall.campus.asr.nui.ASRResultCallback;
import com.tmall.campus.asr.nui.CampusASRResult;
import com.tmall.campus.asr.record.VoiceRecorder;
import com.tmall.campus.bill.R$id;
import com.tmall.campus.bill.R$layout;
import com.tmall.campus.bill.R$string;
import com.tmall.campus.bill.widget.VoiceInputView;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.widget.FixedPAGView;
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

/* JADX INFO: compiled from: VoiceInputView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 ?2\u00020\u0001:\u0001?B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010/\u001a\u00020\u0015J\u0010\u00100\u001a\u00020\u00152\u0006\u00101\u001a\u00020.H\u0002J\u000e\u00102\u001a\u00020\f2\u0006\u00103\u001a\u000204J\u0006\u00105\u001a\u00020\u0015J\b\u00106\u001a\u00020\u0015H\u0014J\u0016\u00107\u001a\u00020\u00152\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002J\b\u00109\u001a\u00020\u0015H\u0002J\b\u0010:\u001a\u00020\u0015H\u0002J\u0006\u0010;\u001a\u00020\u0015J\b\u0010<\u001a\u00020\u0015H\u0002J\u0006\u0010=\u001a\u00020\u0015J\u0006\u0010>\u001a\u00020\u0015R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0010X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082D¢\u0006\u0002\n\u0000¨\u0006@"}, m86443d2 = {"Lcom/tmall/campus/bill/widget/VoiceInputView;", "Landroid/widget/FrameLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "campusASR", "Lcom/tmall/campus/asr/CampusASR;", "hasAudioInput", "", "isCancelled", "isRecording", "lastVolumeCheckTime", "", "layoutCard", "Landroid/view/View;", "onDismiss", "Lkotlin/Function0;", "", "getOnDismiss", "()Lkotlin/jvm/functions/Function0;", "setOnDismiss", "(Lkotlin/jvm/functions/Function0;)V", "onRecordResult", "Lkotlin/Function1;", "Lcom/tmall/campus/asr/nui/CampusASRResult;", "getOnRecordResult", "()Lkotlin/jvm/functions/Function1;", "setOnRecordResult", "(Lkotlin/jvm/functions/Function1;)V", "pagVoiceMic", "Lcom/tmall/campus/ui/widget/FixedPAGView;", "pagWave", "silenceTimeout", "touchStartY", "", "tvStatus", "Landroid/widget/TextView;", "tvTitle", "viewDim", "voiceRecorder", "Lcom/tmall/campus/asr/record/VoiceRecorder;", "volumeThreshold", "", "cancelRecording", "checkAudioInputByVolume", "volume", "handleTouchEvent", "event", "Landroid/view/MotionEvent;", AKConst.API_HIDE, "onDetachedFromWindow", "playHideAnimation", "onEnd", "playShowAnimation", "releaseASR", "show", "showSilentWave", "startRecording", "stopRecording", "Companion", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nVoiceInputView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoiceInputView.kt\ncom/tmall/campus/bill/widget/VoiceInputView\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,257:1\n31#2:258\n94#2,14:259\n*S KotlinDebug\n*F\n+ 1 VoiceInputView.kt\ncom/tmall/campus/bill/widget/VoiceInputView\n*L\n242#1:258\n242#1:259,14\n*E\n"})
public final class VoiceInputView extends FrameLayout {

    @NotNull
    public final CampusASR campusASR;
    public boolean hasAudioInput;
    public boolean isCancelled;
    public boolean isRecording;
    public long lastVolumeCheckTime;

    @NotNull
    public final View layoutCard;

    @Nullable
    public Function0<Unit> onDismiss;

    @Nullable
    public Function1<? super CampusASRResult, Unit> onRecordResult;

    @NotNull
    public final FixedPAGView pagVoiceMic;

    @NotNull
    public final FixedPAGView pagWave;
    public final long silenceTimeout;
    public float touchStartY;

    @NotNull
    public final TextView tvStatus;

    @NotNull
    public final TextView tvTitle;

    @NotNull
    public final View viewDim;

    @NotNull
    public final VoiceRecorder voiceRecorder;
    public final double volumeThreshold;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VoiceInputView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VoiceInputView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ VoiceInputView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VoiceInputView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.campusASR = new CampusASR();
        VoiceRecorder voiceRecorder = new VoiceRecorder();
        this.voiceRecorder = voiceRecorder;
        this.volumeThreshold = 500.0d;
        this.silenceTimeout = 500L;
        LayoutInflater.from(context).inflate(R$layout.layout_voice_input, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.tv_voice_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.tv_voice_status);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvStatus = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.view_dim);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.viewDim = viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.layout_voice_card);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.layoutCard = viewFindViewById4;
        viewFindViewById4.setClipToOutline(true);
        View viewFindViewById5 = findViewById(R$id.pag_voice_mic);
        FixedPAGView fixedPAGView = (FixedPAGView) viewFindViewById5;
        fixedPAGView.setPath("assets://pag/ai_logo_small.pag");
        fixedPAGView.setRepeatCount(-1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "apply(...)");
        this.pagVoiceMic = fixedPAGView;
        View viewFindViewById6 = findViewById(R$id.pag_wave);
        FixedPAGView fixedPAGView2 = (FixedPAGView) viewFindViewById6;
        fixedPAGView2.setPath("assets://pag/bill_voice_wave.pag");
        fixedPAGView2.setRepeatCount(-1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "apply(...)");
        this.pagWave = fixedPAGView2;
        viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.bill.widget.VoiceInputView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VoiceInputView._init_$lambda$2(this.f$0, view);
            }
        });
        voiceRecorder.setRecordingListener(new VoiceRecorder.RecordingListener() { // from class: com.tmall.campus.bill.widget.VoiceInputView.4
            @Override // com.tmall.campus.asr.record.VoiceRecorder.RecordingListener
            public void onPermissionDenied() {
            }

            @Override // com.tmall.campus.asr.record.VoiceRecorder.RecordingListener
            public void onRecordingError(@NotNull String error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // com.tmall.campus.asr.record.VoiceRecorder.RecordingListener
            public void onRecordingStop(@Nullable String filePath, boolean success, boolean isAutoStop) {
            }

            @Override // com.tmall.campus.asr.record.VoiceRecorder.RecordingListener
            public void onRecordingStart(@NotNull String filePath) {
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                VoiceInputView.this.hasAudioInput = false;
                VoiceInputView.this.lastVolumeCheckTime = System.currentTimeMillis();
                VoiceInputView.this.showSilentWave();
            }

            @Override // com.tmall.campus.asr.record.VoiceRecorder.RecordingListener
            public void onVolumeChanged(double volume) {
                VoiceInputView.this.checkAudioInputByVolume(volume);
            }
        });
    }

    @Nullable
    public final Function1<CampusASRResult, Unit> getOnRecordResult() {
        return this.onRecordResult;
    }

    public final void setOnRecordResult(@Nullable Function1<? super CampusASRResult, Unit> function1) {
        this.onRecordResult = function1;
    }

    @Nullable
    public final Function0<Unit> getOnDismiss() {
        return this.onDismiss;
    }

    public final void setOnDismiss(@Nullable Function0<Unit> function0) {
        this.onDismiss = function0;
    }

    public static final void _init_$lambda$2(VoiceInputView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.hide();
    }

    public final void show() {
        setVisibility(0);
        PAGViewExtensionsKt.safePlay(this.pagVoiceMic);
        showSilentWave();
        playShowAnimation();
    }

    public final void hide() {
        releaseASR();
        playHideAnimation(new Function0<Unit>() { // from class: com.tmall.campus.bill.widget.VoiceInputView.hide.1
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
                VoiceInputView.this.setVisibility(8);
                Function0<Unit> onDismiss = VoiceInputView.this.getOnDismiss();
                if (onDismiss != null) {
                    onDismiss.invoke();
                }
            }
        });
    }

    public final void startRecording() {
        this.isRecording = true;
        this.isCancelled = false;
        this.tvTitle.setText(getContext().getString(R$string.bill_voice_listening));
        this.tvStatus.setText(getContext().getString(R$string.bill_voice_release_hint));
        this.tvStatus.setTextColor(-12750593);
        this.campusASR.startRecord();
        this.voiceRecorder.startRecording();
    }

    public final void stopRecording() {
        if (this.isRecording) {
            this.isRecording = false;
            if (this.isCancelled) {
                this.campusASR.cancelRecord();
                hide();
            } else {
                this.tvTitle.setText(getContext().getString(R$string.bill_voice_recognizing));
                this.tvStatus.setText("");
                this.campusASR.stopRecordNTransfer(new C215181());
            }
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.bill.widget.VoiceInputView$stopRecording$1 */
    /* JADX INFO: compiled from: VoiceInputView.kt */
    @Metadata(m86442d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m86443d2 = {"com/tmall/campus/bill/widget/VoiceInputView$stopRecording$1", "Lcom/tmall/campus/asr/nui/ASRResultCallback;", "onResult", "", "result", "Lcom/tmall/campus/asr/nui/CampusASRResult;", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class C215181 implements ASRResultCallback {
        public C215181() {
        }

        @Override // com.tmall.campus.asr.nui.ASRResultCallback
        public void onResult(@NotNull final CampusASRResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            final VoiceInputView voiceInputView = VoiceInputView.this;
            voiceInputView.post(new Runnable() { // from class: com.tmall.campus.bill.widget.VoiceInputView$stopRecording$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    VoiceInputView.C215181.onResult$lambda$0(voiceInputView, result);
                }
            });
        }

        public static final void onResult$lambda$0(VoiceInputView this$0, CampusASRResult result) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(result, "$result");
            this$0.hide();
            Function1<CampusASRResult, Unit> onRecordResult = this$0.getOnRecordResult();
            if (onRecordResult != null) {
                onRecordResult.invoke(result);
            }
        }
    }

    public final void cancelRecording() {
        if (this.isRecording) {
            this.isRecording = false;
            this.isCancelled = true;
            this.campusASR.cancelRecord();
            hide();
        }
    }

    public final boolean handleTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action == 0) {
            this.touchStartY = event.getRawY();
            startRecording();
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                if (this.touchStartY - event.getRawY() > 150.0f) {
                    if (!this.isCancelled) {
                        this.isCancelled = true;
                        this.tvTitle.setText(getContext().getString(R$string.bill_voice_cancel_hint));
                        this.tvStatus.setText(getContext().getString(R$string.bill_voice_cancel_hint));
                        this.tvStatus.setTextColor(-55230);
                    }
                } else if (this.isCancelled) {
                    this.isCancelled = false;
                    this.tvTitle.setText(getContext().getString(R$string.bill_voice_listening));
                    this.tvStatus.setText(getContext().getString(R$string.bill_voice_release_hint));
                    this.tvStatus.setTextColor(-12750593);
                }
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        if (this.isCancelled) {
            cancelRecording();
        } else {
            stopRecording();
        }
        return true;
    }

    public final void releaseASR() {
        this.isRecording = false;
        PAGViewExtensionsKt.stopAndReset(this.pagVoiceMic);
        PAGViewExtensionsKt.stopAndReset(this.pagWave);
        this.voiceRecorder.stopRecording();
    }

    public final void showSilentWave() {
        post(new Runnable() { // from class: com.tmall.campus.bill.widget.VoiceInputView$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                VoiceInputView.showSilentWave$lambda$3(this.f$0);
            }
        });
    }

    public static final void showSilentWave$lambda$3(VoiceInputView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PAGViewExtensionsKt.stopAndReset(this$0.pagWave);
    }

    public final void checkAudioInputByVolume(double volume) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (volume > this.volumeThreshold) {
            this.lastVolumeCheckTime = jCurrentTimeMillis;
            if (this.hasAudioInput) {
                return;
            }
            this.hasAudioInput = true;
            post(new Runnable() { // from class: com.tmall.campus.bill.widget.VoiceInputView$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    VoiceInputView.checkAudioInputByVolume$lambda$4(this.f$0);
                }
            });
            return;
        }
        if (!this.hasAudioInput || jCurrentTimeMillis - this.lastVolumeCheckTime <= this.silenceTimeout) {
            return;
        }
        this.hasAudioInput = false;
        showSilentWave();
    }

    public static final void checkAudioInputByVolume$lambda$4(VoiceInputView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.pagWave.isPlaying()) {
            return;
        }
        this$0.pagWave.play();
    }

    public final void playShowAnimation() {
        this.layoutCard.setScaleX(0.8f);
        this.layoutCard.setScaleY(0.8f);
        this.layoutCard.setAlpha(0.0f);
        this.viewDim.setAlpha(0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.layoutCard, "scaleX", 0.8f, 1.0f), ObjectAnimator.ofFloat(this.layoutCard, "scaleY", 0.8f, 1.0f), ObjectAnimator.ofFloat(this.layoutCard, "alpha", 0.0f, 1.0f));
        animatorSet.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.viewDim, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(animatorSet, objectAnimatorOfFloat);
        animatorSet2.start();
    }

    public final void playHideAnimation(final Function0<Unit> onEnd) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.layoutCard, "scaleX", 1.0f, 0.8f), ObjectAnimator.ofFloat(this.layoutCard, "scaleY", 1.0f, 0.8f), ObjectAnimator.ofFloat(this.layoutCard, "alpha", 1.0f, 0.0f));
        animatorSet.setDuration(150L);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.viewDim, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(150L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(animatorSet, objectAnimatorOfFloat);
        animatorSet2.addListener(new Animator.AnimatorListener() { // from class: com.tmall.campus.bill.widget.VoiceInputView$playHideAnimation$lambda$11$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                onEnd.invoke();
            }
        });
        animatorSet2.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        releaseASR();
        this.campusASR.release();
    }
}
