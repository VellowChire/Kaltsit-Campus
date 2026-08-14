package com.taobao.android.dinamicx.widget.video;

import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.videoc.core.IDXVideoController;
import com.taobao.android.dinamicx.videoc.core.listener.IDXVideoListener;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;
import com.taobao.android.dinamicx.widget.IDXNodePropProvider;
import com.taobao.android.dinamicx.widget.video.DXVideoProgressView;
import com.taobao.android.dinamicx.widget.video.DXVideoViewInterface;
import com.taobao.android.p1463tb.C20180R;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class DXVideoViewWidgetNode extends DXWidgetNode implements IDXNodePropProvider, IDXVideoListener {
    public static final long DXVIDEOVIEW_BUSINESSID = 6324682256668551971L;
    public static final long DXVIDEOVIEW_CANPLAY = 4728577732966363983L;
    public static final long DXVIDEOVIEW_CONTROLMODE = -5617586525335578991L;
    public static final int DXVIDEOVIEW_CONTROLMODE_AUTO = 0;
    public static final int DXVIDEOVIEW_CONTROLMODE_MANUAL = 1;
    public static final int DXVIDEOVIEW_CONTROLMODE_PLAYCONTROL = 2;
    public static final long DXVIDEOVIEW_COVERSCALETYPE = -2261513180223804489L;
    public static final int DXVIDEOVIEW_COVERSCALETYPE_CENTERCROP = 2;
    public static final int DXVIDEOVIEW_COVERSCALETYPE_FITCENTER = 0;
    public static final int DXVIDEOVIEW_COVERSCALETYPE_FITXY = 1;
    public static final long DXVIDEOVIEW_COVERURL = 1756289496339923034L;
    public static final long DXVIDEOVIEW_ENABLEPREPARETOFIRSTFRAME = 969596831546698501L;
    public static final long DXVIDEOVIEW_HIDDENICONONSTOP = 2254251221971377256L;
    public static final long DXVIDEOVIEW_ICONID = 9418897494345820L;
    public static final long DXVIDEOVIEW_IGNORENETWORK = 9075198007090888571L;
    public static final long DXVIDEOVIEW_LOOP = 35880685214L;
    public static final long DXVIDEOVIEW_MUTE = 36176011951L;
    public static final long DXVIDEOVIEW_ONACTION = -8545689907459660475L;
    public static final long DXVIDEOVIEW_ONTIMEUPDATED = 1082484218474589760L;
    public static final long DXVIDEOVIEW_ONVIDEOERROR = 7340625222798644714L;
    public static final long DXVIDEOVIEW_ONVIDEOSTART = 7340629229134476526L;
    public static final long DXVIDEOVIEW_ONVIDEOSTOP = -7567658013608852091L;
    public static final long DXVIDEOVIEW_PASSONTRACK = -5458098620721369484L;
    public static final long DXVIDEOVIEW_PROGRESSBARID = -8545689907459660476L;
    public static final long DXVIDEOVIEW_PROGRESSINTERVAL = -1950664219134012726L;
    public static final long DXVIDEOVIEW_SCALETYPE = 1015096712691932083L;
    public static final int DXVIDEOVIEW_SCALETYPE_CENTERCROP = 2;
    public static final int DXVIDEOVIEW_SCALETYPE_FITCENTER = 0;
    public static final int DXVIDEOVIEW_SCALETYPE_FITXY = 1;
    public static final long DXVIDEOVIEW_SUBBUSINESSID = 5688343922917753936L;
    public static final long DXVIDEOVIEW_VIDEOID = 5435952498458972235L;
    public static final long DXVIDEOVIEW_VIDEOURL = 7344459856848172626L;
    public static final long DXVIDEOVIEW_VIDEOVIEW = -4556233998858362981L;
    public static final String VIEW_TAT = "ts_video_view";
    private String businessId;
    private String coverUrl;
    private String passOnTrack;
    private String progressBarId;
    private DXProgressBarWidgetNode progressBarWidgetNode;
    private int progressInterval;
    private String subBusinessId;
    private String videoId;
    private String videoUrl;
    private boolean canPlay = true;
    private int controlMode = 0;
    private int coverScaleType = 0;
    private boolean enablePrepareToFirstFrame = false;
    private boolean hiddenIconOnStop = false;
    private boolean ignoreNetwork = false;
    private boolean loop = false;
    private boolean mute = false;
    private int scaleType = 0;
    private String iconId = "";
    private int backGroundColor = 0;
    private final DXVideoProgressView.VideoSeekToCallback videoSeekToCallback = new DXVideoProgressView.VideoSeekToCallback() { // from class: com.taobao.android.dinamicx.widget.video.DXVideoViewWidgetNode.1
        @Override // com.taobao.android.dinamicx.widget.video.DXVideoProgressView.VideoSeekToCallback
        public void seekTo(int i, double d) {
            if (DXVideoViewWidgetNode.this.progressBarWidgetNode != null) {
                DXVideoViewWidgetNode.this.progressBarWidgetNode.setValue(d);
            }
            DXVideoViewWidgetNode.this.seekTo(i);
        }
    };
    private final DXVideoViewInterface.IVideoPlayEventListener iVideoPlayEventListener = new DXVideoViewInterface.IVideoPlayEventListener() { // from class: com.taobao.android.dinamicx.widget.video.DXVideoViewWidgetNode.3
        @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface.IVideoPlayEventListener
        public void onVideoStartPlayEvent(boolean z, boolean z2) {
            DXEvent dXEvent = new DXEvent(DXVideoViewWidgetNode.DXVIDEOVIEW_ONVIDEOSTART);
            HashMap map = new HashMap();
            map.put("isPlayControlTrigger", DXExprVar.ofBool(z));
            map.put("isResumePlay", DXExprVar.ofBool(z2));
            map.put("videoIdentifier", DXExprVar.ofString(TextUtils.isEmpty(DXVideoViewWidgetNode.this.videoId) ? DXVideoViewWidgetNode.this.videoUrl : DXVideoViewWidgetNode.this.videoId));
            dXEvent.setArgs(map);
            DXVideoViewWidgetNode.this.postEvent(dXEvent);
        }
    };

    @Override // com.taobao.android.dinamicx.widget.IDXNodePropProvider
    public Object getNodePropByKey(String str) {
        if ("isPlaying".equals(str)) {
            KeyEvent.Callback nativeView = getDXRuntimeContext().getNativeView();
            if (nativeView instanceof DXVideoViewInterface) {
                return Boolean.valueOf(((DXVideoViewInterface) nativeView).isPlaying());
            }
            return Boolean.FALSE;
        }
        if (!"isMuted".equals(str)) {
            return null;
        }
        KeyEvent.Callback nativeView2 = getDXRuntimeContext().getNativeView();
        if (nativeView2 instanceof DXVideoViewInterface) {
            return Boolean.valueOf(((DXVideoViewInterface) nativeView2).isMuted());
        }
        return Boolean.FALSE;
    }

    @Override // com.taobao.android.dinamicx.videoc.core.listener.IDXVideoListener
    public void onCanPlay(@NonNull final IDXVideoController<?, IDXVideoListener> iDXVideoController, @NonNull final String str) {
        DXLog.m78477e("nov_video", "onCanPlay");
        playVideo(new DXVideoViewInterface.IVideoStatusCallback() { // from class: com.taobao.android.dinamicx.widget.video.DXVideoViewWidgetNode.2
            @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface.IVideoStatusCallback
            public boolean isPlayablePermissionGranted() {
                return true;
            }

            @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface.IVideoStatusCallback
            public void onPlayCompleted() {
                iDXVideoController.playNextVideo(DXVideoViewWidgetNode.this, str);
            }

            @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface.IVideoStatusCallback
            public void onPause() {
                iDXVideoController.playNextVideo(DXVideoViewWidgetNode.this, str);
            }

            @Override // com.taobao.android.dinamicx.widget.video.DXVideoViewInterface.IVideoStatusCallback
            public void onPlayError() {
                iDXVideoController.skipToNextVideo(DXVideoViewWidgetNode.this, str);
            }
        });
    }

    @Override // com.taobao.android.dinamicx.videoc.core.listener.IDXVideoListener
    public void onShouldStop(@NonNull IDXVideoController<?, IDXVideoListener> iDXVideoController, @NonNull String str) {
        DXLog.m78477e("nov_video", "onShouldStop");
        KeyEvent.Callback nativeView = getDXRuntimeContext().getNativeView();
        if (nativeView instanceof DXVideoViewInterface) {
            DXVideoViewInterface dXVideoViewInterface = (DXVideoViewInterface) nativeView;
            dXVideoViewInterface.setITSVideoStatusCallback(null);
            dXVideoViewInterface.destroyVideo();
            resetProgress();
        }
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(Object obj) {
            return new DXVideoViewWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(Object obj) {
        return new DXVideoViewWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        if (dXWidgetNode instanceof DXVideoViewWidgetNode) {
            super.onClone(dXWidgetNode, z);
            DXVideoViewWidgetNode dXVideoViewWidgetNode = (DXVideoViewWidgetNode) dXWidgetNode;
            this.controlMode = dXVideoViewWidgetNode.controlMode;
            this.canPlay = dXVideoViewWidgetNode.canPlay;
            this.coverScaleType = dXVideoViewWidgetNode.coverScaleType;
            this.coverUrl = dXVideoViewWidgetNode.coverUrl;
            this.loop = dXVideoViewWidgetNode.loop;
            this.mute = dXVideoViewWidgetNode.mute;
            this.scaleType = dXVideoViewWidgetNode.scaleType;
            this.videoId = dXVideoViewWidgetNode.videoId;
            this.videoUrl = dXVideoViewWidgetNode.videoUrl;
            this.hiddenIconOnStop = dXVideoViewWidgetNode.hiddenIconOnStop;
            this.ignoreNetwork = dXVideoViewWidgetNode.ignoreNetwork;
            this.enablePrepareToFirstFrame = dXVideoViewWidgetNode.enablePrepareToFirstFrame;
            this.progressBarId = dXVideoViewWidgetNode.progressBarId;
            this.subBusinessId = dXVideoViewWidgetNode.subBusinessId;
            this.progressInterval = dXVideoViewWidgetNode.progressInterval;
            this.iconId = dXVideoViewWidgetNode.iconId;
            this.progressBarWidgetNode = dXVideoViewWidgetNode.progressBarWidgetNode;
            this.businessId = dXVideoViewWidgetNode.businessId;
            this.passOnTrack = dXVideoViewWidgetNode.passOnTrack;
            this.backGroundColor = dXVideoViewWidgetNode.backGroundColor;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        View dXVideoView;
        if (DXConfigCenter.isSwitchVideoViewControl()) {
            dXVideoView = new DXNewVideoView(context);
        } else {
            dXVideoView = new DXVideoView(context);
        }
        dXVideoView.setTag(VIEW_TAT);
        return dXVideoView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        findProgressBarNode();
        if (view == 0) {
            return;
        }
        view.setTag(C20180R.id.dx_video_player_event, this.iVideoPlayEventListener);
        DXVideoViewInterface dXVideoViewInterface = (DXVideoViewInterface) view;
        DXWidgetNode dXWidgetNodeQueryRootWidgetNode = queryRootWidgetNode();
        if (TextUtils.isEmpty(this.iconId)) {
            dXVideoViewInterface.setPlayButtonImage("https://gw.alicdn.com/imgextra/i4/O1CN01JbjPoN1KKufxzJk3o_!!6000000001146-2-tps-192-192.png");
        } else {
            dXVideoViewInterface.setCustomerPlayIcon(dXWidgetNodeQueryRootWidgetNode.queryWidgetNodeByUserId(this.iconId));
        }
        dXVideoViewInterface.setBizId(TextUtils.isEmpty(this.businessId) ? "DXVideo" : this.businessId);
        dXVideoViewInterface.setSubBusinessId(TextUtils.isEmpty(this.subBusinessId) ? "" : this.subBusinessId);
        dXVideoViewInterface.setProgressInterval(this.progressInterval);
        dXVideoViewInterface.setVideoId(this.videoId);
        dXVideoViewInterface.setVideoUrl(this.videoUrl);
        dXVideoViewInterface.setCoverImageScaleType(this.coverScaleType);
        dXVideoViewInterface.setCoverImage(this.coverUrl);
        dXVideoViewInterface.setLooping(this.loop);
        dXVideoViewInterface.setMuted(this.mute);
        dXVideoViewInterface.canPlay(this.canPlay);
        dXVideoViewInterface.setScaleType(this.scaleType);
        dXVideoViewInterface.setVideoSize(getMeasuredWidth(), getMeasuredHeight());
        dXVideoViewInterface.setPassOnTrack(this.passOnTrack);
        dXVideoViewInterface.setHideIconOnStop(this.hiddenIconOnStop);
        dXVideoViewInterface.setPlayIgnoreNetwork(this.ignoreNetwork);
        dXVideoViewInterface.setClickListenerControlPlay(getEnabled() == 1);
        dXVideoViewInterface.setBackGroundColor(this.backGroundColor);
        if (this.enablePrepareToFirstFrame) {
            dXVideoViewInterface.prepareToFirstFrame();
        }
        int i = this.controlMode;
        if (i == 0) {
            dXVideoViewInterface.setEnablePlayControl(false);
            dXVideoViewInterface.setAutoControl(true);
            dXVideoViewInterface.playVideo(true);
        } else if (i == 2) {
            dXVideoViewInterface.setEnablePlayControl(true);
            dXVideoViewInterface.setAutoControl(false);
        } else {
            dXVideoViewInterface.setEnablePlayControl(false);
            dXVideoViewInterface.setAutoControl(false);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean onEvent(DXEvent dXEvent) {
        DXExprVar dXExprVar;
        if (dXEvent.getEventId() == DXVIDEOVIEW_ONACTION) {
            Map<String, DXExprVar> args = dXEvent.getArgs();
            if (args == null || (dXExprVar = args.get("action")) == null) {
                return true;
            }
            doAction(dXExprVar.getString());
            return true;
        }
        return super.onEvent(dXEvent);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long j, String str) {
        if (j == DXVIDEOVIEW_BUSINESSID) {
            this.businessId = str;
        } else if (j == DXVIDEOVIEW_COVERURL) {
            this.coverUrl = str;
        } else if (j == DXVIDEOVIEW_PASSONTRACK) {
            this.passOnTrack = str;
        } else if (j == DXVIDEOVIEW_SUBBUSINESSID) {
            this.subBusinessId = str;
        } else if (j == DXVIDEOVIEW_VIDEOID) {
            this.videoId = str;
        } else if (j == DXVIDEOVIEW_VIDEOURL) {
            this.videoUrl = str;
        }
        if (j == DXVIDEOVIEW_ICONID) {
            this.iconId = str;
        } else if (j == DXVIDEOVIEW_PROGRESSBARID) {
            this.progressBarId = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (j == DXVIDEOVIEW_CONTROLMODE) {
            this.controlMode = i;
        } else {
            if (j == DXVIDEOVIEW_CANPLAY) {
                this.canPlay = i != 0;
            } else if (j == DXVIDEOVIEW_COVERSCALETYPE) {
                this.coverScaleType = i;
            } else if (j == DXVIDEOVIEW_LOOP) {
                this.loop = i != 0;
            } else if (j == DXVIDEOVIEW_MUTE) {
                this.mute = i != 0;
            } else if (j == 1015096712691932083L) {
                this.scaleType = i;
            } else if (j == DXVIDEOVIEW_HIDDENICONONSTOP) {
                this.hiddenIconOnStop = i == 1;
            } else if (DXHashConstant.DX_VIEW_BACKGROUNDCOLOR == j) {
                this.backGroundColor = i;
            } else if (j == DXVIDEOVIEW_IGNORENETWORK) {
                this.ignoreNetwork = i == 1;
            } else if (j == DXVIDEOVIEW_ENABLEPREPARETOFIRSTFRAME) {
                this.enablePrepareToFirstFrame = i != 0;
            }
        }
        if (j == DXVIDEOVIEW_PROGRESSINTERVAL) {
            this.progressInterval = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        if (j == DXVIDEOVIEW_COVERSCALETYPE) {
            return 1;
        }
        if (j == DXVIDEOVIEW_LOOP) {
            return 0;
        }
        if (j == DXVIDEOVIEW_MUTE || j == 1015096712691932083L) {
            return 1;
        }
        if (j == DXVIDEOVIEW_CONTROLMODE) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    public void playVideo(DXVideoViewInterface.IVideoStatusCallback iVideoStatusCallback) {
        KeyEvent.Callback nativeView = getDXRuntimeContext().getNativeView();
        if (nativeView instanceof DXVideoViewInterface) {
            DXVideoViewInterface dXVideoViewInterface = (DXVideoViewInterface) nativeView;
            dXVideoViewInterface.setITSVideoStatusCallback(iVideoStatusCallback);
            dXVideoViewInterface.playVideo();
        }
    }

    public void pauseVideo(boolean z) {
        KeyEvent.Callback nativeView = getDXRuntimeContext().getNativeView();
        if (nativeView instanceof DXVideoViewInterface) {
            if (z) {
                ((DXVideoViewInterface) nativeView).destroyVideo();
            } else {
                ((DXVideoViewInterface) nativeView).pauseVideo();
            }
            ((DXVideoViewInterface) nativeView).setITSVideoStatusCallback(null);
        }
    }

    public boolean isPlayIgnoreNetwork() {
        return this.ignoreNetwork;
    }

    public void seekTo(int i) {
        KeyEvent.Callback nativeView = getDXRuntimeContext().getNativeView();
        if (nativeView instanceof DXVideoViewInterface) {
            ((DXVideoViewInterface) nativeView).seekTo(i);
        }
    }

    private void findProgressBarNode() {
        if (TextUtils.isEmpty(this.progressBarId)) {
            return;
        }
        DXWidgetNode dXWidgetNodeQueryWTByUserId = queryRootWidgetNode().queryWTByUserId(this.progressBarId);
        if (dXWidgetNodeQueryWTByUserId instanceof DXProgressBarWidgetNode) {
            this.progressBarWidgetNode = (DXProgressBarWidgetNode) dXWidgetNodeQueryWTByUserId;
        }
    }

    public void onVideoProgressChanged(int i, int i2, int i3) {
        DXProgressBarWidgetNode dXProgressBarWidgetNode = this.progressBarWidgetNode;
        if (dXProgressBarWidgetNode != null) {
            dXProgressBarWidgetNode.setVideoSeekToCallback(this.videoSeekToCallback);
            this.progressBarWidgetNode.onVideoProgressChanged(i, i2, i3);
        }
    }

    private void resetProgress() {
        DXProgressBarWidgetNode dXProgressBarWidgetNode = this.progressBarWidgetNode;
        if (dXProgressBarWidgetNode != null) {
            dXProgressBarWidgetNode.reset();
        }
    }

    private void doAction(String str) {
        DXVideoViewInterface dXVideoViewInterface;
        KeyEvent.Callback nativeView = getDXRuntimeContext().getNativeView();
        if (nativeView != null && (nativeView instanceof DXVideoViewInterface)) {
            dXVideoViewInterface = (DXVideoViewInterface) nativeView;
            str.hashCode();
            switch (str) {
                case "unmute":
                    dXVideoViewInterface.setMuted(false);
                    break;
                case "mute":
                    dXVideoViewInterface.setMuted(true);
                    break;
                case "play":
                    dXVideoViewInterface.playVideo();
                    break;
                case "click":
                    dXVideoViewInterface.responseOnClick();
                    break;
                case "pause":
                    dXVideoViewInterface.pauseVideo();
                    break;
            }
        }
    }
}
