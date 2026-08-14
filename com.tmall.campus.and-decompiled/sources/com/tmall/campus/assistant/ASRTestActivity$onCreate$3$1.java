package com.tmall.campus.assistant;

import android.widget.TextView;
import com.tmall.campus.asr.player.MediaPlayer;
import com.tmall.campus.asr.utils.ASRLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ASRTestActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m86443d2 = {"com/tmall/campus/assistant/ASRTestActivity$onCreate$3$1", "Lcom/tmall/campus/asr/player/MediaPlayer$PlaybackListener;", "", "onPlaybackStart", "()V", "onPlaybackComplete", "", "error", "onPlaybackError", "(Ljava/lang/String;)V", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ASRTestActivity$onCreate$3$1 implements MediaPlayer.PlaybackListener {
    public final /* synthetic */ String $path;
    public final /* synthetic */ TextView $resultTv;
    public final /* synthetic */ ASRTestActivity this$0;

    public ASRTestActivity$onCreate$3$1(ASRTestActivity aSRTestActivity, TextView textView, String str) {
        this.this$0 = aSRTestActivity;
        this.$resultTv = textView;
        this.$path = str;
    }

    @Override // com.tmall.campus.asr.player.MediaPlayer.PlaybackListener
    public void onPlaybackStart() {
        ASRLogger.INSTANCE.m78648d("播放开始");
        ASRTestActivity aSRTestActivity = this.this$0;
        final TextView textView = this.$resultTv;
        final String str = this.$path;
        aSRTestActivity.runOnUiThread(new Runnable() { // from class: com.tmall.campus.assistant.ASRTestActivity$onCreate$3$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ASRTestActivity$onCreate$3$1.onPlaybackStart$lambda$0(textView, str);
            }
        });
    }

    public static final void onPlaybackStart$lambda$0(TextView textView, String path) {
        Intrinsics.checkNotNullParameter(path, "$path");
        textView.setText("播放开始: " + path);
    }

    @Override // com.tmall.campus.asr.player.MediaPlayer.PlaybackListener
    public void onPlaybackComplete() {
        ASRLogger.INSTANCE.m78648d("播放完成");
        ASRTestActivity aSRTestActivity = this.this$0;
        final TextView textView = this.$resultTv;
        aSRTestActivity.runOnUiThread(new Runnable() { // from class: com.tmall.campus.assistant.ASRTestActivity$onCreate$3$1$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                textView.setText("播放完成");
            }
        });
    }

    @Override // com.tmall.campus.asr.player.MediaPlayer.PlaybackListener
    public void onPlaybackError(@NotNull final String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        ASRLogger.INSTANCE.m78649e("播放错误: " + error);
        ASRTestActivity aSRTestActivity = this.this$0;
        final TextView textView = this.$resultTv;
        aSRTestActivity.runOnUiThread(new Runnable() { // from class: com.tmall.campus.assistant.ASRTestActivity$onCreate$3$1$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ASRTestActivity$onCreate$3$1.onPlaybackError$lambda$2(textView, error);
            }
        });
    }

    public static final void onPlaybackError$lambda$2(TextView textView, String error) {
        Intrinsics.checkNotNullParameter(error, "$error");
        textView.setText("播放错误: " + error);
    }
}
