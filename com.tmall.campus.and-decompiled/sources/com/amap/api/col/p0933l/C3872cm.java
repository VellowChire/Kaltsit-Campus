package com.amap.api.col.p0933l;

import android.os.RemoteException;
import com.amap.api.maps.MapsInitializer;
import com.amap.api.maps.model.TileOverlay;
import com.amap.api.maps.model.TileOverlayOptions;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;

/* JADX INFO: renamed from: com.amap.api.col.3l.cm */
/* JADX INFO: compiled from: NativeBaseTileOverlay.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3872cm {

    /* JADX INFO: renamed from: a */
    public final IAMapDelegate f6139a;

    /* JADX INFO: renamed from: b */
    public TileOverlay f6140b;

    /* JADX INFO: renamed from: c */
    public TileOverlay f6141c;

    /* JADX INFO: renamed from: d */
    public boolean f6142d = false;

    /* JADX INFO: renamed from: e */
    public boolean f6143e = false;

    public C3872cm(IAMapDelegate iAMapDelegate) {
        this.f6139a = iAMapDelegate;
    }

    /* JADX INFO: renamed from: b */
    public final void m3676b() {
        if (this.f6140b == null) {
            TileOverlayOptions tileOverlayOptionsTileProvider = new TileOverlayOptions().tileProvider(new C3890de(this.f6139a.getMapConfig()));
            tileOverlayOptionsTileProvider.memCacheSize(10485760);
            tileOverlayOptionsTileProvider.diskCacheSize(20480);
            tileOverlayOptionsTileProvider.visible(this.f6142d);
            try {
                this.f6140b = this.f6139a.addTileOverlay(tileOverlayOptionsTileProvider);
                this.f6141c = this.f6139a.addTileOverlay(tileOverlayOptionsTileProvider);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3675a() {
        m3677c();
        m3678d();
    }

    /* JADX INFO: renamed from: c */
    public final void m3677c() {
        boolean zM3679e = m3679e();
        if (zM3679e) {
            m3676b();
        }
        if (this.f6142d != zM3679e) {
            this.f6142d = zM3679e;
            TileOverlay tileOverlay = this.f6140b;
            if (tileOverlay != null) {
                tileOverlay.setVisible(zM3679e);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3678d() {
        boolean zM3674f = m3674f();
        if (zM3674f) {
            m3676b();
        }
        if (this.f6143e != zM3674f) {
            this.f6143e = zM3674f;
            TileOverlay tileOverlay = this.f6141c;
            if (tileOverlay != null) {
                tileOverlay.setVisible(zM3674f);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3679e() {
        IAMapDelegate iAMapDelegate = this.f6139a;
        if (iAMapDelegate == null) {
            return false;
        }
        return iAMapDelegate.getMapConfig().getMapLanguage().equals("en");
    }

    /* JADX INFO: renamed from: f */
    public static boolean m3674f() {
        return MapsInitializer.isLoadWorldGridMap();
    }
}
