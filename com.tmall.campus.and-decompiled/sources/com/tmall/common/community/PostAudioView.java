package com.tmall.common.community;

import android.content.Context;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostAudioView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 12\u00020\u0001:\u00011B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010!\u001a\u00020\u0019H\u0014J\u0010\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\tH\u0014J\u0010\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u0012H\u0002J\u0016\u0010&\u001a\u00020\u00192\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018J\u000e\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\tJ\u000e\u0010*\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\tJ\b\u0010+\u001a\u00020\u0019H\u0002J\b\u0010,\u001a\u00020\u0019H\u0002J\b\u0010-\u001a\u00020\u0019H\u0002J\b\u0010.\u001a\u00020\u0019H\u0002J\u0006\u0010/\u001a\u00020\u0019J\b\u00100\u001a\u00020\u0019H\u0002R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000¨\u00062"}, m86443d2 = {"Lcom/tmall/common/community/PostAudioView;", "Landroid/widget/FrameLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "audioMediaInfo", "Lcom/tmall/campus/ui/bean/PostInfo$AudioMediaInfo;", "getAudioMediaInfo", "()Lcom/tmall/campus/ui/bean/PostInfo$AudioMediaInfo;", "setAudioMediaInfo", "(Lcom/tmall/campus/ui/bean/PostInfo$AudioMediaInfo;)V", "currentLength", "Lcom/tmall/common/community/AudioLength;", "isAudioPlaying", "", "ivAudioWave", "Landroid/widget/ImageView;", "onPlayClickListener", "Lkotlin/Function0;", "", "pagPlay", "Lcom/tmall/campus/ui/widget/FixedPAGView;", "tvTime", "Landroid/widget/TextView;", "getMediaPlayer", "Lcom/tmall/common/community/MediaPlayer;", "initView", "onDetachedFromWindow", "onWindowVisibilityChanged", "visibility", "setLength", "length", "setOnPlayClickListener", "listener", "setTimeOnly", "time", "setTimeText", "setupClickListener", "showIdleState", "showPlayingState", "startPlayback", "stopPlayback", "togglePlayback", "Companion", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PostAudioView extends FrameLayout {

    @Nullable
    public PostInfo.AudioMediaInfo audioMediaInfo;

    @NotNull
    public AudioLength currentLength;
    public boolean isAudioPlaying;
    public ImageView ivAudioWave;

    @Nullable
    public Function0<Unit> onPlayClickListener;
    public FixedPAGView pagPlay;
    public TextView tvTime;

    /* JADX INFO: compiled from: PostAudioView.kt */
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

    public final void setOnPlayClickListener(@Nullable Function0<Unit> listener) {
        this.onPlayClickListener = listener;
    }

    @Nullable
    public final PostInfo.AudioMediaInfo getAudioMediaInfo() {
        return this.audioMediaInfo;
    }

    public final void setAudioMediaInfo(@Nullable PostInfo.AudioMediaInfo audioMediaInfo) {
        this.audioMediaInfo = audioMediaInfo;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostAudioView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostAudioView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostAudioView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.currentLength = AudioLength.MEDIUM;
        initView(context);
        setupClickListener();
    }

    public final void initView(Context context) {
        setBackgroundResource(com.tmall.campus.p1499ui.R$drawable.bg_fff1f3_corner_8);
        setPadding((int) Resource.getDimens(R$dimen.dp_8), 0, (int) Resource.getDimens(R$dimen.dp_8), 0);
        LayoutInflater.from(context).inflate(R$layout.view_post_audio, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.tv_audio_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvTime = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.pag_audio_play);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.pagPlay = (FixedPAGView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.iv_audio_wave);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivAudioWave = (ImageView) viewFindViewById3;
        FixedPAGView fixedPAGView = this.pagPlay;
        FixedPAGView fixedPAGView2 = null;
        if (fixedPAGView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagPlay");
            fixedPAGView = null;
        }
        fixedPAGView.setPath("assets://pag/post_audio_play.pag");
        FixedPAGView fixedPAGView3 = this.pagPlay;
        if (fixedPAGView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagPlay");
        } else {
            fixedPAGView2 = fixedPAGView3;
        }
        fixedPAGView2.setRepeatCount(0);
    }

    public final void setupClickListener() {
        ViewExtensionsKt.setOnThrottleClickListener(this, new Function0<Unit>() { // from class: com.tmall.common.community.PostAudioView.setupClickListener.1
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
                PostAudioView.this.togglePlayback();
                Function0 function0 = PostAudioView.this.onPlayClickListener;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
    }

    private final MediaPlayer getMediaPlayer() {
        MediaPlayer companion = MediaPlayer.INSTANCE.getInstance();
        companion.setPlaybackListener(new MediaPlayer.PlaybackListener() { // from class: com.tmall.common.community.PostAudioView$getMediaPlayer$1$1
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
        this.currentLength = length;
        int i = WhenMappings.$EnumSwitchMapping$0[length.ordinal()];
        if (i == 1) {
            dimens = Resource.getDimens(R$dimen.dp_150);
        } else if (i == 2) {
            dimens = Resource.getDimens(R$dimen.dp_200);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            dimens = Resource.getDimens(R$dimen.dp_250);
        }
        setLayoutParams(new FrameLayout.LayoutParams((int) dimens, getLayoutParams().height));
    }

    public final void setTimeOnly(int time) {
        TextView textView = this.tvTime;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTime");
            textView = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(time);
        sb.append('s');
        textView.setText(sb.toString());
    }

    public final void setTimeText(int time) {
        TextView textView = this.tvTime;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTime");
            textView = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(time);
        sb.append('s');
        textView.setText(sb.toString());
        if (time >= 0 && time < 11) {
            setLength(AudioLength.SHORT);
        } else if (11 <= time && time < 31) {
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
