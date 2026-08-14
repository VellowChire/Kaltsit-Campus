package com.taobao.android.dinamicx.widget.video;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.alibaba.fastjson.JSON;
import com.taobao.adapter.FirstRenderAdapter;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.video.DXVideoViewInterface;
import com.taobao.android.p1463tb.C20180R;
import com.taobao.avplayer.DWAspectRatio;
import com.taobao.avplayer.TBPlayerInstance;
import com.taobao.mediaplay.MediaPlayScreenType;
import com.taobao.mediaplay.player.IMediaPlayLifecycleListener;
import com.taobao.tao.TBMainHost;
import com.taobao.uikit.extend.feature.view.TUrlImageView;
import java.util.HashMap;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* JADX INFO: loaded from: classes6.dex */
public class DXNewVideoView extends FrameLayout implements Application.ActivityLifecycleCallbacks, DXVideoViewInterface {
    private static final String TAG = "TSSingletonVideoView";
    private String bizId;
    private int coverImageScaleType;
    private TUrlImageView coverImageView;
    private boolean enablePlayControl;
    Handler handler;
    private boolean hideIconOnStop;
    IMediaPlayLifecycleListener idwVideoLifecycleListener;
    private String instanceIdentifier;
    private boolean isAttachedToWindow;
    private boolean isLoop;
    private TUrlImageView ivPlayButton;
    FrameLayout.LayoutParams layoutParams;
    private boolean mAutoControl;
    private boolean mCanPlay;
    private Context mContext;
    private DXWidgetNode mCustomerPlayIcon;
    private boolean mMuted;
    private int mScaleType;
    private String mVideoId;
    private String mVideoUrl;
    private boolean manualPause;
    private String passOnTrack;
    private boolean playIgnoreNetwork;
    private int progressInterval;
    private long startTime;
    private String subBusinessId;
    private TBPlayerInstance.TBPlayerInfo tbPlayerInfo;
    private TBPlayerInstance tbPlayerInstance;
    private DXVideoViewInterface.IVideoStatusCallback tsVideoStatusCallback;
    private int videoHeight;
    private int videoWidth;
    private boolean viewEnable;

    private boolean hasPermission() {
        return true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void setBackGroundColor(int i) {
    }

    public DXNewVideoView(Context context) {
        super(context);
        this.isLoop = false;
        this.mMuted = false;
        this.mCanPlay = true;
        this.mAutoControl = true;
        this.hideIconOnStop = false;
        this.mScaleType = 1;
        this.coverImageScaleType = 1;
        this.viewEnable = true;
        this.enablePlayControl = false;
        this.layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.handler = new Handler(Looper.getMainLooper());
        this.startTime = 0L;
        this.progressInterval = -1;
        this.idwVideoLifecycleListener = new IMediaPlayLifecycleListener() { // from class: com.taobao.android.dinamicx.widget.video.DXNewVideoView.7
            public void onMediaClose() {
            }

            public void onMediaPause(boolean z) {
            }

            public void onMediaPlay() {
            }

            public void onMediaPrepared(IMediaPlayer iMediaPlayer) {
            }

            public void onMediaScreenChanged(MediaPlayScreenType mediaPlayScreenType) {
            }

            public void onMediaSeekTo(int i) {
            }

            public void onMediaStart() {
            }

            public void onMediaError(IMediaPlayer iMediaPlayer, int i, int i2) {
                DXNewVideoView.this.showCoverImageView();
                DXNewVideoView.this.showPlayerBtn();
                DXNewVideoView.this.pauseVideo();
                if (DXNewVideoView.this.tsVideoStatusCallback != null) {
                    DXNewVideoView.this.tsVideoStatusCallback.onPlayError();
                }
            }

            public void onMediaInfo(IMediaPlayer iMediaPlayer, long j, long j2, long j3, Object obj) {
                if (j == 12100) {
                    DXNewVideoView.this.hideCoverImageView();
                    DXNewVideoView.this.hidePlayerBtn();
                    if (DinamicXEngine.isDebug()) {
                        Log.e("dx_video_cost", "cost:" + (System.currentTimeMillis() - DXNewVideoView.this.startTime));
                    }
                }
            }

            public void onMediaComplete() {
                if (DXNewVideoView.this.tbPlayerInstance != null && DXNewVideoView.this.tbPlayerInstance.getLongProperty(1500) == 4) {
                    DXNewVideoView.this.showCoverImageView();
                    DXNewVideoView.this.showPlayerBtn();
                }
                if (DXNewVideoView.this.tsVideoStatusCallback != null) {
                    DXNewVideoView.this.tsVideoStatusCallback.onPlayCompleted();
                }
            }

            public void onMediaProgressChanged(int i, int i2, int i3) {
                DXVideoViewWidgetNode dXVideoViewWidgetNode;
                Object tag = DXNewVideoView.this.getTag(DXWidgetNode.TAG_WIDGET_NODE);
                if (tag instanceof DXWidgetNode) {
                    DXWidgetNode dXWidgetNode = (DXWidgetNode) tag;
                    if (!(dXWidgetNode instanceof DXVideoViewWidgetNode) || (dXVideoViewWidgetNode = (DXVideoViewWidgetNode) dXWidgetNode.getReferenceNode()) == null) {
                        return;
                    }
                    dXVideoViewWidgetNode.onVideoProgressChanged(i, i2, i3);
                }
            }
        };
        init(context);
    }

    public DXNewVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isLoop = false;
        this.mMuted = false;
        this.mCanPlay = true;
        this.mAutoControl = true;
        this.hideIconOnStop = false;
        this.mScaleType = 1;
        this.coverImageScaleType = 1;
        this.viewEnable = true;
        this.enablePlayControl = false;
        this.layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.handler = new Handler(Looper.getMainLooper());
        this.startTime = 0L;
        this.progressInterval = -1;
        this.idwVideoLifecycleListener = new IMediaPlayLifecycleListener() { // from class: com.taobao.android.dinamicx.widget.video.DXNewVideoView.7
            public void onMediaClose() {
            }

            public void onMediaPause(boolean z) {
            }

            public void onMediaPlay() {
            }

            public void onMediaPrepared(IMediaPlayer iMediaPlayer) {
            }

            public void onMediaScreenChanged(MediaPlayScreenType mediaPlayScreenType) {
            }

            public void onMediaSeekTo(int i) {
            }

            public void onMediaStart() {
            }

            public void onMediaError(IMediaPlayer iMediaPlayer, int i, int i2) {
                DXNewVideoView.this.showCoverImageView();
                DXNewVideoView.this.showPlayerBtn();
                DXNewVideoView.this.pauseVideo();
                if (DXNewVideoView.this.tsVideoStatusCallback != null) {
                    DXNewVideoView.this.tsVideoStatusCallback.onPlayError();
                }
            }

            public void onMediaInfo(IMediaPlayer iMediaPlayer, long j, long j2, long j3, Object obj) {
                if (j == 12100) {
                    DXNewVideoView.this.hideCoverImageView();
                    DXNewVideoView.this.hidePlayerBtn();
                    if (DinamicXEngine.isDebug()) {
                        Log.e("dx_video_cost", "cost:" + (System.currentTimeMillis() - DXNewVideoView.this.startTime));
                    }
                }
            }

            public void onMediaComplete() {
                if (DXNewVideoView.this.tbPlayerInstance != null && DXNewVideoView.this.tbPlayerInstance.getLongProperty(1500) == 4) {
                    DXNewVideoView.this.showCoverImageView();
                    DXNewVideoView.this.showPlayerBtn();
                }
                if (DXNewVideoView.this.tsVideoStatusCallback != null) {
                    DXNewVideoView.this.tsVideoStatusCallback.onPlayCompleted();
                }
            }

            public void onMediaProgressChanged(int i, int i2, int i3) {
                DXVideoViewWidgetNode dXVideoViewWidgetNode;
                Object tag = DXNewVideoView.this.getTag(DXWidgetNode.TAG_WIDGET_NODE);
                if (tag instanceof DXWidgetNode) {
                    DXWidgetNode dXWidgetNode = (DXWidgetNode) tag;
                    if (!(dXWidgetNode instanceof DXVideoViewWidgetNode) || (dXVideoViewWidgetNode = (DXVideoViewWidgetNode) dXWidgetNode.getReferenceNode()) == null) {
                        return;
                    }
                    dXVideoViewWidgetNode.onVideoProgressChanged(i, i2, i3);
                }
            }
        };
        init(context);
    }

    public DXNewVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isLoop = false;
        this.mMuted = false;
        this.mCanPlay = true;
        this.mAutoControl = true;
        this.hideIconOnStop = false;
        this.mScaleType = 1;
        this.coverImageScaleType = 1;
        this.viewEnable = true;
        this.enablePlayControl = false;
        this.layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.handler = new Handler(Looper.getMainLooper());
        this.startTime = 0L;
        this.progressInterval = -1;
        this.idwVideoLifecycleListener = new IMediaPlayLifecycleListener() { // from class: com.taobao.android.dinamicx.widget.video.DXNewVideoView.7
            public void onMediaClose() {
            }

            public void onMediaPause(boolean z) {
            }

            public void onMediaPlay() {
            }

            public void onMediaPrepared(IMediaPlayer iMediaPlayer) {
            }

            public void onMediaScreenChanged(MediaPlayScreenType mediaPlayScreenType) {
            }

            public void onMediaSeekTo(int i2) {
            }

            public void onMediaStart() {
            }

            public void onMediaError(IMediaPlayer iMediaPlayer, int i2, int i22) {
                DXNewVideoView.this.showCoverImageView();
                DXNewVideoView.this.showPlayerBtn();
                DXNewVideoView.this.pauseVideo();
                if (DXNewVideoView.this.tsVideoStatusCallback != null) {
                    DXNewVideoView.this.tsVideoStatusCallback.onPlayError();
                }
            }

            public void onMediaInfo(IMediaPlayer iMediaPlayer, long j, long j2, long j3, Object obj) {
                if (j == 12100) {
                    DXNewVideoView.this.hideCoverImageView();
                    DXNewVideoView.this.hidePlayerBtn();
                    if (DinamicXEngine.isDebug()) {
                        Log.e("dx_video_cost", "cost:" + (System.currentTimeMillis() - DXNewVideoView.this.startTime));
                    }
                }
            }

            public void onMediaComplete() {
                if (DXNewVideoView.this.tbPlayerInstance != null && DXNewVideoView.this.tbPlayerInstance.getLongProperty(1500) == 4) {
                    DXNewVideoView.this.showCoverImageView();
                    DXNewVideoView.this.showPlayerBtn();
                }
                if (DXNewVideoView.this.tsVideoStatusCallback != null) {
                    DXNewVideoView.this.tsVideoStatusCallback.onPlayCompleted();
                }
            }

            public void onMediaProgressChanged(int i2, int i22, int i3) {
                DXVideoViewWidgetNode dXVideoViewWidgetNode;
                Object tag = DXNewVideoView.this.getTag(DXWidgetNode.TAG_WIDGET_NODE);
                if (tag instanceof DXWidgetNode) {
                    DXWidgetNode dXWidgetNode = (DXWidgetNode) tag;
                    if (!(dXWidgetNode instanceof DXVideoViewWidgetNode) || (dXVideoViewWidgetNode = (DXVideoViewWidgetNode) dXWidgetNode.getReferenceNode()) == null) {
                        return;
                    }
                    dXVideoViewWidgetNode.onVideoProgressChanged(i2, i22, i3);
                }
            }
        };
        init(context);
    }

    private void init(Context context) {
        this.mContext = context;
        try {
            ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(this);
        } catch (Throwable th) {
            DXLog.m78474e(TAG, "registerActivityLifecycleCallbacks", th);
        }
        addVideoSurfaceView();
        initDWInstanceBuilder();
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void setClickListenerControlPlay(boolean z) {
        this.viewEnable = z;
        if (z) {
            setOnClickListener(new View.OnClickListener() { // from class: com.taobao.android.dinamicx.widget.video.DXNewVideoView.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    DXNewVideoView.this.responseOnClick();
                }
            });
        } else {
            setOnClickListener(null);
        }
    }

    private void addVideoSurfaceView() {
        TUrlImageView tUrlImageView = new TUrlImageView(getContext());
        this.coverImageView = tUrlImageView;
        tUrlImageView.setWhenNullClearImg(true);
        this.coverImageView.setAutoRelease(false);
        this.coverImageView.enableSizeInLayoutParams(true);
        validateCoverImageScaleType();
        View viewInflate = LayoutInflater.from(getContext()).inflate(C20180R.layout.dx_video_view_extend, (ViewGroup) this, false);
        this.ivPlayButton = (TUrlImageView) viewInflate.findViewById(C20180R.id.iv_play_btn);
        addView(this.coverImageView, this.layoutParams);
        addView(viewInflate, this.layoutParams);
        this.ivPlayButton.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.android.dinamicx.widget.video.DXNewVideoView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DXNewVideoView.this.responseOnClick();
            }
        });
    }

    private void validateCoverImageScaleType() {
        TUrlImageView tUrlImageView = this.coverImageView;
        if (tUrlImageView != null) {
            int i = this.coverImageScaleType;
            if (i == 0) {
                tUrlImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            } else if (i == 2) {
                tUrlImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            } else {
                tUrlImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            }
        }
    }

    private void initDWInstanceBuilder() {
        TBPlayerInstance.TBPlayerInfo tBPlayerInfo = new TBPlayerInstance.TBPlayerInfo();
        this.tbPlayerInfo = tBPlayerInfo;
        tBPlayerInfo.mLocalVideo = false;
    }

    private void makeDWInstance() {
        if (!TextUtils.isEmpty(this.mVideoId)) {
            this.tbPlayerInfo.mVideoId = this.mVideoId;
            this.tbPlayerInfo.mVideoSource = "TBVideo";
            this.instanceIdentifier = this.mVideoId;
        } else {
            this.tbPlayerInfo.mVideoUrl = this.mVideoUrl;
            this.tbPlayerInfo.mVideoSource = "NonTBVideo";
            this.instanceIdentifier = String.valueOf(this.mVideoUrl.hashCode());
        }
        this.tbPlayerInfo.mVideoAspectRatio = changeAspectRatio(this.mScaleType);
        this.tbPlayerInfo.mWidth = this.videoWidth;
        this.tbPlayerInfo.mHeight = this.videoHeight;
        this.tbPlayerInfo.mMute = this.mMuted;
        this.tbPlayerInfo.mPlayScenes = this.bizId;
        this.tbPlayerInfo.mSubBusinessType = this.subBusinessId;
        this.tbPlayerInfo.mLoop = this.isLoop;
        this.tbPlayerInfo.mActivity = (Activity) this.mContext;
        this.tbPlayerInfo.mFirstRenderAdapter = new FirstRenderAdapter() { // from class: com.taobao.android.dinamicx.widget.video.DXNewVideoView.3
            public long getStartTime() {
                return DXNewVideoView.this.startTime;
            }
        };
        if (!TextUtils.isEmpty(this.subBusinessId)) {
            if (this.tbPlayerInfo.mPlayExpUtParams == null) {
                this.tbPlayerInfo.mPlayExpUtParams = new HashMap();
            }
            HashMap map = new HashMap();
            map.put("vod_scenario", this.bizId);
            this.tbPlayerInfo.mPlayExpUtParams.putAll(map);
        }
        if (this.progressInterval > 0) {
            if (this.tbPlayerInfo.mPlayExpUtParams == null) {
                this.tbPlayerInfo.mPlayExpUtParams = new HashMap();
            }
            HashMap map2 = new HashMap();
            map2.put("_progressTime", String.valueOf(this.progressInterval));
            this.tbPlayerInfo.mPlayExpUtParams.putAll(map2);
        }
        if (!TextUtils.isEmpty(this.passOnTrack)) {
            HashMap map3 = new HashMap();
            try {
                Object obj = JSON.parse(this.passOnTrack);
                if (obj instanceof Map) {
                    map3.putAll((Map) obj);
                }
            } catch (Throwable unused) {
                if (map3.isEmpty()) {
                }
                this.tbPlayerInfo.mUtParams.putAll(map3);
            }
            if (map3.isEmpty()) {
                map3.put("passOnTrack", this.passOnTrack);
            }
            this.tbPlayerInfo.mUtParams.putAll(map3);
        }
        this.tbPlayerInfo.mVideoLifeCycleListener = this.idwVideoLifecycleListener;
        TBPlayerInstance tBPlayerInstanceCreate = TBPlayerInstance.TBPlayerCreator.create("", this.tbPlayerInfo);
        this.tbPlayerInstance = tBPlayerInstanceCreate;
        if (tBPlayerInstanceCreate.getPlayerView() != null) {
            this.tbPlayerInstance.getPlayerView().setTag(C20180R.id.dx_video_player_instance_identifier, this.instanceIdentifier);
        }
        post(new Runnable() { // from class: com.taobao.android.dinamicx.widget.video.DXNewVideoView.4
            @Override // java.lang.Runnable
            public void run() {
                if (DXNewVideoView.this.tbPlayerInstance == null || DXNewVideoView.this.tbPlayerInstance.getPlayerView() == null) {
                    return;
                }
                ViewParent parent = DXNewVideoView.this.tbPlayerInstance.getPlayerView().getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(DXNewVideoView.this.tbPlayerInstance.getPlayerView());
                }
                DXNewVideoView dXNewVideoView = DXNewVideoView.this;
                dXNewVideoView.addView(dXNewVideoView.tbPlayerInstance.getPlayerView(), 0, DXNewVideoView.this.layoutParams);
            }
        });
    }

    private DWAspectRatio changeAspectRatio(int i) {
        if (i == 0) {
            return DWAspectRatio.DW_FIT_X_Y;
        }
        if (i == 2) {
            return DWAspectRatio.DW_CENTER_CROP;
        }
        return DWAspectRatio.DW_FIT_CENTER;
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void setCustomerPlayIcon(DXWidgetNode dXWidgetNode) {
        this.mCustomerPlayIcon = dXWidgetNode;
        if (dXWidgetNode != null) {
            this.ivPlayButton.setVisibility(8);
        } else {
            this.ivPlayButton.setVisibility(0);
        }
    }

    private View getCustomerPlayIconView() {
        DXWidgetNode dXWidgetNode = this.mCustomerPlayIcon;
        if (dXWidgetNode == null) {
            return null;
        }
        View nativeView = dXWidgetNode.getDXRuntimeContext().getNativeView();
        if (this.viewEnable && nativeView != null && !nativeView.hasOnClickListeners()) {
            nativeView.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.android.dinamicx.widget.video.DXNewVideoView.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    DXNewVideoView.this.responseOnClick();
                }
            });
        }
        return nativeView;
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void setVideoUrl(String str) {
        if (!TextUtils.isEmpty(this.mVideoUrl) && !this.mVideoUrl.equals(str) && this.manualPause) {
            this.manualPause = false;
        }
        this.mVideoUrl = str;
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public boolean isMuted() {
        return this.mMuted;
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void setVideoId(String str) {
        this.mVideoId = str;
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void setCoverImage(String str) {
        TUrlImageView tUrlImageView = this.coverImageView;
        if (tUrlImageView != null) {
            tUrlImageView.animate().cancel();
            this.coverImageView.setAlpha(1.0f);
            this.coverImageView.setVisibility(0);
            this.coverImageView.setImageUrl(str);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void setCoverImageScaleType(int i) {
        this.coverImageScaleType = i;
        validateCoverImageScaleType();
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void setPlayButtonImage(String str) {
        TUrlImageView tUrlImageView = (TUrlImageView) findViewById(C20180R.id.iv_play_btn);
        this.ivPlayButton = tUrlImageView;
        if (tUrlImageView != null) {
            tUrlImageView.setImageUrl(str);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void setLooping(boolean z) {
        this.isLoop = z;
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void setMuted(boolean z) {
        this.mMuted = z;
        TBPlayerInstance tBPlayerInstance = this.tbPlayerInstance;
        if (tBPlayerInstance != null) {
            tBPlayerInstance.mute(z);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void setAutoControl(boolean z) {
        this.mAutoControl = z;
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void canPlay(boolean z) {
        this.mCanPlay = z;
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void setScaleType(int i) {
        this.mScaleType = i;
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void setVideoSize(int i, int i2) {
        this.videoWidth = i;
        this.videoHeight = i2;
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void setPassOnTrack(String str) {
        this.passOnTrack = str;
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void setITSVideoStatusCallback(DXVideoViewInterface.IVideoStatusCallback iVideoStatusCallback) {
        this.tsVideoStatusCallback = iVideoStatusCallback;
        TBPlayerInstance tBPlayerInstance = this.tbPlayerInstance;
        if (tBPlayerInstance == null || tBPlayerInstance.getPlayerView() == null) {
            return;
        }
        this.tbPlayerInstance.getPlayerView().setTag(C20180R.id.dx_video_player_control, iVideoStatusCallback);
    }

    public void triggerPlayEvent(boolean z) {
        Object tag = getTag(C20180R.id.dx_video_player_event);
        if (tag instanceof DXVideoViewInterface.IVideoPlayEventListener) {
            ((DXVideoViewInterface.IVideoPlayEventListener) tag).onVideoStartPlayEvent(hasPermission(), z);
        }
    }

    public void validateInstanceIdentifier() {
        if (!TextUtils.isEmpty(this.mVideoId)) {
            this.instanceIdentifier = this.mVideoId;
            return;
        }
        String str = this.mVideoUrl;
        if (str != null) {
            this.instanceIdentifier = String.valueOf(str.hashCode());
        }
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void playVideo() {
        playVideo(false);
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void playVideo(boolean z) {
        TBPlayerInstance tBPlayerInstance;
        this.startTime = System.currentTimeMillis();
        validateInstanceIdentifier();
        if (!this.mCanPlay || TextUtils.isEmpty(this.instanceIdentifier) || this.manualPause) {
            showPlayerBtn();
            showCoverImageView();
            pauseVideo();
            return;
        }
        prepareInstance();
        if (!this.isAttachedToWindow || (tBPlayerInstance = this.tbPlayerInstance) == null || tBPlayerInstance.getLongProperty(1500) == 1) {
            return;
        }
        if (this.tbPlayerInstance.getLongProperty(1500) == 2) {
            hideCoverImageView();
            hidePlayerBtn();
            this.tbPlayerInstance.start();
            triggerPlayEvent(true);
            return;
        }
        this.tbPlayerInstance.start();
        triggerPlayEvent(false);
    }

    private void prepareInstance() {
        validateInstanceIdentifier();
        TBPlayerInstance tBPlayerInstance = this.tbPlayerInstance;
        boolean z = tBPlayerInstance == null || tBPlayerInstance.getPlayerView() == null;
        if (!z && !this.instanceIdentifier.equals(this.tbPlayerInstance.getPlayerView().getTag(C20180R.id.dx_video_player_instance_identifier))) {
            if (isPlaying()) {
                this.tbPlayerInstance.pause();
            }
            removeView(this.tbPlayerInstance.getPlayerView());
            showCoverImageView();
            this.tbPlayerInstance.destroy(0L);
        } else if (!z) {
            return;
        }
        makeDWInstance();
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void pauseVideo() {
        TBPlayerInstance tBPlayerInstance = this.tbPlayerInstance;
        if (tBPlayerInstance != null) {
            tBPlayerInstance.pause();
        }
        showPlayerBtn();
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void destroyVideo() {
        showPlayerBtn();
        showCoverImageView();
        TBPlayerInstance tBPlayerInstance = this.tbPlayerInstance;
        if (tBPlayerInstance != null) {
            if (tBPlayerInstance.getPlayerView() != null) {
                removeView(this.tbPlayerInstance.getPlayerView());
            }
            this.tbPlayerInstance.destroy(0L);
            this.tbPlayerInstance = null;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void responseOnClick() {
        if (isPlaying()) {
            this.manualPause = true;
            pauseVideo();
        } else {
            this.manualPause = false;
            playVideo();
        }
    }

    public void showPlayerBtn() {
        View customerPlayIconView = getCustomerPlayIconView();
        if (customerPlayIconView == null) {
            customerPlayIconView = this.ivPlayButton;
        }
        if (customerPlayIconView == null || customerPlayIconView.getVisibility() == 0) {
            return;
        }
        if (!this.manualPause && this.hideIconOnStop) {
            customerPlayIconView.setVisibility(8);
        } else {
            customerPlayIconView.setVisibility(0);
        }
    }

    public void hidePlayerBtn() {
        View customerPlayIconView = getCustomerPlayIconView();
        if (customerPlayIconView == null) {
            customerPlayIconView = this.ivPlayButton;
        }
        if (customerPlayIconView == null || customerPlayIconView.getVisibility() == 8) {
            return;
        }
        customerPlayIconView.setVisibility(8);
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void setHideIconOnStop(boolean z) {
        this.hideIconOnStop = z;
        if (z) {
            hidePlayerBtn();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCoverImageView() {
        TUrlImageView tUrlImageView = this.coverImageView;
        if (tUrlImageView != null) {
            tUrlImageView.animate().cancel();
            this.coverImageView.setAlpha(1.0f);
            this.handler.removeCallbacksAndMessages(null);
            this.coverImageView.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideCoverImageView() {
        TUrlImageView tUrlImageView = this.coverImageView;
        if (tUrlImageView == null || tUrlImageView.getVisibility() == 8) {
            return;
        }
        this.coverImageView.animate().alpha(0.0f).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: com.taobao.android.dinamicx.widget.video.DXNewVideoView.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (DXNewVideoView.this.coverImageView != null) {
                    DXNewVideoView.this.coverImageView.setVisibility(8);
                }
            }
        }).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isAttachedToWindow = true;
        if (this.mAutoControl && hasPermission() && !this.enablePlayControl) {
            playVideo();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.isAttachedToWindow = false;
        if (!this.mAutoControl || this.enablePlayControl) {
            return;
        }
        pauseVideo();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (this.mContext != activity) {
            if (!TextUtils.equals(TBMainHost.get().getSimpleName(), activity.getLocalClassName())) {
                return;
            }
            Context context = this.mContext;
            if (context != context.getApplicationContext()) {
                return;
            }
        }
        TBPlayerInstance tBPlayerInstance = this.tbPlayerInstance;
        if (tBPlayerInstance != null) {
            tBPlayerInstance.destroy(0L);
        }
        try {
            ((Application) this.mContext.getApplicationContext()).unregisterActivityLifecycleCallbacks(this);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public boolean isPlaying() {
        TBPlayerInstance tBPlayerInstance = this.tbPlayerInstance;
        return tBPlayerInstance != null && tBPlayerInstance.getLongProperty(1500) == 1;
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void setPlayIgnoreNetwork(boolean z) {
        this.playIgnoreNetwork = z;
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void setEnablePlayControl(boolean z) {
        this.enablePlayControl = z;
    }

    public void preRender() {
        prepareInstance();
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void prepareToFirstFrame() {
        TBPlayerInstance tBPlayerInstance = this.tbPlayerInstance;
        if (tBPlayerInstance != null) {
            tBPlayerInstance.prepareToFirstFrame();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void seekTo(int i) {
        TBPlayerInstance tBPlayerInstance = this.tbPlayerInstance;
        if (tBPlayerInstance != null) {
            tBPlayerInstance.seekTo(i, false);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void setSubBusinessId(String str) {
        this.subBusinessId = str;
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void setBizId(String str) {
        this.bizId = str;
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void setProgressInterval(int i) {
        this.progressInterval = i;
    }
}
