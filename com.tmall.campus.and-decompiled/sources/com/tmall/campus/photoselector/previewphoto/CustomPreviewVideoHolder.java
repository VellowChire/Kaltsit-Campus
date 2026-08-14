package com.tmall.campus.photoselector.previewphoto;

import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.luck.picture.lib.adapter.holder.BasePreviewHolder;
import com.luck.picture.lib.config.SelectorConfig;
import com.luck.picture.lib.engine.MediaPlayerEngine;
import com.luck.picture.lib.engine.VideoPlayerEngine;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.photoview.OnViewTapListener;
import com.luck.picture.lib.utils.IntentUtils;
import com.tmall.campus.photoselector.R$id;
import com.tmall.campus.photoselector.widget.ExpendProgressBar;
import com.tmall.campus.player.OnPlayStateListener;
import com.tmall.campus.player.VideoPlayerView;

/* JADX INFO: loaded from: classes7.dex */
public class CustomPreviewVideoHolder extends BasePreviewHolder {
    public GestureDetector gestureDetector;
    public boolean isPlayed;
    public boolean isUserSeeking;
    public ImageView ivPlayButton;
    public final LinearLayout llProgressContainer;
    public final OnPlayStateListener mPlayerListener;
    public int minimumFlingVelocity;
    public ProgressBar progress;
    public final Handler progressHandler;
    public final Runnable progressUpdateTask;
    public OnSeekBarStateListener seekBarStateListener;
    public final ExpendProgressBar seekbarProgress;
    public final TextView tvProgressTime;
    public int videoDuration;
    public VideoPlayerView videoPlayer;

    public interface OnSeekBarStateListener {
        void onSeekEnd();

        void onSeekStart();
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    public void findViews(View view) {
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    public void resumePausePlay() {
    }

    public CustomPreviewVideoHolder(@NonNull View view) {
        super(view);
        this.progressHandler = new Handler(Looper.getMainLooper());
        this.isUserSeeking = false;
        this.isPlayed = false;
        this.videoDuration = 0;
        this.progressUpdateTask = new Runnable() { // from class: com.tmall.campus.photoselector.previewphoto.CustomPreviewVideoHolder.1
            @Override // java.lang.Runnable
            public void run() {
                if (!CustomPreviewVideoHolder.this.isPlayed || CustomPreviewVideoHolder.this.isUserSeeking || ((BasePreviewHolder) CustomPreviewVideoHolder.this).selectorConfig.videoPlayerEngine == null) {
                    return;
                }
                CustomPreviewVideoHolder.this.updateProgress();
                CustomPreviewVideoHolder.this.progressHandler.postDelayed(this, 100L);
            }
        };
        this.mPlayerListener = new OnPlayStateListener() { // from class: com.tmall.campus.photoselector.previewphoto.CustomPreviewVideoHolder.9
            @Override // com.tmall.campus.player.OnPlayStateListener
            public void onRenderedFirstFrame() {
                CustomPreviewVideoHolder.this.coverImageView.setVisibility(8);
            }

            @Override // com.tmall.campus.player.OnPlayStateListener
            public void isPlayChanged(boolean z) {
                if (z) {
                    CustomPreviewVideoHolder.this.playerIngUI();
                    CustomPreviewVideoHolder.this.startProgressUpdate();
                }
            }

            @Override // com.luck.picture.lib.interfaces.OnPlayerListener
            public void onPlayerError() {
                CustomPreviewVideoHolder.this.playerDefaultUI();
            }

            @Override // com.luck.picture.lib.interfaces.OnPlayerListener
            public void onPlayerReady() {
                CustomPreviewVideoHolder.this.progress.setVisibility(8);
            }

            @Override // com.luck.picture.lib.interfaces.OnPlayerListener
            public void onPlayerLoading() {
                CustomPreviewVideoHolder.this.progress.setVisibility(0);
            }

            @Override // com.luck.picture.lib.interfaces.OnPlayerListener
            public void onPlayerEnd() {
                CustomPreviewVideoHolder.this.playerDefaultUI();
            }
        };
        this.ivPlayButton = (ImageView) view.findViewById(R$id.iv_play_video);
        this.progress = (ProgressBar) view.findViewById(R$id.progress);
        this.llProgressContainer = (LinearLayout) view.findViewById(R$id.ll_progress_container);
        this.seekbarProgress = (ExpendProgressBar) view.findViewById(R$id.seekbar_progress);
        this.tvProgressTime = (TextView) view.findViewById(R$id.tv_progress_time);
        initGestureDetector();
        this.ivPlayButton.setVisibility(this.selectorConfig.isPreviewZoomEffect ? 8 : 0);
        SelectorConfig selectorConfig = this.selectorConfig;
        if (selectorConfig.videoPlayerEngine == null) {
            selectorConfig.videoPlayerEngine = new MediaPlayerEngine();
        }
        View viewOnCreateVideoPlayer = this.selectorConfig.videoPlayerEngine.onCreateVideoPlayer(view.getContext());
        if (viewOnCreateVideoPlayer instanceof VideoPlayerView) {
            this.videoPlayer = (VideoPlayerView) viewOnCreateVideoPlayer;
        }
        if (viewOnCreateVideoPlayer == null) {
            throw new NullPointerException("onCreateVideoPlayer cannot be empty,Please implement " + VideoPlayerEngine.class);
        }
        if (viewOnCreateVideoPlayer.getLayoutParams() == null) {
            viewOnCreateVideoPlayer.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.indexOfChild(viewOnCreateVideoPlayer) != -1) {
            viewGroup.removeView(viewOnCreateVideoPlayer);
        }
        viewGroup.addView(viewOnCreateVideoPlayer, 0);
        viewOnCreateVideoPlayer.setVisibility(8);
        setupProgressSeekBar();
        setupTouchListener();
    }

    public final void initGestureDetector() {
        this.minimumFlingVelocity = ViewConfiguration.get(this.itemView.getContext()).getScaledMinimumFlingVelocity();
        this.gestureDetector = new GestureDetector(this.itemView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.tmall.campus.photoselector.previewphoto.CustomPreviewVideoHolder.2
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (motionEvent != null && motionEvent2 != null) {
                    float y = motionEvent2.getY() - motionEvent.getY();
                    float x = motionEvent2.getX() - motionEvent.getX();
                    if (y > 100.0f && Math.abs(f2) > CustomPreviewVideoHolder.this.minimumFlingVelocity * 2 && Math.abs(y) > Math.abs(x) && ((BasePreviewHolder) CustomPreviewVideoHolder.this).mPreviewEventListener != null) {
                        ((BasePreviewHolder) CustomPreviewVideoHolder.this).mPreviewEventListener.onBackPressed();
                        return true;
                    }
                }
                return false;
            }
        });
    }

    public final void setupTouchListener() {
        this.itemView.setOnTouchListener(new View.OnTouchListener() { // from class: com.tmall.campus.photoselector.previewphoto.CustomPreviewVideoHolder.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return CustomPreviewVideoHolder.this.gestureDetector.onTouchEvent(motionEvent);
            }
        });
    }

    public void setOnSeekBarStateListener(OnSeekBarStateListener onSeekBarStateListener) {
        this.seekBarStateListener = onSeekBarStateListener;
    }

    public void setProgressHidden(boolean z) {
        if (z) {
            this.llProgressContainer.setVisibility(8);
        } else {
            this.llProgressContainer.setVisibility(0);
        }
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    public void loadImage(LocalMedia localMedia, int i, int i2) {
        if (this.selectorConfig.imageEngine != null) {
            String availablePath = localMedia.getAvailablePath();
            if (i == -1 && i2 == -1) {
                this.selectorConfig.imageEngine.loadImage(this.itemView.getContext(), availablePath, this.coverImageView);
            } else {
                this.selectorConfig.imageEngine.loadImage(this.itemView.getContext(), this.coverImageView, availablePath, i, i2);
            }
        }
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    public void onClickBackPressed() {
        this.coverImageView.setOnViewTapListener(new OnViewTapListener() { // from class: com.tmall.campus.photoselector.previewphoto.CustomPreviewVideoHolder.4
            @Override // com.luck.picture.lib.photoview.OnViewTapListener
            public void onViewTap(View view, float f, float f2) {
                if (((BasePreviewHolder) CustomPreviewVideoHolder.this).mPreviewEventListener != null) {
                    ((BasePreviewHolder) CustomPreviewVideoHolder.this).mPreviewEventListener.onBackPressed();
                }
            }
        });
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    public void onLongPressDownload(final LocalMedia localMedia) {
        this.coverImageView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tmall.campus.photoselector.previewphoto.CustomPreviewVideoHolder.5
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (((BasePreviewHolder) CustomPreviewVideoHolder.this).mPreviewEventListener == null) {
                    return false;
                }
                ((BasePreviewHolder) CustomPreviewVideoHolder.this).mPreviewEventListener.onLongPressDownload(localMedia);
                return false;
            }
        });
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    public void bindData(LocalMedia localMedia, int i) {
        super.bindData(localMedia, i);
        setScaleDisplaySize(localMedia);
        this.ivPlayButton.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.photoselector.previewphoto.CustomPreviewVideoHolder.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (((BasePreviewHolder) CustomPreviewVideoHolder.this).selectorConfig.isPauseResumePlay) {
                    CustomPreviewVideoHolder.this.dispatchPlay();
                } else {
                    CustomPreviewVideoHolder.this.startPlay();
                }
            }
        });
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.photoselector.previewphoto.CustomPreviewVideoHolder.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (((BasePreviewHolder) CustomPreviewVideoHolder.this).selectorConfig.isPauseResumePlay) {
                    CustomPreviewVideoHolder.this.dispatchPlay();
                }
            }
        });
    }

    public final void setupProgressSeekBar() {
        this.seekbarProgress.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.tmall.campus.photoselector.previewphoto.CustomPreviewVideoHolder.8
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (z) {
                    int max = (int) ((CustomPreviewVideoHolder.this.videoDuration * i) / CustomPreviewVideoHolder.this.seekbarProgress.getMax());
                    CustomPreviewVideoHolder customPreviewVideoHolder = CustomPreviewVideoHolder.this;
                    customPreviewVideoHolder.updateProgressTimeText(max, customPreviewVideoHolder.videoDuration);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                CustomPreviewVideoHolder.this.isUserSeeking = true;
                CustomPreviewVideoHolder.this.tvProgressTime.setVisibility(0);
                CustomPreviewVideoHolder.this.tvProgressTime.setBackground(null);
                if (CustomPreviewVideoHolder.this.seekBarStateListener != null) {
                    CustomPreviewVideoHolder.this.seekBarStateListener.onSeekStart();
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                CustomPreviewVideoHolder.this.isUserSeeking = false;
                CustomPreviewVideoHolder.this.tvProgressTime.setVisibility(8);
                if (((BasePreviewHolder) CustomPreviewVideoHolder.this).selectorConfig.videoPlayerEngine != null) {
                    if (CustomPreviewVideoHolder.this.videoPlayer != null) {
                        CustomPreviewVideoHolder.this.videoPlayer.seekTo((int) ((r0.videoDuration * seekBar.getProgress()) / CustomPreviewVideoHolder.this.seekbarProgress.getMax()));
                    }
                }
                if (CustomPreviewVideoHolder.this.seekBarStateListener != null) {
                    CustomPreviewVideoHolder.this.seekBarStateListener.onSeekEnd();
                }
            }
        });
    }

    public final void updateProgressTimeText(int i, int i2) {
        String time = formatTime(i);
        String time2 = formatTime(i2);
        SpannableString spannableString = new SpannableString(time + " / " + time2);
        spannableString.setSpan(new ForegroundColorSpan(-1), 0, time.length(), 33);
        spannableString.setSpan(new ForegroundColorSpan(-1493172225), time.length(), time.length() + 3 + time2.length(), 33);
        this.tvProgressTime.setText(spannableString);
    }

    public final String formatTime(int i) {
        int i2 = i / 1000;
        if (i2 < 60) {
            return String.format("%02ds", Integer.valueOf(i2));
        }
        return String.format("%02dm%02ds", Integer.valueOf(i2 / 60), Integer.valueOf(i2 % 60));
    }

    public final void updateProgress() {
        VideoPlayerView videoPlayerView;
        int i;
        if (this.selectorConfig.videoPlayerEngine == null || (videoPlayerView = this.videoPlayer) == null || videoPlayerView.getPlayer() == null) {
            return;
        }
        long currentPosition = this.videoPlayer.getCurrentPosition();
        long duration = this.videoPlayer.getDuration();
        if (duration > 0) {
            ExpendProgressBar expendProgressBar = this.seekbarProgress;
            expendProgressBar.setProgress(Math.max(0, Math.min(expendProgressBar.getMax(), (int) ((currentPosition * ((long) this.seekbarProgress.getMax())) / duration))));
        }
        if (duration <= 0 || this.videoDuration == (i = (int) duration)) {
            return;
        }
        this.videoDuration = i;
    }

    public final void dispatchPlay() {
        if (this.isPlayed) {
            if (isPlaying()) {
                onPause();
                return;
            } else {
                onResume();
                return;
            }
        }
        startPlay();
    }

    private void onResume() {
        this.ivPlayButton.setVisibility(8);
        VideoPlayerEngine videoPlayerEngine = this.selectorConfig.videoPlayerEngine;
        if (videoPlayerEngine != null) {
            videoPlayerEngine.onResume(this.videoPlayer);
        }
        startProgressUpdate();
    }

    public void onPause() {
        this.ivPlayButton.setVisibility(0);
        VideoPlayerEngine videoPlayerEngine = this.selectorConfig.videoPlayerEngine;
        if (videoPlayerEngine != null) {
            videoPlayerEngine.onPause(this.videoPlayer);
        }
        stopProgressUpdate();
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    public boolean isPlaying() {
        VideoPlayerEngine videoPlayerEngine = this.selectorConfig.videoPlayerEngine;
        return videoPlayerEngine != null && videoPlayerEngine.isPlaying(this.videoPlayer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startProgressUpdate() {
        stopProgressUpdate();
        this.progressHandler.post(this.progressUpdateTask);
    }

    private void stopProgressUpdate() {
        this.progressHandler.removeCallbacks(this.progressUpdateTask);
    }

    public void startPlay() {
        SelectorConfig selectorConfig = this.selectorConfig;
        if (selectorConfig.isUseSystemVideoPlayer) {
            IntentUtils.startSystemPlayerVideo(this.itemView.getContext(), this.media.getAvailablePath());
            return;
        }
        if (this.videoPlayer == null) {
            throw new NullPointerException("VideoPlayer cannot be empty,Please implement " + VideoPlayerEngine.class);
        }
        if (selectorConfig.videoPlayerEngine != null) {
            this.progress.setVisibility(8);
            this.ivPlayButton.setVisibility(8);
            this.mPreviewEventListener.onPreviewVideoTitle(this.media.getFileName());
            this.isPlayed = true;
            this.selectorConfig.videoPlayerEngine.onStarPlayer(this.videoPlayer, this.media);
        }
    }

    public final void playerDefaultUI() {
        this.isPlayed = false;
        this.ivPlayButton.setVisibility(0);
        this.progress.setVisibility(8);
        this.coverImageView.setVisibility(0);
        this.videoPlayer.setVisibility(8);
        this.llProgressContainer.setVisibility(8);
        stopProgressUpdate();
        BasePreviewHolder.OnPreviewEventListener onPreviewEventListener = this.mPreviewEventListener;
        if (onPreviewEventListener != null) {
            onPreviewEventListener.onPreviewVideoTitle(null);
        }
    }

    public final void playerIngUI() {
        this.progress.setVisibility(8);
        this.ivPlayButton.setVisibility(8);
        this.videoPlayer.setVisibility(0);
        this.llProgressContainer.setVisibility(0);
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    public void onViewAttachedToWindow() {
        VideoPlayerEngine videoPlayerEngine = this.selectorConfig.videoPlayerEngine;
        if (videoPlayerEngine != null) {
            videoPlayerEngine.addPlayListener(this.mPlayerListener);
            this.selectorConfig.videoPlayerEngine.onPlayerAttachedToWindow(this.videoPlayer);
        }
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    public void onViewDetachedFromWindow() {
        VideoPlayerEngine videoPlayerEngine = this.selectorConfig.videoPlayerEngine;
        if (videoPlayerEngine != null) {
            videoPlayerEngine.removePlayListener(this.mPlayerListener);
            this.selectorConfig.videoPlayerEngine.onPlayerDetachedFromWindow(this.videoPlayer);
        }
        playerDefaultUI();
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    public void release() {
        stopProgressUpdate();
        VideoPlayerEngine videoPlayerEngine = this.selectorConfig.videoPlayerEngine;
        if (videoPlayerEngine != null) {
            videoPlayerEngine.removePlayListener(this.mPlayerListener);
            this.selectorConfig.videoPlayerEngine.destroy(this.videoPlayer);
        }
    }
}
