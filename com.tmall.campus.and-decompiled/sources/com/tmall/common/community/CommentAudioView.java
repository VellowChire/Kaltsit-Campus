package com.tmall.common.community;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$styleable;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.FixedPAGView;
import com.tmall.common.community.MediaPlayer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommentAudioView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 02\u00020\u0001:\u00010B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u001d\u001a\u00020\u001eH\u0002J\u001a\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010 \u001a\u00020\u0018H\u0014J\u0010\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\tH\u0014J\u000e\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\tJ\u0010\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020'H\u0002J\u0014\u0010(\u001a\u00020\u00182\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\b\u0010*\u001a\u00020\u0018H\u0002J\b\u0010+\u001a\u00020\u0018H\u0002J\b\u0010,\u001a\u00020\u0018H\u0002J\b\u0010-\u001a\u00020\u0018H\u0002J\u0006\u0010.\u001a\u00020\u0018J\b\u0010/\u001a\u00020\u0018H\u0002R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000¨\u00061"}, m86443d2 = {"Lcom/tmall/common/community/CommentAudioView;", "Landroid/widget/FrameLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "audioMediaInfo", "Lcom/tmall/campus/ui/bean/PostInfo$AudioMediaInfo;", "getAudioMediaInfo", "()Lcom/tmall/campus/ui/bean/PostInfo$AudioMediaInfo;", "setAudioMediaInfo", "(Lcom/tmall/campus/ui/bean/PostInfo$AudioMediaInfo;)V", "isAudioPlaying", "", "ivAudioWave", "Landroid/widget/ImageView;", "ivDeleteAudio", "onDeleteClickListener", "Lkotlin/Function0;", "", "pagPlay", "Lcom/tmall/campus/ui/widget/FixedPAGView;", "tvDuration", "Landroid/widget/TextView;", "getMediaPlayer", "Lcom/tmall/common/community/MediaPlayer;", "initView", "onDetachedFromWindow", "onWindowVisibilityChanged", "visibility", "setDuration", "duration", "setLength", "length", "Lcom/tmall/common/community/AudioLength;", "setOnDeleteClickListener", "listener", "setupClickListener", "showIdleState", "showPlayingState", "startPlayback", "stopPlayback", "togglePlayback", "Companion", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCommentAudioView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommentAudioView.kt\ncom/tmall/common/community/CommentAudioView\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n*L\n1#1,204:1\n52#2,9:205\n*S KotlinDebug\n*F\n+ 1 CommentAudioView.kt\ncom/tmall/common/community/CommentAudioView\n*L\n57#1:205,9\n*E\n"})
public final class CommentAudioView extends FrameLayout {

    @Nullable
    public PostInfo.AudioMediaInfo audioMediaInfo;
    public boolean isAudioPlaying;
    public ImageView ivAudioWave;
    public ImageView ivDeleteAudio;

    @Nullable
    public Function0<Unit> onDeleteClickListener;
    public FixedPAGView pagPlay;
    public TextView tvDuration;

    /* JADX INFO: compiled from: CommentAudioView.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AudioLength.values().length];
            try {
                iArr[AudioLength.SHORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AudioLength.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AudioLength.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Nullable
    public final PostInfo.AudioMediaInfo getAudioMediaInfo() {
        return this.audioMediaInfo;
    }

    public final void setAudioMediaInfo(@Nullable PostInfo.AudioMediaInfo audioMediaInfo) {
        this.audioMediaInfo = audioMediaInfo;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommentAudioView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommentAudioView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentAudioView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context, attributeSet);
        setupClickListener();
    }

    public final void initView(Context context, AttributeSet attrs) {
        setBackgroundResource(com.tmall.campus.p1499ui.R$drawable.bg_f8f8f8_side_e1e1e1_corner_8);
        int dimens = (int) Resource.getDimens(R$dimen.dp_8);
        setPadding(dimens, 0, dimens, 0);
        setMinimumWidth((int) Resource.getDimens(R$dimen.dp_75));
        LayoutInflater.from(context).inflate(R$layout.view_comment_audio, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.tv_duration);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvDuration = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.iv_delete_audio);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ivDeleteAudio = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.pag_audio_play);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.pagPlay = (FixedPAGView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.iv_audio_wave);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivAudioWave = (ImageView) viewFindViewById4;
        int[] CommentRadioPlayView = R$styleable.CommentRadioPlayView;
        Intrinsics.checkNotNullExpressionValue(CommentRadioPlayView, "CommentRadioPlayView");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, CommentRadioPlayView, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(set, attrs, defStyleAttr, defStyleRes)");
        FixedPAGView fixedPAGView = null;
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.CommentRadioPlayView_showDeleteIcon, true)) {
            ImageView imageView = this.ivDeleteAudio;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivDeleteAudio");
                imageView = null;
            }
            ViewExtensionsKt.visible(imageView);
        } else {
            ImageView imageView2 = this.ivDeleteAudio;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivDeleteAudio");
                imageView2 = null;
            }
            ViewExtensionsKt.gone(imageView2);
        }
        typedArrayObtainStyledAttributes.recycle();
        FixedPAGView fixedPAGView2 = this.pagPlay;
        if (fixedPAGView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagPlay");
            fixedPAGView2 = null;
        }
        fixedPAGView2.setPath("assets://pag/audio_other_play.pag");
        FixedPAGView fixedPAGView3 = this.pagPlay;
        if (fixedPAGView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagPlay");
        } else {
            fixedPAGView = fixedPAGView3;
        }
        fixedPAGView.setRepeatCount(0);
    }

    public final void setupClickListener() {
        ViewExtensionsKt.setOnThrottleClickListener(this, new Function0<Unit>() { // from class: com.tmall.common.community.CommentAudioView.setupClickListener.1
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
                CommentAudioView.this.togglePlayback();
            }
        });
        ImageView imageView = this.ivDeleteAudio;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivDeleteAudio");
            imageView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.common.community.CommentAudioView.setupClickListener.2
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
                CommentAudioView.this.stopPlayback();
                ViewExtensionsKt.gone(CommentAudioView.this);
                Function0 function0 = CommentAudioView.this.onDeleteClickListener;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
    }

    private final MediaPlayer getMediaPlayer() {
        MediaPlayer companion = MediaPlayer.INSTANCE.getInstance();
        companion.setPlaybackListener(new MediaPlayer.PlaybackListener() { // from class: com.tmall.common.community.CommentAudioView$getMediaPlayer$1$1
            @Override // com.tmall.common.community.MediaPlayer.PlaybackListener
            public void onPlaybackStart() {
                this.this$0.showPlayingState();
            }

            @Override // com.tmall.common.community.MediaPlayer.PlaybackListener
            public void onPlaybackError(@NotNull String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.this$0.showIdleState();
            }

            @Override // com.tmall.common.community.MediaPlayer.PlaybackListener
            public void onPlaybackPause() {
                this.this$0.showIdleState();
            }

            @Override // com.tmall.common.community.MediaPlayer.PlaybackListener
            public void onPlaybackResume() {
                this.this$0.showPlayingState();
            }

            @Override // com.tmall.common.community.MediaPlayer.PlaybackListener
            public void onPlaybackComplete() {
                this.this$0.showIdleState();
            }
        });
        return companion;
    }

    private final void setLength(AudioLength length) {
        float dimens;
        int i = WhenMappings.$EnumSwitchMapping$0[length.ordinal()];
        if (i == 1) {
            dimens = Resource.getDimens(R$dimen.dp_75);
        } else if (i == 2) {
            dimens = Resource.getDimens(R$dimen.dp_100);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            dimens = Resource.getDimens(R$dimen.dp_125);
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) dimens;
            setLayoutParams(layoutParams);
        }
    }

    public final void setDuration(int duration) {
        TextView textView = this.tvDuration;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDuration");
            textView = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(duration);
        sb.append('s');
        textView.setText(sb.toString());
        if (duration >= 0 && duration < 11) {
            setLength(AudioLength.SHORT);
        } else if (11 <= duration && duration < 31) {
            setLength(AudioLength.MEDIUM);
        } else {
            setLength(AudioLength.LONG);
        }
    }

    public final void togglePlayback() {
        if (this.isAudioPlaying) {
            stopPlayback();
        } else {
            startPlayback();
        }
    }

    public final void startPlayback() {
        String audioUrl;
        PostInfo.AudioMediaInfo audioMediaInfo = this.audioMediaInfo;
        if (audioMediaInfo == null || (audioUrl = audioMediaInfo.getAudioUrl()) == null) {
            return;
        }
        MediaPlayer.playAudio$default(getMediaPlayer(), audioUrl, false, 2, null);
    }

    public final void stopPlayback() {
        MediaPlayer.INSTANCE.getInstance().stop();
        showIdleState();
    }

    public final void showIdleState() {
        this.isAudioPlaying = false;
        ImageView imageView = this.ivAudioWave;
        FixedPAGView fixedPAGView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAudioWave");
            imageView = null;
        }
        ViewExtensionsKt.visible(imageView);
        FixedPAGView fixedPAGView2 = this.pagPlay;
        if (fixedPAGView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagPlay");
            fixedPAGView2 = null;
        }
        PAGViewExtensionsKt.stopAndReset(fixedPAGView2);
        FixedPAGView fixedPAGView3 = this.pagPlay;
        if (fixedPAGView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagPlay");
        } else {
            fixedPAGView = fixedPAGView3;
        }
        ViewExtensionsKt.gone(fixedPAGView);
    }

    public final void showPlayingState() {
        this.isAudioPlaying = true;
        ImageView imageView = this.ivAudioWave;
        FixedPAGView fixedPAGView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAudioWave");
            imageView = null;
        }
        ViewExtensionsKt.gone(imageView);
        FixedPAGView fixedPAGView2 = this.pagPlay;
        if (fixedPAGView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagPlay");
            fixedPAGView2 = null;
        }
        ViewExtensionsKt.visible(fixedPAGView2);
        FixedPAGView fixedPAGView3 = this.pagPlay;
        if (fixedPAGView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagPlay");
        } else {
            fixedPAGView = fixedPAGView3;
        }
        PAGViewExtensionsKt.safePlay(fixedPAGView);
    }

    public final void setOnDeleteClickListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onDeleteClickListener = listener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopPlayback();
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        if (visibility != 0) {
            stopPlayback();
        }
    }
}
