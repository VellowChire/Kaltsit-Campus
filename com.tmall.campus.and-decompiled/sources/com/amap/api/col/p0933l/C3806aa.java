package com.amap.api.col.p0933l;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.amap.api.maps.AMapUtils;
import com.amap.api.maps.interfaces.IGlOverlayLayer;
import com.amap.api.maps.model.BaseHoleOptions;
import com.amap.api.maps.model.BaseOptions;
import com.amap.api.maps.model.BaseOverlay;
import com.amap.api.maps.model.BasePointOverlay;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.CircleOptions;
import com.amap.api.maps.model.GLTFOverlay;
import com.amap.api.maps.model.ImageOptions;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MultiPointItem;
import com.amap.api.maps.model.MultiPointOverlay;
import com.amap.api.maps.model.PolygonOptions;
import com.amap.api.maps.model.Polyline;
import com.amap.api.maps.model.PolylineOptions;
import com.amap.api.maps.model.amap3dmodeltile.AMap3DModelTileProvider;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.mapcore.AMapNativeGlOverlayLayer;
import com.autonavi.base.amap.mapcore.FPoint;
import com.autonavi.base.p230ae.gmap.AMapAppRequestParam;
import com.autonavi.base.p230ae.gmap.AMapAppResourceItem;
import com.autonavi.base.p230ae.gmap.bean.MultiPointItemHitTest;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.amap.api.col.3l.aa */
/* JADX INFO: compiled from: GlOverlayLayer.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3806aa implements IGlOverlayLayer, AMapNativeGlOverlayLayer.NativeFunCallListener {

    /* JADX INFO: renamed from: a */
    public IAMapDelegate f5779a;

    /* JADX INFO: renamed from: d */
    public Context f5782d;

    /* JADX INFO: renamed from: i */
    public C3872cm f5787i;

    /* JADX INFO: renamed from: e */
    public int f5783e = 0;

    /* JADX INFO: renamed from: f */
    public final Object f5784f = new Object();

    /* JADX INFO: renamed from: h */
    public final Map<String, BaseOverlay> f5786h = new ConcurrentHashMap();

    /* JADX INFO: renamed from: j */
    public BitmapDescriptor f5788j = null;

    /* JADX INFO: renamed from: k */
    public BitmapDescriptor f5789k = null;

    /* JADX INFO: renamed from: l */
    public BitmapDescriptor f5790l = null;

    /* JADX INFO: renamed from: m */
    public BitmapDescriptor f5791m = null;

    /* JADX INFO: renamed from: n */
    public BitmapDescriptor f5792n = null;

    /* JADX INFO: renamed from: o */
    public BitmapDescriptor f5793o = null;

    /* JADX INFO: renamed from: p */
    public BitmapDescriptor f5794p = null;

    /* JADX INFO: renamed from: q */
    public BitmapDescriptor f5795q = null;

    /* JADX INFO: renamed from: b */
    public boolean f5780b = false;

    /* JADX INFO: renamed from: c */
    public List<String> f5781c = new ArrayList();

    /* JADX INFO: renamed from: g */
    public AMapNativeGlOverlayLayer f5785g = new AMapNativeGlOverlayLayer();

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final void changeOverlayIndex() {
    }

    @Override // com.autonavi.base.amap.mapcore.AMapNativeGlOverlayLayer.NativeFunCallListener
    public final BitmapDescriptor getInfoWindowClick(String str) {
        return null;
    }

    @Override // com.autonavi.base.amap.mapcore.AMapNativeGlOverlayLayer.NativeFunCallListener
    public final BitmapDescriptor getOverturnInfoWindow(String str) {
        return null;
    }

    @Override // com.autonavi.base.amap.mapcore.AMapNativeGlOverlayLayer.NativeFunCallListener
    public final BitmapDescriptor getOverturnInfoWindowClick(String str) {
        return null;
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final boolean removeOverlay(String str, boolean z) {
        return false;
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final String createId(String str) {
        String str2;
        synchronized (this.f5784f) {
            this.f5783e++;
            str2 = str + this.f5783e;
        }
        return str2;
    }

    public C3806aa(IAMapDelegate iAMapDelegate, Context context) {
        this.f5779a = iAMapDelegate;
        this.f5782d = context;
        this.f5787i = new C3872cm(iAMapDelegate);
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final synchronized void clear(String... strArr) {
        int i;
        try {
            AMapNativeGlOverlayLayer aMapNativeGlOverlayLayer = this.f5785g;
            if (aMapNativeGlOverlayLayer != null && strArr != null) {
                aMapNativeGlOverlayLayer.clear(strArr);
            }
            synchronized (this.f5786h) {
                try {
                    if (strArr != null) {
                        Iterator<Map.Entry<String, BaseOverlay>> it = this.f5786h.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry<String, BaseOverlay> next = it.next();
                            int length = strArr.length;
                            while (true) {
                                if (i < length) {
                                    String str = strArr[i];
                                    i = (str == null || !str.equals(next.getKey())) ? i + 1 : 0;
                                } else {
                                    it.remove();
                                    break;
                                }
                            }
                        }
                    } else {
                        this.f5786h.clear();
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "GlOverlayLayer", AtomString.ATOM_EXT_clear);
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final void clearOverlayByType(String str) {
        synchronized (this.f5786h) {
            try {
                ArrayList arrayList = new ArrayList();
                Iterator<Map.Entry<String, BaseOverlay>> it = this.f5786h.entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (key.contains(str)) {
                        it.remove();
                        arrayList.add(key);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    removeOverlay((String) it2.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final synchronized void destroy() {
        try {
            if (this.f5785g == null) {
                return;
            }
            synchronized (this.f5786h) {
                this.f5786h.clear();
            }
            this.f5785g.clear("");
            this.f5785g.destroy();
            this.f5785g = null;
        } catch (Throwable th) {
            C3987gv.m4789b(th, "GlOverlayLayer", "destroy");
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final synchronized boolean draw(int i, int i2, boolean z) {
        boolean z2 = false;
        try {
            C3872cm c3872cm = this.f5787i;
            if (c3872cm != null) {
                c3872cm.m3675a();
            }
            if (this.f5779a.getMapConfig() == null) {
                return false;
            }
            AMapNativeGlOverlayLayer aMapNativeGlOverlayLayer = this.f5785g;
            if (aMapNativeGlOverlayLayer != null) {
                aMapNativeGlOverlayLayer.render(i, i2, z);
            }
            z2 = true;
        } finally {
        }
        return z2;
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final synchronized BaseOverlay getHitBaseOverlay(LatLng latLng, int i) {
        BaseOverlay baseOverlay;
        AMapNativeGlOverlayLayer aMapNativeGlOverlayLayer = this.f5785g;
        if (aMapNativeGlOverlayLayer == null) {
            return null;
        }
        String strContain = aMapNativeGlOverlayLayer.contain(latLng, i);
        if (TextUtils.isEmpty(strContain)) {
            return null;
        }
        synchronized (this.f5786h) {
            baseOverlay = this.f5786h.get(strContain);
        }
        return baseOverlay;
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final BaseOverlay getHitBaseOverlay(MotionEvent motionEvent, int i) {
        if (this.f5779a == null) {
            return null;
        }
        DPoint dPointObtain = DPoint.obtain();
        this.f5779a.getPixel2LatLng((int) motionEvent.getX(), (int) motionEvent.getY(), dPointObtain);
        LatLng latLng = new LatLng(dPointObtain.f20473y, dPointObtain.f20472x);
        dPointObtain.recycle();
        return getHitBaseOverlay(latLng, i);
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final synchronized Polyline getHitOverlay(LatLng latLng, int i) {
        AMapNativeGlOverlayLayer aMapNativeGlOverlayLayer = this.f5785g;
        if (aMapNativeGlOverlayLayer != null) {
            String strContain = aMapNativeGlOverlayLayer.contain(latLng, i);
            if (TextUtils.isEmpty(strContain)) {
                return null;
            }
            synchronized (this.f5786h) {
                try {
                    BaseOverlay baseOverlay = this.f5786h.get(strContain);
                    polyline = baseOverlay instanceof Polyline ? (Polyline) baseOverlay : null;
                } finally {
                }
            }
        }
        return polyline;
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final IAMapDelegate getMap() {
        return this.f5779a;
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final void setRunLowFrame(boolean z) {
        IAMapDelegate iAMapDelegate = this.f5779a;
        if (iAMapDelegate != null) {
            iAMapDelegate.setRunLowFrame(z);
        }
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final void onCreateAMapInstance() {
        if (this.f5785g == null) {
            this.f5785g = new AMapNativeGlOverlayLayer();
        }
        this.f5785g.setEngineId(this.f5779a.getNativeEngineID());
        this.f5785g.createNative(this.f5779a.getGLMapEngine().getNativeInstance());
        this.f5785g.setNativeFunCallListener(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m3220a(String str, BaseOptions baseOptions) {
        try {
            this.f5785g.createOverlay(str, baseOptions);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "GlOverlayLayer", "addOverlay");
            th.printStackTrace();
            Log.d("amapApi", "GlOverlayLayer addOverlay error:" + th.getMessage());
        }
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final void updateOption(String str, BaseOptions baseOptions) {
        try {
            if (this.f5785g == null) {
                return;
            }
            setRunLowFrame(false);
            this.f5785g.updateOptions(str, baseOptions);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "GlOverlayLayer", "updateOption");
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final boolean removeOverlay(String str) {
        boolean z;
        AMapNativeGlOverlayLayer aMapNativeGlOverlayLayer = this.f5785g;
        if (aMapNativeGlOverlayLayer != null) {
            aMapNativeGlOverlayLayer.removeOverlay(str);
            z = true;
        } else {
            z = false;
        }
        synchronized (this.f5786h) {
            this.f5786h.remove(str);
        }
        return z;
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final int getCurrentParticleNum(String str) {
        AMapNativeGlOverlayLayer aMapNativeGlOverlayLayer = this.f5785g;
        if (aMapNativeGlOverlayLayer != null) {
            return aMapNativeGlOverlayLayer.getCurrentParticleNum(str);
        }
        return 0;
    }

    @Override // com.autonavi.base.amap.mapcore.AMapNativeGlOverlayLayer.NativeFunCallListener
    public final void onSetRunLowFrame(boolean z) {
        setRunLowFrame(z);
    }

    @Override // com.autonavi.base.amap.mapcore.AMapNativeGlOverlayLayer.NativeFunCallListener
    public final void onRedrawInfowindow() {
        IAMapDelegate iAMapDelegate = this.f5779a;
        if (iAMapDelegate != null) {
            iAMapDelegate.redrawInfoWindow();
        }
    }

    /* JADX INFO: renamed from: a */
    public final BitmapDescriptor m3219a(View view) {
        if (view == null) {
            return null;
        }
        if ((view instanceof RelativeLayout) && this.f5782d != null) {
            LinearLayout linearLayout = new LinearLayout(this.f5782d);
            linearLayout.setOrientation(1);
            linearLayout.addView(view);
            view = linearLayout;
        }
        view.setDrawingCacheEnabled(true);
        view.setDrawingCacheQuality(0);
        return BitmapDescriptorFactory.fromBitmap(C3908dx.m3936a(view));
    }

    @Override // com.autonavi.base.amap.mapcore.AMapNativeGlOverlayLayer.NativeFunCallListener
    public final BitmapDescriptor getInfoWindow(String str) {
        C3827av infoWindowDelegate;
        IAMapDelegate iAMapDelegate = this.f5779a;
        if (iAMapDelegate == null || (infoWindowDelegate = iAMapDelegate.getInfoWindowDelegate()) == null) {
            return null;
        }
        BaseOverlay baseOverlay = this.f5786h.get(str);
        if (baseOverlay instanceof BasePointOverlay) {
            return m3219a(infoWindowDelegate.m3342a((BasePointOverlay) baseOverlay));
        }
        return null;
    }

    @Override // com.autonavi.base.amap.mapcore.AMapNativeGlOverlayLayer.NativeFunCallListener
    public final BitmapDescriptor getInfoContents(String str) {
        C3827av infoWindowDelegate;
        IAMapDelegate iAMapDelegate = this.f5779a;
        if (iAMapDelegate == null || (infoWindowDelegate = iAMapDelegate.getInfoWindowDelegate()) == null) {
            return null;
        }
        BaseOverlay baseOverlay = this.f5786h.get(str);
        if (baseOverlay instanceof BasePointOverlay) {
            return m3219a(infoWindowDelegate.m3351b((BasePointOverlay) baseOverlay));
        }
        return null;
    }

    @Override // com.autonavi.base.amap.mapcore.AMapNativeGlOverlayLayer.NativeFunCallListener
    public final long getInfoWindowUpdateOffsetTime(String str) {
        C3827av infoWindowDelegate;
        IAMapDelegate iAMapDelegate = this.f5779a;
        if (iAMapDelegate == null || (infoWindowDelegate = iAMapDelegate.getInfoWindowDelegate()) == null) {
            return 0L;
        }
        BaseOverlay baseOverlay = this.f5786h.get(str);
        if (baseOverlay instanceof BasePointOverlay) {
            return infoWindowDelegate.m3354c((BasePointOverlay) baseOverlay);
        }
        return 0L;
    }

    @Override // com.autonavi.base.amap.mapcore.AMapNativeGlOverlayLayer.NativeFunCallListener
    public final BitmapDescriptor getBuildInImageData(int i) {
        try {
            switch (i) {
                case 0:
                    BitmapDescriptor bitmapDescriptor = this.f5788j;
                    if (bitmapDescriptor == null || bitmapDescriptor.getBitmap().isRecycled()) {
                        this.f5788j = BitmapDescriptorFactory.fromBitmap(C3908dx.m3934a(this.f5782d, "amap_sdk_lineTexture.png"));
                    }
                    return this.f5788j;
                case 1:
                    BitmapDescriptor bitmapDescriptor2 = this.f5791m;
                    if (bitmapDescriptor2 == null || bitmapDescriptor2.getBitmap().isRecycled()) {
                        this.f5791m = BitmapDescriptorFactory.fromBitmap(C3908dx.m3934a(this.f5782d, "amap_sdk_lineTexture.png"));
                    }
                    return this.f5791m;
                case 2:
                    BitmapDescriptor bitmapDescriptor3 = this.f5790l;
                    if (bitmapDescriptor3 == null || bitmapDescriptor3.getBitmap().isRecycled()) {
                        this.f5790l = BitmapDescriptorFactory.fromBitmap(C3908dx.m3934a(this.f5782d, "amap_sdk_lineDashTexture_circle.png"));
                    }
                    return this.f5790l;
                case 3:
                    BitmapDescriptor bitmapDescriptor4 = this.f5789k;
                    if (bitmapDescriptor4 == null || bitmapDescriptor4.getBitmap().isRecycled()) {
                        this.f5789k = BitmapDescriptorFactory.fromBitmap(C3908dx.m3934a(this.f5782d, "amap_sdk_lineDashTexture_square.png"));
                    }
                    return this.f5789k;
                case 4:
                    BitmapDescriptor bitmapDescriptor5 = this.f5792n;
                    if (bitmapDescriptor5 == null || bitmapDescriptor5.getBitmap().isRecycled()) {
                        this.f5792n = BitmapDescriptorFactory.defaultMarker();
                    }
                    return this.f5792n;
                case 5:
                    BitmapDescriptor bitmapDescriptor6 = this.f5793o;
                    if (bitmapDescriptor6 == null || bitmapDescriptor6.getBitmap().isRecycled()) {
                        this.f5793o = BitmapDescriptorFactory.fromAsset("arrow/arrow_line_inner.png");
                    }
                    return this.f5793o;
                case 6:
                    BitmapDescriptor bitmapDescriptor7 = this.f5794p;
                    if (bitmapDescriptor7 == null || bitmapDescriptor7.getBitmap().isRecycled()) {
                        this.f5794p = BitmapDescriptorFactory.fromAsset("arrow/arrow_line_outer.png");
                    }
                    return this.f5794p;
                case 7:
                    BitmapDescriptor bitmapDescriptor8 = this.f5795q;
                    if (bitmapDescriptor8 == null || bitmapDescriptor8.getBitmap().isRecycled()) {
                        this.f5795q = BitmapDescriptorFactory.fromAsset("arrow/arrow_line_shadow.png");
                    }
                    return this.f5795q;
                default:
                    return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.autonavi.base.amap.mapcore.AMapNativeGlOverlayLayer.NativeFunCallListener
    public final BitmapDescriptor getCustomImageData(ImageOptions imageOptions) {
        if (imageOptions == null) {
            return null;
        }
        if (imageOptions.type == ImageOptions.ShapeType.CIRCLE.value()) {
            if (imageOptions.radius == 0.0d) {
                return null;
            }
            float fM3889a = C3902dr.m3889a(this.f5782d, (int) r3);
            int i = ((int) fM3889a) * 2;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Path path = new Path();
            path.addCircle(fM3889a, fM3889a, fM3889a, Path.Direction.CW);
            canvas.clipPath(path);
            canvas.drawColor(imageOptions.color);
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
            return BitmapDescriptorFactory.fromBitmap(bitmapCreateBitmap);
        }
        if (imageOptions.type == ImageOptions.ShapeType.TEXT.value()) {
            String str = imageOptions.content;
            int i2 = imageOptions.fontSize;
            if (str.isEmpty()) {
                return null;
            }
            float fM3889a2 = C3902dr.m3889a(this.f5782d, i2);
            Paint paint2 = new Paint();
            paint2.setTextSize(fM3889a2);
            paint2.setFakeBoldText(true);
            paint2.setColor(imageOptions.color);
            float fMeasureText = paint2.measureText(str);
            Rect rect = new Rect();
            paint2.getTextBounds(str, 0, str.length(), rect);
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap((int) fMeasureText, rect.height(), Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            canvas2.save();
            canvas2.drawColor(0);
            canvas2.drawText(str, 0.0f, -rect.top, paint2);
            canvas2.restore();
            return BitmapDescriptorFactory.fromBitmap(bitmapCreateBitmap2);
        }
        if (imageOptions.type != ImageOptions.ShapeType.DEFAULT.value()) {
            return null;
        }
        if (imageOptions.radius == 0.0d) {
            return null;
        }
        float fM3889a3 = C3902dr.m3889a(this.f5782d, (int) r3);
        int i3 = (int) fM3889a3;
        Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(i3, i3, Bitmap.Config.ARGB_8888);
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        Canvas canvas3 = new Canvas(bitmapCreateBitmap3);
        Path path2 = new Path();
        path2.addRect(0.0f, 0.0f, fM3889a3, fM3889a3, Path.Direction.CW);
        canvas3.clipPath(path2);
        double[] dArr = imageOptions.rgba;
        canvas3.drawColor(Color.argb((float) dArr[3], (float) dArr[0], (float) dArr[1], (float) dArr[2]));
        canvas3.drawBitmap(bitmapCreateBitmap3, 0.0f, 0.0f, paint3);
        return BitmapDescriptorFactory.fromBitmap(bitmapCreateBitmap3);
    }

    @Override // com.autonavi.base.amap.mapcore.AMapNativeGlOverlayLayer.NativeFunCallListener
    public final void getAMapResource(final AMapAppRequestParam aMapAppRequestParam) {
        C3906dv.m3917a().m3920a(new AbstractRunnableC4048jb() { // from class: com.amap.api.col.3l.aa.1
            @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
            public final void runTask() {
                try {
                    byte[] bArrMakeHttpRequestWithInterrupted = new AMap3DModelTileProvider.AMap3DModelRequest(aMapAppRequestParam.getUrl()).makeHttpRequestWithInterrupted();
                    AMapAppResourceItem aMapAppResourceItem = new AMapAppResourceItem();
                    aMapAppResourceItem.setData(bArrMakeHttpRequestWithInterrupted);
                    aMapAppResourceItem.setSize(bArrMakeHttpRequestWithInterrupted.length);
                    aMapAppResourceItem.setResourceType(aMapAppRequestParam.getResourceType());
                    aMapAppRequestParam.getCallback().callSuccess(aMapAppResourceItem);
                } catch (Exception e) {
                    e.printStackTrace();
                    aMapAppRequestParam.getCallback().callFailed(e.getMessage());
                }
            }
        });
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final BaseOverlay addOverlayObject(String str, BaseOverlay baseOverlay, BaseOptions baseOptions) {
        m3221a(str, baseOverlay, baseOptions);
        return baseOverlay;
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final LatLng getNearestLatLng(PolylineOptions polylineOptions, LatLng latLng) {
        List<LatLng> points;
        if (latLng != null && polylineOptions != null && (points = polylineOptions.getPoints()) != null && points.size() != 0) {
            float fCalculateLineDistance = 0.0f;
            int i = 0;
            for (int i2 = 0; i2 < points.size(); i2++) {
                try {
                    if (i2 == 0) {
                        fCalculateLineDistance = AMapUtils.calculateLineDistance(latLng, points.get(i2));
                    } else {
                        float fCalculateLineDistance2 = AMapUtils.calculateLineDistance(latLng, points.get(i2));
                        if (fCalculateLineDistance > fCalculateLineDistance2) {
                            i = i2;
                            fCalculateLineDistance = fCalculateLineDistance2;
                        }
                    }
                } catch (Throwable th) {
                    C3987gv.m4789b(th, "PolylineDelegate", "getNearestLatLng");
                    th.printStackTrace();
                }
            }
            return points.get(i);
        }
        return null;
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final boolean IsPolygonContainsPoint(PolygonOptions polygonOptions, LatLng latLng) {
        if (latLng == null) {
            return false;
        }
        try {
            List<BaseHoleOptions> holeOptions = polygonOptions.getHoleOptions();
            if (holeOptions != null && holeOptions.size() > 0) {
                Iterator<BaseHoleOptions> it = holeOptions.iterator();
                while (it.hasNext()) {
                    if (C3908dx.m3959a(it.next(), latLng)) {
                        return false;
                    }
                }
            }
            return C3908dx.m3961a(latLng, polygonOptions.getPoints());
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final boolean IsCircleContainPoint(CircleOptions circleOptions, LatLng latLng) {
        if (latLng != null && circleOptions != null) {
            try {
                synchronized (circleOptions) {
                    try {
                        List<BaseHoleOptions> holeOptions = circleOptions.getHoleOptions();
                        if (holeOptions != null && holeOptions.size() > 0) {
                            Iterator<BaseHoleOptions> it = holeOptions.iterator();
                            while (it.hasNext()) {
                                if (C3908dx.m3959a(it.next(), latLng)) {
                                    return false;
                                }
                            }
                        }
                        return circleOptions.getRadius() >= ((double) AMapUtils.calculateLineDistance(circleOptions.getCenter(), latLng));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return false;
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final Object getNativeProperties(String str, String str2, Object[] objArr) {
        AMapNativeGlOverlayLayer aMapNativeGlOverlayLayer = this.f5785g;
        if (aMapNativeGlOverlayLayer != null) {
            return aMapNativeGlOverlayLayer.getNativeProperties(str, str2, objArr);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m3221a(String str, BaseOverlay baseOverlay, BaseOptions baseOptions) {
        m3220a(str, baseOptions);
        synchronized (this.f5786h) {
            this.f5786h.put(str, baseOverlay);
        }
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final void showInfoWindow(String str) {
        Map<String, BaseOverlay> map;
        if (this.f5785g == null || (map = this.f5786h) == null) {
            return;
        }
        try {
            this.f5779a.showInfoWindow(map.get(str));
            setRunLowFrame(false);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final void hideInfoWindow(String str) {
        if (this.f5785g != null) {
            this.f5779a.hideInfoWindow();
            this.f5785g.getNativeProperties(str, "setInfoWindowShown", new Object[]{Boolean.FALSE});
        }
        setRunLowFrame(false);
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final boolean checkInBounds(String str) {
        AMapNativeGlOverlayLayer aMapNativeGlOverlayLayer = this.f5785g;
        if (aMapNativeGlOverlayLayer == null) {
            return true;
        }
        Object nativeProperties = aMapNativeGlOverlayLayer.getNativeProperties(str, "checkInBounds", new Object[]{str});
        if (nativeProperties instanceof Boolean) {
            return ((Boolean) nativeProperties).booleanValue();
        }
        return true;
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final void getMarkerInfoWindowOffset(String str, FPoint fPoint) {
        AMapNativeGlOverlayLayer aMapNativeGlOverlayLayer = this.f5785g;
        if (aMapNativeGlOverlayLayer != null) {
            Object nativeProperties = aMapNativeGlOverlayLayer.getNativeProperties(str, "getMarkerInfoWindowOffset", null);
            if (nativeProperties instanceof Point) {
                Point point = (Point) nativeProperties;
                ((PointF) fPoint).x = point.x;
                ((PointF) fPoint).y = point.y;
            }
        }
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final void getOverlayScreenPos(String str, FPoint fPoint) {
        if (this.f5786h.get(str) instanceof BasePointOverlay) {
            Object nativeProperties = this.f5785g.getNativeProperties(str, "getMarkerScreenPos", null);
            if (nativeProperties instanceof Point) {
                Point point = (Point) nativeProperties;
                ((PointF) fPoint).x = point.x;
                ((PointF) fPoint).y = point.y;
            }
        }
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final MultiPointItem getMultiPointItem(LatLng latLng) {
        List<MultiPointItem> items;
        try {
            AMapNativeGlOverlayLayer aMapNativeGlOverlayLayer = this.f5785g;
            if (aMapNativeGlOverlayLayer == null) {
                return null;
            }
            Object nativeProperties = aMapNativeGlOverlayLayer.getNativeProperties("", "getMultiPointItem", new LatLng[]{latLng});
            if (!(nativeProperties instanceof MultiPointItemHitTest)) {
                return null;
            }
            MultiPointItemHitTest multiPointItemHitTest = (MultiPointItemHitTest) nativeProperties;
            if (multiPointItemHitTest.index == -1) {
                return null;
            }
            BaseOverlay baseOverlay = this.f5786h.get(multiPointItemHitTest.overlayName);
            if (!(baseOverlay instanceof MultiPointOverlay) || (items = ((MultiPointOverlay) baseOverlay).getItems()) == null) {
                return null;
            }
            int size = items.size();
            int i = multiPointItemHitTest.index;
            if (size > i) {
                return items.get(i);
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final void set2Top(String str) {
        AMapNativeGlOverlayLayer aMapNativeGlOverlayLayer = this.f5785g;
        if (aMapNativeGlOverlayLayer != null) {
            aMapNativeGlOverlayLayer.getNativeProperties(str, "set2Top", null);
        }
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final List<Marker> getMapScreenMarkers() {
        if (this.f5785g == null) {
            return null;
        }
        this.f5781c.clear();
        this.f5785g.getNativeProperties("", "getMapScreenOverlays", new Object[]{this.f5781c});
        if (this.f5781c.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : this.f5781c) {
            if (str != null && str.contains("MARKER")) {
                arrayList.add((Marker) this.f5786h.get(str));
            }
        }
        return arrayList;
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final void setFlingState(boolean z) {
        AMapNativeGlOverlayLayer aMapNativeGlOverlayLayer = this.f5785g;
        if (aMapNativeGlOverlayLayer != null) {
            aMapNativeGlOverlayLayer.getNativeProperties("", "setFlingState", new Object[]{Boolean.valueOf(z)});
        }
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final void clearTileCache() {
        AMapNativeGlOverlayLayer aMapNativeGlOverlayLayer = this.f5785g;
        if (aMapNativeGlOverlayLayer != null) {
            aMapNativeGlOverlayLayer.getNativeProperties("", "clearTileCache", null);
        }
    }

    @Override // com.amap.api.maps.interfaces.IGlOverlayLayer
    public final boolean isGLTFAnimated() {
        boolean z;
        synchronized (this.f5786h) {
            try {
                Iterator<Map.Entry<String, BaseOverlay>> it = this.f5786h.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Map.Entry<String, BaseOverlay> next = it.next();
                    String key = next.getKey();
                    BaseOverlay value = next.getValue();
                    if (key.contains("GLTFOVERLAY") && ((GLTFOverlay) value).isAnimated()) {
                        z = true;
                        break;
                    }
                }
            } finally {
            }
        }
        return z;
    }
}
