package com.taobao.android.megadesign.p1456dx.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.alibaba.fastjson.JSONObject;
import com.anythink.core.common.p157m.C4902f;
import com.kuaishou.weapon.p887p0.C12938bo;
import com.p1574uc.webview.export.media.CommandID;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserVideoControlConfig;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import com.taobao.android.megadesign.C20053R;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.avplayer.DWAspectRatio;
import com.taobao.avplayer.IDWVideoLifecycleListener;
import com.taobao.avplayer.TBDWInstance;
import com.taobao.avplayer.common.IDWRootViewClickListener;
import com.taobao.avplayer.interactivelifecycle.frontcover.model.DWFrontCover;
import com.taobao.uikit.extend.feature.view.TUrlImageView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DisplayVideoView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b,\b\u0016\u0018\u0000 |2\u00020\u00012\u00020\u0002:\u0001|B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u00106\u001a\u000207H\u0016J\u000f\u00108\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0002\u00109J4\u0010:\u001a&\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010;j\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u0001`<2\u0006\u0010.\u001a\u00020/H\u0016J\u000f\u0010=\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0002\u0010?J\n\u0010@\u001a\u0004\u0018\u00010\u0014H\u0016J\n\u0010A\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010B\u001a\u000207H\u0002J\b\u0010C\u001a\u000207H\u0002J\u0012\u0010D\u001a\u0002072\b\u0010E\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010F\u001a\u000207H\u0016J\b\u0010G\u001a\u00020\u0012H\u0016J\b\u0010H\u001a\u00020\u0012H\u0016J\u0010\u0010I\u001a\u0002072\u0006\u0010J\u001a\u00020\u0012H\u0016J\b\u0010K\u001a\u000207H\u0014J\b\u0010L\u001a\u000207H\u0014J\b\u0010M\u001a\u000207H\u0016J\b\u0010N\u001a\u000207H\u0016J\"\u0010O\u001a\u0002072\b\u0010P\u001a\u0004\u0018\u00010Q2\u0006\u0010R\u001a\u00020\b2\u0006\u0010S\u001a\u00020\bH\u0016J\b\u0010T\u001a\u000207H\u0016J\"\u0010U\u001a\u0002072\b\u0010P\u001a\u0004\u0018\u00010Q2\u0006\u0010R\u001a\u00020\b2\u0006\u0010S\u001a\u00020\bH\u0016J\b\u0010V\u001a\u000207H\u0016J\u0010\u0010W\u001a\u0002072\u0006\u0010P\u001a\u00020\u0012H\u0016J\b\u0010X\u001a\u000207H\u0016J\u0012\u0010Y\u001a\u0002072\b\u0010P\u001a\u0004\u0018\u00010QH\u0016J \u0010Z\u001a\u0002072\u0006\u0010[\u001a\u00020\b2\u0006\u0010\\\u001a\u00020\b2\u0006\u0010]\u001a\u00020\bH\u0016J\u0010\u0010^\u001a\u0002072\u0006\u0010P\u001a\u00020\bH\u0016J\b\u0010_\u001a\u000207H\u0016J\b\u0010`\u001a\u000207H\u0016J\b\u0010a\u001a\u000207H\u0016J\b\u0010b\u001a\u000207H\u0002J\u0010\u0010c\u001a\u0002072\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0012\u0010d\u001a\u0002072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010e\u001a\u0002072\b\u0010f\u001a\u0004\u0018\u00010\u0014H\u0016J\u0018\u0010g\u001a\u0002072\u0006\u0010h\u001a\u00020\b2\u0006\u0010i\u001a\u00020\bH\u0016J\u0010\u0010j\u001a\u0002072\u0006\u0010k\u001a\u00020\u0012H\u0016J\u0010\u0010l\u001a\u0002072\u0006\u0010'\u001a\u00020\u0012H\u0016J\u0012\u0010m\u001a\u0002072\b\u0010n\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010o\u001a\u0002072\b\u0010p\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010q\u001a\u0002072\u0006\u0010r\u001a\u00020\bH\u0016J\u0010\u0010s\u001a\u0002072\u0006\u0010 \u001a\u00020\u0012H\u0016J\b\u0010t\u001a\u000207H\u0002J\u0012\u0010u\u001a\u0002072\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u0012\u0010v\u001a\u0002072\b\u00100\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010w\u001a\u0002072\b\u00103\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010x\u001a\u0002072\b\u0010y\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010z\u001a\u000207H\u0002J\b\u0010{\u001a\u000207H\u0002R\u0014\u0010\n\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006}"}, m86443d2 = {"Lcom/taobao/android/megadesign/dx/view/DisplayVideoView;", "Landroid/widget/FrameLayout;", "Lcom/taobao/avplayer/IDWVideoLifecycleListener;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "DXTSVIDEOVIEW_SCALETYPE_CENTERCROP", "getDXTSVIDEOVIEW_SCALETYPE_CENTERCROP", "()I", "DXTSVIDEOVIEW_SCALETYPE_FITCENTER", "getDXTSVIDEOVIEW_SCALETYPE_FITCENTER", "DXTSVIDEOVIEW_SCALETYPE_FITXY", "getDXTSVIDEOVIEW_SCALETYPE_FITXY", "autoPlay", "", "bizCode", "", "coverImageView", "Lcom/taobao/uikit/extend/feature/view/TUrlImageView;", "coverRltLayout", "Landroid/widget/RelativeLayout;", "hookClickListener", "Lcom/taobao/avplayer/common/IDWRootViewClickListener;", "isContinuePlay", "()Z", "setContinuePlay", "(Z)V", DXDataParserVideoControlConfig.LOOP_PLAY, "isShowProgress", "ivPlayButton", "lp", "Landroid/widget/FrameLayout$LayoutParams;", "mCoverUrl", "mHeight", "mIconUrl", "mMuted", "mScaleType", "mVideoUrl", "mWidth", "needScreenButton", "tbdwInstance", "Lcom/taobao/avplayer/TBDWInstance;", "utParams", "Lcom/alibaba/fastjson/JSONObject;", "videoId", "videoPlayScenes", "videoRootView", "videoSource", "videoViewExtend", "Landroid/view/View;", "destroyVideo", "", "getCurrentVideoPosition", "()Ljava/lang/Integer;", "getUTParams", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getVideoDuration", "", "()Ljava/lang/Long;", "getVideoId", "getVideoUrl", "hideCoverImageView", "hidePlayerBtn", "hookRootViewClickListener", "clickListener", "initView", "isPaused", "isPlaying", "muteVideo", "mute", "onAttachedToWindow", "onDetachedFromWindow", "onVideoClose", "onVideoComplete", "onVideoError", C12938bo.f54299g, "", "p1", C4902f.f15121X, "onVideoFullScreen", "onVideoInfo", "onVideoNormalScreen", "onVideoPause", "onVideoPlay", "onVideoPrepared", "onVideoProgressChanged", "currentPosition", "bufferPercent", "total", "onVideoSeekTo", "onVideoStart", "pauseVideo", "playVideo", "resetVideoBackground", "setAutoPlay", "setBizCode", "setCoverImage", XQRichTextView.IMAGE_URL, "setLayoutMeasure", "videoWidth", "videoHeight", "setLooping", "loop", CommandID.setMuted, "setPlayButtonImage", "picUrl", "setPlayScene", "playScene", "setScaleType", "scaleType", "setShowProgress", "setUpVideo", "setUtParams", "setVideoID", "setVideoSource", "setVideoUrl", "url", "showCoverImageView", "showPlayerBtn", "Companion", "megaDesign_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public class DisplayVideoView extends FrameLayout implements IDWVideoLifecycleListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static WeakReference<TBDWInstance> currentVideoInstance;
    private final int DXTSVIDEOVIEW_SCALETYPE_CENTERCROP;
    private final int DXTSVIDEOVIEW_SCALETYPE_FITCENTER;
    private final int DXTSVIDEOVIEW_SCALETYPE_FITXY;
    private boolean autoPlay;
    private String bizCode;
    private TUrlImageView coverImageView;
    private RelativeLayout coverRltLayout;
    private IDWRootViewClickListener hookClickListener;
    private boolean isContinuePlay;
    private boolean isLoop;
    private boolean isShowProgress;
    private TUrlImageView ivPlayButton;
    private final FrameLayout.LayoutParams lp;
    private String mCoverUrl;
    private int mHeight;
    private String mIconUrl;
    private boolean mMuted;
    private int mScaleType;
    private String mVideoUrl;
    private int mWidth;
    private boolean needScreenButton;
    private TBDWInstance tbdwInstance;
    private JSONObject utParams;
    private String videoId;
    private String videoPlayScenes;
    private FrameLayout videoRootView;
    private String videoSource;
    private View videoViewExtend;

    public void onVideoClose() {
    }

    public void onVideoFullScreen() {
    }

    public void onVideoInfo(@Nullable Object p0, int p1, int p2) {
    }

    public void onVideoNormalScreen() {
    }

    public void onVideoPrepared(@Nullable Object p0) {
    }

    public void onVideoProgressChanged(int currentPosition, int bufferPercent, int total) {
    }

    public void onVideoSeekTo(int p0) {
    }

    /* JADX INFO: compiled from: DisplayVideoView.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, m86443d2 = {"Lcom/taobao/android/megadesign/dx/view/DisplayVideoView$Companion;", "", "()V", "currentVideoInstance", "Ljava/lang/ref/WeakReference;", "Lcom/taobao/avplayer/TBDWInstance;", "getCurrentVideoInstance", "()Ljava/lang/ref/WeakReference;", "setCurrentVideoInstance", "(Ljava/lang/ref/WeakReference;)V", "megaDesign_release"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public WeakReference<TBDWInstance> getCurrentVideoInstance() {
            return DisplayVideoView.currentVideoInstance;
        }

        public void setCurrentVideoInstance(@Nullable WeakReference<TBDWInstance> weakReference) {
            DisplayVideoView.currentVideoInstance = weakReference;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplayVideoView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.DXTSVIDEOVIEW_SCALETYPE_FITXY = 1;
        this.DXTSVIDEOVIEW_SCALETYPE_CENTERCROP = 2;
        this.coverImageView = new TUrlImageView(getContext());
        this.mIconUrl = "https://gw.alicdn.com/imgextra/i1/O1CN01ysjU9x1kB0849a3h3_!!6000000004644-2-tps-308-308.png";
        this.mScaleType = -1;
        this.autoPlay = true;
        this.lp = new FrameLayout.LayoutParams(-1, -1);
        this.hookClickListener = new IDWRootViewClickListener() { // from class: com.taobao.android.megadesign.dx.view.DisplayVideoView$hookClickListener$1
            public final boolean hook() {
                return true;
            }
        };
        initView();
    }

    public /* synthetic */ DisplayVideoView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final int getDXTSVIDEOVIEW_SCALETYPE_FITCENTER() {
        return this.DXTSVIDEOVIEW_SCALETYPE_FITCENTER;
    }

    public final int getDXTSVIDEOVIEW_SCALETYPE_FITXY() {
        return this.DXTSVIDEOVIEW_SCALETYPE_FITXY;
    }

    public final int getDXTSVIDEOVIEW_SCALETYPE_CENTERCROP() {
        return this.DXTSVIDEOVIEW_SCALETYPE_CENTERCROP;
    }

    /* JADX INFO: renamed from: isContinuePlay, reason: from getter */
    public final boolean getIsContinuePlay() {
        return this.isContinuePlay;
    }

    public final void setContinuePlay(boolean z) {
        this.isContinuePlay = z;
    }

    public void initView() {
        TUrlImageView tUrlImageView = new TUrlImageView(getContext());
        this.coverImageView = tUrlImageView;
        tUrlImageView.setWhenNullClearImg(true);
        this.coverImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
    }

    private final void setUpVideo() {
        Context context = getContext();
        if (context != null) {
            TBDWInstance.TBBuilder tBBuilder = new TBDWInstance.TBBuilder((Activity) context);
            int i = this.mHeight;
            if (i > 0) {
                tBBuilder.setHeight(i);
            }
            int i2 = this.mWidth;
            if (i2 > 0) {
                tBBuilder.setWidth(i2);
            }
            tBBuilder.setVideoUrl(this.mVideoUrl);
            tBBuilder.setNeedAD(false);
            tBBuilder.setBizCode(this.bizCode);
            tBBuilder.setVideoId(this.videoId);
            tBBuilder.setVideoSource(this.videoSource);
            tBBuilder.hiddenMiniProgressBar(!this.isShowProgress);
            tBBuilder.setPlayScenes(this.videoPlayScenes);
            JSONObject jSONObject = this.utParams;
            tBBuilder.setUTParams(jSONObject != null ? getUTParams(jSONObject) : null);
            if (this.mMuted) {
                tBBuilder.setMute(true);
                tBBuilder.setShowInteractive(false);
            } else {
                tBBuilder.setMute(false);
                tBBuilder.setShowInteractive(true);
                tBBuilder.setNeedScreenButton(true);
            }
            if (this.needScreenButton) {
                tBBuilder.setNeedScreenButton(true);
            } else {
                tBBuilder.setNeedScreenButton(false);
            }
            int i3 = this.mScaleType;
            if (i3 == this.DXTSVIDEOVIEW_SCALETYPE_FITCENTER) {
                tBBuilder.setVideoAspectRatio(DWAspectRatio.DW_FIT_CENTER);
                this.coverImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            } else if (i3 == this.DXTSVIDEOVIEW_SCALETYPE_CENTERCROP) {
                tBBuilder.setVideoAspectRatio(DWAspectRatio.DW_CENTER_CROP);
                this.coverImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            } else if (i3 == this.DXTSVIDEOVIEW_SCALETYPE_FITXY) {
                tBBuilder.setVideoAspectRatio(DWAspectRatio.DW_FIT_X_Y);
                this.coverImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            if (this.isContinuePlay) {
                tBBuilder.setNeedFirstPlayUT(false);
            }
            if (this.mCoverUrl != null) {
                TUrlImageView tUrlImageView = new TUrlImageView(getContext());
                int i4 = this.mScaleType;
                if (i4 == this.DXTSVIDEOVIEW_SCALETYPE_FITCENTER) {
                    tUrlImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                } else if (i4 == this.DXTSVIDEOVIEW_SCALETYPE_CENTERCROP) {
                    tUrlImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                } else if (i4 == this.DXTSVIDEOVIEW_SCALETYPE_FITXY) {
                    tUrlImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                }
                tUrlImageView.setImageUrl(this.mCoverUrl);
                DWFrontCover dWFrontCover = new DWFrontCover();
                dWFrontCover.setFrontCoverView(tUrlImageView);
                tBBuilder.setNeedFrontCover(true);
                tBBuilder.setFrontCoverData(dWFrontCover);
            }
            TBDWInstance tBDWInstanceCreate = tBBuilder.create();
            this.tbdwInstance = tBDWInstanceCreate;
            if (tBDWInstanceCreate != null) {
                tBDWInstanceCreate.hideCloseView();
            }
            TBDWInstance tBDWInstance = this.tbdwInstance;
            if (tBDWInstance != null) {
                tBDWInstance.setVideoBackgroundColor(0);
            }
            TBDWInstance tBDWInstance2 = this.tbdwInstance;
            if (tBDWInstance2 != null) {
                tBDWInstance2.setVideoLifecycleListener(this);
            }
            TBDWInstance tBDWInstance3 = this.tbdwInstance;
            if (tBDWInstance3 != null) {
                tBDWInstance3.setRootViewClickListener(this.hookClickListener);
            }
            TBDWInstance tBDWInstance4 = this.tbdwInstance;
            ViewGroup view = tBDWInstance4 != null ? tBDWInstance4.getView() : null;
            if (view == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout");
            }
            this.videoRootView = (FrameLayout) view;
            View viewInflate = LayoutInflater.from(getContext()).inflate(C20053R.layout.mega_video_extend, (ViewGroup) this.videoRootView, false);
            this.videoViewExtend = viewInflate;
            TUrlImageView tUrlImageView2 = viewInflate != null ? (TUrlImageView) viewInflate.findViewById(C20053R.id.iv_play_btn) : null;
            if (tUrlImageView2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.taobao.uikit.extend.feature.view.TUrlImageView");
            }
            this.ivPlayButton = tUrlImageView2;
            View view2 = this.videoViewExtend;
            RelativeLayout relativeLayout = view2 != null ? (RelativeLayout) view2.findViewById(C20053R.id.rlt_toast) : null;
            if (relativeLayout == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout");
            }
            this.coverRltLayout = relativeLayout;
            TUrlImageView tUrlImageView3 = this.ivPlayButton;
            if (tUrlImageView3 != null) {
                tUrlImageView3.setImageUrl(this.mIconUrl);
            }
            removeAllViews();
            addView(this.videoRootView, 0, this.lp);
            addView(this.coverImageView, 1, this.lp);
            addView(this.videoViewExtend, 2, this.lp);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.app.Activity");
    }

    public void playVideo() {
        TBDWInstance tBDWInstance = this.tbdwInstance;
        if (tBDWInstance != null) {
            tBDWInstance.start();
        }
    }

    public void pauseVideo() {
        TBDWInstance tBDWInstance = this.tbdwInstance;
        if (tBDWInstance != null && isPlaying()) {
            tBDWInstance.pauseVideo();
        }
        showPlayerBtn();
    }

    public void destroyVideo() {
        showPlayerBtn();
        showCoverImageView();
        TBDWInstance tBDWInstance = this.tbdwInstance;
        if (tBDWInstance != null) {
            tBDWInstance.setVideoLifecycleListener((IDWVideoLifecycleListener) null);
            tBDWInstance.destroy();
            this.tbdwInstance = null;
        }
    }

    public boolean isPlaying() {
        TBDWInstance tBDWInstance = this.tbdwInstance;
        return tBDWInstance != null && tBDWInstance.getVideoState() == 1;
    }

    public boolean isPaused() {
        TBDWInstance tBDWInstance = this.tbdwInstance;
        return tBDWInstance != null && tBDWInstance.getVideoState() == 2;
    }

    public void muteVideo(boolean mute) {
        setMuted(mute);
        TBDWInstance tBDWInstance = this.tbdwInstance;
        if (tBDWInstance != null) {
            tBDWInstance.mute(this.mMuted);
        }
    }

    @Nullable
    public HashMap<String, String> getUTParams(@NotNull JSONObject utParams) {
        Intrinsics.checkNotNullParameter(utParams, "utParams");
        HashMap<String, String> map = new HashMap<>();
        Iterator<String> it = utParams.keySet().iterator();
        while (it.hasNext()) {
            String strValueOf = String.valueOf(it.next());
            map.put(strValueOf, (String) utParams.get(strValueOf));
        }
        return map;
    }

    public void onVideoPlay() {
        hideCoverImageView();
        hidePlayerBtn();
    }

    public void onVideoPause(boolean p0) {
        showPlayerBtn();
        showCoverImageView();
    }

    public void onVideoStart() {
        INSTANCE.setCurrentVideoInstance(new WeakReference<>(this.tbdwInstance));
        hidePlayerBtn();
        hideCoverImageView();
        resetVideoBackground();
    }

    public void onVideoError(@Nullable Object p0, int p1, int p2) {
        resetVideoBackground();
        hidePlayerBtn();
        hideCoverImageView();
        destroyVideo();
        RelativeLayout relativeLayout = this.coverRltLayout;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
    }

    public void onVideoComplete() {
        TBDWInstance tBDWInstance;
        TBDWInstance tBDWInstance2 = this.tbdwInstance;
        if (tBDWInstance2 != null) {
            if (!isPlaying() && (tBDWInstance = this.tbdwInstance) != null && tBDWInstance.getCurrentPosition() == 0) {
                showPlayerBtn();
                showCoverImageView();
            }
            if (this.isLoop) {
                hidePlayerBtn();
                hideCoverImageView();
                tBDWInstance2.replay();
            }
        }
    }

    private final void resetVideoBackground() {
        TBDWInstance tBDWInstance = this.tbdwInstance;
        if (tBDWInstance != null) {
            tBDWInstance.setVideoBackgroundColor(-16777216);
        }
    }

    private final void showCoverImageView() {
        TUrlImageView tUrlImageView = this.coverImageView;
        if (tUrlImageView != null) {
            tUrlImageView.setVisibility(0);
        }
    }

    private final void hideCoverImageView() {
        TUrlImageView tUrlImageView = this.coverImageView;
        if (tUrlImageView != null) {
            tUrlImageView.setVisibility(8);
        }
    }

    private final void showPlayerBtn() {
        TUrlImageView tUrlImageView = this.ivPlayButton;
        if (tUrlImageView != null) {
            tUrlImageView.setVisibility(0);
        }
    }

    private final void hidePlayerBtn() {
        TUrlImageView tUrlImageView = this.ivPlayButton;
        if (tUrlImageView != null) {
            tUrlImageView.setVisibility(8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        WeakReference<TBDWInstance> currentVideoInstance2;
        TBDWInstance tBDWInstance;
        super.onAttachedToWindow();
        if (isPlaying()) {
            return;
        }
        Companion companion = INSTANCE;
        WeakReference<TBDWInstance> currentVideoInstance3 = companion.getCurrentVideoInstance();
        if ((currentVideoInstance3 != null ? currentVideoInstance3.get() : null) != null && Intrinsics.areEqual(this.tbdwInstance, companion.getCurrentVideoInstance()) && (currentVideoInstance2 = companion.getCurrentVideoInstance()) != null && (tBDWInstance = currentVideoInstance2.get()) != null) {
            tBDWInstance.pauseVideo();
        }
        setUpVideo();
        RelativeLayout relativeLayout = this.coverRltLayout;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        if (this.autoPlay) {
            postDelayed(new Runnable() { // from class: com.taobao.android.megadesign.dx.view.DisplayVideoView.onAttachedToWindow.1
                @Override // java.lang.Runnable
                public final void run() {
                    int[] iArr = new int[2];
                    DisplayVideoView.this.getLocationInWindow(iArr);
                    if (iArr[1] < DXScreenTool.getScreenHeight(DisplayVideoView.this.getContext())) {
                        DisplayVideoView.this.playVideo();
                    }
                }
            }, 700L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pauseVideo();
        destroyVideo();
        INSTANCE.setCurrentVideoInstance(null);
    }

    public void setLayoutMeasure(int videoWidth, int videoHeight) {
        this.mWidth = videoWidth;
        this.mHeight = videoHeight;
    }

    public void setVideoUrl(@Nullable String url) {
        this.mVideoUrl = url;
    }

    public void setCoverImage(@Nullable String imageUrl) {
        this.mCoverUrl = imageUrl;
        this.coverImageView.setImageUrl(imageUrl);
    }

    public void setPlayButtonImage(@Nullable String picUrl) {
        this.mIconUrl = picUrl;
    }

    public void setLooping(boolean loop) {
        this.isLoop = loop;
    }

    public void setMuted(boolean mMuted) {
        this.mMuted = mMuted;
    }

    public void setBizCode(@Nullable String bizCode) {
        this.bizCode = bizCode;
    }

    public void setUtParams(@Nullable JSONObject utParams) {
        this.utParams = utParams;
    }

    public void setVideoSource(@Nullable String videoSource) {
        this.videoSource = videoSource;
    }

    public void setVideoID(@Nullable String videoId) {
        this.videoId = videoId;
    }

    public void setScaleType(int scaleType) {
        this.mScaleType = scaleType;
    }

    public void setAutoPlay(boolean autoPlay) {
        this.autoPlay = autoPlay && SettingUtils.INSTANCE.isVideoAutoPlay(getContext());
    }

    public void setShowProgress(boolean isShowProgress) {
        this.isShowProgress = isShowProgress;
    }

    public void setPlayScene(@Nullable String playScene) {
        this.videoPlayScenes = playScene;
    }

    public void hookRootViewClickListener(@Nullable IDWRootViewClickListener clickListener) {
        this.hookClickListener = clickListener;
        TBDWInstance tBDWInstance = this.tbdwInstance;
        if (tBDWInstance != null) {
            tBDWInstance.setRootViewClickListener(clickListener);
        }
    }

    @Nullable
    public Long getVideoDuration() {
        TBDWInstance tBDWInstance = this.tbdwInstance;
        if (tBDWInstance != null) {
            return Long.valueOf(tBDWInstance.getDuration());
        }
        return null;
    }

    @Nullable
    public Integer getCurrentVideoPosition() {
        TBDWInstance tBDWInstance = this.tbdwInstance;
        if (tBDWInstance != null) {
            return Integer.valueOf(tBDWInstance.getCurrentPosition());
        }
        return null;
    }

    @Nullable
    public String getVideoId() {
        return this.videoId;
    }

    @Nullable
    /* JADX INFO: renamed from: getVideoUrl, reason: from getter */
    public String getMVideoUrl() {
        return this.mVideoUrl;
    }
}
