package com.taobao.android.megadesign.p1456dx.view;

import android.content.Context;
import android.view.View;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserVideoControlConfig;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;
import com.taobao.android.dinamicx.widget.video.DXVideoViewWidgetNode;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.avplayer.common.IDWRootViewClickListener;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DXMegaVideoWidgetNode.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0016\u0018\u0000 P2\u00020\u0001:\u0002OPB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010:\u001a\u00020\u00012\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\u0010\u0010=\u001a\u00020\u00182\u0006\u0010>\u001a\u00020\u0004H\u0016J$\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010B2\b\u0010C\u001a\u0004\u0018\u00010D2\u0006\u0010E\u001a\u00020\u0004H\u0014J\u0018\u0010F\u001a\u00020@2\u0006\u0010G\u001a\u00020\u00012\u0006\u0010H\u001a\u00020*H\u0016J\u0010\u0010I\u001a\u00020D2\u0006\u0010A\u001a\u00020BH\u0014J\u0018\u0010J\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0014J\u0018\u0010K\u001a\u00020@2\u0006\u0010>\u001a\u00020\u00042\u0006\u0010L\u001a\u00020\u0018H\u0014J\u0018\u0010M\u001a\u00020@2\u0006\u0010>\u001a\u00020\u00042\u0006\u0010L\u001a\u000205H\u0014J\u0018\u0010N\u001a\u00020@2\u0006\u0010>\u001a\u00020\u00042\u0006\u0010L\u001a\u00020,H\u0014R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u0018X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u0018X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u0018X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0006R\u0014\u0010!\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0006R\u0014\u0010#\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0006R\u0014\u0010%\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0006R\u0014\u0010'\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0006R\u000e\u0010)\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Q"}, m86443d2 = {"Lcom/taobao/android/megadesign/dx/view/DXMegaVideoWidgetNode;", "Lcom/taobao/android/dinamicx/widget/DXWidgetNode;", "()V", "DXMEGAVIDEO_VIDEOPLAYSCENES", "", "getDXMEGAVIDEO_VIDEOPLAYSCENES", "()J", "DXTBVIDEOVIEW_AUTOPLAY", "getDXTBVIDEOVIEW_AUTOPLAY", "DXTBVIDEOVIEW_BIZCODE", "getDXTBVIDEOVIEW_BIZCODE", "DXTBVIDEOVIEW_COVERURL", "getDXTBVIDEOVIEW_COVERURL", "DXTBVIDEOVIEW_ICONURL", "getDXTBVIDEOVIEW_ICONURL", "DXTBVIDEOVIEW_ISLOOP", "getDXTBVIDEOVIEW_ISLOOP", "DXTBVIDEOVIEW_ISMUTE", "getDXTBVIDEOVIEW_ISMUTE", "DXTBVIDEOVIEW_ISWIFIONLY", "getDXTBVIDEOVIEW_ISWIFIONLY", "DXTBVIDEOVIEW_SCALETYPE", "getDXTBVIDEOVIEW_SCALETYPE", "DXTBVIDEOVIEW_SCALETYPE_CENTERCROP", "", "getDXTBVIDEOVIEW_SCALETYPE_CENTERCROP", "()I", "DXTBVIDEOVIEW_SCALETYPE_FITCENTER", "getDXTBVIDEOVIEW_SCALETYPE_FITCENTER", "DXTBVIDEOVIEW_SCALETYPE_FITXY", "getDXTBVIDEOVIEW_SCALETYPE_FITXY", "DXTBVIDEOVIEW_SHOWPROGRESS", "getDXTBVIDEOVIEW_SHOWPROGRESS", "DXTBVIDEOVIEW_UTPARAMS", "getDXTBVIDEOVIEW_UTPARAMS", "DXTBVIDEOVIEW_VIDEOID", "getDXTBVIDEOVIEW_VIDEOID", "DXTBVIDEOVIEW_VIDEOSOURCE", "getDXTBVIDEOVIEW_VIDEOSOURCE", "DXTBVIDEOVIEW_VIDEOURL", "getDXTBVIDEOVIEW_VIDEOURL", "autoPlay", "", "bizCode", "", "coverUrl", "iconUrl", DXDataParserVideoControlConfig.LOOP_PLAY, "isMute", "isWifiOnly", "scaleType", "showProgress", "utParams", "Lcom/alibaba/fastjson/JSONObject;", "videoId", "videoPlayScenes", "videoSource", "videoUrl", "build", AtomString.ATOM_object, "", "getDefaultValueForIntAttr", "key", "onBindEvent", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "weakView", "Landroid/view/View;", "eventId", "onClone", "widgetNode", "deepClone", "onCreateView", "onRenderView", "onSetIntAttribute", AtomString.ATOM_EXT_attr, "onSetMapAttribute", "onSetStringAttribute", "Builder", "Companion", "megaDesign_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public class DXMegaVideoWidgetNode extends DXWidgetNode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final long DXMEGAVIDEOVIEW_MEGAVIDEOVIEW = -1457195038351457670L;
    private final int DXTBVIDEOVIEW_SCALETYPE_FITCENTER;
    private boolean autoPlay;
    private String bizCode;
    private String coverUrl;
    private String iconUrl;
    private boolean isLoop;
    private boolean showProgress;
    private JSONObject utParams;
    private String videoId;
    private String videoPlayScenes;
    private String videoSource;
    private String videoUrl;
    private final long DXTBVIDEOVIEW_AUTOPLAY = 1174195036188518487L;
    private final long DXTBVIDEOVIEW_BIZCODE = 4692571841309926215L;
    private final long DXTBVIDEOVIEW_COVERURL = DXVideoViewWidgetNode.DXVIDEOVIEW_COVERURL;
    private final long DXTBVIDEOVIEW_ICONURL = 4951885508200836195L;
    private final long DXTBVIDEOVIEW_ISLOOP = 9423395851292540L;
    private final long DXTBVIDEOVIEW_ISMUTE = 9423396980483005L;
    private final long DXTBVIDEOVIEW_ISWIFIONLY = -5563993334780806377L;
    private final long DXTBVIDEOVIEW_SCALETYPE = 1015096712691932083L;
    private final long DXTBVIDEOVIEW_SHOWPROGRESS = -7928569865764566238L;
    private final long DXTBVIDEOVIEW_UTPARAMS = 7062494548025744469L;
    private final long DXTBVIDEOVIEW_VIDEOID = DXVideoViewWidgetNode.DXVIDEOVIEW_VIDEOID;
    private final long DXMEGAVIDEO_VIDEOPLAYSCENES = -1723821953575824099L;
    private final long DXTBVIDEOVIEW_VIDEOSOURCE = -2940280366635818861L;
    private final long DXTBVIDEOVIEW_VIDEOURL = DXVideoViewWidgetNode.DXVIDEOVIEW_VIDEOURL;
    private final int DXTBVIDEOVIEW_SCALETYPE_FITXY = 1;
    private final int DXTBVIDEOVIEW_SCALETYPE_CENTERCROP = 2;
    private boolean isMute = true;
    private boolean isWifiOnly = true;
    private int scaleType = -1;

    /* JADX INFO: compiled from: DXMegaVideoWidgetNode.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/taobao/android/megadesign/dx/view/DXMegaVideoWidgetNode$Companion;", "", "()V", "DXMEGAVIDEOVIEW_MEGAVIDEOVIEW", "", "getDXMEGAVIDEOVIEW_MEGAVIDEOVIEW", "()J", "megaDesign_release"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long getDXMEGAVIDEOVIEW_MEGAVIDEOVIEW() {
            return DXMegaVideoWidgetNode.DXMEGAVIDEOVIEW_MEGAVIDEOVIEW;
        }
    }

    public final long getDXTBVIDEOVIEW_AUTOPLAY() {
        return this.DXTBVIDEOVIEW_AUTOPLAY;
    }

    public final long getDXTBVIDEOVIEW_BIZCODE() {
        return this.DXTBVIDEOVIEW_BIZCODE;
    }

    public final long getDXTBVIDEOVIEW_COVERURL() {
        return this.DXTBVIDEOVIEW_COVERURL;
    }

    public final long getDXTBVIDEOVIEW_ICONURL() {
        return this.DXTBVIDEOVIEW_ICONURL;
    }

    public final long getDXTBVIDEOVIEW_ISLOOP() {
        return this.DXTBVIDEOVIEW_ISLOOP;
    }

    public final long getDXTBVIDEOVIEW_ISMUTE() {
        return this.DXTBVIDEOVIEW_ISMUTE;
    }

    public final long getDXTBVIDEOVIEW_ISWIFIONLY() {
        return this.DXTBVIDEOVIEW_ISWIFIONLY;
    }

    public final long getDXTBVIDEOVIEW_SCALETYPE() {
        return this.DXTBVIDEOVIEW_SCALETYPE;
    }

    public final long getDXTBVIDEOVIEW_SHOWPROGRESS() {
        return this.DXTBVIDEOVIEW_SHOWPROGRESS;
    }

    public final long getDXTBVIDEOVIEW_UTPARAMS() {
        return this.DXTBVIDEOVIEW_UTPARAMS;
    }

    public final long getDXTBVIDEOVIEW_VIDEOID() {
        return this.DXTBVIDEOVIEW_VIDEOID;
    }

    public final long getDXMEGAVIDEO_VIDEOPLAYSCENES() {
        return this.DXMEGAVIDEO_VIDEOPLAYSCENES;
    }

    public final long getDXTBVIDEOVIEW_VIDEOSOURCE() {
        return this.DXTBVIDEOVIEW_VIDEOSOURCE;
    }

    public final long getDXTBVIDEOVIEW_VIDEOURL() {
        return this.DXTBVIDEOVIEW_VIDEOURL;
    }

    public final int getDXTBVIDEOVIEW_SCALETYPE_FITCENTER() {
        return this.DXTBVIDEOVIEW_SCALETYPE_FITCENTER;
    }

    public final int getDXTBVIDEOVIEW_SCALETYPE_FITXY() {
        return this.DXTBVIDEOVIEW_SCALETYPE_FITXY;
    }

    public final int getDXTBVIDEOVIEW_SCALETYPE_CENTERCROP() {
        return this.DXTBVIDEOVIEW_SCALETYPE_CENTERCROP;
    }

    /* JADX INFO: compiled from: DXMegaVideoWidgetNode.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, m86443d2 = {"Lcom/taobao/android/megadesign/dx/view/DXMegaVideoWidgetNode$Builder;", "Lcom/taobao/android/dinamicx/widget/IDXBuilderWidgetNode;", "()V", "build", "Lcom/taobao/android/dinamicx/widget/DXWidgetNode;", AtomString.ATOM_object, "", "megaDesign_release"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        @NotNull
        public DXWidgetNode build(@Nullable Object object) {
            return new DXMegaVideoWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    @NotNull
    public DXWidgetNode build(@Nullable Object object) {
        return new DXMegaVideoWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(@NotNull DXWidgetNode widgetNode, boolean deepClone) {
        Intrinsics.checkNotNullParameter(widgetNode, "widgetNode");
        if (widgetNode instanceof DXMegaVideoWidgetNode) {
            super.onClone(widgetNode, deepClone);
            DXMegaVideoWidgetNode dXMegaVideoWidgetNode = (DXMegaVideoWidgetNode) widgetNode;
            this.autoPlay = dXMegaVideoWidgetNode.autoPlay;
            this.bizCode = dXMegaVideoWidgetNode.bizCode;
            this.coverUrl = dXMegaVideoWidgetNode.coverUrl;
            this.iconUrl = dXMegaVideoWidgetNode.iconUrl;
            this.isLoop = dXMegaVideoWidgetNode.isLoop;
            this.isMute = dXMegaVideoWidgetNode.isMute;
            this.isWifiOnly = dXMegaVideoWidgetNode.isWifiOnly;
            this.scaleType = dXMegaVideoWidgetNode.scaleType;
            this.showProgress = dXMegaVideoWidgetNode.showProgress;
            this.utParams = dXMegaVideoWidgetNode.utParams;
            this.videoId = dXMegaVideoWidgetNode.videoId;
            this.videoPlayScenes = dXMegaVideoWidgetNode.videoPlayScenes;
            this.videoSource = dXMegaVideoWidgetNode.videoSource;
            this.videoUrl = dXMegaVideoWidgetNode.videoUrl;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    @NotNull
    public View onCreateView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new DisplayVideoView(context, null, 0, 6, null);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(@NotNull Context context, @NotNull View weakView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(weakView, "weakView");
        if (weakView instanceof DisplayVideoView) {
            DisplayVideoView displayVideoView = (DisplayVideoView) weakView;
            displayVideoView.setLayoutMeasure(getMeasuredWidth(), getMeasuredHeight());
            displayVideoView.setVideoUrl(this.videoUrl);
            displayVideoView.setVideoID(this.videoId);
            displayVideoView.setPlayScene(this.videoPlayScenes);
            displayVideoView.setVideoSource(this.videoSource);
            displayVideoView.setCoverImage(this.coverUrl);
            displayVideoView.setPlayButtonImage(this.iconUrl);
            displayVideoView.setLooping(this.isLoop);
            displayVideoView.setMuted(this.isMute);
            displayVideoView.setScaleType(this.scaleType);
            displayVideoView.setUtParams(this.utParams);
            displayVideoView.setBizCode(this.bizCode);
            displayVideoView.setShowProgress(this.showProgress);
            displayVideoView.setAutoPlay(this.autoPlay);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBindEvent(@Nullable Context context, @Nullable View weakView, long eventId) {
        if (eventId == DXHashConstant.DX_VIEWEVENT_ONTAP && (weakView instanceof DisplayVideoView)) {
            ((DisplayVideoView) weakView).hookRootViewClickListener(new IDWRootViewClickListener() { // from class: com.taobao.android.megadesign.dx.view.DXMegaVideoWidgetNode.onBindEvent.1
                public final boolean hook() {
                    DXMegaVideoWidgetNode.this.postEvent(new DXEvent(DXHashConstant.DX_VIEWEVENT_ONTAP));
                    return true;
                }
            });
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetMapAttribute(long key, @NotNull JSONObject attr) {
        Intrinsics.checkNotNullParameter(attr, "attr");
        if (key == this.DXTBVIDEOVIEW_UTPARAMS) {
            this.utParams = attr;
        } else {
            super.onSetMapAttribute(key, attr);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long key, @NotNull String attr) {
        Intrinsics.checkNotNullParameter(attr, "attr");
        if (key == this.DXTBVIDEOVIEW_BIZCODE) {
            this.bizCode = attr;
            return;
        }
        if (key == this.DXTBVIDEOVIEW_COVERURL) {
            this.coverUrl = attr;
            return;
        }
        if (key == this.DXTBVIDEOVIEW_ICONURL) {
            this.iconUrl = attr;
            return;
        }
        if (key == this.DXTBVIDEOVIEW_VIDEOID) {
            this.videoId = attr;
            return;
        }
        if (key == this.DXMEGAVIDEO_VIDEOPLAYSCENES) {
            this.videoPlayScenes = attr;
            return;
        }
        if (key == this.DXTBVIDEOVIEW_VIDEOSOURCE) {
            this.videoSource = attr;
        } else if (key == this.DXTBVIDEOVIEW_VIDEOURL) {
            this.videoUrl = attr;
        } else {
            super.onSetStringAttribute(key, attr);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long key, int attr) {
        if (key == this.DXTBVIDEOVIEW_AUTOPLAY) {
            this.autoPlay = attr != 0;
            return;
        }
        if (key == this.DXTBVIDEOVIEW_ISLOOP) {
            this.isLoop = attr != 0;
            return;
        }
        if (key == this.DXTBVIDEOVIEW_ISMUTE) {
            this.isMute = attr != 0;
            return;
        }
        if (key == this.DXTBVIDEOVIEW_ISWIFIONLY) {
            this.isWifiOnly = attr != 0;
            return;
        }
        if (key == this.DXTBVIDEOVIEW_SCALETYPE) {
            this.scaleType = attr;
        } else if (key == this.DXTBVIDEOVIEW_SHOWPROGRESS) {
            this.showProgress = attr != 0;
        } else {
            super.onSetIntAttribute(key, attr);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getDefaultValueForIntAttr(long key) {
        if (key == this.DXTBVIDEOVIEW_AUTOPLAY || key == this.DXTBVIDEOVIEW_ISLOOP) {
            return 0;
        }
        if (key == this.DXTBVIDEOVIEW_ISMUTE || key == this.DXTBVIDEOVIEW_ISWIFIONLY) {
            return 1;
        }
        if (key == this.DXTBVIDEOVIEW_SCALETYPE) {
            return this.DXTBVIDEOVIEW_SCALETYPE_FITCENTER;
        }
        if (key == this.DXTBVIDEOVIEW_SHOWPROGRESS) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(key);
    }
}
