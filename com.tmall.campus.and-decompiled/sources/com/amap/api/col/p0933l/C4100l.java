package com.amap.api.col.p0933l;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.location.Location;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Pair;
import android.util.Size;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.amap.api.col.p0933l.C3879cu;
import com.amap.api.col.p0933l.C3917ef;
import com.amap.api.col.p0933l.C3953fo;
import com.amap.api.col.p0933l.C4073k;
import com.amap.api.maps.AMap;
import com.amap.api.maps.AMapException;
import com.amap.api.maps.CameraUpdate;
import com.amap.api.maps.CustomRenderer;
import com.amap.api.maps.InfoWindowAnimationManager;
import com.amap.api.maps.LocationSource;
import com.amap.api.maps.MapsInitializer;
import com.amap.api.maps.Projection;
import com.amap.api.maps.UiSettings;
import com.amap.api.maps.interfaces.IGlOverlayLayer;
import com.amap.api.maps.model.AMapCameraInfo;
import com.amap.api.maps.model.AMapGestureListener;
import com.amap.api.maps.model.Arc;
import com.amap.api.maps.model.ArcOptions;
import com.amap.api.maps.model.BaseOptions;
import com.amap.api.maps.model.BaseOverlay;
import com.amap.api.maps.model.BuildingOverlay;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.Circle;
import com.amap.api.maps.model.CircleOptions;
import com.amap.api.maps.model.CrossOverlay;
import com.amap.api.maps.model.CrossOverlayOptions;
import com.amap.api.maps.model.CustomMapStyleOptions;
import com.amap.api.maps.model.GL3DModel;
import com.amap.api.maps.model.GL3DModelOptions;
import com.amap.api.maps.model.GLTFOverlay;
import com.amap.api.maps.model.GLTFOverlayOptions;
import com.amap.api.maps.model.GroundOverlay;
import com.amap.api.maps.model.GroundOverlayOptions;
import com.amap.api.maps.model.HeatMapGridLayer;
import com.amap.api.maps.model.HeatMapGridLayerOptions;
import com.amap.api.maps.model.HeatMapLayer;
import com.amap.api.maps.model.HeatMapLayerOptions;
import com.amap.api.maps.model.HeatmapTileProvider;
import com.amap.api.maps.model.IndoorBuildingInfo;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.amap.api.maps.model.MVTTileOverlay;
import com.amap.api.maps.model.MVTTileOverlayOptions;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.maps.model.MultiPointItem;
import com.amap.api.maps.model.MultiPointOverlay;
import com.amap.api.maps.model.MultiPointOverlayOptions;
import com.amap.api.maps.model.MyLocationStyle;
import com.amap.api.maps.model.MyTrafficStyle;
import com.amap.api.maps.model.NavigateArrow;
import com.amap.api.maps.model.NavigateArrowOptions;
import com.amap.api.maps.model.Poi;
import com.amap.api.maps.model.Polygon;
import com.amap.api.maps.model.PolygonOptions;
import com.amap.api.maps.model.Polyline;
import com.amap.api.maps.model.PolylineOptions;
import com.amap.api.maps.model.RouteOverlay;
import com.amap.api.maps.model.Text;
import com.amap.api.maps.model.TextOptions;
import com.amap.api.maps.model.TileOverlay;
import com.amap.api.maps.model.TileOverlayOptions;
import com.amap.api.maps.model.TileProvider;
import com.amap.api.maps.model.amap3dmodeltile.AMap3DModelTileOverlay;
import com.amap.api.maps.model.amap3dmodeltile.AMap3DModelTileOverlayOptions;
import com.amap.api.maps.model.particle.ParticleOverlay;
import com.amap.api.maps.model.particle.ParticleOverlayOptions;
import com.anythink.core.common.p157m.C4913q;
import com.autonavi.amap.api.mapcore.IGLMapState;
import com.autonavi.amap.mapcore.AbstractCameraUpdateMessage;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.VirtualEarthProjection;
import com.autonavi.base.amap.api.mapcore.BaseOverlayImp;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.IGLSurfaceView;
import com.autonavi.base.amap.api.mapcore.IProjectionDelegate;
import com.autonavi.base.amap.api.mapcore.IUiSettingsDelegate;
import com.autonavi.base.amap.mapcore.AeUtil;
import com.autonavi.base.amap.mapcore.FPoint;
import com.autonavi.base.amap.mapcore.FileUtil;
import com.autonavi.base.amap.mapcore.MapConfig;
import com.autonavi.base.amap.mapcore.Rectangle;
import com.autonavi.base.amap.mapcore.interfaces.IAMapListener;
import com.autonavi.base.amap.mapcore.message.AbstractGestureMapMessage;
import com.autonavi.base.amap.mapcore.tools.GLConvertUtil;
import com.autonavi.base.p230ae.gmap.AMapAppRequestParam;
import com.autonavi.base.p230ae.gmap.GLMapEngine;
import com.autonavi.base.p230ae.gmap.GLMapRender;
import com.autonavi.base.p230ae.gmap.GLMapState;
import com.autonavi.base.p230ae.gmap.MapPoi;
import com.autonavi.base.p230ae.gmap.bean.NativeTextGenerate;
import com.autonavi.base.p230ae.gmap.gesture.EAMapPlatformGestureInfo;
import com.autonavi.base.p230ae.gmap.gloverlay.BaseMapOverlay;
import com.autonavi.base.p230ae.gmap.gloverlay.CrossVectorOverlay;
import com.autonavi.base.p230ae.gmap.gloverlay.GLOverlayBundle;
import com.autonavi.base.p230ae.gmap.gloverlay.GLTextureProperty;
import com.autonavi.base.p230ae.gmap.listener.AMapWidgetListener;
import com.autonavi.base.p230ae.gmap.style.StyleItem;
import com.autonavi.extra.C5660b;
import com.p1574uc.crashsdk.export.LogType;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.amap.api.col.3l.l */
/* JADX INFO: compiled from: AMapDelegateImp.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4100l implements C3879cu.a, C4073k.a, IAMapDelegate, IAMapListener {

    /* JADX INFO: renamed from: A */
    public boolean f7687A;

    /* JADX INFO: renamed from: B */
    public final IGLSurfaceView f7688B;

    /* JADX INFO: renamed from: C */
    public InterfaceC3920ei f7689C;

    /* JADX INFO: renamed from: D */
    public final IGlOverlayLayer f7690D;

    /* JADX INFO: renamed from: E */
    public boolean f7691E;

    /* JADX INFO: renamed from: F */
    public int f7692F;

    /* JADX INFO: renamed from: G */
    public AtomicBoolean f7693G;

    /* JADX INFO: renamed from: H */
    public boolean f7694H;

    /* JADX INFO: renamed from: I */
    public boolean f7695I;

    /* JADX INFO: renamed from: J */
    public boolean f7696J;

    /* JADX INFO: renamed from: K */
    public C3871cl f7697K;

    /* JADX INFO: renamed from: L */
    public LocationSource f7698L;

    /* JADX INFO: renamed from: M */
    public boolean f7699M;

    /* JADX INFO: renamed from: N */
    public boolean f7700N;

    /* JADX INFO: renamed from: O */
    public Marker f7701O;

    /* JADX INFO: renamed from: P */
    public GLTFOverlay f7702P;

    /* JADX INFO: renamed from: Q */
    public boolean f7703Q;

    /* JADX INFO: renamed from: R */
    public boolean f7704R;

    /* JADX INFO: renamed from: S */
    public boolean f7705S;

    /* JADX INFO: renamed from: T */
    public boolean f7706T;

    /* JADX INFO: renamed from: U */
    public int f7707U;

    /* JADX INFO: renamed from: V */
    public boolean f7708V;

    /* JADX INFO: renamed from: W */
    public boolean f7709W;

    /* JADX INFO: renamed from: X */
    public Rect f7710X;

    /* JADX INFO: renamed from: Y */
    public int f7711Y;

    /* JADX INFO: renamed from: Z */
    public MyTrafficStyle f7712Z;

    /* JADX INFO: renamed from: a */
    public boolean f7713a;

    /* JADX INFO: renamed from: aA */
    public Lock f7714aA;

    /* JADX INFO: renamed from: aB */
    public int f7715aB;

    /* JADX INFO: renamed from: aC */
    public int f7716aC;

    /* JADX INFO: renamed from: aD */
    public int f7717aD;

    /* JADX INFO: renamed from: aE */
    public b f7718aE;

    /* JADX INFO: renamed from: aF */
    public C3875cq f7719aF;

    /* JADX INFO: renamed from: aG */
    public AMap.OnMultiPointClickListener f7720aG;

    /* JADX INFO: renamed from: aH */
    public C4073k f7721aH;

    /* JADX INFO: renamed from: aI */
    public long f7722aI;

    /* JADX INFO: renamed from: aJ */
    public a f7723aJ;

    /* JADX INFO: renamed from: aK */
    public a f7724aK;

    /* JADX INFO: renamed from: aL */
    public a f7725aL;

    /* JADX INFO: renamed from: aM */
    public a f7726aM;

    /* JADX INFO: renamed from: aN */
    public a f7727aN;

    /* JADX INFO: renamed from: aO */
    public a f7728aO;

    /* JADX INFO: renamed from: aP */
    public a f7729aP;

    /* JADX INFO: renamed from: aQ */
    public a f7730aQ;

    /* JADX INFO: renamed from: aR */
    public a f7731aR;

    /* JADX INFO: renamed from: aS */
    public a f7732aS;

    /* JADX INFO: renamed from: aT */
    public a f7733aT;

    /* JADX INFO: renamed from: aU */
    public a f7734aU;

    /* JADX INFO: renamed from: aV */
    public a f7735aV;

    /* JADX INFO: renamed from: aW */
    public Runnable f7736aW;

    /* JADX INFO: renamed from: aX */
    public a f7737aX;

    /* JADX INFO: renamed from: aY */
    public C5660b f7738aY;

    /* JADX INFO: renamed from: aZ */
    public String f7739aZ;

    /* JADX INFO: renamed from: aa */
    public Thread f7740aa;

    /* JADX INFO: renamed from: ab */
    public Thread f7741ab;

    /* JADX INFO: renamed from: ac */
    public C4111v f7742ac;

    /* JADX INFO: renamed from: ad */
    public boolean f7743ad;

    /* JADX INFO: renamed from: ae */
    public boolean f7744ae;

    /* JADX INFO: renamed from: af */
    public int f7745af;

    /* JADX INFO: renamed from: ag */
    public CustomRenderer f7746ag;

    /* JADX INFO: renamed from: ah */
    public int f7747ah;

    /* JADX INFO: renamed from: ai */
    public int f7748ai;

    /* JADX INFO: renamed from: aj */
    public List<C3808ac> f7749aj;

    /* JADX INFO: renamed from: ak */
    public C3877cs f7750ak;

    /* JADX INFO: renamed from: al */
    public C3879cu f7751al;

    /* JADX INFO: renamed from: am */
    public long f7752am;

    /* JADX INFO: renamed from: an */
    public GLMapRender f7753an;

    /* JADX INFO: renamed from: ao */
    public C4115z f7754ao;

    /* JADX INFO: renamed from: ap */
    public boolean f7755ap;

    /* JADX INFO: renamed from: aq */
    public float f7756aq;

    /* JADX INFO: renamed from: ar */
    public float f7757ar;

    /* JADX INFO: renamed from: as */
    public float f7758as;

    /* JADX INFO: renamed from: at */
    public boolean f7759at;

    /* JADX INFO: renamed from: au */
    public boolean f7760au;

    /* JADX INFO: renamed from: av */
    public boolean f7761av;

    /* JADX INFO: renamed from: aw */
    public volatile boolean f7762aw;

    /* JADX INFO: renamed from: ax */
    public volatile boolean f7763ax;

    /* JADX INFO: renamed from: ay */
    public boolean f7764ay;

    /* JADX INFO: renamed from: az */
    public boolean f7765az;

    /* JADX INFO: renamed from: b */
    public MapConfig f7766b;

    /* JADX INFO: renamed from: ba */
    public String f7767ba;

    /* JADX INFO: renamed from: bb */
    public boolean f7768bb;

    /* JADX INFO: renamed from: bc */
    public boolean f7769bc;

    /* JADX INFO: renamed from: bd */
    public int f7770bd;

    /* JADX INFO: renamed from: be */
    public EAMapPlatformGestureInfo f7771be;

    /* JADX INFO: renamed from: bf */
    public long f7772bf;

    /* JADX INFO: renamed from: bg */
    public C3826au f7773bg;

    /* JADX INFO: renamed from: bh */
    public IPoint[] f7774bh;

    /* JADX INFO: renamed from: c */
    public C3826au f7775c;

    /* JADX INFO: renamed from: d */
    public C3899do f7776d;

    /* JADX INFO: renamed from: e */
    public Context f7777e;

    /* JADX INFO: renamed from: f */
    public GLMapEngine f7778f;

    /* JADX INFO: renamed from: g */
    public int f7779g;

    /* JADX INFO: renamed from: h */
    public int f7780h;

    /* JADX INFO: renamed from: i */
    public boolean f7781i;

    /* JADX INFO: renamed from: j */
    public final Handler f7782j;

    /* JADX INFO: renamed from: k */
    public Point f7783k;

    /* JADX INFO: renamed from: l */
    public String f7784l;

    /* JADX INFO: renamed from: m */
    public float[] f7785m;

    /* JADX INFO: renamed from: n */
    public float[] f7786n;

    /* JADX INFO: renamed from: o */
    public float[] f7787o;

    /* JADX INFO: renamed from: p */
    public float[] f7788p;

    /* JADX INFO: renamed from: q */
    public String f7789q;

    /* JADX INFO: renamed from: r */
    public String f7790r;

    /* JADX INFO: renamed from: s */
    public int f7791s;

    /* JADX INFO: renamed from: t */
    public C4105p f7792t;

    /* JADX INFO: renamed from: u */
    public C4106q f7793u;

    /* JADX INFO: renamed from: v */
    public AMapGestureListener f7794v;

    /* JADX INFO: renamed from: w */
    public C3827av f7795w;

    /* JADX INFO: renamed from: x */
    public UiSettings f7796x;

    /* JADX INFO: renamed from: y */
    public IProjectionDelegate f7797y;

    /* JADX INFO: renamed from: z */
    public final C3812ag f7798z;

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final RouteOverlay addNaviRouteOverlay() {
        return null;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final AMapCameraInfo getCamerInfo() {
        return null;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final InfoWindowAnimationManager getInfoWindowAnimationManager() {
        return null;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final boolean isLockMapCameraDegree(int i) {
        return false;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void reloadMap() {
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setMaskLayerParams(int i, int i2, int i3, int i4, int i5, long j) {
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setZOrderOnTop(boolean z) throws RemoteException {
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ boolean m5479f(C4100l c4100l) {
        c4100l.f7761av = false;
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ boolean m5482i(C4100l c4100l) {
        c4100l.f7706T = false;
        return false;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void setMapWidgetListener(AMapWidgetListener aMapWidgetListener) {
        try {
            C4106q c4106q = this.f7793u;
            if (c4106q != null) {
                c4106q.m5561a(AMapWidgetListener.class.hashCode(), aMapWidgetListener);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5516b(CameraPosition cameraPosition) {
        if (this.f7766b.getMapLanguage().equals("en")) {
            boolean zM5522c = m5522c(cameraPosition);
            if (zM5522c != this.f7709W) {
                this.f7709W = zM5522c;
                m5513b(this.f7692F, zM5522c);
                return;
            }
            return;
        }
        if (this.f7709W) {
            return;
        }
        this.f7709W = true;
        m5513b(this.f7692F, true);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5522c(CameraPosition cameraPosition) {
        if (cameraPosition.zoom < 6.0f) {
            return false;
        }
        if (cameraPosition.isAbroad) {
            return true;
        }
        if (this.f7766b == null) {
            return false;
        }
        try {
            return !C3901dq.m3887a(r3.getGeoRectangle().getClipRect());
        } catch (Throwable th) {
            th.printStackTrace();
            C3908dx.m3952a(th);
            return false;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setVisibilityEx(int i) {
        IGLSurfaceView iGLSurfaceView = this.f7688B;
        if (iGLSurfaceView != null) {
            try {
                iGLSurfaceView.setVisibility(i);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void onActivityPause() {
        this.f7694H = true;
        m5519c(this.f7692F);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void onActivityResume() {
        this.f7694H = false;
        m5524d(this.f7692F);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void queueEvent(Runnable runnable) {
        long id;
        try {
            try {
                id = Thread.currentThread().getId();
            } catch (Throwable th) {
                C3908dx.m3952a(th);
                C3987gv.m4789b(th, "AMapdelegateImp", "queueEvent");
                id = -1;
            }
            if (id != -1 && id == this.f7752am) {
                runnable.run();
            } else if (this.f7778f != null) {
                this.f7688B.queueEvent(runnable);
            }
        } catch (Throwable th2) {
            C3908dx.m3952a(th2);
            C3987gv.m4789b(th2, "AMapdelegateImp", "queueEvent");
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.l$a */
    /* JADX INFO: compiled from: AMapDelegateImp.java */
    public static abstract class a implements Runnable {

        /* JADX INFO: renamed from: b */
        public boolean f7878b;

        /* JADX INFO: renamed from: c */
        public boolean f7879c;

        /* JADX INFO: renamed from: d */
        public int f7880d;

        /* JADX INFO: renamed from: e */
        public int f7881e;

        /* JADX INFO: renamed from: f */
        public int f7882f;

        /* JADX INFO: renamed from: g */
        public int f7883g;

        /* JADX INFO: renamed from: h */
        public int f7884h;

        /* JADX INFO: renamed from: i */
        public byte[] f7885i;

        /* JADX INFO: renamed from: j */
        public MyTrafficStyle f7886j;

        public a() {
            this.f7878b = false;
            this.f7879c = false;
            this.f7883g = 0;
            this.f7884h = 0;
        }

        public /* synthetic */ a(byte b) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7878b = false;
        }
    }

    public C4100l(IGLSurfaceView iGLSurfaceView, Context context) {
        this(iGLSurfaceView, context, false);
    }

    public C4100l(IGLSurfaceView iGLSurfaceView, Context context, boolean z) {
        this.f7792t = null;
        this.f7793u = new C4106q();
        byte b2 = 0;
        this.f7713a = false;
        this.f7687A = false;
        this.f7691E = false;
        this.f7693G = new AtomicBoolean(false);
        this.f7694H = false;
        this.f7766b = new MapConfig(true);
        this.f7695I = false;
        this.f7696J = false;
        this.f7699M = false;
        this.f7700N = false;
        this.f7701O = null;
        this.f7702P = null;
        this.f7703Q = false;
        this.f7704R = false;
        this.f7705S = false;
        this.f7706T = false;
        this.f7707U = 0;
        this.f7708V = true;
        this.f7709W = true;
        this.f7710X = new Rect();
        this.f7711Y = 1;
        this.f7712Z = null;
        this.f7743ad = false;
        this.f7744ae = false;
        this.f7745af = 0;
        this.f7747ah = -1;
        this.f7748ai = -1;
        this.f7749aj = new ArrayList();
        this.f7776d = null;
        this.f7752am = -1L;
        this.f7755ap = false;
        this.f7756aq = 0.0f;
        this.f7757ar = 1.0f;
        this.f7758as = 1.0f;
        this.f7759at = true;
        this.f7760au = false;
        this.f7761av = false;
        this.f7762aw = false;
        this.f7763ax = false;
        this.f7764ay = false;
        this.f7765az = false;
        this.f7714aA = new ReentrantLock();
        this.f7715aB = 0;
        this.f7781i = true;
        this.f7782j = new Handler(Looper.getMainLooper()) { // from class: com.amap.api.col.3l.l.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i;
                C3923el c3923elMo4110f;
                if (message == null || C4100l.this.f7693G.get()) {
                    return;
                }
                try {
                    i = message.what;
                } catch (Throwable th) {
                    C3987gv.m4789b(th, "AMapDelegateImp", "handleMessage");
                    th.printStackTrace();
                }
                if (i == 2) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Key验证失败：[");
                    Object obj = message.obj;
                    if (obj != null) {
                        sb.append(obj);
                    } else {
                        sb.append(C3946fh.f6695b);
                    }
                    sb.append("]");
                    Log.w("amapsdk", sb.toString());
                    return;
                }
                int i2 = 0;
                switch (i) {
                    case 10:
                        CameraPosition cameraPosition = (CameraPosition) message.obj;
                        try {
                            List listM5559a = C4100l.this.f7793u.m5559a(AMap.OnCameraChangeListener.class.hashCode());
                            if (cameraPosition != null && listM5559a != null && listM5559a.size() > 0) {
                                synchronized (listM5559a) {
                                    try {
                                        Iterator it = listM5559a.iterator();
                                        while (it.hasNext()) {
                                            ((AMap.OnCameraChangeListener) it.next()).onCameraChange(cameraPosition);
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                            break;
                        } catch (Throwable th3) {
                            C3908dx.m3952a(th3);
                        }
                        C4100l.this.f7766b.addChangedCounter();
                        return;
                    case 11:
                        try {
                            CameraPosition cameraPosition2 = C4100l.this.getCameraPosition();
                            if (cameraPosition2 != null && C4100l.this.f7689C != null) {
                                C4100l.this.f7689C.mo4092a(cameraPosition2);
                            }
                            C4100l.this.m5516b(cameraPosition2);
                            if (C4100l.this.f7761av) {
                                C4100l.m5479f(C4100l.this);
                                if (C4100l.this.f7690D != null) {
                                    C4100l.this.f7690D.setFlingState(false);
                                }
                                C4100l.this.m5511b();
                            }
                            if (C4100l.this.f7706T) {
                                C4100l.this.redrawInfoWindow();
                                C4100l.m5482i(C4100l.this);
                            }
                            C4100l.this.m5503a(cameraPosition2);
                            return;
                        } catch (Throwable th4) {
                            C3987gv.m4789b(th4, "AMapDelegateImp", "CameraUpdateFinish");
                            C3908dx.m3952a(th4);
                            return;
                        }
                    case 12:
                        if (C4100l.this.f7689C != null) {
                            C4100l.this.f7689C.mo4094a(Float.valueOf(C4100l.this.getZoomLevel()));
                            return;
                        }
                        return;
                    case 13:
                        if (C4100l.this.f7689C != null) {
                            C4100l.this.f7689C.mo4114h();
                            return;
                        }
                        return;
                    case 14:
                        try {
                            List listM5559a2 = C4100l.this.f7793u.m5559a(AMap.OnMapTouchListener.class.hashCode());
                            if (listM5559a2 == null || listM5559a2.size() <= 0) {
                                return;
                            }
                            synchronized (listM5559a2) {
                                try {
                                    Iterator it2 = listM5559a2.iterator();
                                    while (it2.hasNext()) {
                                        ((AMap.OnMapTouchListener) it2.next()).onTouch((MotionEvent) message.obj);
                                    }
                                } finally {
                                }
                                break;
                            }
                            return;
                        } catch (Throwable th5) {
                            C3987gv.m4789b(th5, "AMapDelegateImp", "onTouchHandler");
                            th5.printStackTrace();
                            return;
                        }
                    case 15:
                        Bitmap bitmap = (Bitmap) message.obj;
                        int i3 = message.arg1;
                        if (bitmap == null || C4100l.this.f7689C == null) {
                            try {
                                List listM5559a3 = C4100l.this.f7793u.m5559a(AMap.onMapPrintScreenListener.class.hashCode());
                                ArrayList arrayList = listM5559a3 != null ? new ArrayList(listM5559a3) : null;
                                List listM5559a4 = C4100l.this.f7793u.m5559a(AMap.OnMapScreenShotListener.class.hashCode());
                                ArrayList arrayList2 = listM5559a4 != null ? new ArrayList(listM5559a4) : null;
                                C4100l.this.f7793u.m5562a(Integer.valueOf(AMap.onMapPrintScreenListener.class.hashCode()));
                                C4100l.this.f7793u.m5562a(Integer.valueOf(AMap.OnMapScreenShotListener.class.hashCode()));
                                if (arrayList != null && arrayList.size() > 0) {
                                    synchronized (arrayList) {
                                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                                            try {
                                                ((AMap.onMapPrintScreenListener) arrayList.get(i4)).onMapPrint(null);
                                            } finally {
                                            }
                                            break;
                                        }
                                        break;
                                    }
                                }
                                if (arrayList2 == null || arrayList2.size() <= 0) {
                                    return;
                                }
                                synchronized (arrayList2) {
                                    while (i2 < arrayList2.size()) {
                                        try {
                                            ((AMap.OnMapScreenShotListener) arrayList2.get(i2)).onMapScreenShot(null);
                                            ((AMap.OnMapScreenShotListener) arrayList2.get(i2)).onMapScreenShot(null, i3);
                                            i2++;
                                        } finally {
                                        }
                                    }
                                    break;
                                }
                                return;
                            } catch (Throwable th6) {
                                th6.printStackTrace();
                                return;
                            }
                        }
                        Canvas canvas = new Canvas(bitmap);
                        if (C4100l.this.f7708V && (c3923elMo4110f = C4100l.this.f7689C.mo4110f()) != null) {
                            c3923elMo4110f.onDraw(canvas);
                        }
                        C4100l.this.f7689C.mo4085a(canvas);
                        try {
                            List listM5559a5 = C4100l.this.f7793u.m5559a(AMap.onMapPrintScreenListener.class.hashCode());
                            ArrayList arrayList3 = listM5559a5 != null ? new ArrayList(listM5559a5) : null;
                            List listM5559a6 = C4100l.this.f7793u.m5559a(AMap.OnMapScreenShotListener.class.hashCode());
                            ArrayList arrayList4 = listM5559a6 != null ? new ArrayList(listM5559a6) : null;
                            C4100l.this.f7793u.m5562a(Integer.valueOf(AMap.onMapPrintScreenListener.class.hashCode()));
                            C4100l.this.f7793u.m5562a(Integer.valueOf(AMap.OnMapScreenShotListener.class.hashCode()));
                            if (arrayList3 != null && arrayList3.size() > 0) {
                                synchronized (arrayList3) {
                                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                        try {
                                            ((AMap.onMapPrintScreenListener) arrayList3.get(i5)).onMapPrint(new BitmapDrawable(C4100l.this.f7777e.getResources(), bitmap));
                                        } finally {
                                        }
                                        break;
                                    }
                                    break;
                                }
                            }
                            if (arrayList4 == null || arrayList4.size() <= 0) {
                                return;
                            }
                            synchronized (arrayList4) {
                                while (i2 < arrayList4.size()) {
                                    try {
                                        ((AMap.OnMapScreenShotListener) arrayList4.get(i2)).onMapScreenShot(bitmap);
                                        ((AMap.OnMapScreenShotListener) arrayList4.get(i2)).onMapScreenShot(bitmap, i3);
                                        i2++;
                                    } finally {
                                    }
                                    break;
                                }
                                break;
                            }
                            return;
                        } catch (Throwable th7) {
                            th7.printStackTrace();
                            return;
                        }
                    case 16:
                        try {
                            List listM5559a7 = C4100l.this.f7793u.m5559a(AMap.OnMapLoadedListener.class.hashCode());
                            if (listM5559a7 != null) {
                                synchronized (listM5559a7) {
                                    while (i2 < listM5559a7.size()) {
                                        try {
                                            ((AMap.OnMapLoadedListener) listM5559a7.get(i2)).onMapLoaded();
                                            i2++;
                                        } catch (Throwable th8) {
                                            throw th8;
                                        }
                                    }
                                }
                            }
                            break;
                        } catch (Throwable th9) {
                            C3987gv.m4789b(th9, "AMapDelegateImp", "onMapLoaded");
                            th9.printStackTrace();
                            C3908dx.m3952a(th9);
                        }
                        if (C4100l.this.f7689C != null) {
                            C4100l.this.f7689C.mo4116i();
                            return;
                        }
                        return;
                    case 17:
                        C4100l c4100l = C4100l.this;
                        if (!c4100l.f7778f.isInMapAnimation(c4100l.f7692F) || C4100l.this.f7690D == null) {
                            return;
                        }
                        C4100l.this.f7690D.setFlingState(false);
                        return;
                    case 18:
                        if (C4100l.this.f7795w != null) {
                            C4100l.this.f7795w.m3352b();
                            return;
                        }
                        return;
                    case 19:
                        List listM5559a8 = C4100l.this.f7793u.m5559a(AMap.OnMapClickListener.class.hashCode());
                        if (listM5559a8 != null) {
                            DPoint dPointObtain = DPoint.obtain();
                            C4100l.this.getPixel2LatLng(message.arg1, message.arg2, dPointObtain);
                            try {
                                synchronized (listM5559a8) {
                                    try {
                                        Iterator it3 = listM5559a8.iterator();
                                        while (it3.hasNext()) {
                                            ((AMap.OnMapClickListener) it3.next()).onMapClick(new LatLng(dPointObtain.f20473y, dPointObtain.f20472x));
                                        }
                                    } finally {
                                    }
                                    break;
                                }
                                dPointObtain.recycle();
                                return;
                            } catch (Throwable th10) {
                                C3987gv.m4789b(th10, "AMapDelegateImp", "OnMapClickListener.onMapClick");
                                th10.printStackTrace();
                                return;
                            }
                        }
                        return;
                    case 20:
                        try {
                            List listM5559a9 = C4100l.this.f7793u.m5559a(AMap.OnPOIClickListener.class.hashCode());
                            if (listM5559a9 == null || listM5559a9.size() <= 0) {
                                return;
                            }
                            synchronized (listM5559a9) {
                                while (i2 < listM5559a9.size()) {
                                    try {
                                        ((AMap.OnPOIClickListener) listM5559a9.get(i2)).onPOIClick((Poi) message.obj);
                                        i2++;
                                    } catch (Throwable th11) {
                                        throw th11;
                                    }
                                    break;
                                }
                                break;
                            }
                            return;
                        } catch (Throwable th12) {
                            C3987gv.m4789b(th12, "AMapDelegateImp", "OnPOIClickListener.onPOIClick");
                            th12.printStackTrace();
                            return;
                        }
                    default:
                        return;
                }
                C3987gv.m4789b(th, "AMapDelegateImp", "handleMessage");
                th.printStackTrace();
            }
        };
        this.f7723aJ = new a() { // from class: com.amap.api.col.3l.l.11
            @Override // com.amap.api.col.p0933l.C4100l.a, java.lang.Runnable
            public final void run() {
                super.run();
                try {
                    C4100l.this.setTrafficEnabled(this.f7879c);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        };
        this.f7724aK = new a() { // from class: com.amap.api.col.3l.l.21
            @Override // com.amap.api.col.p0933l.C4100l.a, java.lang.Runnable
            public final void run() {
                super.run();
                try {
                    C4100l c4100l = C4100l.this;
                    c4100l.setCenterToPixel(c4100l.f7716aC, C4100l.this.f7717aD);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        };
        this.f7725aL = new a() { // from class: com.amap.api.col.3l.l.32
            @Override // com.amap.api.col.p0933l.C4100l.a, java.lang.Runnable
            public final void run() {
                super.run();
                C4100l.this.m5497a(this.f7882f, this.f7880d, this.f7881e);
            }
        };
        this.f7726aM = new a() { // from class: com.amap.api.col.3l.l.40
            @Override // com.amap.api.col.p0933l.C4100l.a, java.lang.Runnable
            public final void run() {
                super.run();
                C4100l.this.setMapCustomEnable(this.f7879c);
            }
        };
        this.f7727aN = new a() { // from class: com.amap.api.col.3l.l.41
            @Override // com.amap.api.col.p0933l.C4100l.a, java.lang.Runnable
            public final void run() {
                super.run();
                C4100l.this.m5501a(this.f7882f, this.f7879c);
            }
        };
        this.f7728aO = new a() { // from class: com.amap.api.col.3l.l.42
            @Override // com.amap.api.col.p0933l.C4100l.a, java.lang.Runnable
            public final void run() {
                super.run();
                try {
                    C4100l.this.setMapTextEnable(this.f7879c);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        };
        this.f7729aP = new a() { // from class: com.amap.api.col.3l.l.43
            @Override // com.amap.api.col.p0933l.C4100l.a, java.lang.Runnable
            public final void run() {
                super.run();
                try {
                    C4100l.this.setRoadArrowEnable(this.f7879c);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        };
        this.f7730aQ = new a() { // from class: com.amap.api.col.3l.l.44
            @Override // com.amap.api.col.p0933l.C4100l.a, java.lang.Runnable
            public final void run() {
                super.run();
                try {
                    C4100l.this.setNaviLabelEnable(this.f7879c, this.f7883g, this.f7884h);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        };
        this.f7731aR = new a() { // from class: com.amap.api.col.3l.l.2
            @Override // com.amap.api.col.p0933l.C4100l.a, java.lang.Runnable
            public final void run() {
                super.run();
                try {
                    C4100l.this.setConstructingRoadEnable(this.f7879c);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        };
        this.f7732aS = new a() { // from class: com.amap.api.col.3l.l.3
            @Override // com.amap.api.col.p0933l.C4100l.a, java.lang.Runnable
            public final void run() {
                super.run();
                try {
                    C4100l.this.setTrafficStyleWithTextureData(this.f7885i);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        };
        this.f7733aT = new a() { // from class: com.amap.api.col.3l.l.4
            @Override // com.amap.api.col.p0933l.C4100l.a, java.lang.Runnable
            public final void run() {
                super.run();
                try {
                    C4100l.this.setTrafficStyleWithTexture(this.f7885i, this.f7886j);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
        this.f7734aU = new a() { // from class: com.amap.api.col.3l.l.5
            @Override // com.amap.api.col.p0933l.C4100l.a, java.lang.Runnable
            public final void run() {
                super.run();
                C4100l.this.m5513b(this.f7882f, this.f7879c);
            }
        };
        this.f7735aV = new a() { // from class: com.amap.api.col.3l.l.6
            @Override // com.amap.api.col.p0933l.C4100l.a, java.lang.Runnable
            public final void run() {
                super.run();
                try {
                    C4100l.this.setIndoorEnabled(this.f7879c);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        };
        this.f7736aW = new Runnable() { // from class: com.amap.api.col.3l.l.7
            @Override // java.lang.Runnable
            public final void run() {
                C3923el c3923elMo4110f;
                if (C4100l.this.f7689C == null || (c3923elMo4110f = C4100l.this.f7689C.mo4110f()) == null) {
                    return;
                }
                c3923elMo4110f.m4143c();
            }
        };
        this.f7737aX = new a() { // from class: com.amap.api.col.3l.l.8
            @Override // com.amap.api.col.p0933l.C4100l.a, java.lang.Runnable
            public final void run() {
                super.run();
                C4100l.this.m5520c(this.f7882f, this.f7879c);
            }
        };
        this.f7739aZ = "";
        this.f7767ba = "";
        this.f7768bb = false;
        this.f7769bc = false;
        this.f7770bd = 0;
        this.f7771be = new EAMapPlatformGestureInfo();
        this.f7783k = new Point();
        this.f7772bf = 0L;
        this.f7784l = null;
        this.f7773bg = null;
        this.f7785m = new float[16];
        this.f7786n = new float[16];
        this.f7787o = new float[16];
        this.f7774bh = null;
        this.f7788p = new float[12];
        this.f7789q = "precision highp float;\nattribute vec3 aVertex;//顶点数组,三维坐标\nuniform mat4 aMVPMatrix;//mvp矩阵\nvoid main(){\n  gl_Position = aMVPMatrix * vec4(aVertex, 1.0);\n}";
        this.f7790r = "//有颜色 没有纹理\nprecision highp float;\nvoid main(){\n  gl_FragColor = vec4(1.0,0,0,1.0);\n}";
        this.f7791s = -1;
        this.f7777e = context;
        C3954fp c3954fpM4472a = C3953fo.m4472a(context, C3908dx.m3941a());
        C3953fo.c cVar = c3954fpM4472a.f6884a;
        C3953fo.c cVar2 = C3953fo.c.SuccessCode;
        if (cVar == cVar2) {
            C3910dz.m3987a(context);
            C3910dz.m3988a(C3909dy.f6330c, "init map delegate");
        }
        C5660b c5660b = new C5660b();
        this.f7738aY = c5660b;
        c5660b.m17799a();
        this.f7738aY.m17800b();
        C3987gv.m4781a(this.f7777e);
        C3896dl.m3845a().m3849a(this.f7777e);
        C4112w.f7977b = C3945fg.m4290c(context);
        C3888dc.m3825a(this.f7777e);
        this.f7754ao = new C4115z(this);
        GLMapRender gLMapRender = new GLMapRender(this);
        this.f7753an = gLMapRender;
        this.f7688B = iGLSurfaceView;
        iGLSurfaceView.setRenderer(gLMapRender);
        C3806aa c3806aa = new C3806aa(this, this.f7777e);
        this.f7690D = c3806aa;
        this.f7778f = new GLMapEngine(this.f7777e, this);
        this.f7689C = new C3919eh(this.f7777e, this, c3806aa);
        this.f7798z = new C3812ag(this);
        this.f7689C.mo4091a(new c(this, b2));
        this.f7718aE = new b();
        iGLSurfaceView.setRenderMode(0);
        this.f7753an.setRenderFps(15.0f);
        this.f7778f.setMapListener(this);
        this.f7797y = new C3809ad(this);
        this.f7792t = new C4105p(this);
        C3827av c3827av = new C3827av(this.f7777e);
        this.f7795w = c3827av;
        c3827av.m3348a(this.f7689C);
        this.f7795w.m3353b(new C3873cn(c3806aa, context));
        this.f7740aa = new C4109t(this.f7777e, this);
        this.f7698L = new C3828aw(this.f7777e);
        this.f7750ak = new C3877cs(this.f7777e, this);
        C3879cu c3879cu = new C3879cu(this.f7777e);
        this.f7751al = c3879cu;
        c3879cu.m3706a(this);
        m5506a(z);
        MapConfig mapConfig = this.f7766b;
        C4073k c4073k = new C4073k(this, this.f7777e, mapConfig != null ? mapConfig.isAbroadEnable() : false);
        this.f7721aH = c4073k;
        c4073k.m5302a(this);
        if (c3954fpM4472a.f6884a != cVar2) {
            this.f7766b.setMapEnable(false);
        }
        this.f7692F = this.f7778f.getEngineIDWithType(1);
    }

    /* JADX INFO: renamed from: a */
    public final void m5506a(boolean z) {
        C5660b c5660b = this.f7738aY;
        if (c5660b != null) {
            Object objM17808j = c5660b.m17808j();
            if (objM17808j != null && (objM17808j instanceof Boolean)) {
                MapConfig mapConfig = this.f7766b;
                if (mapConfig != null) {
                    mapConfig.setAbroadEnable(z && ((Boolean) objM17808j).booleanValue());
                }
                if (z && ((Boolean) objM17808j).booleanValue()) {
                    MapsInitializer.setSupportRecycleView(false);
                }
            }
            Object objM17808j2 = this.f7738aY.m17808j();
            if (objM17808j2 != null && (objM17808j2 instanceof Boolean)) {
                this.f7689C.mo4098a(((Boolean) objM17808j2).booleanValue());
            }
            Object objM17808j3 = this.f7738aY.m17808j();
            if (objM17808j2 == null || !(objM17808j2 instanceof Integer)) {
                return;
            }
            this.f7745af = ((Integer) objM17808j3).intValue();
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final C5660b getAMapExtraInterfaceManager() {
        return this.f7738aY;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final IGlOverlayLayer getGlOverlayLayer() {
        return this.f7690D;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void setMapEnable(boolean z) {
        MapConfig mapConfig = this.f7766b;
        if (mapConfig != null) {
            mapConfig.setMapEnable(z);
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final GLMapEngine getGLMapEngine() {
        return this.f7778f;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void setGestureStatus(int i, int i2) {
        if (this.f7715aB == 0 || i2 != 5) {
            this.f7715aB = i2;
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final float getPreciseLevel(int i) {
        MapConfig mapConfig = this.f7766b;
        if (mapConfig != null) {
            return mapConfig.getSZ();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: c */
    public final float m5518c() {
        if (this.f7766b != null) {
            return getMapConfig().getSZ();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5509a(int i, int i2) {
        AbstractCameraUpdateMessage abstractCameraUpdateMessageM3251a;
        if (!this.f7762aw || ((int) m5518c()) >= this.f7766b.getMaxZoomLevel()) {
            return false;
        }
        try {
            if (!this.f7695I && !this.f7798z.isZoomInByScreenCenter()) {
                Point point = this.f7783k;
                point.x = i;
                point.y = i2;
                abstractCameraUpdateMessageM3251a = C3817al.m3251a(1.0f, point);
            } else {
                abstractCameraUpdateMessageM3251a = C3817al.m3251a(1.0f, (Point) null);
            }
            animateCamera(abstractCameraUpdateMessageM3251a);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AMapDelegateImp", "onDoubleTap");
            th.printStackTrace();
        }
        resetRenderTime();
        return true;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void zoomOut(int i) {
        if (this.f7762aw && ((int) m5518c()) > this.f7766b.getMinZoomLevel()) {
            try {
                animateCamera(C3817al.m3259b());
            } catch (Throwable th) {
                C3987gv.m4789b(th, "AMapDelegateImp", "onDoubleTap");
                th.printStackTrace();
            }
            resetRenderTime();
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final boolean isLockMapAngle(int i) {
        return m5533g(i);
    }

    /* JADX INFO: renamed from: d */
    public final void m5523d() {
        if (this.f7762aw) {
            this.f7754ao.m5689a();
            this.f7755ap = true;
            this.f7760au = true;
            try {
                stopAnimation();
            } catch (RemoteException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5526e() {
        this.f7755ap = true;
        this.f7760au = false;
        if (this.f7704R) {
            this.f7704R = false;
        }
        if (this.f7703Q) {
            this.f7703Q = false;
        }
        if (this.f7705S) {
            this.f7705S = false;
        }
        try {
            if (this.f7699M) {
                List listM5559a = this.f7793u.m5559a(AMap.OnMarkerDragListener.class.hashCode());
                if (listM5559a != null && listM5559a.size() > 0 && this.f7701O != null) {
                    synchronized (listM5559a) {
                        for (int i = 0; i < listM5559a.size(); i++) {
                            try {
                                ((AMap.OnMarkerDragListener) listM5559a.get(i)).onMarkerDragEnd(this.f7701O);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    this.f7701O = null;
                }
                this.f7699M = false;
            }
        } catch (Throwable th2) {
            C3987gv.m4789b(th2, "AMapDelegateImp", "OnMarkerDragListener.onMarkerDragEnd");
            th2.printStackTrace();
        }
        if (this.f7700N) {
            if (this.f7702P != null) {
                this.f7702P = null;
            }
            this.f7700N = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5502a(MotionEvent motionEvent) throws RemoteException {
        if (!this.f7699M || this.f7701O == null) {
            return;
        }
        int x = (int) motionEvent.getX();
        int y = (int) (motionEvent.getY() - 60.0f);
        if (this.f7701O.getPosition() != null) {
            DPoint dPointObtain = DPoint.obtain();
            getPixel2LatLng(x, y, dPointObtain);
            LatLng latLng = new LatLng(dPointObtain.f20473y, dPointObtain.f20472x);
            dPointObtain.recycle();
            this.f7701O.setPosition(latLng);
            try {
                List listM5559a = this.f7793u.m5559a(AMap.OnMarkerDragListener.class.hashCode());
                if (listM5559a == null || listM5559a.size() <= 0) {
                    return;
                }
                synchronized (listM5559a) {
                    for (int i = 0; i < listM5559a.size(); i++) {
                        try {
                            ((AMap.OnMarkerDragListener) listM5559a.get(i)).onMarkerDrag(this.f7701O);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5515b(MotionEvent motionEvent) {
        if (!this.f7700N || this.f7702P == null) {
            return;
        }
        int x = (int) motionEvent.getX();
        int y = (int) (motionEvent.getY() - 60.0f);
        if (this.f7702P.getLatlng() != null) {
            DPoint dPointObtain = DPoint.obtain();
            getPixel2LatLng(x, y, dPointObtain);
            LatLng latLng = new LatLng(dPointObtain.f20473y, dPointObtain.f20472x);
            dPointObtain.recycle();
            this.f7702P.setLatLng(latLng);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5517b(boolean z) {
        this.f7759at = z;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void clearTileCache() {
        this.f7690D.clearTileCache();
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final GLMapState getMapProjection() {
        GLMapEngine gLMapEngine = this.f7778f;
        if (gLMapEngine != null) {
            return gLMapEngine.getMapState(this.f7692F);
        }
        return null;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void showMyLocationOverlay(Location location) throws RemoteException {
        if (location == null) {
            return;
        }
        try {
            if (this.f7691E && this.f7698L != null) {
                if (this.f7697K == null) {
                    this.f7697K = new C3871cl(this, this.f7777e);
                }
                if (location.getLongitude() != 0.0d && location.getLatitude() != 0.0d) {
                    this.f7697K.m3655a(location);
                }
                List listM5559a = this.f7793u.m5559a(AMap.OnMyLocationChangeListener.class.hashCode());
                if (listM5559a != null && listM5559a.size() > 0) {
                    synchronized (listM5559a) {
                        for (int i = 0; i < listM5559a.size(); i++) {
                            try {
                                ((AMap.OnMyLocationChangeListener) listM5559a.get(i)).onMyLocationChange(location);
                            } finally {
                            }
                        }
                    }
                }
                resetRenderTime();
                return;
            }
            C3871cl c3871cl = this.f7697K;
            if (c3871cl != null) {
                c3871cl.m3661c();
            }
            this.f7697K = null;
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AMapDelegateImp", "showMyLocationOverlay");
            th.printStackTrace();
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final boolean removeGLOverlay(String str) throws RemoteException {
        resetRenderTime();
        return this.f7690D.removeOverlay(str);
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final boolean removeGLModel(String str) {
        try {
            this.f7690D.removeOverlay(str);
            return false;
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AMapDelegateImp", "removeGLModel");
            th.printStackTrace();
            return false;
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void changeGLOverlayIndex() {
        this.f7690D.changeOverlayIndex();
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final float checkZoomLevel(float f) throws RemoteException {
        return C3908dx.m3930a(this.f7766b, f);
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void latlon2Geo(double d2, double d3, IPoint iPoint) {
        Point pointLatLongToPixels = VirtualEarthProjection.latLongToPixels(d2, d3, 20);
        ((Point) iPoint).x = pointLatLongToPixels.x;
        ((Point) iPoint).y = pointLatLongToPixels.y;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void geo2Map(int i, int i2, FPoint fPoint) {
        ((PointF) fPoint).x = (int) (((double) i) - this.f7766b.getSX());
        ((PointF) fPoint).y = (int) (((double) i2) - this.f7766b.getSY());
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void geo2Latlng(int i, int i2, DPoint dPoint) {
        DPoint dPointPixelsToLatLong = VirtualEarthProjection.pixelsToLatLong(i, i2, 20);
        dPoint.f20472x = dPointPixelsToLatLong.f20472x;
        dPoint.f20473y = dPointPixelsToLatLong.f20473y;
        dPointPixelsToLatLong.recycle();
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final float getZoomLevel() {
        return m5518c();
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final IUiSettingsDelegate getUiSettings() {
        return this.f7798z;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final IProjectionDelegate getProjection() throws RemoteException {
        return this.f7797y;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final C4073k getCustomStyleManager() {
        return this.f7721aH;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final AMap.OnCameraChangeListener getOnCameraChangeListener() throws RemoteException {
        try {
            List listM5559a = this.f7793u.m5559a(AMap.OnCameraChangeListener.class.hashCode());
            if (listM5559a == null && listM5559a.size() != 0) {
                return (AMap.OnCameraChangeListener) listM5559a.get(0);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void showInfoWindow(BaseOverlayImp baseOverlayImp) throws RemoteException {
        C3827av c3827av;
        if (baseOverlayImp == null || (c3827av = this.f7795w) == null) {
            return;
        }
        try {
            c3827av.m3347a(baseOverlayImp);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void showInfoWindow(BaseOverlay baseOverlay) throws RemoteException {
        C3827av c3827av;
        if (baseOverlay == null || (c3827av = this.f7795w) == null) {
            return;
        }
        try {
            c3827av.m3346a(baseOverlay);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void hideInfoWindow() {
        C3827av c3827av = this.f7795w;
        if (c3827av != null) {
            c3827av.m3355c();
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void getLatLng2Map(double d2, double d3, FPoint fPoint) {
        IPoint iPointObtain = IPoint.obtain();
        latlon2Geo(d2, d3, iPointObtain);
        geo2Map(((Point) iPointObtain).x, ((Point) iPointObtain).y, fPoint);
        iPointObtain.recycle();
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void getPixel2LatLng(int i, int i2, DPoint dPoint) {
        GLMapEngine gLMapEngine;
        GLMapState mapState;
        if (this.f7693G.get() || !this.f7762aw || (gLMapEngine = this.f7778f) == null || (mapState = gLMapEngine.getMapState(this.f7692F)) == null) {
            return;
        }
        IPoint iPointObtain = IPoint.obtain();
        mapState.screenToP20Point(i, i2, iPointObtain);
        DPoint dPointPixelsToLatLong = VirtualEarthProjection.pixelsToLatLong(((Point) iPointObtain).x, ((Point) iPointObtain).y, 20);
        dPoint.f20472x = dPointPixelsToLatLong.f20472x;
        dPoint.f20473y = dPointPixelsToLatLong.f20473y;
        iPointObtain.recycle();
        dPointPixelsToLatLong.recycle();
    }

    /* JADX INFO: renamed from: a */
    public final void m5505a(GLMapState gLMapState, int i, int i2, DPoint dPoint) {
        if (!this.f7762aw || this.f7778f == null) {
            return;
        }
        gLMapState.screenToP20Point(i, i2, new Point());
        DPoint dPointPixelsToLatLong = VirtualEarthProjection.pixelsToLatLong(r0.x, r0.y, 20);
        dPoint.f20472x = dPointPixelsToLatLong.f20472x;
        dPoint.f20473y = dPointPixelsToLatLong.f20473y;
        dPointPixelsToLatLong.recycle();
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void getLatLng2Pixel(double d2, double d3, IPoint iPoint) {
        if (this.f7693G.get() || !this.f7762aw || this.f7778f == null) {
            return;
        }
        try {
            Point pointLatLongToPixels = VirtualEarthProjection.latLongToPixels(d2, d3, 20);
            FPoint fPointObtain = FPoint.obtain();
            m5500a(pointLatLongToPixels.x, pointLatLongToPixels.y, fPointObtain);
            if (((PointF) fPointObtain).x == -10000.0f && ((PointF) fPointObtain).y == -10000.0f) {
                GLMapState gLMapState = (GLMapState) this.f7778f.getNewMapState(this.f7692F);
                gLMapState.setCameraDegree(0.0f);
                gLMapState.recalculate();
                gLMapState.p20ToScreenPoint(pointLatLongToPixels.x, pointLatLongToPixels.y, fPointObtain);
                gLMapState.recycle();
            }
            ((Point) iPoint).x = (int) ((PointF) fPointObtain).x;
            ((Point) iPoint).y = (int) ((PointF) fPointObtain).y;
            fPointObtain.recycle();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void getPixel2Geo(int i, int i2, IPoint iPoint) {
        GLMapEngine gLMapEngine;
        GLMapState mapState;
        if (this.f7693G.get() || !this.f7762aw || (gLMapEngine = this.f7778f) == null || (mapState = gLMapEngine.getMapState(this.f7692F)) == null) {
            return;
        }
        mapState.screenToP20Point(i, i2, iPoint);
    }

    /* JADX INFO: renamed from: a */
    public final void m5500a(int i, int i2, FPoint fPoint) {
        GLMapEngine gLMapEngine;
        GLMapState mapState;
        if (this.f7693G.get() || !this.f7762aw || (gLMapEngine = this.f7778f) == null || (mapState = gLMapEngine.getMapState(this.f7692F)) == null) {
            return;
        }
        mapState.p20ToScreenPoint(i, i2, fPoint);
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void redrawInfoWindow() {
        if (!this.f7693G.get() && this.f7762aw) {
            this.f7782j.sendEmptyMessage(18);
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final C3827av getInfoWindowDelegate() {
        return this.f7795w;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void showZoomControlsEnabled(boolean z) {
        InterfaceC3920ei interfaceC3920ei;
        if (this.f7693G.get() || (interfaceC3920ei = this.f7689C) == null) {
            return;
        }
        interfaceC3920ei.mo4099b(Boolean.valueOf(z));
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void showIndoorSwitchControlsEnabled(boolean z) {
        InterfaceC3920ei interfaceC3920ei;
        if (this.f7693G.get() || (interfaceC3920ei = this.f7689C) == null) {
            return;
        }
        interfaceC3920ei.mo4093a(Boolean.valueOf(z));
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void showMyLocationButtonEnabled(boolean z) {
        InterfaceC3920ei interfaceC3920ei;
        if (this.f7693G.get() || (interfaceC3920ei = this.f7689C) == null) {
            return;
        }
        interfaceC3920ei.mo4103c(Boolean.valueOf(z));
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void showCompassEnabled(boolean z) {
        InterfaceC3920ei interfaceC3920ei;
        if (this.f7693G.get() || (interfaceC3920ei = this.f7689C) == null) {
            return;
        }
        interfaceC3920ei.mo4106d(Boolean.valueOf(z));
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void showScaleEnabled(boolean z) {
        InterfaceC3920ei interfaceC3920ei;
        if (this.f7693G.get() || (interfaceC3920ei = this.f7689C) == null) {
            return;
        }
        interfaceC3920ei.mo4109e(Boolean.valueOf(z));
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void setZoomPosition(int i) {
        InterfaceC3920ei interfaceC3920ei;
        if (this.f7693G.get() || (interfaceC3920ei = this.f7689C) == null) {
            return;
        }
        interfaceC3920ei.mo4095a(Integer.valueOf(i));
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final Rect getRect() {
        return this.f7710X;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final LatLngBounds getMapBounds(LatLng latLng, float f, float f2, float f3) {
        int mapWidth = getMapWidth();
        int mapHeight = getMapHeight();
        if (mapWidth <= 0 || mapHeight <= 0 || this.f7693G.get()) {
            return null;
        }
        float fM3930a = C3908dx.m3930a(this.f7766b, f);
        GLMapState gLMapState = new GLMapState(this.f7692F, this.f7778f.getNativeInstance());
        if (latLng != null) {
            IPoint iPointObtain = IPoint.obtain();
            latlon2Geo(latLng.latitude, latLng.longitude, iPointObtain);
            gLMapState.setCameraDegree(f3);
            gLMapState.setMapAngle(f2);
            gLMapState.setMapGeoCenter(((Point) iPointObtain).x, ((Point) iPointObtain).y);
            gLMapState.setMapZoomer(fM3930a);
            gLMapState.recalculate();
            iPointObtain.recycle();
        }
        DPoint dPointObtain = DPoint.obtain();
        m5505a(gLMapState, 0, 0, dPointObtain);
        LatLng latLng2 = new LatLng(dPointObtain.f20473y, dPointObtain.f20472x, false);
        m5505a(gLMapState, mapWidth, mapHeight, dPointObtain);
        LatLng latLng3 = new LatLng(dPointObtain.f20473y, dPointObtain.f20472x, false);
        dPointObtain.recycle();
        gLMapState.recycle();
        return LatLngBounds.builder().include(latLng3).include(latLng2).build();
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void onResume() {
        try {
            this.f7753an.setRenderFps(15.0f);
            this.f7688B.setRenderMode(0);
            IGlOverlayLayer iGlOverlayLayer = this.f7690D;
            if (iGlOverlayLayer != null) {
                iGlOverlayLayer.setFlingState(true);
            }
            C3871cl c3871cl = this.f7697K;
            if (c3871cl != null) {
                c3871cl.m3659b();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void onPause() {
        m5529f();
        IGlOverlayLayer iGlOverlayLayer = this.f7690D;
        if (iGlOverlayLayer != null) {
            iGlOverlayLayer.setFlingState(false);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m5529f() {
        GLMapState gLMapState;
        GLMapEngine gLMapEngine = this.f7778f;
        if (gLMapEngine == null || (gLMapState = (GLMapState) gLMapEngine.getNewMapState(this.f7692F)) == null) {
            return;
        }
        IPoint iPointObtain = IPoint.obtain();
        gLMapState.recalculate();
        gLMapState.getMapGeoCenter(iPointObtain);
        this.f7766b.setSX(((Point) iPointObtain).x);
        this.f7766b.setSY(((Point) iPointObtain).y);
        this.f7766b.setSZ(gLMapState.getMapZoomer());
        this.f7766b.setSC(gLMapState.getCameraDegree());
        this.f7766b.setSR(gLMapState.getMapAngle());
        gLMapState.recycle();
        iPointObtain.recycle();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f7694H || !this.f7762aw || !this.f7759at) {
            return false;
        }
        EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f7771be;
        eAMapPlatformGestureInfo.mGestureState = 3;
        eAMapPlatformGestureInfo.mGestureType = 8;
        eAMapPlatformGestureInfo.mLocation = new float[]{motionEvent.getX(), motionEvent.getY()};
        getEngineIDWithGestureInfo(this.f7771be);
        m5541l();
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            m5542m();
            m5523d();
        } else if (action == 1) {
            m5526e();
        }
        if (motionEvent.getAction() == 2 && this.f7699M) {
            try {
                m5502a(motionEvent);
            } catch (Throwable th) {
                C3987gv.m4789b(th, "AMapDelegateImp", "onDragMarker");
                th.printStackTrace();
            }
            return true;
        }
        if (motionEvent.getAction() == 2 && this.f7700N) {
            try {
                m5515b(motionEvent);
            } catch (Throwable th2) {
                C3987gv.m4789b(th2, "AMapDelegateImp", "onDragGLTF");
                th2.printStackTrace();
            }
            return true;
        }
        if (this.f7755ap) {
            try {
                this.f7754ao.m5692a(motionEvent);
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        }
        try {
            List listM5559a = this.f7793u.m5559a(AMap.OnMapTouchListener.class.hashCode());
            if (listM5559a != null && listM5559a.size() > 0) {
                this.f7782j.removeMessages(14);
                Message messageObtainMessage = this.f7782j.obtainMessage();
                messageObtainMessage.what = 14;
                messageObtainMessage.obj = MotionEvent.obtain(motionEvent);
                messageObtainMessage.sendToTarget();
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void pixel2Map(int i, int i2, PointF pointF) {
        if (!this.f7762aw || this.f7694H || this.f7778f == null) {
            return;
        }
        IPoint iPointObtain = IPoint.obtain();
        getPixel2Geo(i, i2, iPointObtain);
        pointF.x = ((Point) iPointObtain).x - ((float) this.f7766b.getSX());
        pointF.y = ((Point) iPointObtain).y - ((float) this.f7766b.getSY());
        iPointObtain.recycle();
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void map2Geo(float f, float f2, IPoint iPoint) {
        ((Point) iPoint).x = (int) (((double) f) + this.f7766b.getSX());
        ((Point) iPoint).y = (int) (((double) f2) + this.f7766b.getSY());
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final float toMapLenWithWin(int i) {
        GLMapEngine gLMapEngine;
        if (!this.f7762aw || this.f7694H || (gLMapEngine = this.f7778f) == null) {
            return 0.0f;
        }
        return gLMapEngine.getMapState(this.f7692F).getGLUnitWithWin(i);
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final CameraPosition getCameraPositionPrj(boolean z) {
        LatLng latLngM5532g;
        try {
            if (this.f7766b == null) {
                return null;
            }
            if (this.f7762aw && !this.f7694H && this.f7778f != null) {
                if (z) {
                    DPoint dPointObtain = DPoint.obtain();
                    getPixel2LatLng(this.f7766b.getAnchorX(), this.f7766b.getAnchorY(), dPointObtain);
                    latLngM5532g = new LatLng(dPointObtain.f20473y, dPointObtain.f20472x, false);
                    dPointObtain.recycle();
                } else {
                    latLngM5532g = m5532g();
                }
                return CameraPosition.builder().target(latLngM5532g).bearing(this.f7766b.getSR()).tilt(this.f7766b.getSC()).zoom(this.f7766b.getSZ()).build();
            }
            DPoint dPointObtain2 = DPoint.obtain();
            geo2Latlng((int) this.f7766b.getSX(), (int) this.f7766b.getSY(), dPointObtain2);
            LatLng latLng = new LatLng(dPointObtain2.f20473y, dPointObtain2.f20472x);
            dPointObtain2.recycle();
            return CameraPosition.builder().target(latLng).bearing(this.f7766b.getSR()).tilt(this.f7766b.getSC()).zoom(this.f7766b.getSZ()).build();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public final LatLng m5532g() {
        MapConfig mapConfig = this.f7766b;
        if (mapConfig == null) {
            return null;
        }
        DPoint dPointPixelsToLatLong = VirtualEarthProjection.pixelsToLatLong(mapConfig.getSX(), this.f7766b.getSY(), 20);
        LatLng latLng = new LatLng(dPointPixelsToLatLong.f20473y, dPointPixelsToLatLong.f20472x, false);
        dPointPixelsToLatLong.recycle();
        return latLng;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final boolean isUseAnchor() {
        return this.f7695I;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final Point getWaterMarkerPositon() {
        InterfaceC3920ei interfaceC3920ei = this.f7689C;
        if (interfaceC3920ei != null) {
            return interfaceC3920ei.mo4082a();
        }
        return new Point();
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final View getGLMapView() {
        Object obj = this.f7688B;
        if (obj instanceof View) {
            return (View) obj;
        }
        return null;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final boolean canShowIndoorSwitch() {
        C3826au c3826au;
        if (getZoomLevel() < 17.0f || (c3826au = this.f7775c) == null || c3826au.f5925g == null) {
            return false;
        }
        FPoint fPointObtain = FPoint.obtain();
        Point point = this.f7775c.f5925g;
        m5500a(point.x, point.y, fPointObtain);
        return this.f7710X.contains((int) ((PointF) fPointObtain).x, (int) ((PointF) fPointObtain).y);
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m5535h() {
        synchronized (this.f7749aj) {
            try {
                int size = this.f7749aj.size();
                for (int i = 0; i < size; i++) {
                    this.f7749aj.get(i).m3227a().recycle();
                }
                this.f7749aj.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final int getLogoPosition() {
        try {
            return this.f7798z.getLogoPosition();
        } catch (RemoteException e) {
            C3987gv.m4789b(e, "AMapDelegateImp", "getLogoPosition");
            e.printStackTrace();
            return 0;
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void setLogoPosition(int i) {
        InterfaceC3920ei interfaceC3920ei = this.f7689C;
        if (interfaceC3920ei != null) {
            interfaceC3920ei.mo4100b(Integer.valueOf(i));
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void setLogoBottomMargin(int i) {
        InterfaceC3920ei interfaceC3920ei = this.f7689C;
        if (interfaceC3920ei != null) {
            interfaceC3920ei.mo4104c(Integer.valueOf(i));
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void setLogoLeftMargin(int i) {
        InterfaceC3920ei interfaceC3920ei = this.f7689C;
        if (interfaceC3920ei != null) {
            interfaceC3920ei.mo4107d(Integer.valueOf(i));
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final float getLogoMarginRate(int i) {
        InterfaceC3920ei interfaceC3920ei = this.f7689C;
        if (interfaceC3920ei != null) {
            return interfaceC3920ei.mo4081a(i);
        }
        return 0.0f;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void setLogoMarginRate(int i, float f) {
        InterfaceC3920ei interfaceC3920ei = this.f7689C;
        if (interfaceC3920ei != null) {
            interfaceC3920ei.mo4096a(Integer.valueOf(i), Float.valueOf(f));
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final int getMaskLayerType() {
        return this.f7747ah;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void post(Runnable runnable) {
        IGLSurfaceView iGLSurfaceView = this.f7688B;
        if (iGLSurfaceView != null) {
            iGLSurfaceView.post(runnable);
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void onLongPress(int i, MotionEvent motionEvent) {
        int i2 = 0;
        try {
            this.f7703Q = false;
            m5512b(i);
            BaseOverlay hitBaseOverlay = this.f7690D.getHitBaseOverlay(motionEvent, 1);
            if (hitBaseOverlay instanceof Marker) {
                this.f7701O = (Marker) hitBaseOverlay;
            }
            BaseOverlay hitBaseOverlay2 = this.f7690D.getHitBaseOverlay(motionEvent, 3);
            if (hitBaseOverlay2 instanceof GLTFOverlay) {
                this.f7702P = (GLTFOverlay) hitBaseOverlay2;
            }
            Marker marker = this.f7701O;
            if (marker != null && marker.isDraggable()) {
                LatLng position = this.f7701O.getPosition();
                if (position != null) {
                    IPoint iPointObtain = IPoint.obtain();
                    getLatLng2Pixel(position.latitude, position.longitude, iPointObtain);
                    ((Point) iPointObtain).y -= 60;
                    DPoint dPointObtain = DPoint.obtain();
                    getPixel2LatLng(((Point) iPointObtain).x, ((Point) iPointObtain).y, dPointObtain);
                    this.f7701O.setPosition(new LatLng(dPointObtain.f20473y, dPointObtain.f20472x));
                    this.f7690D.set2Top(this.f7701O.getId());
                    try {
                        List listM5559a = this.f7793u.m5559a(AMap.OnMarkerDragListener.class.hashCode());
                        if (listM5559a != null && listM5559a.size() > 0) {
                            synchronized (listM5559a) {
                                while (i2 < listM5559a.size()) {
                                    try {
                                        ((AMap.OnMarkerDragListener) listM5559a.get(i2)).onMarkerDragStart(this.f7701O);
                                        i2++;
                                    } finally {
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        C3987gv.m4789b(th, "AMapDelegateImp", "onMarkerDragStart");
                        th.printStackTrace();
                    }
                    this.f7699M = true;
                    iPointObtain.recycle();
                    dPointObtain.recycle();
                }
            } else {
                GLTFOverlay gLTFOverlay = this.f7702P;
                if (gLTFOverlay != null && gLTFOverlay.isDraggable()) {
                    LatLng latlng = this.f7702P.getLatlng();
                    if (latlng != null) {
                        IPoint iPointObtain2 = IPoint.obtain();
                        getLatLng2Pixel(latlng.latitude, latlng.longitude, iPointObtain2);
                        ((Point) iPointObtain2).y -= 60;
                        DPoint dPointObtain2 = DPoint.obtain();
                        getPixel2LatLng(((Point) iPointObtain2).x, ((Point) iPointObtain2).y, dPointObtain2);
                        this.f7702P.setLatLng(new LatLng(dPointObtain2.f20473y, dPointObtain2.f20472x));
                        this.f7690D.set2Top(this.f7702P.getId());
                        this.f7700N = true;
                        iPointObtain2.recycle();
                        dPointObtain2.recycle();
                    }
                } else {
                    List listM5559a2 = this.f7793u.m5559a(AMap.OnMapLongClickListener.class.hashCode());
                    if (listM5559a2 != null && listM5559a2.size() > 0) {
                        DPoint dPointObtain3 = DPoint.obtain();
                        getPixel2LatLng((int) motionEvent.getX(), (int) motionEvent.getY(), dPointObtain3);
                        synchronized (listM5559a2) {
                            while (i2 < listM5559a2.size()) {
                                try {
                                    ((AMap.OnMapLongClickListener) listM5559a2.get(i2)).onMapLongClick(new LatLng(dPointObtain3.f20473y, dPointObtain3.f20472x));
                                    i2++;
                                } finally {
                                }
                            }
                        }
                        this.f7704R = true;
                        dPointObtain3.recycle();
                    }
                }
            }
            this.f7753an.resetTickCount(30);
        } catch (Throwable th2) {
            C3987gv.m4789b(th2, "AMapDelegateImp", "onLongPress");
            th2.printStackTrace();
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final boolean onDoubleTap(int i, MotionEvent motionEvent) {
        if (!this.f7762aw) {
            return false;
        }
        m5509a((int) motionEvent.getX(), (int) motionEvent.getY());
        return false;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final boolean onSingleTapConfirmed(int i, MotionEvent motionEvent) {
        if (!this.f7762aw) {
            return false;
        }
        try {
            m5512b(i);
            if (m5537h(motionEvent) || m5528e(motionEvent) || m5534g(motionEvent)) {
                return true;
            }
            m5525d(motionEvent);
            if (m5531f(motionEvent)) {
                return true;
            }
            m5521c(motionEvent);
            return true;
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AMapDelegateImp", "onSingleTapUp");
            th.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5521c(final MotionEvent motionEvent) {
        queueEvent(new Runnable() { // from class: com.amap.api.col.3l.l.9
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C4100l.this.f7778f.addGestureSingleTapMessage(motionEvent.getX(), motionEvent.getY());
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m5495a(final double d2, final double d3) {
        this.f7782j.post(new Runnable() { // from class: com.amap.api.col.3l.l.10
            @Override // java.lang.Runnable
            public final void run() {
                Message messageObtain = Message.obtain();
                messageObtain.what = 19;
                messageObtain.arg1 = (int) d2;
                messageObtain.arg2 = (int) d3;
                C4100l.this.f7782j.sendMessage(messageObtain);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final boolean m5525d(MotionEvent motionEvent) {
        try {
            List listM5559a = this.f7793u.m5559a(AMap.OnPolylineClickListener.class.hashCode());
            if (listM5559a != null && listM5559a.size() > 0) {
                DPoint dPointObtain = DPoint.obtain();
                getPixel2LatLng((int) motionEvent.getX(), (int) motionEvent.getY(), dPointObtain);
                LatLng latLng = new LatLng(dPointObtain.f20473y, dPointObtain.f20472x);
                dPointObtain.recycle();
                Polyline hitOverlay = this.f7690D.getHitOverlay(latLng, 2);
                if (hitOverlay != null) {
                    synchronized (listM5559a) {
                        try {
                            Iterator it = listM5559a.iterator();
                            while (it.hasNext()) {
                                ((AMap.OnPolylineClickListener) it.next()).onPolylineClick(hitOverlay);
                            }
                        } finally {
                        }
                    }
                    return false;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m5528e(MotionEvent motionEvent) throws RemoteException {
        LatLng position;
        DPoint dPointObtain = DPoint.obtain();
        getPixel2LatLng((int) motionEvent.getX(), (int) motionEvent.getY(), dPointObtain);
        LatLng latLng = new LatLng(dPointObtain.f20473y, dPointObtain.f20472x);
        dPointObtain.recycle();
        boolean z = true;
        BaseOverlay hitBaseOverlay = this.f7690D.getHitBaseOverlay(latLng, 1);
        if ((hitBaseOverlay instanceof Marker) && ((Marker) hitBaseOverlay).getId().contains("MARKER")) {
            try {
                Marker marker = (Marker) hitBaseOverlay;
                this.f7690D.set2Top(marker.getId());
                List listM5559a = this.f7793u.m5559a(AMap.OnMarkerClickListener.class.hashCode());
                if (listM5559a != null && listM5559a.size() > 0) {
                    synchronized (listM5559a) {
                        try {
                            if (listM5559a.size() == 1) {
                                boolean zOnMarkerClick = ((AMap.OnMarkerClickListener) listM5559a.get(0)).onMarkerClick(marker);
                                if (zOnMarkerClick) {
                                    return true;
                                }
                                z = zOnMarkerClick;
                            } else {
                                Iterator it = listM5559a.iterator();
                                boolean zOnMarkerClick2 = false;
                                while (it.hasNext()) {
                                    zOnMarkerClick2 |= ((AMap.OnMarkerClickListener) it.next()).onMarkerClick(marker);
                                }
                                if (zOnMarkerClick2) {
                                    return true;
                                }
                                z = zOnMarkerClick2;
                            }
                        } finally {
                        }
                    }
                }
                this.f7690D.showInfoWindow(marker.getId());
                if (!marker.isViewMode() && (position = marker.getPosition()) != null) {
                    IPoint iPointObtain = IPoint.obtain();
                    latlon2Geo(position.latitude, position.longitude, iPointObtain);
                    moveCamera(C3817al.m3252a(iPointObtain));
                }
                return z;
            } catch (Throwable th) {
                C3987gv.m4789b(th, "AMapDelegateImp", "onMarkerTap");
                th.printStackTrace();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m5531f(MotionEvent motionEvent) {
        DPoint dPointObtain = DPoint.obtain();
        getPixel2LatLng((int) motionEvent.getX(), (int) motionEvent.getY(), dPointObtain);
        LatLng latLng = new LatLng(dPointObtain.f20473y, dPointObtain.f20472x);
        dPointObtain.recycle();
        BaseOverlay hitBaseOverlay = this.f7690D.getHitBaseOverlay(latLng, 3);
        if (!(hitBaseOverlay instanceof GLTFOverlay)) {
            return false;
        }
        GLTFOverlay gLTFOverlay = (GLTFOverlay) hitBaseOverlay;
        if (!gLTFOverlay.isClickable()) {
            return false;
        }
        try {
            this.f7690D.set2Top(gLTFOverlay.getId());
            gLTFOverlay.tapClick();
            return true;
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AMapDelegateImp", "onGLTFTap");
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m5534g(MotionEvent motionEvent) {
        if (this.f7690D != null && this.f7720aG != null) {
            DPoint dPointObtain = DPoint.obtain();
            if (this.f7778f != null) {
                getPixel2LatLng((int) motionEvent.getX(), (int) motionEvent.getY(), dPointObtain);
                MultiPointItem multiPointItem = this.f7690D.getMultiPointItem(new LatLng(dPointObtain.f20473y, dPointObtain.f20472x));
                if (multiPointItem == null) {
                    return false;
                }
                boolean zOnPointClick = this.f7720aG.onPointClick(multiPointItem);
                dPointObtain.recycle();
                return zOnPointClick;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m5537h(MotionEvent motionEvent) throws RemoteException {
        try {
            List listM5559a = this.f7793u.m5559a(AMap.OnInfoWindowClickListener.class.hashCode());
            BaseOverlay baseOverlayM3343a = this.f7795w.m3343a(motionEvent);
            if (baseOverlayM3343a != null && (baseOverlayM3343a instanceof Marker)) {
                synchronized (listM5559a) {
                    for (int i = 0; i < listM5559a.size(); i++) {
                        try {
                            ((AMap.OnInfoWindowClickListener) listM5559a.get(i)).onInfoWindowClick((Marker) baseOverlayM3343a);
                        } finally {
                        }
                    }
                }
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void drawFrame(GL10 gl10) {
        if (this.f7693G.get() || this.f7778f == null || EGL14.eglGetCurrentContext() == EGL14.EGL_NO_CONTEXT) {
            return;
        }
        MapConfig mapConfig = this.f7766b;
        if (mapConfig != null && !mapConfig.isMapEnable()) {
            GLES20.glClear(LogType.UNEXP_RESTART);
            return;
        }
        m5496a(this.f7692F);
        this.f7778f.renderAMap();
        this.f7778f.pushRendererState();
        C4073k c4073k = this.f7721aH;
        if (c4073k != null) {
            c4073k.m5301a();
        }
        m5538i();
        m5540k();
        if (!this.f7764ay) {
            this.f7764ay = true;
        }
        this.f7778f.popRendererState();
        if (C3899do.m3868a()) {
            try {
                if (this.f7688B instanceof C4104o) {
                    if (this.f7776d == null) {
                        this.f7776d = new C3899do();
                    }
                    this.f7776d.m3876e();
                    if (!this.f7776d.m3877f() || this.f7776d.m3875d()) {
                        return;
                    }
                    if (this.f7776d.m3874a(((C4104o) this.f7688B).getBitmap())) {
                        if (C3899do.m3870b()) {
                            removecache();
                        }
                        if (C3899do.m3872c()) {
                            C3899do.m3873g();
                        }
                        C3910dz.m3995b(C3909dy.f6334g, "pure screen: found pure check");
                    }
                }
            } catch (Throwable th) {
                C3987gv.m4789b(th, "AMapDelegateImp", "PureScreenCheckTool.checkBlackScreen");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5496a(int i) {
        int i2 = this.f7748ai;
        if (i2 != -1) {
            this.f7753an.setRenderFps(i2);
            resetRenderTime();
        } else if (this.f7778f.isInMapAction(i) || this.f7760au) {
            this.f7753an.setRenderFps(40.0f);
        } else if (this.f7778f.isInMapAnimation(i) || this.f7690D.isGLTFAnimated()) {
            this.f7753an.setRenderFps(30.0f);
            this.f7753an.resetTickCount(15);
        } else {
            this.f7753an.setRenderFps(15.0f);
        }
        if (this.f7766b.isWorldMapEnable() != MapsInitializer.isLoadWorldGridMap()) {
            m5511b();
            this.f7766b.setWorldMapEnable(MapsInitializer.isLoadWorldGridMap());
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m5538i() {
        if (this.f7707U > 0) {
            boolean zCanStopMapRender = this.f7778f.canStopMapRender(this.f7692F);
            if (!zCanStopMapRender) {
                int i = this.f7707U - 1;
                this.f7707U = i;
                if (i > 0) {
                    this.f7778f.renderAMap();
                    return;
                }
            }
            this.f7707U = 0;
            Message messageObtainMessage = this.f7782j.obtainMessage(15, this.f7778f.getScreenShot(this.f7692F, 0, 0, getMapWidth(), getMapHeight()));
            messageObtainMessage.arg1 = zCanStopMapRender ? 1 : 0;
            messageObtainMessage.sendToTarget();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m5539j() {
        GLMapState mapState;
        List listM5559a;
        List listM5559a2;
        List listM5559a3;
        if (this.f7693G.get() || (mapState = this.f7778f.getMapState(this.f7692F)) == null) {
            return;
        }
        mapState.getViewMatrix(this.f7766b.getViewMatrix());
        mapState.getProjectionMatrix(this.f7766b.getProjectionMatrix());
        this.f7766b.updateFinalMatrix();
        DPoint mapGeoCenter = mapState.getMapGeoCenter();
        this.f7766b.setSX(mapGeoCenter.f20472x);
        this.f7766b.setSY(mapGeoCenter.f20473y);
        this.f7766b.setSZ(mapState.getMapZoomer());
        this.f7766b.setSC(mapState.getCameraDegree());
        this.f7766b.setSR(mapState.getMapAngle());
        this.f7766b.setSkyHeight(mapState.getSkyHeight());
        if (this.f7766b.isMapStateChange()) {
            DPoint dPointPixelsToLatLong = VirtualEarthProjection.pixelsToLatLong(mapGeoCenter.f20472x, mapGeoCenter.f20473y, 20);
            CameraPosition cameraPosition = new CameraPosition(new LatLng(dPointPixelsToLatLong.f20473y, dPointPixelsToLatLong.f20472x, false), this.f7766b.getSZ(), this.f7766b.getSC(), this.f7766b.getSR());
            dPointPixelsToLatLong.recycle();
            Message messageObtainMessage = this.f7782j.obtainMessage();
            messageObtainMessage.what = 10;
            messageObtainMessage.obj = cameraPosition;
            this.f7782j.sendMessage(messageObtainMessage);
            this.f7761av = true;
            redrawInfoWindow();
            try {
                if (this.f7798z.isZoomControlsEnabled() && this.f7766b.isNeedUpdateZoomControllerState() && (listM5559a3 = this.f7793u.m5559a(AMapWidgetListener.class.hashCode())) != null && listM5559a3.size() > 0) {
                    synchronized (listM5559a3) {
                        for (int i = 0; i < listM5559a3.size(); i++) {
                            try {
                                ((AMapWidgetListener) listM5559a3.get(i)).invalidateZoomController(this.f7766b.getSZ());
                            } finally {
                            }
                        }
                    }
                }
                if (this.f7766b.getChangeGridRatio() != 1.0d) {
                    m5511b();
                }
                if (this.f7798z.isCompassEnabled() && ((this.f7766b.isTiltChanged() || this.f7766b.isBearingChanged()) && (listM5559a2 = this.f7793u.m5559a(AMapWidgetListener.class.hashCode())) != null && listM5559a2.size() > 0)) {
                    synchronized (listM5559a2) {
                        for (int i2 = 0; i2 < listM5559a2.size(); i2++) {
                            try {
                                ((AMapWidgetListener) listM5559a2.get(i2)).invalidateCompassView();
                            } finally {
                            }
                        }
                    }
                }
                if (!this.f7798z.isScaleControlsEnabled() || (listM5559a = this.f7793u.m5559a(AMapWidgetListener.class.hashCode())) == null || listM5559a.size() <= 0) {
                    return;
                }
                synchronized (listM5559a) {
                    for (int i3 = 0; i3 < listM5559a.size(); i3++) {
                        try {
                            ((AMapWidgetListener) listM5559a.get(i3)).invalidateScaleView();
                        } finally {
                        }
                    }
                }
                return;
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        if (!this.f7760au && this.f7778f.getAnimateionsCount() == 0 && this.f7778f.getStateMessageCount() == 0) {
            onChangeFinish();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m5540k() {
        if (!this.f7696J) {
            this.f7782j.sendEmptyMessage(16);
            this.f7696J = true;
            m5511b();
        }
        long j = this.f7772bf;
        if (j < 2) {
            this.f7772bf = j + 1;
            return;
        }
        final C3915ed c3915edMo4105d = this.f7689C.mo4105d();
        if (c3915edMo4105d == null || c3915edMo4105d.getVisibility() == 8) {
            return;
        }
        C3905du.m3902a(this.f7777e, System.currentTimeMillis() - this.f7722aI);
        this.f7782j.post(new Runnable() { // from class: com.amap.api.col.3l.l.12
            @Override // java.lang.Runnable
            public final void run() {
                if (C4100l.this.f7694H) {
                    return;
                }
                try {
                    C4100l c4100l = C4100l.this;
                    C3826au c3826au = c4100l.f7775c;
                    if (c3826au != null) {
                        c4100l.setIndoorBuildingInfo(c3826au);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                c3915edMo4105d.m4034a();
            }
        });
        this.f7778f.setStyleChangeGradualEnable(this.f7692F, true);
    }

    /* JADX INFO: renamed from: b */
    public final void m5511b() {
        this.f7782j.obtainMessage(17, 1, 0).sendToTarget();
    }

    /* JADX INFO: renamed from: b */
    public final void m5512b(final int i) {
        queueEvent(new Runnable() { // from class: com.amap.api.col.3l.l.13
            @Override // java.lang.Runnable
            public final void run() {
                GLMapEngine gLMapEngine;
                if (!C4100l.this.f7762aw || (gLMapEngine = C4100l.this.f7778f) == null) {
                    return;
                }
                gLMapEngine.setHighlightSubwayEnable(i, false);
            }
        });
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final float getMapAngle(int i) {
        MapConfig mapConfig = this.f7766b;
        if (mapConfig != null) {
            return mapConfig.getSR();
        }
        return 0.0f;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void getGeoCenter(int i, IPoint iPoint) {
        MapConfig mapConfig = this.f7766b;
        if (mapConfig != null) {
            ((Point) iPoint).x = (int) mapConfig.getSX();
            ((Point) iPoint).y = (int) this.f7766b.getSY();
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final float getCameraDegree(int i) {
        MapConfig mapConfig = this.f7766b;
        if (mapConfig != null) {
            return mapConfig.getSC();
        }
        return 0.0f;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void addGestureMapMessage(int i, AbstractGestureMapMessage abstractGestureMapMessage) {
        if (!this.f7762aw || this.f7778f == null) {
            return;
        }
        try {
            abstractGestureMapMessage.isUseAnchor = this.f7695I;
            abstractGestureMapMessage.anchorX = this.f7766b.getAnchorX();
            abstractGestureMapMessage.anchorY = this.f7766b.getAnchorY();
            this.f7778f.addGestureMessage(i, abstractGestureMapMessage, this.f7798z.isGestureScaleByMapCenter(), this.f7766b.getAnchorX(), this.f7766b.getAnchorY());
        } catch (RemoteException unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5519c(int i) {
        GLMapRender gLMapRender = this.f7753an;
        if (gLMapRender != null) {
            gLMapRender.renderPause();
        }
        m5530f(i);
    }

    /* JADX INFO: renamed from: d */
    public final void m5524d(int i) {
        m5530f(i);
        GLMapRender gLMapRender = this.f7753an;
        if (gLMapRender != null) {
            gLMapRender.renderResume();
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void resetRenderTimeLongLong() {
        GLMapRender gLMapRender = this.f7753an;
        if (gLMapRender != null) {
            gLMapRender.resetTickCount(30);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void resetRenderTime() {
        GLMapRender gLMapRender = this.f7753an;
        if (gLMapRender != null) {
            gLMapRender.resetTickCount(2);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m5541l() {
        GLMapRender gLMapRender = this.f7753an;
        if (gLMapRender != null) {
            gLMapRender.resetTickCount(2);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m5542m() {
        GLMapRender gLMapRender;
        if (!this.f7762aw || (gLMapRender = this.f7753an) == null || gLMapRender.isRenderPause()) {
            return;
        }
        requestRender();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void requestRender() {
        GLMapRender gLMapRender = this.f7753an;
        if (gLMapRender == null || gLMapRender.isRenderPause()) {
            return;
        }
        this.f7688B.requestRender();
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void changeMapLogo(int i, boolean z) {
        if (this.f7693G.get()) {
            return;
        }
        try {
            List listM5559a = this.f7793u.m5559a(AMapWidgetListener.class.hashCode());
            if (listM5559a == null || listM5559a.size() <= 0) {
                return;
            }
            this.f7689C.mo4113g(Boolean.valueOf(!z));
        } catch (Throwable unused) {
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final int getRenderMode() {
        return this.f7688B.getRenderMode();
    }

    /* JADX INFO: renamed from: n */
    public final void m5543n() {
        if (this.f7743ad) {
            return;
        }
        try {
            this.f7740aa.setName("AuthThread");
            this.f7740aa.start();
            this.f7743ad = true;
        } catch (Throwable th) {
            th.printStackTrace();
            C3908dx.m3952a(th);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m5544o() {
        if (this.f7744ae) {
            return;
        }
        try {
            if (this.f7741ab == null) {
                this.f7741ab = new C4107r(this.f7777e, this);
            }
            this.f7741ab.setName("AuthProThread");
            this.f7741ab.start();
            this.f7744ae = true;
        } catch (Throwable th) {
            th.printStackTrace();
            C3908dx.m3952a(th);
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final float getMapZoomScale() {
        return this.f7757ar;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m5497a(int i, int i2, int i3) {
        m5499a(i, i2, i3, false, null);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m5499a(final int i, final int i2, final int i3, final boolean z, final StyleItem[] styleItemArr) {
        if (this.f7763ax && this.f7762aw && this.f7713a) {
            m5527e(i3);
            queueEvent(new Runnable() { // from class: com.amap.api.col.3l.l.14
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C4100l.this.f7778f.setMapModeAndStyle(i, i2, i3, z, styleItemArr);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
            return;
        }
        a aVar = this.f7725aL;
        aVar.f7882f = i;
        aVar.f7880d = i2;
        aVar.f7881e = i3;
        aVar.f7878b = true;
    }

    /* JADX INFO: renamed from: e */
    public final void m5527e(int i) {
        InterfaceC3920ei interfaceC3920ei = this.f7689C;
        if (interfaceC3920ei != null) {
            if (i == 0) {
                if (interfaceC3920ei.mo4101b()) {
                    this.f7689C.mo4113g(Boolean.FALSE);
                    this.f7689C.mo4102c();
                    return;
                }
                return;
            }
            if (interfaceC3920ei.mo4101b()) {
                return;
            }
            this.f7689C.mo4113g(Boolean.TRUE);
            this.f7689C.mo4102c();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m5530f(final int i) {
        queueEvent(new Runnable() { // from class: com.amap.api.col.3l.l.15
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C4100l.this.f7778f.clearAllMessages(i);
                    C4100l.this.f7778f.clearAnimations(i, true);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m5501a(final int i, final boolean z) {
        if (this.f7762aw && this.f7763ax) {
            resetRenderTime();
            queueEvent(new Runnable() { // from class: com.amap.api.col.3l.l.16
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C4100l.this.f7778f.setBuildingEnable(i, z);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        } else {
            a aVar = this.f7727aN;
            aVar.f7879c = z;
            aVar.f7878b = true;
            aVar.f7882f = i;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5513b(final int i, final boolean z) {
        if (this.f7762aw && this.f7763ax) {
            resetRenderTime();
            queueEvent(new Runnable() { // from class: com.amap.api.col.3l.l.17
                @Override // java.lang.Runnable
                public final void run() {
                    GLMapEngine gLMapEngine = C4100l.this.f7778f;
                    if (gLMapEngine != null) {
                        if (z) {
                            gLMapEngine.setAllContentEnable(i, true);
                        } else {
                            gLMapEngine.setAllContentEnable(i, false);
                        }
                        C4100l.this.f7778f.setSimple3DEnable(i, false);
                    }
                }
            });
        } else {
            a aVar = this.f7734aU;
            aVar.f7879c = z;
            aVar.f7878b = true;
            aVar.f7882f = i;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5520c(final int i, final boolean z) {
        if (this.f7762aw && this.f7763ax) {
            resetRenderTime();
            queueEvent(new Runnable() { // from class: com.amap.api.col.3l.l.18
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (z) {
                            C4100l.this.f7778f.setBuildingTextureEnable(i, true);
                        } else {
                            C4100l.this.f7778f.setBuildingTextureEnable(i, false);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        } else {
            a aVar = this.f7737aX;
            aVar.f7879c = z;
            aVar.f7878b = true;
            aVar.f7882f = i;
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final synchronized void createSurface(int i, GL10 gl10, EGLConfig eGLConfig) {
        try {
            C3910dz.m3988a(C3909dy.f6330c, "createSurface");
            this.f7722aI = System.currentTimeMillis();
            if (this.f7711Y == 3) {
                this.f7689C.mo4105d().m4035a(C3915ed.f6371b);
            } else {
                this.f7689C.mo4105d().m4035a(C3915ed.f6370a);
            }
            this.f7763ax = false;
            this.f7779g = this.f7688B.getWidth();
            this.f7780h = this.f7688B.getHeight();
            this.f7765az = false;
            try {
                AeUtil.loadLib(this.f7777e);
                C3910dz.m3988a(C3909dy.f6330c, "load lib complete");
                AeUtil.initCrashHandle(this.f7777e);
                GLMapEngine.InitParam initParamInitResource = AeUtil.initResource(this.f7777e);
                C3910dz.m3988a(C3909dy.f6330c, "load res complete");
                this.f7778f.createAMapInstance(initParamInitResource);
                C3910dz.m3988a(C3909dy.f6330c, "create engine complete");
                this.f7719aF = new C3875cq();
                C3910dz.m3988a(C3909dy.f6330c, "init shader complete");
                C5660b c5660b = this.f7738aY;
                if (c5660b != null) {
                    c5660b.m17807i();
                }
                this.f7762aw = true;
                this.f7784l = gl10.glGetString(7937);
            } catch (Throwable th) {
                C3908dx.m3952a(th);
                C3987gv.m4789b(th, "AMapDElegateImp", "createSurface");
                C3910dz.m3995b(C3909dy.f6330c, "createSurface failed " + th.getMessage());
                C3905du.m3907b(this.f7777e, "init failed:" + th.getMessage());
            }
            if (C3953fo.m4472a(this.f7777e, C3908dx.m3941a()).f6884a == C3953fo.c.SuccessCode) {
                m5543n();
            }
            if (MapsInitializer.isTerrainEnable() && this.f7742ac == null) {
                C4111v c4111v = new C4111v(this.f7777e, this);
                this.f7742ac = c4111v;
                c4111v.m5605a(0L);
            }
            CustomRenderer customRenderer = this.f7746ag;
            if (customRenderer != null) {
                customRenderer.onSurfaceCreated(gl10, eGLConfig);
            }
            C5660b c5660b2 = this.f7738aY;
            if (c5660b2 != null) {
                c5660b2.m17801c();
            }
            this.f7690D.onCreateAMapInstance();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void changeSurface(int i, GL10 gl10, int i2, int i3) {
        WindowManager windowManager;
        C3910dz.m3988a(C3909dy.f6330c, "changeSurface " + i2 + TextNode.PADDING_TEXT + i3);
        this.f7765az = false;
        if (!this.f7762aw) {
            createSurface(i, gl10, null);
        }
        C4115z c4115z = this.f7754ao;
        if (c4115z != null && this.f7777e != null && ((this.f7779g != c4115z.m5693b() || this.f7780h != this.f7754ao.m5694c()) && (windowManager = (WindowManager) this.f7777e.getSystemService(AtomString.ATOM_EXT_window)) != null)) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            if (defaultDisplay != null) {
                defaultDisplay.getRealMetrics(displayMetrics);
                this.f7754ao.m5690a(displayMetrics.widthPixels, displayMetrics.heightPixels);
            }
        }
        this.f7779g = i2;
        this.f7780h = i3;
        this.f7710X = new Rect(0, 0, i2, i3);
        this.f7692F = m5493a(i, new Rect(0, 0, this.f7779g, this.f7780h), this.f7779g, this.f7780h);
        C3910dz.m3988a(C3909dy.f6330c, "create engine with frame complete");
        if (!this.f7763ax) {
            MapConfig mapConfig = this.f7766b;
            if (mapConfig != null) {
                mapConfig.setMapZoomScale(this.f7757ar);
                this.f7766b.setMapWidth(i2);
                this.f7766b.setMapHeight(i3);
            }
            this.f7778f.setIndoorEnable(this.f7692F, false);
            this.f7778f.setSimple3DEnable(this.f7692F, false);
            this.f7778f.setStyleChangeGradualEnable(this.f7692F, false);
            this.f7778f.initMapOpenLayer("{\"bounds\" : [{\"x2\" : 235405312,\"x1\" : 188874751,\"y2\" : 85065727,\"y1\" : 122421247}],\"sublyr\" : [{\"type\" : 4,\"sid\" : 9000006,\"zlevel\" : 2}],\"id\" : 9006,\"minzoom\" : 6,\"update_period\" : 90,\"maxzoom\" : 20,\"cachemode\" : 2,\"url\" : \"http://mpsapi.amap.com/ws/mps/lyrdata/ugc/\"}");
            GLMapEngine.InitParam initParam = new GLMapEngine.InitParam();
            AeUtil.initIntersectionRes(this.f7777e, initParam);
            this.f7778f.setVectorOverlayPath(initParam.mIntersectionResPath);
        }
        synchronized (this) {
            this.f7763ax = true;
        }
        if (!this.f7695I) {
            this.f7766b.setAnchorX(i2 >> 1);
            this.f7766b.setAnchorY(i3 >> 1);
        } else {
            this.f7766b.setAnchorX(Math.max(1, Math.min(this.f7716aC, i2 - 1)));
            this.f7766b.setAnchorY(Math.max(1, Math.min(this.f7717aD, i3 - 1)));
        }
        this.f7778f.setProjectionCenter(this.f7692F, this.f7766b.getAnchorX(), this.f7766b.getAnchorY());
        this.f7713a = true;
        a aVar = this.f7734aU;
        if (aVar.f7878b) {
            aVar.run();
        }
        a aVar2 = this.f7725aL;
        if (aVar2.f7878b) {
            aVar2.run();
        }
        a aVar3 = this.f7726aM;
        if (aVar3.f7878b) {
            aVar3.run();
        }
        a aVar4 = this.f7723aJ;
        if (aVar4.f7878b) {
            aVar4.run();
        }
        a aVar5 = this.f7727aN;
        if (aVar5.f7878b) {
            aVar5.run();
        }
        a aVar6 = this.f7737aX;
        if (aVar6.f7878b) {
            aVar6.run();
        }
        a aVar7 = this.f7728aO;
        if (aVar7.f7878b) {
            aVar7.run();
        }
        a aVar8 = this.f7729aP;
        if (aVar8.f7878b) {
            aVar8.run();
        }
        a aVar9 = this.f7730aQ;
        if (aVar9.f7878b) {
            aVar9.run();
        }
        a aVar10 = this.f7735aV;
        if (aVar10.f7878b) {
            aVar10.run();
        }
        a aVar11 = this.f7724aK;
        if (aVar11.f7878b) {
            aVar11.run();
        }
        a aVar12 = this.f7731aR;
        if (aVar12.f7878b) {
            aVar12.run();
        }
        a aVar13 = this.f7732aS;
        if (aVar13 != null) {
            aVar13.run();
        }
        a aVar14 = this.f7733aT;
        if (aVar14 != null) {
            aVar14.run();
        }
        CustomRenderer customRenderer = this.f7746ag;
        if (customRenderer != null) {
            customRenderer.onSurfaceChanged(gl10, i2, i3);
        }
        C5660b c5660b = this.f7738aY;
        if (c5660b != null) {
            c5660b.m17802d();
        }
        Handler handler = this.f7782j;
        if (handler != null) {
            handler.post(this.f7736aW);
        }
        redrawInfoWindow();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void destroySurface(int i) {
        this.f7714aA.lock();
        try {
            if (this.f7762aw) {
                EGL14.eglGetCurrentContext();
                EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
                m5547r();
                GLMapEngine gLMapEngine = this.f7778f;
                if (gLMapEngine != null) {
                    if (gLMapEngine.getOverlayBundle(this.f7692F) != null) {
                        this.f7778f.getOverlayBundle(this.f7692F).removeAll(true);
                    }
                    this.f7778f.destroyAMapEngine();
                    this.f7778f = null;
                    int i2 = this.f7770bd;
                    if (i2 > 0) {
                        C3905du.m3899a(this.f7777e, i2);
                    }
                    C3910dz.m3988a(C3909dy.f6330c, "destroy engine complete");
                }
                C5660b c5660b = this.f7738aY;
                if (c5660b != null) {
                    c5660b.m17804f();
                }
            }
            this.f7762aw = false;
            this.f7763ax = false;
            this.f7765az = false;
        } catch (Throwable th) {
            try {
                C3908dx.m3952a(th);
            } finally {
                this.f7714aA.unlock();
            }
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final Context getContext() {
        return this.f7777e;
    }

    /* JADX INFO: renamed from: a */
    public final int m5493a(int i, Rect rect, int i2, int i3) {
        int engineIDWithType;
        GLMapEngine gLMapEngine = this.f7778f;
        if (gLMapEngine == null || i < 0) {
            engineIDWithType = 0;
        } else {
            engineIDWithType = gLMapEngine.getEngineIDWithType(i);
            if (!this.f7778f.isEngineCreated(engineIDWithType)) {
                int i4 = this.f7777e.getResources().getDisplayMetrics().densityDpi;
                float f = this.f7777e.getResources().getDisplayMetrics().density;
                NativeTextGenerate.getInstance().setDensity(f);
                GLMapEngine.MapViewInitParam mapViewInitParam = new GLMapEngine.MapViewInitParam();
                mapViewInitParam.engineId = engineIDWithType;
                mapViewInitParam.f20901x = rect.left;
                mapViewInitParam.f20902y = rect.top;
                mapViewInitParam.width = rect.width();
                mapViewInitParam.height = rect.height();
                mapViewInitParam.screenWidth = i2;
                mapViewInitParam.screenHeight = i3;
                mapViewInitParam.screenScale = f;
                mapViewInitParam.textScale = this.f7758as * f;
                mapViewInitParam.mapZoomScale = this.f7757ar;
                mapViewInitParam.taskThreadCount = 3;
                this.f7778f.createAMapEngineWithFrame(mapViewInitParam);
                GLMapState mapState = this.f7778f.getMapState(engineIDWithType);
                mapState.setMapZoomer(this.f7766b.getSZ());
                mapState.setCameraDegree(this.f7766b.getSC());
                mapState.setMapAngle(this.f7766b.getSR());
                mapState.setMapGeoCenter(this.f7766b.getSX(), this.f7766b.getSY());
                this.f7778f.setMapState(engineIDWithType, mapState);
                this.f7757ar = mapState.calMapZoomScalefactor(i2, i3, i4);
                this.f7778f.setOvelayBundle(engineIDWithType, new GLOverlayBundle<>(engineIDWithType, this));
            } else {
                m5498a(engineIDWithType, rect.left, rect.top, rect.width(), rect.height(), i2, i3);
            }
        }
        this.f7693G.set(false);
        return engineIDWithType;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final int getEngineIDWithGestureInfo(EAMapPlatformGestureInfo eAMapPlatformGestureInfo) {
        GLMapEngine gLMapEngine = this.f7778f;
        if (gLMapEngine != null) {
            return gLMapEngine.getEngineIDWithGestureInfo(eAMapPlatformGestureInfo);
        }
        return this.f7692F;
    }

    /* JADX INFO: renamed from: a */
    public final void m5498a(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        GLMapEngine gLMapEngine = this.f7778f;
        if (gLMapEngine != null) {
            gLMapEngine.setServiceViewRect(i, i2, i3, i4, i5, i6, i7);
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m5533g(int i) {
        GLMapEngine gLMapEngine = this.f7778f;
        if (gLMapEngine != null) {
            return gLMapEngine.getSrvViewStateBoolValue(i, 7);
        }
        return false;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final CameraPosition getCameraPosition() throws RemoteException {
        return getCameraPositionPrj(this.f7695I);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final float getMaxZoomLevel() {
        try {
            MapConfig mapConfig = this.f7766b;
            if (mapConfig != null) {
                return mapConfig.getMaxZoomLevel();
            }
            return 20.0f;
        } catch (Throwable th) {
            C3908dx.m3952a(th);
            return 20.0f;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final float getMinZoomLevel() {
        try {
            MapConfig mapConfig = this.f7766b;
            if (mapConfig != null) {
                return mapConfig.getMinZoomLevel();
            }
            return 3.0f;
        } catch (Throwable th) {
            C3908dx.m3952a(th);
            return 3.0f;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void moveCamera(CameraUpdate cameraUpdate) throws RemoteException {
        if (cameraUpdate == null) {
            return;
        }
        try {
            moveCamera(cameraUpdate.getCameraUpdateFactoryDelegate());
        } catch (Throwable th) {
            C3908dx.m3952a(th);
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void moveCamera(AbstractCameraUpdateMessage abstractCameraUpdateMessage) throws RemoteException {
        if (this.f7778f == null || this.f7693G.get()) {
            return;
        }
        try {
            if (this.f7694H && this.f7778f.getStateMessageCount() > 0) {
                AbstractCameraUpdateMessage abstractCameraUpdateMessageM3262c = C3817al.m3262c();
                abstractCameraUpdateMessageM3262c.nowType = AbstractCameraUpdateMessage.Type.changeGeoCenterZoomTiltBearing;
                abstractCameraUpdateMessageM3262c.geoPoint = new DPoint(this.f7766b.getSX(), this.f7766b.getSY());
                abstractCameraUpdateMessageM3262c.zoom = this.f7766b.getSZ();
                abstractCameraUpdateMessageM3262c.bearing = this.f7766b.getSR();
                abstractCameraUpdateMessageM3262c.tilt = this.f7766b.getSC();
                this.f7778f.addMessage(abstractCameraUpdateMessage, false);
                while (this.f7778f.getStateMessageCount() > 0) {
                    AbstractCameraUpdateMessage stateMessage = this.f7778f.getStateMessage();
                    if (stateMessage != null) {
                        stateMessage.mergeCameraUpdateDelegate(abstractCameraUpdateMessageM3262c);
                    }
                }
                abstractCameraUpdateMessage = abstractCameraUpdateMessageM3262c;
            }
        } catch (Throwable th) {
            C3908dx.m3952a(th);
        }
        resetRenderTime();
        this.f7778f.clearAnimations(this.f7692F, false);
        abstractCameraUpdateMessage.isChangeFinished = true;
        m5504a(abstractCameraUpdateMessage);
        this.f7778f.addMessage(abstractCameraUpdateMessage, false);
    }

    /* JADX INFO: renamed from: a */
    public final void m5504a(AbstractCameraUpdateMessage abstractCameraUpdateMessage) {
        boolean z = this.f7695I;
        abstractCameraUpdateMessage.isUseAnchor = z;
        if (z) {
            abstractCameraUpdateMessage.anchorX = this.f7766b.getAnchorX();
            abstractCameraUpdateMessage.anchorY = this.f7766b.getAnchorY();
        }
        if (abstractCameraUpdateMessage.width == 0) {
            abstractCameraUpdateMessage.width = getMapWidth();
        }
        if (abstractCameraUpdateMessage.height == 0) {
            abstractCameraUpdateMessage.height = getMapHeight();
        }
        abstractCameraUpdateMessage.mapConfig = this.f7766b;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void animateCamera(CameraUpdate cameraUpdate) throws RemoteException {
        if (cameraUpdate == null) {
            return;
        }
        animateCamera(cameraUpdate.getCameraUpdateFactoryDelegate());
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void animateCamera(AbstractCameraUpdateMessage abstractCameraUpdateMessage) throws RemoteException {
        animateCameraWithDurationAndCallback(abstractCameraUpdateMessage, 250L, (AMap.CancelableCallback) null);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void animateCameraWithCallback(CameraUpdate cameraUpdate, AMap.CancelableCallback cancelableCallback) throws RemoteException {
        if (cameraUpdate == null) {
            return;
        }
        animateCameraWithDurationAndCallback(cameraUpdate, 250L, cancelableCallback);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void animateCameraWithDurationAndCallback(CameraUpdate cameraUpdate, long j, AMap.CancelableCallback cancelableCallback) {
        if (cameraUpdate == null) {
            return;
        }
        animateCameraWithDurationAndCallback(cameraUpdate.getCameraUpdateFactoryDelegate(), j, cancelableCallback);
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void animateCameraWithDurationAndCallback(AbstractCameraUpdateMessage abstractCameraUpdateMessage, long j, AMap.CancelableCallback cancelableCallback) {
        if (abstractCameraUpdateMessage == null || this.f7693G.get() || this.f7778f == null) {
            return;
        }
        abstractCameraUpdateMessage.mCallback = cancelableCallback;
        abstractCameraUpdateMessage.mDuration = j;
        if (this.f7694H || getMapHeight() == 0 || getMapWidth() == 0) {
            try {
                moveCamera(abstractCameraUpdateMessage);
                AMap.CancelableCallback cancelableCallback2 = abstractCameraUpdateMessage.mCallback;
                if (cancelableCallback2 != null) {
                    cancelableCallback2.onFinish();
                    return;
                }
                return;
            } catch (Throwable th) {
                th.printStackTrace();
                C3908dx.m3952a(th);
                return;
            }
        }
        try {
            this.f7778f.interruptAnimation();
            resetRenderTime();
            m5504a(abstractCameraUpdateMessage);
            this.f7778f.addMessage(abstractCameraUpdateMessage, true);
        } catch (Throwable th2) {
            C3908dx.m3952a(th2);
            th2.printStackTrace();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void stopAnimation() throws RemoteException {
        try {
            GLMapEngine gLMapEngine = this.f7778f;
            if (gLMapEngine != null) {
                gLMapEngine.interruptAnimation();
            }
            resetRenderTime();
        } catch (Throwable th) {
            C3908dx.m3952a(th);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final Polyline addPolyline(PolylineOptions polylineOptions) throws RemoteException {
        if (polylineOptions == null) {
            return null;
        }
        try {
            resetRenderTime();
            String strCreateId = this.f7690D.createId("POLYLINE");
            return (Polyline) this.f7690D.addOverlayObject(strCreateId, new Polyline(this.f7690D, polylineOptions, strCreateId), polylineOptions);
        } catch (Throwable th) {
            C3908dx.m3952a(th);
            C3910dz.m3991a(C3909dy.f6331d, "addPolyline failed " + th.getMessage(), polylineOptions);
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final BuildingOverlay addBuildingOverlay() {
        try {
            C3905du.m3916h(this.f7777e);
            String strCreateId = this.f7690D.createId("BUILDINGOVERLAY");
            BuildingOverlay buildingOverlay = new BuildingOverlay(this.f7690D, strCreateId);
            Field declaredField = BuildingOverlay.class.getDeclaredField("buildingOverlayTotalOptions");
            if (declaredField == null) {
                return null;
            }
            resetRenderTime();
            declaredField.setAccessible(true);
            Object obj = declaredField.get(buildingOverlay);
            IGlOverlayLayer iGlOverlayLayer = this.f7690D;
            return (iGlOverlayLayer == null || !(obj instanceof BaseOptions)) ? buildingOverlay : (BuildingOverlay) iGlOverlayLayer.addOverlayObject(strCreateId, buildingOverlay, (BaseOptions) obj);
        } catch (Exception e) {
            e.printStackTrace();
            C3908dx.m3952a(e);
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final GL3DModel addGLModel(GL3DModelOptions gL3DModelOptions) {
        resetRenderTime();
        String strCreateId = this.f7690D.createId("GL3DMODEL");
        GL3DModel gL3DModel = new GL3DModel(this.f7690D, gL3DModelOptions, strCreateId);
        this.f7690D.addOverlayObject(strCreateId, gL3DModel, gL3DModelOptions);
        return gL3DModel;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final ParticleOverlay addParticleOverlay(ParticleOverlayOptions particleOverlayOptions) {
        if (particleOverlayOptions == null) {
            return null;
        }
        try {
            resetRenderTime();
            C3905du.m3909c(this.f7777e);
            String strCreateId = this.f7690D.createId("PARTICLEOVERLAY");
            return (ParticleOverlay) this.f7690D.addOverlayObject(strCreateId, new ParticleOverlay(this.f7690D, particleOverlayOptions, strCreateId), particleOverlayOptions);
        } catch (Throwable th) {
            C3908dx.m3952a(th);
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final NavigateArrow addNavigateArrow(NavigateArrowOptions navigateArrowOptions) throws RemoteException {
        if (navigateArrowOptions == null) {
            return null;
        }
        try {
            resetRenderTime();
            NavigateArrowOptions navigateArrowOptionsM86949clone = navigateArrowOptions.m86949clone();
            String strCreateId = this.f7690D.createId("NAVIGATEARROW");
            NavigateArrow navigateArrow = new NavigateArrow(this.f7690D, navigateArrowOptionsM86949clone, strCreateId);
            IGlOverlayLayer iGlOverlayLayer = this.f7690D;
            return iGlOverlayLayer != null ? (NavigateArrow) iGlOverlayLayer.addOverlayObject(strCreateId, navigateArrow, navigateArrowOptionsM86949clone) : navigateArrow;
        } catch (Throwable th) {
            C3908dx.m3952a(th);
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final Polygon addPolygon(PolygonOptions polygonOptions) throws RemoteException {
        if (polygonOptions == null) {
            return null;
        }
        try {
            resetRenderTime();
            PolygonOptions polygonOptionsM86950clone = polygonOptions.m86950clone();
            String strCreateId = this.f7690D.createId("POLYGON");
            Polygon polygon = new Polygon(this.f7690D, polygonOptionsM86950clone, strCreateId);
            IGlOverlayLayer iGlOverlayLayer = this.f7690D;
            return iGlOverlayLayer != null ? (Polygon) iGlOverlayLayer.addOverlayObject(strCreateId, polygon, polygonOptionsM86950clone) : polygon;
        } catch (Throwable th) {
            C3908dx.m3952a(th);
            C3910dz.m3990a(C3909dy.f6331d, "addPolygon failed " + th.getMessage(), polygonOptions);
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final Circle addCircle(CircleOptions circleOptions) throws RemoteException {
        if (circleOptions == null) {
            return null;
        }
        try {
            resetRenderTime();
            CircleOptions circleOptionsM86943clone = circleOptions.m86943clone();
            String strCreateId = this.f7690D.createId("CIRCLE");
            Circle circle = new Circle(this.f7690D, circleOptionsM86943clone, strCreateId);
            IGlOverlayLayer iGlOverlayLayer = this.f7690D;
            return iGlOverlayLayer != null ? (Circle) iGlOverlayLayer.addOverlayObject(strCreateId, circle, circleOptionsM86943clone) : circle;
        } catch (Throwable th) {
            C3908dx.m3952a(th);
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final Arc addArc(ArcOptions arcOptions) throws RemoteException {
        if (arcOptions == null) {
            return null;
        }
        try {
            resetRenderTime();
            ArcOptions arcOptionsM86941clone = arcOptions.m86941clone();
            String strCreateId = this.f7690D.createId("ARC");
            Arc arc = new Arc(this.f7690D, arcOptionsM86941clone, strCreateId);
            IGlOverlayLayer iGlOverlayLayer = this.f7690D;
            return iGlOverlayLayer != null ? (Arc) iGlOverlayLayer.addOverlayObject(strCreateId, arc, arcOptionsM86941clone) : arc;
        } catch (Throwable th) {
            C3908dx.m3952a(th);
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final GroundOverlay addGroundOverlay(GroundOverlayOptions groundOverlayOptions) throws RemoteException {
        if (groundOverlayOptions == null) {
            return null;
        }
        try {
            resetRenderTime();
            GroundOverlayOptions groundOverlayOptionsM86945clone = groundOverlayOptions.m86945clone();
            String strCreateId = this.f7690D.createId("GROUNDOVERLAY");
            GroundOverlay groundOverlay = new GroundOverlay(this.f7690D, groundOverlayOptionsM86945clone, strCreateId);
            IGlOverlayLayer iGlOverlayLayer = this.f7690D;
            return iGlOverlayLayer != null ? (GroundOverlay) iGlOverlayLayer.addOverlayObject(strCreateId, groundOverlay, groundOverlayOptionsM86945clone) : groundOverlay;
        } catch (Throwable th) {
            C3908dx.m3952a(th);
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final MultiPointOverlay addMultiPointOverlay(MultiPointOverlayOptions multiPointOverlayOptions) throws RemoteException {
        if (multiPointOverlayOptions == null) {
            return null;
        }
        try {
            resetRenderTime();
            MultiPointOverlayOptions multiPointOverlayOptionsM86948clone = multiPointOverlayOptions.m86948clone();
            String strCreateId = this.f7690D.createId("MULTIOVERLAY");
            MultiPointOverlay multiPointOverlay = new MultiPointOverlay(this.f7690D, multiPointOverlayOptionsM86948clone, strCreateId);
            IGlOverlayLayer iGlOverlayLayer = this.f7690D;
            return iGlOverlayLayer != null ? (MultiPointOverlay) iGlOverlayLayer.addOverlayObject(strCreateId, multiPointOverlay, multiPointOverlayOptionsM86948clone) : multiPointOverlay;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final Marker addMarker(MarkerOptions markerOptions) throws RemoteException {
        try {
            resetRenderTime();
            MarkerOptions markerOptionsM86947clone = markerOptions.m86947clone();
            String strCreateId = this.f7690D.createId("MARKER");
            Marker marker = new Marker(this.f7690D, markerOptionsM86947clone, strCreateId);
            this.f7690D.addOverlayObject(strCreateId, marker, markerOptionsM86947clone);
            return marker;
        } catch (Throwable th) {
            C3908dx.m3952a(th);
            C3910dz.m3989a(C3909dy.f6331d, "addMarker failed " + th.getMessage(), markerOptions);
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final Text addText(TextOptions textOptions) throws RemoteException {
        try {
            resetRenderTime();
            String strCreateId = this.f7690D.createId("TEXT");
            TextOptions textOptionsM86951clone = textOptions.m86951clone();
            MarkerOptions markerOptionsM3681a = C3874co.m3681a(textOptionsM86951clone);
            Marker marker = new Marker(this.f7690D, markerOptionsM3681a, strCreateId);
            marker.setObject(textOptionsM86951clone.getObject());
            this.f7690D.addOverlayObject(strCreateId, marker, markerOptionsM3681a);
            return new Text(marker, textOptionsM86951clone);
        } catch (Throwable th) {
            C3908dx.m3952a(th);
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final ArrayList<Marker> addMarkers(ArrayList<MarkerOptions> arrayList, boolean z) throws RemoteException {
        try {
            resetRenderTime();
            ArrayList<Marker> arrayList2 = new ArrayList<>();
            final LatLngBounds.Builder builder = LatLngBounds.builder();
            for (int i = 0; i < arrayList.size(); i++) {
                MarkerOptions markerOptions = arrayList.get(i);
                if (arrayList.get(i) != null) {
                    arrayList2.add(addMarker(markerOptions));
                    if (markerOptions.getPosition() != null) {
                        builder.include(markerOptions.getPosition());
                    }
                }
            }
            if (z && arrayList2.size() > 0) {
                getMainHandler().postDelayed(new Runnable() { // from class: com.amap.api.col.3l.l.19
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C4100l.this.moveCamera(C3817al.m3256a(builder.build(), 50));
                        } catch (Throwable unused) {
                        }
                    }
                }, 50L);
            }
            return arrayList2;
        } catch (Throwable th) {
            C3908dx.m3952a(th);
            C3910dz.m3992a(C3909dy.f6331d, "addMarkers failed " + th.getMessage(), arrayList);
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final TileOverlay addTileOverlay(TileOverlayOptions tileOverlayOptions) throws RemoteException {
        try {
            TileProvider tileProvider = tileOverlayOptions.getTileProvider();
            if (tileProvider != null && (tileProvider instanceof HeatmapTileProvider)) {
                C3905du.m3898a(this.f7777e);
            }
            String strCreateId = this.f7690D.createId("TILEOVERLAY");
            TileOverlay tileOverlay = new TileOverlay(this.f7690D, tileOverlayOptions, strCreateId);
            this.f7690D.addOverlayObject(strCreateId, tileOverlay, tileOverlayOptions);
            return tileOverlay;
        } catch (Throwable th) {
            C3908dx.m3952a(th);
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final MVTTileOverlay addMVTTileOverlay(MVTTileOverlayOptions mVTTileOverlayOptions) throws RemoteException {
        try {
            if (C4113x.m5610a().m5613b() && !C4113x.m5610a().m5612a("feature_mvt")) {
                C3908dx.m3952a(new AMapException(AMapException.FEATURE_MVT_NOT_SUPPORT));
                return null;
            }
            String strCreateId = this.f7690D.createId("MVTTILEOVERLAY");
            MVTTileOverlay mVTTileOverlay = new MVTTileOverlay(this.f7690D, mVTTileOverlayOptions, strCreateId);
            this.f7690D.addOverlayObject(strCreateId, mVTTileOverlay, mVTTileOverlayOptions);
            return mVTTileOverlay;
        } catch (Throwable th) {
            C3908dx.m3952a(th);
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final HeatMapLayer addHeatMapLayer(HeatMapLayerOptions heatMapLayerOptions) throws RemoteException {
        try {
            resetRenderTime();
            if (heatMapLayerOptions == null) {
                return null;
            }
            String strCreateId = this.f7690D.createId("HEATMAPLAYER");
            return (HeatMapLayer) this.f7690D.addOverlayObject(strCreateId, new HeatMapLayer(this.f7690D, heatMapLayerOptions, strCreateId), heatMapLayerOptions);
        } catch (Throwable th) {
            C3908dx.m3952a(th);
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final HeatMapGridLayer addHeatMapGridLayer(HeatMapGridLayerOptions heatMapGridLayerOptions) throws RemoteException {
        try {
            resetRenderTime();
            if (heatMapGridLayerOptions == null) {
                return null;
            }
            String strCreateId = this.f7690D.createId("HEATMAPGRIDLAYER");
            return (HeatMapGridLayer) this.f7690D.addOverlayObject(strCreateId, new HeatMapGridLayer(this.f7690D, heatMapGridLayerOptions, strCreateId), heatMapGridLayerOptions);
        } catch (Throwable th) {
            C3908dx.m3952a(th);
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final GLTFOverlay addGLTFOverlay(GLTFOverlayOptions gLTFOverlayOptions) throws RemoteException {
        try {
            if (C4113x.m5610a().m5613b() && !C4113x.m5610a().m5612a("feature_gltf")) {
                C3908dx.m3952a(new AMapException(AMapException.FEATURE_GLTF_NOT_SUPPORT));
                return null;
            }
            resetRenderTime();
            GLTFOverlayOptions gLTFOverlayOptionsM86944clone = gLTFOverlayOptions.m86944clone();
            String strCreateId = this.f7690D.createId("GLTFOVERLAY");
            GLTFOverlay gLTFOverlay = new GLTFOverlay(this.f7690D, gLTFOverlayOptionsM86944clone, strCreateId);
            this.f7690D.addOverlayObject(strCreateId, gLTFOverlay, gLTFOverlayOptionsM86944clone);
            return gLTFOverlay;
        } catch (Throwable th) {
            C3908dx.m3952a(th);
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final AMap3DModelTileOverlay add3DModelTileOverlay(AMap3DModelTileOverlayOptions aMap3DModelTileOverlayOptions) throws RemoteException {
        try {
            resetRenderTime();
            String strCreateId = this.f7690D.createId("AMAP3DMODELTILE");
            AMap3DModelTileOverlay aMap3DModelTileOverlay = new AMap3DModelTileOverlay(this.f7690D, aMap3DModelTileOverlayOptions, strCreateId);
            this.f7690D.addOverlayObject(strCreateId, aMap3DModelTileOverlay, aMap3DModelTileOverlayOptions);
            return aMap3DModelTileOverlay;
        } catch (Throwable th) {
            C3908dx.m3952a(th);
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void clear() throws RemoteException {
        try {
            clear(false);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AMapDelegateImp", AtomString.ATOM_EXT_clear);
            C3908dx.m3952a(th);
            th.printStackTrace();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void clear(boolean z) throws RemoteException {
        String strM3663d;
        try {
            hideInfoWindow();
            String strM3664e = "";
            C3871cl c3871cl = this.f7697K;
            if (c3871cl == null) {
                strM3663d = null;
            } else if (z) {
                strM3663d = c3871cl.m3663d();
                strM3664e = this.f7697K.m3664e();
            } else {
                c3871cl.m3665f();
                strM3663d = null;
            }
            this.f7690D.clear(strM3663d, strM3664e);
            queueEvent(new Runnable() { // from class: com.amap.api.col.3l.l.20
                @Override // java.lang.Runnable
                public final void run() {
                    C4100l c4100l = C4100l.this;
                    if (c4100l.f7778f == null || c4100l.f7693G.get()) {
                        return;
                    }
                    C4100l c4100l2 = C4100l.this;
                    c4100l2.f7778f.removeNativeAllOverlay(c4100l2.f7692F);
                }
            });
            resetRenderTime();
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AMapDelegateImp", AtomString.ATOM_EXT_clear);
            C3908dx.m3952a(th);
            th.printStackTrace();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final int getMapType() throws RemoteException {
        return this.f7711Y;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setMapType(int i) throws RemoteException {
        MapConfig mapConfig;
        if (i != this.f7711Y || ((mapConfig = this.f7766b) != null && mapConfig.isCustomStyleEnable())) {
            this.f7711Y = i;
            m5536h(i);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m5536h(int i) {
        int i2;
        int i3;
        this.f7711Y = i;
        if (i == 1) {
            i3 = 0;
            i2 = 0;
        } else {
            i2 = 2;
            if (i == 2) {
                i2 = 1;
            } else if (i == 3) {
                i3 = 1;
                i2 = 0;
            } else if (i != 4) {
                if (i == 5) {
                    i3 = 0;
                    i2 = 3;
                } else {
                    try {
                        this.f7711Y = 1;
                        i3 = 0;
                        i2 = 0;
                    } catch (Throwable th) {
                        C3987gv.m4789b(th, "AMapDelegateImp", "setMaptype");
                        th.printStackTrace();
                        C3908dx.m3952a(th);
                        return;
                    }
                }
            }
            i3 = 0;
        }
        this.f7766b.setMapStyleMode(i2);
        this.f7766b.setMapStyleTime(i3);
        if (this.f7766b.isCustomStyleEnable()) {
            C4073k c4073k = this.f7721aH;
            if (c4073k != null && c4073k.m5311d()) {
                this.f7721aH.m5312e();
            } else {
                m5497a(this.f7692F, i2, i3);
                this.f7766b.setCustomStyleEnable(false);
            }
            this.f7798z.setLogoEnable(true);
        } else {
            if (this.f7766b.getMapLanguage().equals("en")) {
                setMapLanguage("zh_cn");
            }
            m5497a(this.f7692F, i2, i3);
        }
        resetRenderTime();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final boolean isTrafficEnabled() throws RemoteException {
        return this.f7766b.isTrafficEnabled();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setTrafficEnabled(final boolean z) throws RemoteException {
        try {
            if (this.f7762aw && !this.f7693G.get()) {
                queueEvent(new Runnable() { // from class: com.amap.api.col.3l.l.22
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            if (C4100l.this.f7766b.isTrafficEnabled() != z) {
                                C4100l.this.f7766b.setTrafficEnabled(z);
                                C4100l.this.f7753an.setTrafficMode(z);
                                C4100l c4100l = C4100l.this;
                                c4100l.f7778f.setTrafficEnable(c4100l.f7692F, z);
                                C4100l.this.resetRenderTime();
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                            C3908dx.m3952a(th);
                        }
                    }
                });
                return;
            }
            a aVar = this.f7723aJ;
            aVar.f7879c = z;
            aVar.f7878b = true;
            aVar.f7882f = this.f7692F;
        } catch (Throwable th) {
            C3908dx.m3952a(th);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final boolean isIndoorEnabled() throws RemoteException {
        return this.f7766b.isIndoorEnable();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setIndoorEnabled(final boolean z) throws RemoteException {
        List listM5559a;
        try {
            if (this.f7762aw && !this.f7693G.get()) {
                this.f7766b.setIndoorEnable(z);
                resetRenderTime();
                if (z) {
                    GLMapEngine gLMapEngine = this.f7778f;
                    if (gLMapEngine != null) {
                        gLMapEngine.setIndoorEnable(this.f7692F, true);
                    }
                } else {
                    GLMapEngine gLMapEngine2 = this.f7778f;
                    if (gLMapEngine2 != null) {
                        gLMapEngine2.setIndoorEnable(this.f7692F, false);
                    }
                    MapConfig mapConfig = this.f7766b;
                    mapConfig.maxZoomLevel = mapConfig.isSetLimitZoomLevel() ? this.f7766b.getMaxZoomLevel() : 20.0f;
                    try {
                        if (this.f7798z.isZoomControlsEnabled() && (listM5559a = this.f7793u.m5559a(AMapWidgetListener.class.hashCode())) != null && listM5559a.size() > 0) {
                            synchronized (listM5559a) {
                                for (int i = 0; i < listM5559a.size(); i++) {
                                    try {
                                        ((AMapWidgetListener) listM5559a.get(i)).invalidateZoomController(this.f7766b.getSZ());
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                C3905du.m3911c(this.f7777e, z);
                if (this.f7798z.isIndoorSwitchEnabled()) {
                    this.f7782j.post(new Runnable() { // from class: com.amap.api.col.3l.l.23
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (!z) {
                                if (C4100l.this.f7689C != null) {
                                    C4100l.this.f7689C.mo4117i(Boolean.FALSE);
                                    return;
                                }
                                return;
                            }
                            C4100l.this.showIndoorSwitchControlsEnabled(true);
                        }
                    });
                    return;
                }
                return;
            }
            a aVar = this.f7735aV;
            aVar.f7879c = z;
            aVar.f7878b = true;
            aVar.f7882f = this.f7692F;
        } catch (Throwable th2) {
            C3908dx.m3952a(th2);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void set3DBuildingEnabled(boolean z) throws RemoteException {
        try {
            m5519c(this.f7692F);
            m5501a(this.f7692F, z);
            m5524d(this.f7692F);
        } catch (Throwable th) {
            C3908dx.m3952a(th);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final boolean isMyLocationEnabled() throws RemoteException {
        return this.f7691E;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setMyLocationEnabled(boolean z) throws RemoteException {
        if (this.f7693G.get()) {
            return;
        }
        try {
            InterfaceC3920ei interfaceC3920ei = this.f7689C;
            if (interfaceC3920ei != null) {
                LocationSource locationSource = this.f7698L;
                if (locationSource == null) {
                    interfaceC3920ei.mo4115h(Boolean.FALSE);
                } else if (z) {
                    locationSource.activate(this.f7792t);
                    this.f7689C.mo4115h(Boolean.TRUE);
                    if (this.f7697K == null) {
                        this.f7697K = new C3871cl(this, this.f7777e);
                    }
                } else {
                    C3871cl c3871cl = this.f7697K;
                    if (c3871cl != null) {
                        c3871cl.m3661c();
                        this.f7697K = null;
                    }
                    this.f7698L.deactivate();
                }
            }
            if (!z) {
                this.f7798z.setMyLocationButtonEnabled(z);
            }
            this.f7691E = z;
            resetRenderTime();
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AMapDelegateImp", "setMyLocationEnabled");
            th.printStackTrace();
            C3908dx.m3952a(th);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setLoadOfflineData(final boolean z) throws RemoteException {
        queueEvent(new Runnable() { // from class: com.amap.api.col.3l.l.24
            @Override // java.lang.Runnable
            public final void run() {
                C4100l c4100l = C4100l.this;
                GLMapEngine gLMapEngine = c4100l.f7778f;
                if (gLMapEngine != null) {
                    gLMapEngine.setOfflineDataEnable(c4100l.f7692F, z);
                }
            }
        });
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setMyLocationStyle(MyLocationStyle myLocationStyle) throws RemoteException {
        if (this.f7693G.get()) {
            return;
        }
        try {
            if (this.f7697K == null) {
                this.f7697K = new C3871cl(this, this.f7777e);
            }
            if (this.f7697K != null) {
                if (myLocationStyle.getInterval() < 1000) {
                    myLocationStyle.interval(1000L);
                }
                LocationSource locationSource = this.f7698L;
                if (locationSource != null && (locationSource instanceof C3828aw)) {
                    ((C3828aw) locationSource).m3380a(myLocationStyle.getInterval());
                    ((C3828aw) this.f7698L).m3379a(myLocationStyle.getMyLocationType());
                }
                this.f7697K.m3657a(myLocationStyle);
            }
        } catch (Throwable th) {
            C3908dx.m3952a(th);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setMyLocationType(int i) throws RemoteException {
        try {
            C3871cl c3871cl = this.f7697K;
            if (c3871cl == null || c3871cl.m3651a() == null) {
                return;
            }
            this.f7697K.m3651a().myLocationType(i);
            setMyLocationStyle(this.f7697K.m3651a());
        } catch (Throwable th) {
            C3908dx.m3952a(th);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final List<Marker> getMapScreenMarkers() throws RemoteException {
        if (!C3908dx.m3957a(getMapWidth(), getMapHeight())) {
            return new ArrayList();
        }
        if (this.f7693G.get()) {
            return new ArrayList();
        }
        return this.f7690D.getMapScreenMarkers();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setMapTextEnable(final boolean z) throws RemoteException {
        try {
            if (this.f7762aw && this.f7763ax) {
                resetRenderTime();
                queueEvent(new Runnable() { // from class: com.amap.api.col.3l.l.25
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C4100l c4100l = C4100l.this;
                            c4100l.f7778f.setLabelEnable(c4100l.f7692F, z);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                });
            } else {
                a aVar = this.f7728aO;
                aVar.f7879c = z;
                aVar.f7878b = true;
                aVar.f7882f = this.f7692F;
            }
        } catch (Throwable th) {
            C3908dx.m3952a(th);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setRoadArrowEnable(final boolean z) throws RemoteException {
        try {
            if (this.f7762aw && this.f7763ax) {
                resetRenderTime();
                queueEvent(new Runnable() { // from class: com.amap.api.col.3l.l.26
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C4100l c4100l = C4100l.this;
                            c4100l.f7778f.setRoadArrowEnable(c4100l.f7692F, z);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                });
            } else {
                a aVar = this.f7729aP;
                aVar.f7879c = z;
                aVar.f7878b = true;
                aVar.f7882f = this.f7692F;
            }
        } catch (Throwable th) {
            C3908dx.m3952a(th);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setNaviLabelEnable(final boolean z, final int i, final int i2) throws RemoteException {
        try {
            if (this.f7762aw && this.f7763ax) {
                resetRenderTime();
                queueEvent(new Runnable() { // from class: com.amap.api.col.3l.l.27
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C4100l c4100l = C4100l.this;
                            c4100l.f7778f.setNaviLabelEnable(c4100l.f7692F, z, i, i2);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                });
                return;
            }
            a aVar = this.f7730aQ;
            aVar.f7879c = z;
            aVar.f7883g = i;
            aVar.f7884h = i2;
            aVar.f7878b = true;
            aVar.f7882f = this.f7692F;
        } catch (Throwable th) {
            C3908dx.m3952a(th);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setConstructingRoadEnable(final boolean z) {
        try {
            if (this.f7762aw && this.f7763ax) {
                resetRenderTime();
                queueEvent(new Runnable() { // from class: com.amap.api.col.3l.l.28
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C4100l.this.f7778f.setMapOpenLayerEnable(z);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                });
            } else {
                a aVar = this.f7731aR;
                aVar.f7879c = z;
                aVar.f7878b = true;
                aVar.f7882f = this.f7692F;
            }
        } catch (Throwable th) {
            C3908dx.m3952a(th);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setTrafficStyleWithTexture(final byte[] bArr, final MyTrafficStyle myTrafficStyle) {
        if (this.f7693G.get()) {
            return;
        }
        try {
            if (this.f7762aw && this.f7763ax && bArr != null && myTrafficStyle != null) {
                resetRenderTime();
                queueEvent(new Runnable() { // from class: com.amap.api.col.3l.l.29
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C4100l c4100l = C4100l.this;
                            c4100l.f7778f.setTrafficStyleWithTexture(c4100l.f7692F, bArr, myTrafficStyle);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                });
                return;
            }
            a aVar = this.f7733aT;
            aVar.f7885i = bArr;
            aVar.f7886j = myTrafficStyle;
            aVar.f7878b = true;
            aVar.f7882f = this.f7692F;
        } catch (Exception e) {
            C3908dx.m3952a(e);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setTrafficStyleWithTextureData(final byte[] bArr) {
        if (this.f7693G.get()) {
            return;
        }
        try {
            if (this.f7762aw && this.f7763ax && bArr != null) {
                resetRenderTime();
                queueEvent(new Runnable() { // from class: com.amap.api.col.3l.l.30
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C4100l c4100l = C4100l.this;
                            c4100l.f7778f.setTrafficStyleWithTextureData(c4100l.f7692F, bArr);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                });
            } else {
                a aVar = this.f7732aS;
                aVar.f7885i = bArr;
                aVar.f7878b = true;
                aVar.f7882f = this.f7692F;
            }
        } catch (Throwable th) {
            C3908dx.m3952a(th);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final Location getMyLocation() throws RemoteException {
        if (this.f7698L != null) {
            return this.f7792t.f7909a;
        }
        return null;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setLocationSource(LocationSource locationSource) throws RemoteException {
        try {
            if (this.f7693G.get()) {
                return;
            }
            LocationSource locationSource2 = this.f7698L;
            if (locationSource2 != null && (locationSource2 instanceof C3828aw)) {
                locationSource2.deactivate();
            }
            this.f7698L = locationSource;
            if (locationSource != null) {
                this.f7689C.mo4115h(Boolean.TRUE);
            } else {
                this.f7689C.mo4115h(Boolean.FALSE);
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AMapDelegateImp", "setLocationSource");
            th.printStackTrace();
            C3908dx.m3952a(th);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setMyLocationRotateAngle(float f) throws RemoteException {
        try {
            C3871cl c3871cl = this.f7697K;
            if (c3871cl != null) {
                c3871cl.m3652a(f);
            }
        } catch (Throwable th) {
            C3908dx.m3952a(th);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final UiSettings getAMapUiSettings() throws RemoteException {
        if (this.f7796x == null) {
            this.f7796x = new UiSettings(this.f7798z);
        }
        return this.f7796x;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final Projection getAMapProjection() throws RemoteException {
        return new Projection(this.f7797y);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setOnMapClickListener(AMap.OnMapClickListener onMapClickListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5561a(AMap.OnMapClickListener.class.hashCode(), onMapClickListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setOnMapTouchListener(AMap.OnMapTouchListener onMapTouchListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5561a(AMap.OnMapTouchListener.class.hashCode(), onMapTouchListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setOnPOIClickListener(AMap.OnPOIClickListener onPOIClickListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5561a(AMap.OnPOIClickListener.class.hashCode(), onPOIClickListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setOnMapLongClickListener(AMap.OnMapLongClickListener onMapLongClickListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5561a(AMap.OnMapLongClickListener.class.hashCode(), onMapLongClickListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setOnMarkerClickListener(AMap.OnMarkerClickListener onMarkerClickListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5561a(AMap.OnMarkerClickListener.class.hashCode(), onMarkerClickListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setOnPolylineClickListener(AMap.OnPolylineClickListener onPolylineClickListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5561a(AMap.OnPolylineClickListener.class.hashCode(), onPolylineClickListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setOnMarkerDragListener(AMap.OnMarkerDragListener onMarkerDragListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5561a(AMap.OnMarkerDragListener.class.hashCode(), onMarkerDragListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setOnMaploadedListener(AMap.OnMapLoadedListener onMapLoadedListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5561a(AMap.OnMapLoadedListener.class.hashCode(), onMapLoadedListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setOnCameraChangeListener(AMap.OnCameraChangeListener onCameraChangeListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5561a(AMap.OnCameraChangeListener.class.hashCode(), onCameraChangeListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setOnInfoWindowClickListener(AMap.OnInfoWindowClickListener onInfoWindowClickListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5561a(AMap.OnInfoWindowClickListener.class.hashCode(), onInfoWindowClickListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setOnIndoorBuildingActiveListener(AMap.OnIndoorBuildingActiveListener onIndoorBuildingActiveListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5561a(AMap.OnIndoorBuildingActiveListener.class.hashCode(), onIndoorBuildingActiveListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setOnMyLocationChangeListener(AMap.OnMyLocationChangeListener onMyLocationChangeListener) {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5561a(AMap.OnMyLocationChangeListener.class.hashCode(), onMyLocationChangeListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setInfoWindowAdapter(AMap.InfoWindowAdapter infoWindowAdapter) throws RemoteException {
        C3827av c3827av;
        if (this.f7693G.get() || (c3827av = this.f7795w) == null) {
            return;
        }
        c3827av.m3345a(infoWindowAdapter);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setInfoWindowAdapter(AMap.CommonInfoWindowAdapter commonInfoWindowAdapter) throws RemoteException {
        C3827av c3827av;
        if (this.f7693G.get() || (c3827av = this.f7795w) == null) {
            return;
        }
        c3827av.m3344a(commonInfoWindowAdapter);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setOnMultiPointClickListener(AMap.OnMultiPointClickListener onMultiPointClickListener) {
        this.f7720aG = onMultiPointClickListener;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final String getMapContentApprovalNumber() {
        MapConfig mapConfig = this.f7766b;
        if (mapConfig == null || mapConfig.isCustomStyleEnable()) {
            return null;
        }
        C3905du.m3912d(this.f7777e);
        String strM3864a = C3898dn.m3864a(this.f7777e, "approval_number", "mc", "");
        return !TextUtils.isEmpty(strM3864a) ? strM3864a : "GS(2021)5875号 | GS(2020)2189号";
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final String getSatelliteImageApprovalNumber() {
        C3905du.m3913e(this.f7777e);
        String strM3864a = C3898dn.m3864a(this.f7777e, "approval_number", "si", "");
        return !TextUtils.isEmpty(strM3864a) ? strM3864a : "GS(2021)1328号";
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final String getTerrainApprovalNumber() {
        C3905du.m3914f(this.f7777e);
        String strM3864a = C3898dn.m3864a(this.f7777e, "approval_number", "te", "");
        return !TextUtils.isEmpty(strM3864a) ? strM3864a : "GS(2021)6352号";
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setMapLanguage(String str) {
        MapConfig mapConfig;
        if (TextUtils.isEmpty(str) || (mapConfig = this.f7766b) == null || mapConfig.isCustomStyleEnable() || this.f7766b.getMapLanguage().equals(str)) {
            return;
        }
        if (!str.equals("en")) {
            this.f7766b.setMapLanguage("zh_cn");
            this.f7745af = 0;
        } else {
            if (this.f7711Y != 1) {
                try {
                    setMapType(1);
                } catch (Throwable th) {
                    C3908dx.m3952a(th);
                    th.printStackTrace();
                }
            }
            this.f7766b.setMapLanguage("en");
            this.f7745af = C4913q.f15306l;
        }
        try {
            m5516b(getCameraPosition());
        } catch (Throwable th2) {
            C3908dx.m3952a(th2);
            th2.printStackTrace();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setWorldVectorMapStyle(String str) {
        if (m5510a(false, true) || TextUtils.isEmpty(str) || this.f7766b == null || this.f7767ba.equals(str)) {
            return;
        }
        this.f7767ba = str;
        C5660b c5660b = this.f7738aY;
        if (c5660b != null) {
            c5660b.m17807i();
        }
        resetRenderTime();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final String getWorldVectorMapStyle() {
        return this.f7767ba;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final String getCurrentWorldVectorMapStyle() {
        try {
            C5660b c5660b = this.f7738aY;
            if (c5660b == null) {
                return "";
            }
            Object objM17808j = c5660b.m17808j();
            if (!(objM17808j instanceof String)) {
                return "";
            }
            return (String) objM17808j;
        } catch (Throwable th) {
            C3908dx.m3952a(th);
            return "";
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void accelerateNetworkInChinese(boolean z) {
        C5660b c5660b = this.f7738aY;
        if (c5660b != null) {
            c5660b.m17807i();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final String getWorldVectorMapLanguage() {
        return this.f7739aZ;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void getMapPrintScreen(AMap.onMapPrintScreenListener onmapprintscreenlistener) {
        try {
            this.f7793u.m5563a(Integer.valueOf(AMap.onMapPrintScreenListener.class.hashCode()), onmapprintscreenlistener);
            this.f7707U = 20;
            this.f7708V = true;
            resetRenderTime();
        } catch (Throwable th) {
            C3908dx.m3952a(th);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void getMapScreenShot(AMap.OnMapScreenShotListener onMapScreenShotListener, boolean z) {
        try {
            this.f7793u.m5563a(Integer.valueOf(AMap.OnMapScreenShotListener.class.hashCode()), onMapScreenShotListener);
            this.f7707U = 20;
            this.f7708V = z;
            resetRenderTime();
        } catch (Throwable th) {
            C3908dx.m3952a(th);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final float getScalePerPixel() throws RemoteException {
        try {
            return ((float) ((((Math.cos((getCameraPosition().target.latitude * 3.141592653589793d) / 180.0d) * 2.0d) * 3.141592653589793d) * 6378137.0d) / (Math.pow(2.0d, getZoomLevel()) * 256.0d))) * getMapZoomScale();
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AMapDelegateImp", "getScalePerPixel");
            C3908dx.m3952a(th);
            th.printStackTrace();
            return 0.0f;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setRunLowFrame(boolean z) {
        if (z) {
            return;
        }
        try {
            if (this.f7748ai == -1) {
                m5542m();
            }
        } catch (Throwable th) {
            C3908dx.m3952a(th);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void removecache() throws RemoteException {
        removecache(null);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void removecache(AMap.OnCacheRemoveListener onCacheRemoveListener) throws RemoteException {
        if (this.f7782j == null || this.f7778f == null) {
            return;
        }
        try {
            d dVar = new d(this.f7777e, onCacheRemoveListener);
            this.f7782j.removeCallbacks(dVar);
            this.f7782j.post(dVar);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AMapDelegateImp", "removecache");
            th.printStackTrace();
            C3908dx.m3952a(th);
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.l$d */
    /* JADX INFO: compiled from: AMapDelegateImp.java */
    public class d implements Runnable {

        /* JADX INFO: renamed from: b */
        public Context f7894b;

        /* JADX INFO: renamed from: c */
        public AMap.OnCacheRemoveListener f7895c;

        public d(Context context, AMap.OnCacheRemoveListener onCacheRemoveListener) {
            this.f7894b = context;
            this.f7895c = onCacheRemoveListener;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void run() {
            AMap.OnCacheRemoveListener onCacheRemoveListener;
            AMap.OnCacheRemoveListener onCacheRemoveListener2;
            AMap.OnCacheRemoveListener onCacheRemoveListener3;
            try {
                Context applicationContext = this.f7894b.getApplicationContext();
                String strM3980c = C3908dx.m3980c(applicationContext);
                String strM3944a = C3908dx.m3944a(applicationContext);
                File file = new File(strM3980c);
                boolean zDeleteFile = file.exists() ? FileUtil.deleteFile(file) : true;
                if (zDeleteFile) {
                    try {
                        zDeleteFile = FileUtil.deleteFile(new File(strM3944a));
                    } catch (Throwable th) {
                        th = th;
                        z = zDeleteFile;
                        try {
                            C3908dx.m3952a(th);
                            C3987gv.m4789b(th, "AMapDelegateImp", "RemoveCacheRunnable");
                            try {
                                if (C4100l.this.f7778f == null || (onCacheRemoveListener2 = this.f7895c) == null) {
                                    return;
                                }
                                onCacheRemoveListener2.onRemoveCacheFinish(false);
                                return;
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                                return;
                            }
                        } catch (Throwable th3) {
                            try {
                                if (C4100l.this.f7778f != null && (onCacheRemoveListener = this.f7895c) != null) {
                                    onCacheRemoveListener.onRemoveCacheFinish(z);
                                }
                            } catch (Throwable th4) {
                                th4.printStackTrace();
                            }
                            throw th3;
                        }
                    }
                }
                if (zDeleteFile) {
                    z = C3908dx.m3983e(applicationContext);
                }
                if (C4100l.this.f7690D != null) {
                    C4100l.this.f7690D.clearTileCache();
                }
                try {
                    if (C4100l.this.f7778f == null || (onCacheRemoveListener3 = this.f7895c) == null) {
                        return;
                    }
                    onCacheRemoveListener3.onRemoveCacheFinish(z);
                } catch (Throwable th5) {
                    th5.printStackTrace();
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }

        public final boolean equals(Object obj) {
            return obj instanceof d;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setCustomRenderer(CustomRenderer customRenderer) throws RemoteException {
        this.f7746ag = customRenderer;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setCenterToPixel(int i, int i2) throws RemoteException {
        this.f7695I = true;
        this.f7716aC = i;
        this.f7717aD = i2;
        if (this.f7763ax && this.f7762aw) {
            if (this.f7766b.getAnchorX() == this.f7716aC && this.f7766b.getAnchorY() == this.f7717aD) {
                return;
            }
            this.f7766b.setAnchorX(this.f7716aC);
            this.f7766b.setAnchorY(this.f7717aD);
            queueEvent(new Runnable() { // from class: com.amap.api.col.3l.l.31
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C4100l c4100l = C4100l.this;
                        c4100l.f7766b.setAnchorX(Math.max(0, Math.min(c4100l.f7716aC, C4100l.this.f7779g)));
                        C4100l c4100l2 = C4100l.this;
                        c4100l2.f7766b.setAnchorY(Math.max(0, Math.min(c4100l2.f7717aD, C4100l.this.f7780h)));
                        C4100l c4100l3 = C4100l.this;
                        c4100l3.f7778f.setProjectionCenter(c4100l3.f7692F, C4100l.this.f7766b.getAnchorX(), C4100l.this.f7766b.getAnchorY());
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setMapTextZIndex(int i) throws RemoteException {
        this.f7745af = i;
        this.f7781i = false;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final int getMapTextZIndex() throws RemoteException {
        return this.f7745af;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setRenderFps(int i) {
        try {
            if (i == -1) {
                this.f7748ai = i;
            } else {
                this.f7748ai = Math.max(10, Math.min(i, 40));
            }
            C3905du.m3915g(this.f7777e);
        } catch (Throwable th) {
            C3908dx.m3952a(th);
            th.printStackTrace();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setIndoorBuildingInfo(IndoorBuildingInfo indoorBuildingInfo) throws RemoteException {
        if (this.f7693G.get() || indoorBuildingInfo == null || indoorBuildingInfo.activeFloorName == null || indoorBuildingInfo.poiid == null) {
            return;
        }
        this.f7775c = (C3826au) indoorBuildingInfo;
        resetRenderTime();
        queueEvent(new Runnable() { // from class: com.amap.api.col.3l.l.33
            @Override // java.lang.Runnable
            public final void run() {
                C4100l c4100l = C4100l.this;
                GLMapEngine gLMapEngine = c4100l.f7778f;
                if (gLMapEngine != null) {
                    int i = c4100l.f7692F;
                    C3826au c3826au = C4100l.this.f7775c;
                    gLMapEngine.setIndoorBuildingToBeActive(i, c3826au.activeFloorName, c3826au.activeFloorIndex, c3826au.poiid);
                }
            }
        });
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setAMapGestureListener(AMapGestureListener aMapGestureListener) {
        C4115z c4115z = this.f7754ao;
        if (c4115z != null) {
            this.f7794v = aMapGestureListener;
            c4115z.m5691a(aMapGestureListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final float getZoomToSpanLevel(LatLng latLng, LatLng latLng2) {
        try {
            MapConfig mapConfig = getMapConfig();
            if (latLng != null && latLng2 != null && this.f7762aw && !this.f7693G.get()) {
                Pair<Float, IPoint> pairM3940a = C3908dx.m3940a(mapConfig, 0, 0, 0, 0, new LatLngBounds.Builder().include(latLng).include(latLng2).build(), getMapWidth(), getMapHeight());
                if (pairM3940a != null) {
                    return ((Float) pairM3940a.first).floatValue();
                }
                GLMapState gLMapState = new GLMapState(this.f7692F, this.f7778f.getNativeInstance());
                float mapZoomer = gLMapState.getMapZoomer();
                gLMapState.recycle();
                return mapZoomer;
            }
            return mapConfig.getSZ();
        } catch (Throwable th) {
            C3908dx.m3952a(th);
            return 0.0f;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final Pair<Float, LatLng> calculateZoomToSpanLevel(int i, int i2, int i3, int i4, LatLng latLng, LatLng latLng2) {
        if (latLng != null && latLng2 != null && i == i2 && i2 == i3 && i3 == i4 && latLng.latitude == latLng2.latitude && latLng.longitude == latLng2.longitude) {
            return new Pair<>(Float.valueOf(getMaxZoomLevel()), latLng);
        }
        MapConfig mapConfig = getMapConfig();
        if (latLng != null && latLng2 != null && this.f7762aw && !this.f7693G.get()) {
            LatLngBounds.Builder builder = new LatLngBounds.Builder();
            builder.include(latLng);
            builder.include(latLng2);
            GLMapState gLMapState = new GLMapState(this.f7692F, this.f7778f.getNativeInstance());
            Pair<Float, IPoint> pairM3940a = C3908dx.m3940a(mapConfig, i, i2, i3, i4, builder.build(), getMapWidth(), getMapHeight());
            gLMapState.recycle();
            if (pairM3940a == null) {
                return null;
            }
            DPoint dPointObtain = DPoint.obtain();
            Object obj = pairM3940a.second;
            GLMapState.geo2LonLat(((Point) ((IPoint) obj)).x, ((Point) ((IPoint) obj)).y, dPointObtain);
            Pair<Float, LatLng> pair = new Pair<>(pairM3940a.first, new LatLng(dPointObtain.f20473y, dPointObtain.f20472x));
            dPointObtain.recycle();
            return pair;
        }
        DPoint dPointObtain2 = DPoint.obtain();
        GLMapState.geo2LonLat((int) mapConfig.getSX(), (int) mapConfig.getSY(), dPointObtain2);
        Pair<Float, LatLng> pair2 = new Pair<>(Float.valueOf(mapConfig.getSZ()), new LatLng(dPointObtain2.f20473y, dPointObtain2.f20472x));
        dPointObtain2.recycle();
        return pair2;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setMaxZoomLevel(float f) {
        this.f7766b.setMaxZoomLevel(f);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setMinZoomLevel(float f) {
        this.f7766b.setMinZoomLevel(f);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void resetMinMaxZoomPreference() {
        List listM5559a;
        this.f7766b.resetMinMaxZoomPreference();
        try {
            if (!this.f7798z.isZoomControlsEnabled() || !this.f7766b.isNeedUpdateZoomControllerState() || (listM5559a = this.f7793u.m5559a(AMapWidgetListener.class.hashCode())) == null || listM5559a.size() <= 0) {
                return;
            }
            synchronized (listM5559a) {
                for (int i = 0; i < listM5559a.size(); i++) {
                    try {
                        ((AMapWidgetListener) listM5559a.get(i)).invalidateZoomController(this.f7766b.getSZ());
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            C3908dx.m3952a(th2);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setMapStatusLimits(LatLngBounds latLngBounds) {
        try {
            this.f7766b.setLimitLatLngBounds(latLngBounds);
            m5545p();
        } catch (Throwable th) {
            th.printStackTrace();
            C3908dx.m3952a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5474a(LatLngBounds latLngBounds) {
        return (latLngBounds == null || latLngBounds.northeast == null || latLngBounds.southwest == null) ? false : true;
    }

    /* JADX INFO: renamed from: p */
    public final void m5545p() {
        try {
            LatLngBounds limitLatLngBounds = this.f7766b.getLimitLatLngBounds();
            if (this.f7778f != null && m5474a(limitLatLngBounds)) {
                GLMapState gLMapState = new GLMapState(this.f7692F, this.f7778f.getNativeInstance());
                IPoint iPointObtain = IPoint.obtain();
                LatLng latLng = limitLatLngBounds.northeast;
                GLMapState.lonlat2Geo(latLng.longitude, latLng.latitude, iPointObtain);
                IPoint iPointObtain2 = IPoint.obtain();
                LatLng latLng2 = limitLatLngBounds.southwest;
                GLMapState.lonlat2Geo(latLng2.longitude, latLng2.latitude, iPointObtain2);
                this.f7766b.setLimitIPoints(new IPoint[]{iPointObtain, iPointObtain2});
                gLMapState.recycle();
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f7766b.setLimitIPoints(null);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final Handler getMainHandler() {
        return this.f7782j;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void onChangeFinish() {
        Message messageObtainMessage = this.f7782j.obtainMessage();
        messageObtainMessage.what = 11;
        this.f7782j.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: renamed from: a */
    public final void m5503a(CameraPosition cameraPosition) {
        MapConfig mapConfig = this.f7766b;
        if (mapConfig == null || mapConfig.getChangedCounter() == 0) {
            return;
        }
        try {
            if (!this.f7760au && this.f7778f.getAnimateionsCount() == 0 && this.f7778f.getStateMessageCount() == 0) {
                AMapGestureListener aMapGestureListener = this.f7794v;
                if (aMapGestureListener != null) {
                    aMapGestureListener.onMapStable();
                }
                if (this.f7688B.isEnabled()) {
                    try {
                        List listM5559a = this.f7793u.m5559a(AMap.OnCameraChangeListener.class.hashCode());
                        if (listM5559a != null && listM5559a.size() != 0) {
                            if (cameraPosition == null) {
                                try {
                                    cameraPosition = getCameraPosition();
                                } catch (Throwable th) {
                                    C3987gv.m4789b(th, "AMapDelegateImp", "cameraChangeFinish");
                                    th.printStackTrace();
                                }
                            }
                            synchronized (listM5559a) {
                                try {
                                    Iterator it = listM5559a.iterator();
                                    while (it.hasNext()) {
                                        ((AMap.OnCameraChangeListener) it.next()).onCameraChangeFinish(cameraPosition);
                                    }
                                } finally {
                                }
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    this.f7766b.resetChangedCounter();
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            C3908dx.m3952a(th2);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setZoomScaleParam(float f) {
        this.f7757ar = f;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void onFling() {
        IGlOverlayLayer iGlOverlayLayer = this.f7690D;
        if (iGlOverlayLayer != null) {
            iGlOverlayLayer.setFlingState(true);
        }
        this.f7706T = true;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final int getMapWidth() {
        return this.f7779g;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final int getMapHeight() {
        return this.f7780h;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final float getCameraAngle() {
        return getCameraDegree(this.f7692F);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final float getSkyHeight() {
        return this.f7766b.getSkyHeight();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final boolean isMaploaded() {
        return this.f7696J;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final MapConfig getMapConfig() {
        return this.f7766b;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final View getView() throws RemoteException {
        InterfaceC3920ei interfaceC3920ei = this.f7689C;
        if (interfaceC3920ei != null) {
            return interfaceC3920ei.mo4118j();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ba  */
    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onIndoorBuildingActivity(int i, byte[] bArr) {
        C3826au c3826au;
        if (bArr != null) {
            try {
                if (bArr.length > 0) {
                    c3826au = new C3826au();
                    byte b2 = bArr[0];
                    c3826au.f5919a = new String(bArr, 1, b2, SymbolExpUtil.CHARSET_UTF8);
                    int i2 = b2 + 1;
                    int i3 = b2 + 2;
                    byte b3 = bArr[i2];
                    c3826au.f5920b = new String(bArr, i3, b3, SymbolExpUtil.CHARSET_UTF8);
                    int i4 = i3 + b3;
                    int i5 = i4 + 1;
                    byte b4 = bArr[i4];
                    c3826au.activeFloorName = new String(bArr, i5, b4, SymbolExpUtil.CHARSET_UTF8);
                    int i6 = i5 + b4;
                    c3826au.activeFloorIndex = GLConvertUtil.getInt(bArr, i6);
                    int i7 = i6 + 4;
                    int i8 = i6 + 5;
                    byte b5 = bArr[i7];
                    c3826au.poiid = new String(bArr, i8, b5, SymbolExpUtil.CHARSET_UTF8);
                    int i9 = i8 + b5;
                    int i10 = i9 + 1;
                    byte b6 = bArr[i9];
                    c3826au.f5926h = new String(bArr, i10, b6, SymbolExpUtil.CHARSET_UTF8);
                    int i11 = i10 + b6;
                    int i12 = GLConvertUtil.getInt(bArr, i11);
                    c3826au.f5921c = i12;
                    int i13 = i11 + 4;
                    c3826au.floor_indexs = new int[i12];
                    c3826au.floor_names = new String[i12];
                    c3826au.f5922d = new String[i12];
                    for (int i14 = 0; i14 < c3826au.f5921c; i14++) {
                        c3826au.floor_indexs[i14] = GLConvertUtil.getInt(bArr, i13);
                        int i15 = i13 + 4;
                        int i16 = i13 + 5;
                        byte b7 = bArr[i15];
                        if (b7 > 0) {
                            c3826au.floor_names[i14] = new String(bArr, i16, b7, SymbolExpUtil.CHARSET_UTF8);
                            i16 += b7;
                        }
                        int i17 = i16 + 1;
                        byte b8 = bArr[i16];
                        if (b8 > 0) {
                            c3826au.f5922d[i14] = new String(bArr, i17, b8, SymbolExpUtil.CHARSET_UTF8);
                            i17 += b8;
                        }
                        i13 = i17;
                    }
                    int i18 = GLConvertUtil.getInt(bArr, i13);
                    c3826au.f5923e = i18;
                    int i19 = i13 + 4;
                    if (i18 > 0) {
                        c3826au.f5924f = new int[i18];
                        for (int i20 = 0; i20 < c3826au.f5923e; i20++) {
                            c3826au.f5924f[i20] = GLConvertUtil.getInt(bArr, i19);
                            i19 += 4;
                        }
                    }
                } else {
                    c3826au = null;
                }
            } catch (Throwable th) {
                C3908dx.m3952a(th);
                th.printStackTrace();
                return;
            }
        }
        this.f7773bg = c3826au;
        post(new Runnable() { // from class: com.amap.api.col.3l.l.34
            @Override // java.lang.Runnable
            public final void run() {
                if (C4100l.this.f7718aE != null) {
                    C4100l.this.f7718aE.m5549a(C4100l.this.f7773bg);
                }
            }
        });
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void destroy() {
        this.f7693G.set(true);
        C3910dz.m3988a(C3909dy.f6330c, "destroy map");
        try {
            LocationSource locationSource = this.f7698L;
            if (locationSource != null) {
                locationSource.deactivate();
            }
            this.f7698L = null;
            this.f7718aE = null;
            GLMapRender gLMapRender = this.f7753an;
            if (gLMapRender != null) {
                gLMapRender.renderPause();
            }
            m5535h();
            Thread thread = this.f7740aa;
            if (thread != null) {
                thread.interrupt();
                this.f7740aa = null;
            }
            Thread thread2 = this.f7741ab;
            if (thread2 != null) {
                thread2.interrupt();
                this.f7741ab = null;
            }
            C4111v c4111v = this.f7742ac;
            if (c4111v != null) {
                c4111v.m5604a();
                this.f7742ac = null;
            }
            C3877cs c3877cs = this.f7750ak;
            if (c3877cs != null) {
                c3877cs.m3692a();
                this.f7750ak = null;
            }
            C3879cu c3879cu = this.f7751al;
            if (c3879cu != null) {
                c3879cu.m3706a((C3879cu.a) null);
                this.f7751al.m3705a();
                this.f7751al = null;
            }
            C3896dl.m3847b();
            GLMapEngine gLMapEngine = this.f7778f;
            if (gLMapEngine != null) {
                gLMapEngine.setMapListener(null);
                this.f7778f.releaseNetworkState();
                queueEvent(new Runnable() { // from class: com.amap.api.col.3l.l.35
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C4100l c4100l = C4100l.this;
                            c4100l.destroySurface(c4100l.f7692F);
                            if (C4100l.this.f7690D != null) {
                                C4100l.this.f7690D.destroy();
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                            C3908dx.m3952a(th);
                        }
                    }
                });
                int i = 0;
                while (this.f7778f != null) {
                    int i2 = i + 1;
                    if (i >= 50) {
                        break;
                    }
                    try {
                        Thread.sleep(20L);
                    } catch (InterruptedException e) {
                        C3908dx.m3952a(e);
                    }
                    i = i2;
                }
            }
            IGLSurfaceView iGLSurfaceView = this.f7688B;
            if (iGLSurfaceView != null) {
                try {
                    iGLSurfaceView.onDetachedGLThread();
                } catch (Exception e2) {
                    e2.printStackTrace();
                    C3908dx.m3952a(e2);
                }
            }
            InterfaceC3920ei interfaceC3920ei = this.f7689C;
            if (interfaceC3920ei != null) {
                interfaceC3920ei.mo4112g();
                this.f7689C = null;
            }
            C3871cl c3871cl = this.f7697K;
            if (c3871cl != null) {
                c3871cl.m3661c();
                this.f7697K = null;
            }
            this.f7698L = null;
            this.f7792t = null;
            m5546q();
            this.f7712Z = null;
            C3910dz.m3984a();
            C3987gv.m4786b();
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AMapDelegateImp", "destroy");
            C3908dx.m3952a(th);
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m5546q() {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5560a();
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.l$c */
    /* JADX INFO: compiled from: AMapDelegateImp.java */
    public class c implements C3917ef.a {
        public c() {
        }

        public /* synthetic */ c(C4100l c4100l, byte b) {
            this();
        }

        @Override // com.amap.api.col.p0933l.C3917ef.a
        /* JADX INFO: renamed from: a */
        public final void mo4072a(int i) {
            C4100l c4100l = C4100l.this;
            C3826au c3826au = c4100l.f7775c;
            if (c3826au != null) {
                c3826au.activeFloorIndex = c3826au.floor_indexs[i];
                c3826au.activeFloorName = c3826au.floor_names[i];
                try {
                    c4100l.setIndoorBuildingInfo(c3826au);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.l$b */
    /* JADX INFO: compiled from: AMapDelegateImp.java */
    public class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final void m5549a(C3826au c3826au) {
            List listM5559a;
            List listM5559a2;
            C3826au c3826au2;
            C3826au c3826au3;
            int[] iArr;
            String[] strArr;
            MapConfig mapConfig = C4100l.this.f7766b;
            if (mapConfig == null || !mapConfig.isIndoorEnable()) {
                return;
            }
            final C3917ef c3917efMo4108e = C4100l.this.f7689C.mo4108e();
            if (c3826au == null) {
                try {
                    List listM5559a3 = C4100l.this.f7793u.m5559a(AMap.OnIndoorBuildingActiveListener.class.hashCode());
                    if (listM5559a3 != null && listM5559a3.size() > 0) {
                        synchronized (listM5559a3) {
                            for (int i = 0; i < listM5559a3.size(); i++) {
                                try {
                                    ((AMap.OnIndoorBuildingActiveListener) listM5559a3.get(i)).OnIndoorBuilding(c3826au);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                C3826au c3826au4 = C4100l.this.f7775c;
                if (c3826au4 != null) {
                    c3826au4.f5925g = null;
                }
                if (c3917efMo4108e.m4063b()) {
                    C4100l.this.f7782j.post(new Runnable() { // from class: com.amap.api.col.3l.l.b.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            c3917efMo4108e.m4060a(false);
                        }
                    });
                }
                MapConfig mapConfig2 = C4100l.this.f7766b;
                mapConfig2.maxZoomLevel = mapConfig2.isSetLimitZoomLevel() ? C4100l.this.f7766b.getMaxZoomLevel() : 20.0f;
                try {
                    if (!C4100l.this.f7798z.isZoomControlsEnabled() || (listM5559a = C4100l.this.f7793u.m5559a(AMapWidgetListener.class.hashCode())) == null || listM5559a.size() <= 0) {
                        return;
                    }
                    synchronized (listM5559a) {
                        for (int i2 = 0; i2 < listM5559a.size(); i2++) {
                            try {
                                ((AMapWidgetListener) listM5559a.get(i2)).invalidateZoomController(C4100l.this.f7766b.getSZ());
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                    return;
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
            }
            if (c3826au != null && (iArr = c3826au.floor_indexs) != null && (strArr = c3826au.floor_names) != null && iArr.length == strArr.length) {
                int i3 = 0;
                while (true) {
                    int[] iArr2 = c3826au.floor_indexs;
                    if (i3 >= iArr2.length) {
                        break;
                    }
                    if (c3826au.activeFloorIndex == iArr2[i3]) {
                        c3826au.activeFloorName = c3826au.floor_names[i3];
                        break;
                    }
                    i3++;
                }
            }
            if (c3826au == null || (c3826au3 = C4100l.this.f7775c) == null || c3826au3.activeFloorIndex == c3826au.activeFloorIndex || !c3917efMo4108e.m4063b()) {
                if (c3826au != null && ((c3826au2 = C4100l.this.f7775c) == null || !c3826au2.poiid.equals(c3826au.poiid) || C4100l.this.f7775c.f5925g == null)) {
                    C4100l c4100l = C4100l.this;
                    c4100l.f7775c = c3826au;
                    if (c4100l.f7766b != null) {
                        if (c3826au.f5925g == null) {
                            c3826au.f5925g = new Point();
                        }
                        DPoint mapGeoCenter = C4100l.this.f7766b.getMapGeoCenter();
                        if (mapGeoCenter != null) {
                            Point point = C4100l.this.f7775c.f5925g;
                            point.x = (int) mapGeoCenter.f20472x;
                            point.y = (int) mapGeoCenter.f20473y;
                        }
                    }
                }
                try {
                    List listM5559a4 = C4100l.this.f7793u.m5559a(AMap.OnIndoorBuildingActiveListener.class.hashCode());
                    if (listM5559a4 != null && listM5559a4.size() > 0) {
                        synchronized (listM5559a4) {
                            for (int i4 = 0; i4 < listM5559a4.size(); i4++) {
                                try {
                                    ((AMap.OnIndoorBuildingActiveListener) listM5559a4.get(i4)).OnIndoorBuilding(c3826au);
                                } finally {
                                }
                            }
                        }
                    }
                    MapConfig mapConfig3 = C4100l.this.f7766b;
                    mapConfig3.maxZoomLevel = mapConfig3.isSetLimitZoomLevel() ? C4100l.this.f7766b.getMaxZoomLevel() : 20.0f;
                    if (C4100l.this.f7798z.isZoomControlsEnabled() && (listM5559a2 = C4100l.this.f7793u.m5559a(AMapWidgetListener.class.hashCode())) != null && listM5559a2.size() > 0) {
                        synchronized (listM5559a2) {
                            for (int i5 = 0; i5 < listM5559a2.size(); i5++) {
                                try {
                                    ((AMapWidgetListener) listM5559a2.get(i5)).invalidateZoomController(C4100l.this.f7766b.getSZ());
                                } finally {
                                }
                            }
                        }
                    }
                    if (!C4100l.this.f7798z.isIndoorSwitchEnabled()) {
                        if (C4100l.this.f7798z.isIndoorSwitchEnabled() || !c3917efMo4108e.m4063b()) {
                            return;
                        }
                        C4100l.this.f7798z.setIndoorSwitchEnabled(false);
                        return;
                    }
                    if (!c3917efMo4108e.m4063b()) {
                        C4100l.this.f7798z.setIndoorSwitchEnabled(true);
                    }
                    C4100l.this.f7782j.post(new Runnable() { // from class: com.amap.api.col.3l.l.b.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                c3917efMo4108e.m4061a(C4100l.this.f7775c.floor_names);
                                c3917efMo4108e.m4059a(C4100l.this.f7775c.activeFloorName);
                                if (c3917efMo4108e.m4063b()) {
                                    return;
                                }
                                c3917efMo4108e.m4060a(true);
                            } catch (Throwable th5) {
                                th5.printStackTrace();
                            }
                        }
                    });
                } catch (Throwable th5) {
                    th5.printStackTrace();
                }
            }
        }
    }

    @Override // com.autonavi.base.amap.mapcore.interfaces.IAMapListener
    public final void beforeDrawLabel(int i, GLMapState gLMapState) {
        m5539j();
        GLMapEngine gLMapEngine = this.f7778f;
        if (gLMapEngine != null) {
            gLMapEngine.pushRendererState();
        }
        this.f7770bd = this.f7690D.draw(0, this.f7745af, this.f7781i) ? this.f7770bd : this.f7770bd + 1;
        GLMapEngine gLMapEngine2 = this.f7778f;
        if (gLMapEngine2 != null) {
            gLMapEngine2.popRendererState();
        }
    }

    @Override // com.autonavi.base.amap.mapcore.interfaces.IAMapListener
    public final void afterDrawLabel(int i, GLMapState gLMapState) {
        m5539j();
        C5660b c5660b = this.f7738aY;
        if (c5660b != null) {
            c5660b.m17803e();
        }
        GLMapEngine gLMapEngine = this.f7778f;
        if (gLMapEngine != null) {
            gLMapEngine.pushRendererState();
        }
        this.f7770bd = this.f7690D.draw(1, this.f7745af, this.f7781i) ? this.f7770bd : this.f7770bd + 1;
        GLMapEngine gLMapEngine2 = this.f7778f;
        if (gLMapEngine2 != null) {
            gLMapEngine2.popRendererState();
        }
    }

    @Override // com.autonavi.base.amap.mapcore.interfaces.IAMapListener
    public final void afterRendererOver(int i, GLMapState gLMapState) {
        GLMapEngine gLMapEngine = this.f7778f;
        if (gLMapEngine != null) {
            gLMapEngine.pushRendererState();
        }
        this.f7690D.draw(2, this.f7745af, this.f7781i);
        GLMapEngine gLMapEngine2 = this.f7778f;
        if (gLMapEngine2 != null) {
            gLMapEngine2.popRendererState();
        }
        CustomRenderer customRenderer = this.f7746ag;
        if (customRenderer != null) {
            customRenderer.onDrawFrame(null);
        }
    }

    @Override // com.autonavi.base.amap.mapcore.interfaces.IAMapListener
    public final void afterDrawFrame(int i, GLMapState gLMapState) {
        float mapZoomer = gLMapState.getMapZoomer();
        GLMapEngine gLMapEngine = this.f7778f;
        if (gLMapEngine == null || (!gLMapEngine.isInMapAction(i) && !this.f7778f.isInMapAnimation(i))) {
            int i2 = this.f7748ai;
            if (i2 != -1) {
                this.f7753an.setRenderFps(i2);
            } else {
                this.f7753an.setRenderFps(15.0f);
            }
            if (this.f7756aq != mapZoomer) {
                this.f7756aq = mapZoomer;
            }
        }
        if (this.f7765az) {
            return;
        }
        this.f7765az = true;
    }

    @Override // com.autonavi.base.amap.mapcore.interfaces.IAMapListener
    public final void afterAnimation() {
        redrawInfoWindow();
    }

    @Override // com.autonavi.base.amap.mapcore.interfaces.IAMapListener
    public final void onMapPOIClick(MapPoi mapPoi) {
        List listM5559a;
        MapConfig mapConfig = this.f7766b;
        if ((mapConfig != null || mapConfig.isTouchPoiEnable()) && (listM5559a = this.f7793u.m5559a(AMap.OnPOIClickListener.class.hashCode())) != null && listM5559a.size() > 0 && mapPoi != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 20;
            messageObtain.obj = new Poi(mapPoi.getName(), new LatLng(mapPoi.getLatitude(), mapPoi.getLongitude()), mapPoi.getPoiid());
            this.f7782j.sendMessage(messageObtain);
        }
    }

    @Override // com.autonavi.base.amap.mapcore.interfaces.IAMapListener
    public final void onMapBlankClick(double d2, double d3) {
        m5495a(d2, d3);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final long createGLOverlay(int i) {
        GLMapEngine gLMapEngine = this.f7778f;
        if (gLMapEngine != null) {
            return gLMapEngine.createOverlay(this.f7692F, i);
        }
        return 0L;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final long getGlOverlayMgrPtr() {
        GLMapEngine gLMapEngine = this.f7778f;
        if (gLMapEngine != null) {
            return gLMapEngine.getGlOverlayMgrPtr(this.f7692F);
        }
        return 0L;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final CrossOverlay addCrossVector(CrossOverlayOptions crossOverlayOptions) {
        if (crossOverlayOptions == null || crossOverlayOptions.getRes() == null) {
            return null;
        }
        final CrossVectorOverlay crossVectorOverlay = new CrossVectorOverlay(this.f7692F, getContext(), this);
        crossVectorOverlay.setAttribute(crossOverlayOptions.getAttribute());
        queueEvent(new Runnable() { // from class: com.amap.api.col.3l.l.36
            @Override // java.lang.Runnable
            public final void run() {
                GLOverlayBundle overlayBundle;
                C4100l c4100l = C4100l.this;
                GLMapEngine gLMapEngine = c4100l.f7778f;
                if (gLMapEngine == null || (overlayBundle = gLMapEngine.getOverlayBundle(c4100l.f7692F)) == null) {
                    return;
                }
                overlayBundle.addOverlay(crossVectorOverlay);
            }
        });
        crossVectorOverlay.resumeMarker(crossOverlayOptions.getRes());
        return new CrossOverlay(crossOverlayOptions, crossVectorOverlay);
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void addOverlayTexture(int i, GLTextureProperty gLTextureProperty) {
        GLOverlayBundle overlayBundle;
        try {
            GLMapEngine gLMapEngine = this.f7778f;
            if (gLMapEngine != null && (overlayBundle = gLMapEngine.getOverlayBundle(i)) != null && gLTextureProperty != null && gLTextureProperty.mBitmap != null) {
                this.f7778f.addOverlayTexture(i, gLTextureProperty);
                overlayBundle.addOverlayTextureItem(gLTextureProperty.mId, gLTextureProperty.mAnchor, gLTextureProperty.mXRatio, gLTextureProperty.mYRatio, gLTextureProperty.mBitmap.getWidth(), gLTextureProperty.mBitmap.getHeight());
            }
        } catch (Throwable th) {
            C3908dx.m3952a(th);
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final int createOverlayTexture(int i, Bitmap bitmap) {
        try {
            GLMapEngine gLMapEngine = this.f7778f;
            if (gLMapEngine == null || bitmap == null) {
                return -1;
            }
            return gLMapEngine.createOverlayTexture(i, bitmap);
        } catch (Throwable th) {
            C3908dx.m3952a(th);
        }
        return -1;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void onAMapAppResourceRequest(AMapAppRequestParam aMapAppRequestParam) {
        C4106q c4106q = this.f7793u;
        if (c4106q == null) {
            return;
        }
        for (AMap.AMapAppResourceRequestListener aMapAppResourceRequestListener : c4106q.m5559a(AMap.AMapAppResourceRequestListener.class.hashCode())) {
            if (aMapAppResourceRequestListener != null) {
                aMapAppResourceRequestListener.onRequest(aMapAppRequestParam);
            }
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void setTerrainAuth(boolean z) {
        GLMapEngine gLMapEngine;
        if (this.f7693G.get() || (gLMapEngine = this.f7778f) == null) {
            return;
        }
        gLMapEngine.setTerrainAuth(z);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setCustomMapStylePath(String str) {
        if (TextUtils.isEmpty(str) || str.equals(this.f7766b.getCustomStylePath())) {
            return;
        }
        this.f7766b.setCustomStylePath(str);
        this.f7687A = true;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setCustomMapStyleID(String str) {
        if (TextUtils.isEmpty(str) || str.equals(this.f7766b.getCustomStyleID())) {
            return;
        }
        this.f7766b.setCustomStyleID(str);
        this.f7687A = true;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setCustomTextureResourcePath(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f7766b.setCustomTextureResourcePath(str);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setCustomMapStyle(CustomMapStyleOptions customMapStyleOptions) {
        if (customMapStyleOptions != null) {
            try {
                if (m5510a(true, false)) {
                    return;
                }
                if (customMapStyleOptions.isEnable() && (customMapStyleOptions.getStyleId() != null || customMapStyleOptions.getStyleTexturePath() != null || customMapStyleOptions.getStyleTextureData() != null || customMapStyleOptions.getStyleResDataPath() != null || customMapStyleOptions.getStyleResData() != null)) {
                    m5544o();
                }
                this.f7721aH.m5310c();
                this.f7721aH.m5303a(customMapStyleOptions);
                C5660b c5660b = this.f7738aY;
                if (c5660b != null) {
                    c5660b.m17807i();
                }
            } catch (Throwable th) {
                C3908dx.m3952a(th);
                return;
            }
        }
        resetRenderTime();
    }

    @Override // com.amap.api.col.p0933l.C4073k.a
    /* JADX INFO: renamed from: a */
    public final void mo5317a() {
        C5660b c5660b = this.f7738aY;
        if (c5660b != null) {
            c5660b.m17807i();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final MyLocationStyle getMyLocationStyle() throws RemoteException {
        C3871cl c3871cl = this.f7697K;
        if (c3871cl != null) {
            return c3871cl.m3651a();
        }
        return null;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void reloadMapCustomStyle() {
        C4073k c4073k = this.f7721aH;
        if (c4073k != null) {
            c4073k.m5309b();
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void setMapCustomEnable(boolean z, boolean z2) {
        C3877cs c3877cs;
        if (this.f7762aw && !this.f7693G.get()) {
            boolean z3 = z2 ? z2 : false;
            if (TextUtils.isEmpty(this.f7766b.getCustomStylePath()) && TextUtils.isEmpty(this.f7766b.getCustomStyleID())) {
                return;
            }
            if (z) {
                try {
                    if (this.f7766b.isProFunctionAuthEnable() && !TextUtils.isEmpty(this.f7766b.getCustomStyleID()) && (c3877cs = this.f7750ak) != null) {
                        c3877cs.m3693a(this.f7766b.getCustomStyleID());
                        this.f7750ak.m3696b();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                    C3908dx.m3952a(th);
                    return;
                }
            }
            if (z2 || this.f7687A || (this.f7766b.isCustomStyleEnable() ^ z)) {
                m5507a(z, (byte[]) null, z3);
            }
            this.f7687A = false;
            return;
        }
        a aVar = this.f7726aM;
        aVar.f7878b = true;
        aVar.f7879c = z;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setMapCustomEnable(boolean z) {
        if (z) {
            m5544o();
        }
        setMapCustomEnable(z, false);
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void setCustomMapStyle(boolean z, byte[] bArr) {
        m5507a(z, bArr, false);
    }

    /* JADX INFO: renamed from: a */
    public final void m5507a(boolean z, byte[] bArr, boolean z2) {
        C3886da c3886daM3729a;
        try {
            this.f7766b.setCustomStyleEnable(z);
            boolean z3 = false;
            if (this.f7766b.isHideLogoEnable()) {
                this.f7798z.setLogoEnable(!z);
            }
            if (z) {
                m5520c(this.f7692F, true);
                C3884cz c3884cz = new C3884cz();
                MyTrafficStyle myTrafficStyle = this.f7712Z;
                if (myTrafficStyle != null && myTrafficStyle.getTrafficRoadBackgroundColor() != -1) {
                    c3884cz.m3732a(this.f7712Z.getTrafficRoadBackgroundColor());
                }
                if (this.f7766b.isProFunctionAuthEnable() && !TextUtils.isEmpty(this.f7766b.getCustomTextureResourcePath())) {
                    z3 = true;
                }
                StyleItem[] styleItemArrM3823c = null;
                if (bArr != null) {
                    c3886daM3729a = c3884cz.m3730a(bArr, z3);
                    if (c3886daM3729a != null && (styleItemArrM3823c = c3886daM3729a.m3823c()) != null) {
                        this.f7766b.setUseProFunction(true);
                    }
                } else {
                    c3886daM3729a = null;
                }
                if (styleItemArrM3823c == null && (c3886daM3729a = c3884cz.m3729a(this.f7766b.getCustomStylePath(), z3)) != null) {
                    styleItemArrM3823c = c3886daM3729a.m3823c();
                }
                if (c3884cz.m3728a() != 0) {
                    this.f7766b.setCustomBackgroundColor(c3884cz.m3728a());
                }
                if (c3886daM3729a != null && c3886daM3729a.m3824d() != null) {
                    if (this.f7751al != null) {
                        this.f7751al.m3708a((String) c3886daM3729a.m3824d());
                        this.f7751al.m3707a(c3886daM3729a);
                        this.f7751al.m3709b();
                        return;
                    }
                    return;
                }
                m5508a(styleItemArrM3823c, z2);
                return;
            }
            m5520c(this.f7692F, false);
            m5497a(this.f7692F, this.f7766b.getMapStyleMode(), this.f7766b.getMapStyleTime());
        } catch (Throwable th) {
            C3908dx.m3952a(th);
        }
    }

    @Override // com.amap.api.col.p0933l.C3879cu.a
    /* JADX INFO: renamed from: a */
    public final void mo3710a(String str, C3886da c3886da) {
        setCustomTextureResourcePath(str);
        if (!this.f7766b.isCustomStyleEnable() || c3886da == null) {
            return;
        }
        m5508a(c3886da.m3823c(), false);
    }

    /* JADX INFO: renamed from: a */
    public final void m5508a(StyleItem[] styleItemArr, boolean z) {
        if (z || (styleItemArr != null && styleItemArr.length > 0)) {
            m5499a(this.f7692F, 0, 0, true, styleItemArr);
            C3905du.m3905a(this.f7777e, true);
        } else {
            C3905du.m3905a(this.f7777e, false);
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void removeEngineGLOverlay(final BaseMapOverlay baseMapOverlay) {
        if (this.f7778f != null) {
            queueEvent(new Runnable() { // from class: com.amap.api.col.3l.l.37
                @Override // java.lang.Runnable
                public final void run() {
                    C4100l c4100l = C4100l.this;
                    c4100l.f7778f.getOverlayBundle(c4100l.f7692F).removeOverlay(baseMapOverlay);
                }
            });
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final float[] getFinalMatrix() {
        MapConfig mapConfig = this.f7766b;
        if (mapConfig != null) {
            return mapConfig.getMvpMatrix();
        }
        return this.f7785m;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final String createId(String str) {
        IGlOverlayLayer iGlOverlayLayer = this.f7690D;
        if (iGlOverlayLayer != null) {
            return iGlOverlayLayer.createId(str);
        }
        return null;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void showLogoEnabled(boolean z) {
        if (this.f7693G.get()) {
            return;
        }
        this.f7689C.mo4111f(Boolean.valueOf(z));
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final float[] getViewMatrix() {
        MapConfig mapConfig = this.f7766b;
        if (mapConfig != null) {
            return mapConfig.getViewMatrix();
        }
        return this.f7786n;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final float[] getProjectionMatrix() {
        MapConfig mapConfig = this.f7766b;
        if (mapConfig != null) {
            return mapConfig.getProjectionMatrix();
        }
        return this.f7787o;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void changeSurface(GL10 gl10, int i, int i2) {
        try {
            changeSurface(1, gl10, i, i2);
        } catch (Throwable th) {
            th.printStackTrace();
            C3908dx.m3952a(th);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void createSurface(GL10 gl10, EGLConfig eGLConfig) {
        try {
            this.f7752am = Thread.currentThread().getId();
        } catch (Throwable th) {
            th.printStackTrace();
            C3908dx.m3952a(th);
        }
        try {
            createSurface(1, gl10, eGLConfig);
        } catch (Throwable th2) {
            th2.printStackTrace();
            C3908dx.m3952a(th2);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void renderSurface(GL10 gl10) {
        drawFrame(gl10);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final boolean canStopMapRender() {
        GLMapEngine gLMapEngine = this.f7778f;
        if (gLMapEngine == null) {
            return true;
        }
        gLMapEngine.canStopMapRender(this.f7692F);
        return true;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void getLatLngRect(DPoint[] dPointArr) {
        try {
            Rectangle geoRectangle = this.f7766b.getGeoRectangle();
            if (geoRectangle != null) {
                IPoint[] clipRect = geoRectangle.getClipRect();
                for (int i = 0; i < 4; i++) {
                    IPoint iPoint = clipRect[i];
                    GLMapState.geo2LonLat(((Point) iPoint).x, ((Point) iPoint).y, dPointArr[i]);
                }
            }
        } catch (Throwable th) {
            C3908dx.m3952a(th);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void checkMapState(IGLMapState iGLMapState) {
        if (this.f7766b == null || this.f7693G.get()) {
            return;
        }
        LatLngBounds limitLatLngBounds = this.f7766b.getLimitLatLngBounds();
        try {
            if (limitLatLngBounds != null) {
                IPoint[] limitIPoints = this.f7766b.getLimitIPoints();
                if (limitIPoints == null) {
                    IPoint iPointObtain = IPoint.obtain();
                    LatLng latLng = limitLatLngBounds.northeast;
                    GLMapState.lonlat2Geo(latLng.longitude, latLng.latitude, iPointObtain);
                    IPoint iPointObtain2 = IPoint.obtain();
                    LatLng latLng2 = limitLatLngBounds.southwest;
                    GLMapState.lonlat2Geo(latLng2.longitude, latLng2.latitude, iPointObtain2);
                    limitIPoints = new IPoint[]{iPointObtain, iPointObtain2};
                    this.f7766b.setLimitIPoints(limitIPoints);
                }
                MapConfig mapConfig = this.f7766b;
                IPoint iPoint = limitIPoints[0];
                int i = ((Point) iPoint).x;
                int i2 = ((Point) iPoint).y;
                IPoint iPoint2 = limitIPoints[1];
                float fM3932a = C3908dx.m3932a(mapConfig, i, i2, ((Point) iPoint2).x, ((Point) iPoint2).y, getMapWidth(), getMapHeight());
                float mapZoomer = iGLMapState.getMapZoomer();
                if (this.f7766b.isSetLimitZoomLevel()) {
                    float maxZoomLevel = this.f7766b.getMaxZoomLevel();
                    float minZoomLevel = this.f7766b.getMinZoomLevel();
                    float fMax = Math.max(fM3932a, Math.min(mapZoomer, maxZoomLevel));
                    if (fM3932a <= maxZoomLevel) {
                        maxZoomLevel = fMax;
                    }
                    fM3932a = maxZoomLevel < minZoomLevel ? minZoomLevel : maxZoomLevel;
                } else if (fM3932a <= 0.0f || mapZoomer >= fM3932a) {
                    fM3932a = mapZoomer;
                }
                iGLMapState.setMapZoomer(fM3932a);
                IPoint iPointObtain3 = IPoint.obtain();
                iGLMapState.getMapGeoCenter(iPointObtain3);
                int i3 = ((Point) iPointObtain3).x;
                int i4 = ((Point) iPointObtain3).y;
                IPoint iPoint3 = limitIPoints[0];
                int i5 = ((Point) iPoint3).x;
                int i6 = ((Point) iPoint3).y;
                IPoint iPoint4 = limitIPoints[1];
                int[] iArrM3969a = C3908dx.m3969a(i5, i6, ((Point) iPoint4).x, ((Point) iPoint4).y, this.f7766b, iGLMapState, i3, i4);
                iGLMapState.setMapGeoCenter(iArrM3969a[0], iArrM3969a[1]);
                iPointObtain3.recycle();
                return;
            }
            if (this.f7766b.isSetLimitZoomLevel()) {
                iGLMapState.setMapZoomer(Math.max(this.f7766b.getMinZoomLevel(), Math.min(iGLMapState.getMapZoomer(), this.f7766b.getMaxZoomLevel())));
            }
        } catch (Throwable th) {
            C3908dx.m3952a(th);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setRenderMode(int i) {
        try {
            IGLSurfaceView iGLSurfaceView = this.f7688B;
            if (iGLSurfaceView != null) {
                iGLSurfaceView.setRenderMode(i);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void changeSize(int i, int i2) {
        MapConfig mapConfig = this.f7766b;
        if (mapConfig != null) {
            this.f7779g = i;
            this.f7780h = i2;
            mapConfig.setMapWidth(i);
            this.f7766b.setMapHeight(i2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final Size m5494a(Size size) {
        Size size2 = new Size(getMapWidth(), getMapHeight());
        m5498a(getNativeEngineID(), 0, 0, size.getWidth(), size.getHeight(), size.getWidth(), size.getHeight());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(size.getWidth(), size.getHeight());
        getGLMapView().setLayoutParams(layoutParams);
        this.f7689C.mo4110f().setLayoutParams(layoutParams);
        changeSize(size.getWidth(), size.getHeight());
        m5517b(false);
        return size2;
    }

    /* JADX INFO: renamed from: b */
    public final void m5514b(Size size) {
        m5498a(getNativeEngineID(), 0, 0, size.getWidth(), size.getHeight(), size.getWidth(), size.getHeight());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        getGLMapView().setLayoutParams(layoutParams);
        this.f7689C.mo4110f().setLayoutParams(layoutParams);
        changeSize(size.getWidth(), size.getHeight());
        m5517b(true);
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void setHideLogoEnble(boolean z) {
        MapConfig mapConfig = this.f7766b;
        if (mapConfig != null) {
            mapConfig.setHideLogoEnble(z);
            if (this.f7766b.isCustomStyleEnable()) {
                this.f7798z.setLogoEnable(!z);
            }
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void changeLogoIconStyle(String str, boolean z, int i) {
        InterfaceC3920ei interfaceC3920ei = this.f7689C;
        if (interfaceC3920ei != null) {
            interfaceC3920ei.mo4097a(str, Boolean.valueOf(z), Integer.valueOf(i));
        }
        C3812ag c3812ag = this.f7798z;
        if (c3812ag != null) {
            c3812ag.requestRefreshLogo();
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final void refreshLogo() {
        InterfaceC3920ei interfaceC3920ei = this.f7689C;
        if (interfaceC3920ei != null) {
            interfaceC3920ei.mo4102c();
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public final float getUnitLengthByZoom(int i) {
        GLMapState gLMapState = new GLMapState(this.f7692F, this.f7778f.getNativeInstance());
        gLMapState.setMapZoomer(i);
        gLMapState.recalculate();
        float gLUnitWithWin = gLMapState.getGLUnitWithWin(1);
        gLMapState.recycle();
        return gLUnitWithWin;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void setTouchPoiEnable(boolean z) {
        MapConfig mapConfig = this.f7766b;
        if (mapConfig != null) {
            mapConfig.setTouchPoiEnable(z);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final boolean isTouchPoiEnable() {
        MapConfig mapConfig = this.f7766b;
        if (mapConfig != null) {
            return mapConfig.isTouchPoiEnable();
        }
        return true;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final int getSY() {
        MapConfig mapConfig = this.f7766b;
        if (mapConfig != null) {
            return (int) mapConfig.getSY();
        }
        return -1;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final int getSX() {
        MapConfig mapConfig = this.f7766b;
        if (mapConfig != null) {
            return (int) mapConfig.getSX();
        }
        return -1;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final long getNativeMapController() {
        GLMapEngine gLMapEngine = this.f7778f;
        if (gLMapEngine != null) {
            return gLMapEngine.getNativeMapController(this.f7692F);
        }
        return 0L;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final int getNativeEngineID() {
        return this.f7692F;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void addOnCameraChangeListener(AMap.OnCameraChangeListener onCameraChangeListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5563a(Integer.valueOf(AMap.OnCameraChangeListener.class.hashCode()), onCameraChangeListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void addOnMapClickListener(AMap.OnMapClickListener onMapClickListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5563a(Integer.valueOf(AMap.OnMapClickListener.class.hashCode()), onMapClickListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void addOnMarkerDragListener(AMap.OnMarkerDragListener onMarkerDragListener) {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5563a(Integer.valueOf(AMap.OnMarkerDragListener.class.hashCode()), onMarkerDragListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void addOnMapLoadedListener(AMap.OnMapLoadedListener onMapLoadedListener) {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5563a(Integer.valueOf(AMap.OnMapLoadedListener.class.hashCode()), onMapLoadedListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void addOnMapTouchListener(AMap.OnMapTouchListener onMapTouchListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5563a(Integer.valueOf(AMap.OnMapTouchListener.class.hashCode()), onMapTouchListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void addOnMarkerClickListener(AMap.OnMarkerClickListener onMarkerClickListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5563a(Integer.valueOf(AMap.OnMarkerClickListener.class.hashCode()), onMarkerClickListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void addOnPolylineClickListener(AMap.OnPolylineClickListener onPolylineClickListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5563a(Integer.valueOf(AMap.OnPolylineClickListener.class.hashCode()), onPolylineClickListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void addOnPOIClickListener(AMap.OnPOIClickListener onPOIClickListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5563a(Integer.valueOf(AMap.OnPOIClickListener.class.hashCode()), onPOIClickListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void addOnMapLongClickListener(AMap.OnMapLongClickListener onMapLongClickListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5563a(Integer.valueOf(AMap.OnMapLongClickListener.class.hashCode()), onMapLongClickListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void addOnInfoWindowClickListener(AMap.OnInfoWindowClickListener onInfoWindowClickListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5563a(Integer.valueOf(AMap.OnInfoWindowClickListener.class.hashCode()), onInfoWindowClickListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void addOnIndoorBuildingActiveListener(AMap.OnIndoorBuildingActiveListener onIndoorBuildingActiveListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5563a(Integer.valueOf(AMap.OnIndoorBuildingActiveListener.class.hashCode()), onIndoorBuildingActiveListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void addOnMyLocationChangeListener(AMap.OnMyLocationChangeListener onMyLocationChangeListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5563a(Integer.valueOf(AMap.OnMyLocationChangeListener.class.hashCode()), onMyLocationChangeListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void removeOnCameraChangeListener(AMap.OnCameraChangeListener onCameraChangeListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5564b(Integer.valueOf(AMap.OnCameraChangeListener.class.hashCode()), onCameraChangeListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void removeOnMapClickListener(AMap.OnMapClickListener onMapClickListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5564b(Integer.valueOf(AMap.OnMapClickListener.class.hashCode()), onMapClickListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void removeOnMarkerDragListener(AMap.OnMarkerDragListener onMarkerDragListener) {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5564b(Integer.valueOf(AMap.OnMarkerDragListener.class.hashCode()), onMarkerDragListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void removeOnMapLoadedListener(AMap.OnMapLoadedListener onMapLoadedListener) {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5564b(Integer.valueOf(AMap.OnMapLoadedListener.class.hashCode()), onMapLoadedListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void removeOnMapTouchListener(AMap.OnMapTouchListener onMapTouchListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5564b(Integer.valueOf(AMap.OnMapTouchListener.class.hashCode()), onMapTouchListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void removeOnMarkerClickListener(AMap.OnMarkerClickListener onMarkerClickListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5564b(Integer.valueOf(AMap.OnMarkerClickListener.class.hashCode()), onMarkerClickListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void removeOnPolylineClickListener(AMap.OnPolylineClickListener onPolylineClickListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5564b(Integer.valueOf(AMap.OnPolylineClickListener.class.hashCode()), onPolylineClickListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void removeOnPOIClickListener(AMap.OnPOIClickListener onPOIClickListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5564b(Integer.valueOf(AMap.OnPOIClickListener.class.hashCode()), onPOIClickListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void removeOnMapLongClickListener(AMap.OnMapLongClickListener onMapLongClickListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5564b(Integer.valueOf(AMap.OnMapLongClickListener.class.hashCode()), onMapLongClickListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void removeOnInfoWindowClickListener(AMap.OnInfoWindowClickListener onInfoWindowClickListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5564b(Integer.valueOf(AMap.OnInfoWindowClickListener.class.hashCode()), onInfoWindowClickListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void removeOnIndoorBuildingActiveListener(AMap.OnIndoorBuildingActiveListener onIndoorBuildingActiveListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5564b(Integer.valueOf(AMap.OnIndoorBuildingActiveListener.class.hashCode()), onIndoorBuildingActiveListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void removeOnMyLocationChangeListener(AMap.OnMyLocationChangeListener onMyLocationChangeListener) throws RemoteException {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5564b(Integer.valueOf(AMap.OnMyLocationChangeListener.class.hashCode()), onMyLocationChangeListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void addAMapAppResourceListener(AMap.AMapAppResourceRequestListener aMapAppResourceRequestListener) {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5563a(Integer.valueOf(AMap.AMapAppResourceRequestListener.class.hashCode()), aMapAppResourceRequestListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void removeAMapAppResourceListener(AMap.AMapAppResourceRequestListener aMapAppResourceRequestListener) {
        C4106q c4106q = this.f7793u;
        if (c4106q != null) {
            c4106q.m5564b(Integer.valueOf(AMap.AMapAppResourceRequestListener.class.hashCode()), aMapAppResourceRequestListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final int hideBuildings(final List<LatLng> list) {
        if (this.f7778f == null) {
            return -1;
        }
        FutureTask futureTask = new FutureTask(new Callable<Integer>() { // from class: com.amap.api.col.3l.l.38
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Integer call() throws Exception {
                return Integer.valueOf(C4100l.this.f7778f.hideBuildings(list));
            }
        });
        queueEvent(futureTask);
        try {
            return ((Integer) futureTask.get()).intValue();
        } catch (InterruptedException e) {
            e.printStackTrace();
            return -1;
        } catch (ExecutionException e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void showHideBuildings(final int i) {
        if (this.f7778f == null) {
            return;
        }
        queueEvent(new Runnable() { // from class: com.amap.api.col.3l.l.39
            @Override // java.lang.Runnable
            public final void run() {
                C4100l.this.f7778f.showHideBuildings(i);
            }
        });
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public final void loadWorldVectorMap(boolean z) {
        MapConfig mapConfig = this.f7766b;
        if (mapConfig != null) {
            mapConfig.setAbroadEnable(z);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5510a(boolean z, boolean z2) {
        if (z) {
            if (this.f7769bc) {
                C3889dd.m3828a("setCustomMapStyle 和 setWorldVectorMapStyle 不能同时使用，setCustomMapStyle将不会生效");
                return true;
            }
            this.f7768bb = true;
        }
        if (!z2) {
            return false;
        }
        if (this.f7768bb) {
            C3889dd.m3828a("setCustomMapStyle 和 setWorldVectorMapStyle 不能同时使用，setWorldVectorMapStyle将不会生效");
            return true;
        }
        this.f7769bc = true;
        return false;
    }

    /* JADX INFO: renamed from: r */
    public final void m5547r() {
        C3875cq c3875cq = this.f7719aF;
        if (c3875cq != null) {
            c3875cq.m3683a();
            this.f7719aF = null;
        }
    }
}
