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
import com.taobao.avplayer.DWConfigAdapter;
import com.taobao.avplayer.DWConfigParamsAdapter;
import com.taobao.avplayer.DWInstance;
import com.taobao.avplayer.DWNetworkAdapter;
import com.taobao.avplayer.DWUserInfoAdapter;
import com.taobao.avplayer.DWUserTrackAdapter;
import com.taobao.avplayer.DWVideoScreenType;
import com.taobao.avplayer.IDWVideoLifecycleListener2;
import com.taobao.avplayer.common.IDWRootViewClickListener;
import com.taobao.tao.TBMainHost;
import com.taobao.uikit.extend.feature.view.TUrlImageView;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXVideoView extends FrameLayout implements IDWVideoLifecycleListener2, Application.ActivityLifecycleCallbacks, DXVideoViewInterface {
    private static final String TAG = "TSSingletonVideoView";
    private int backGroundColor;
    private String bizId;
    private int coverImageScaleType;
    private TUrlImageView coverImageView;
    private DWInstance dwInstance;
    private DWInstance.Builder dwInstanceBuilder;
    private boolean enablePlayControl;
    Handler handler;
    private boolean hideIconOnStop;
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

    public void onVideoClose() {
    }

    public void onVideoPlay() {
    }

    public void onVideoPrepared(Object obj) {
    }

    public void onVideoScreenChanged(DWVideoScreenType dWVideoScreenType) {
    }

    public void onVideoSeekTo(int i) {
    }

    public void onVideoStart() {
    }

    public DXVideoView(Context context) {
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
        this.backGroundColor = 0;
        init(context);
    }

    public DXVideoView(Context context, AttributeSet attributeSet) {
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
        this.backGroundColor = 0;
        init(context);
    }

    public DXVideoView(Context context, AttributeSet attributeSet, int i) {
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
        this.backGroundColor = 0;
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
            setOnClickListener(new View.OnClickListener() { // from class: com.taobao.android.dinamicx.widget.video.DXVideoView.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    DXVideoView.this.responseOnClick();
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
        this.ivPlayButton.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.android.dinamicx.widget.video.DXVideoView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DXVideoView.this.responseOnClick();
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
        DWInstance.Builder builder = new DWInstance.Builder((Activity) this.mContext);
        this.dwInstanceBuilder = builder;
        builder.setLocalVideo(false);
        this.dwInstanceBuilder.setNeedSmallWindow(false);
        this.dwInstanceBuilder.setNeedVideoCache(true);
        this.dwInstanceBuilder.hiddenPlayingIcon(true);
        this.dwInstanceBuilder.hiddenMiniProgressBar(true);
        this.dwInstanceBuilder.hiddenGestureView(true);
        this.dwInstanceBuilder.hiddenNetworkErrorView(true);
        this.dwInstanceBuilder.hiddenPlayErrorView(true);
        this.dwInstanceBuilder.hiddenLoading(true);
        this.dwInstanceBuilder.hiddenToastView(true);
        this.dwInstanceBuilder.hiddenThumbnailPlayBtn(true);
        this.dwInstanceBuilder.setIDWUserTrackAdapter(new DWUserTrackAdapter());
        this.dwInstanceBuilder.setUserInfoAdapter(new DWUserInfoAdapter());
        this.dwInstanceBuilder.setConfigParamsAdapter(new DWConfigParamsAdapter());
        this.dwInstanceBuilder.setConfigAdapter(new DWConfigAdapter());
    }

    private void makeDWInstance() {
        if (!TextUtils.isEmpty(this.mVideoId)) {
            this.dwInstanceBuilder.setIDWNetworkAdapter(new DWNetworkAdapter());
            this.dwInstanceBuilder.setVideoId(this.mVideoId);
            this.dwInstanceBuilder.setVideoSource("TBVideo");
            this.instanceIdentifier = this.mVideoId;
        } else {
            this.dwInstanceBuilder.setVideoUrl(this.mVideoUrl);
            this.dwInstanceBuilder.setVideoSource("NonTBVideo");
            this.instanceIdentifier = String.valueOf(this.mVideoUrl.hashCode());
        }
        this.dwInstanceBuilder.setVideoAspectRatio(changeAspectRatio(this.mScaleType));
        this.dwInstanceBuilder.setWidth(this.videoWidth);
        this.dwInstanceBuilder.setHeight(this.videoHeight);
        this.dwInstanceBuilder.setMute(this.mMuted);
        this.dwInstanceBuilder.setPlayScenes(this.bizId);
        this.dwInstanceBuilder.setBizCode(this.subBusinessId);
        this.dwInstanceBuilder.setVideoLoop(this.isLoop);
        DWInstance dWInstanceCreate = this.dwInstanceBuilder.create();
        this.dwInstance = dWInstanceCreate;
        dWInstanceCreate.setFirstRenderAdapter(new FirstRenderAdapter() { // from class: com.taobao.android.dinamicx.widget.video.DXVideoView.3
            public long getStartTime() {
                return DXVideoView.this.startTime;
            }
        });
        if (this.dwInstance.getView() != null) {
            this.dwInstance.getView().setTag(C20180R.id.dx_video_player_instance_identifier, this.instanceIdentifier);
        }
        if (!TextUtils.isEmpty(this.subBusinessId)) {
            HashMap map = new HashMap();
            map.put("vod_scenario", this.bizId);
            this.dwInstance.addPlayExpUtParams(map);
        }
        if (this.progressInterval > 0) {
            HashMap map2 = new HashMap();
            map2.put("_progressTime", String.valueOf(this.progressInterval));
            this.dwInstance.addCustomParams(map2);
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
                this.dwInstance.addUtParams(map3);
            }
            if (map3.isEmpty()) {
                map3.put("passOnTrack", this.passOnTrack);
            }
            this.dwInstance.addUtParams(map3);
        }
        this.dwInstance.hideController();
        this.dwInstance.setVideoLifecycleListener2(this);
        this.dwInstance.setVideoBackgroundColor(this.backGroundColor);
        if (this.viewEnable) {
            this.dwInstance.setRootViewClickListener(new IDWRootViewClickListener() { // from class: com.taobao.android.dinamicx.widget.video.DXVideoView.4
                public boolean hook() {
                    DXVideoView.this.performClick();
                    return false;
                }
            });
        } else {
            this.dwInstance.setRootViewClickListener((IDWRootViewClickListener) null);
        }
        post(new Runnable() { // from class: com.taobao.android.dinamicx.widget.video.DXVideoView.5
            @Override // java.lang.Runnable
            public void run() {
                if (DXVideoView.this.dwInstance == null || DXVideoView.this.dwInstance.getView() == null) {
                    return;
                }
                ViewParent parent = DXVideoView.this.dwInstance.getView().getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(DXVideoView.this.dwInstance.getView());
                }
                DXVideoView dXVideoView = DXVideoView.this;
                dXVideoView.addView(dXVideoView.dwInstance.getView(), 0, DXVideoView.this.layoutParams);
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
            nativeView.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.android.dinamicx.widget.video.DXVideoView.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    DXVideoView.this.responseOnClick();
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
        DWInstance dWInstance = this.dwInstance;
        if (dWInstance != null) {
            dWInstance.mute(z);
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
        DWInstance dWInstance = this.dwInstance;
        if (dWInstance == null || dWInstance.getView() == null) {
            return;
        }
        this.dwInstance.getView().setTag(C20180R.id.dx_video_player_control, iVideoStatusCallback);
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
        this.startTime = System.currentTimeMillis();
        validateInstanceIdentifier();
        if (!this.mCanPlay || TextUtils.isEmpty(this.instanceIdentifier) || this.manualPause) {
            showPlayerBtn();
            showCoverImageView();
            pauseVideo();
            return;
        }
        prepareInstance();
        if (this.isAttachedToWindow) {
            if (z && !hasPermission()) {
                this.dwInstance.preDownload(1);
                return;
            }
            DWInstance dWInstance = this.dwInstance;
            if (dWInstance == null || dWInstance.getVideoState() == 1) {
                return;
            }
            if (this.dwInstance.getVideoState() == 2) {
                hideCoverImageView();
                hidePlayerBtn();
                this.dwInstance.playVideo();
                triggerPlayEvent(true);
                return;
            }
            this.dwInstance.start();
            triggerPlayEvent(false);
        }
    }

    private void prepareInstance() {
        validateInstanceIdentifier();
        DWInstance dWInstance = this.dwInstance;
        boolean z = dWInstance == null || dWInstance.getView() == null;
        if (!z && !this.instanceIdentifier.equals(this.dwInstance.getView().getTag(C20180R.id.dx_video_player_instance_identifier))) {
            if (isPlaying()) {
                this.dwInstance.pauseVideo();
            }
            removeView(this.dwInstance.getView());
            showCoverImageView();
            this.dwInstance.destroy();
        } else if (!z) {
            return;
        }
        makeDWInstance();
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void pauseVideo() {
        DWInstance dWInstance = this.dwInstance;
        if (dWInstance != null) {
            dWInstance.pauseVideo();
        }
        showPlayerBtn();
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void destroyVideo() {
        showPlayerBtn();
        showCoverImageView();
        DWInstance dWInstance = this.dwInstance;
        if (dWInstance != null) {
            if (dWInstance.getView() != null) {
                removeView(this.dwInstance.getView());
            }
            this.dwInstance.destroy();
            this.dwInstance = null;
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

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void setBackGroundColor(int i) {
        this.backGroundColor = i;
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

    private void showCoverImageView() {
        TUrlImageView tUrlImageView = this.coverImageView;
        if (tUrlImageView != null) {
            tUrlImageView.animate().cancel();
            this.coverImageView.setAlpha(1.0f);
            this.handler.removeCallbacksAndMessages(null);
            this.coverImageView.setVisibility(0);
        }
    }

    private void hideCoverImageView() {
        TUrlImageView tUrlImageView = this.coverImageView;
        if (tUrlImageView == null || tUrlImageView.getVisibility() == 8) {
            return;
        }
        this.coverImageView.animate().alpha(0.0f).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: com.taobao.android.dinamicx.widget.video.DXVideoView.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (DXVideoView.this.coverImageView != null) {
                    DXVideoView.this.coverImageView.setVisibility(8);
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
        DWInstance dWInstance = this.dwInstance;
        if (dWInstance != null) {
            dWInstance.destroy();
        }
        try {
            ((Application) this.mContext.getApplicationContext()).unregisterActivityLifecycleCallbacks(this);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public boolean isPlaying() {
        DWInstance dWInstance = this.dwInstance;
        return dWInstance != null && dWInstance.getVideoState() == 1;
    }

    public void onVideoPause(boolean z) {
        showPlayerBtn();
    }

    public void onVideoError(Object obj, int i, int i2) {
        showCoverImageView();
        showPlayerBtn();
        pauseVideo();
        DXVideoViewInterface.IVideoStatusCallback iVideoStatusCallback = this.tsVideoStatusCallback;
        if (iVideoStatusCallback != null) {
            iVideoStatusCallback.onPlayError();
        }
    }

    public void onVideoInfo(Object obj, long j, long j2, long j3, Object obj2) {
        if (j == 12100) {
            hideCoverImageView();
            hidePlayerBtn();
            if (DinamicXEngine.isDebug()) {
                Log.e("dx_video_cost", "cost:" + (System.currentTimeMillis() - this.startTime));
            }
        }
    }

    public void onVideoComplete() {
        DWInstance dWInstance = this.dwInstance;
        if (dWInstance != null && dWInstance.getVideoState() == 4) {
            showCoverImageView();
            showPlayerBtn();
        }
        DXVideoViewInterface.IVideoStatusCallback iVideoStatusCallback = this.tsVideoStatusCallback;
        if (iVideoStatusCallback != null) {
            iVideoStatusCallback.onPlayCompleted();
        }
    }

    public void onVideoProgressChanged(int i, int i2, int i3) {
        DXVideoViewWidgetNode dXVideoViewWidgetNode;
        Object tag = getTag(DXWidgetNode.TAG_WIDGET_NODE);
        if (tag instanceof DXWidgetNode) {
            DXWidgetNode dXWidgetNode = (DXWidgetNode) tag;
            if (!(dXWidgetNode instanceof DXVideoViewWidgetNode) || (dXVideoViewWidgetNode = (DXVideoViewWidgetNode) dXWidgetNode.getReferenceNode()) == null) {
                return;
            }
            dXVideoViewWidgetNode.onVideoProgressChanged(i, i2, i3);
        }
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
        DWInstance dWInstance = this.dwInstance;
        if (dWInstance != null) {
            dWInstance.prepareToFirstFrame();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface
    public void seekTo(int i) {
        DWInstance dWInstance = this.dwInstance;
        if (dWInstance != null) {
            dWInstance.seekTo(i);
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
