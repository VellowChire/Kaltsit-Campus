package com.amap.api.col.p0933l;

import com.amap.api.maps.MapsInitializer;
import com.amap.api.maps.model.Tile;
import com.amap.api.maps.model.TileOverlaySource;
import com.amap.api.maps.model.TileProvider;
import com.autonavi.base.p230ae.gmap.bean.TileSourceProvider;
import com.autonavi.base.p230ae.gmap.bean.TileSourceReq;
import com.luck.picture.lib.config.PictureMimeType;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.amap.api.col.3l.af */
/* JADX INFO: compiled from: TerrainTileSourceProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3811af implements TileSourceProvider {

    /* JADX INFO: renamed from: a */
    public int f5820a = 256;

    /* JADX INFO: renamed from: b */
    public final TileOverlaySource f5821b;

    /* JADX INFO: renamed from: c */
    public final TileOverlaySource f5822c;

    @Override // com.autonavi.base.p230ae.gmap.bean.TileSourceProvider
    public final void cancel(TileSourceReq tileSourceReq) {
    }

    @Override // com.amap.api.maps.model.TileProvider
    public final Tile getTile(int i, int i2, int i3) {
        return null;
    }

    public C3811af(TileOverlaySource tileOverlaySource, TileOverlaySource tileOverlaySource2) {
        this.f5821b = tileOverlaySource;
        this.f5822c = tileOverlaySource2;
    }

    @Override // com.autonavi.base.p230ae.gmap.bean.TileSourceProvider
    public final Tile getTile(TileSourceReq tileSourceReq) {
        String url;
        if (tileSourceReq == null) {
            return TileProvider.NO_TILE;
        }
        Tile tile = TileProvider.NO_TILE;
        try {
            if (tileSourceReq.sourceType == this.f5822c.getId()) {
                url = this.f5822c.getUrl();
            } else {
                url = this.f5821b.getUrl();
            }
            if (url == null) {
                return tile;
            }
            Tile tileM3239a = MapsInitializer.TERRAIN_LOCAL_DEM_SOURCE_PATH != null ? m3239a(tileSourceReq) : tile;
            if (tileM3239a != tile) {
                return tileM3239a;
            }
            int i = this.f5820a;
            return new Tile(i, i, m3238a(tileSourceReq.f20904x, tileSourceReq.f20905y, tileSourceReq.zoom, url), true);
        } catch (Exception e) {
            Tile tile2 = TileProvider.NO_TILE;
            e.printStackTrace();
            return tile2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final Tile m3239a(TileSourceReq tileSourceReq) {
        String str = MapsInitializer.TERRAIN_LOCAL_DEM_SOURCE_PATH;
        try {
            int i = tileSourceReq.f20904x;
            if (i > 0) {
                i /= 10;
            }
            int i2 = tileSourceReq.f20905y;
            if (i2 > 0) {
                i2 /= 10;
            }
            FileInputStream fileInputStream = new FileInputStream(new File(str + tileSourceReq.zoom + "/" + i + "/" + i2 + "/" + tileSourceReq.f20904x + "_" + tileSourceReq.f20905y + PictureMimeType.PNG));
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            int i3 = this.f5820a;
            Tile tile = new Tile(i3, i3, bArr, true);
            fileInputStream.close();
            return tile;
        } catch (FileNotFoundException unused) {
            int i4 = tileSourceReq.f20904x;
            int i5 = tileSourceReq.zoom;
            int i6 = i4 >> (i5 - 6);
            int i7 = tileSourceReq.f20905y >> (i5 - 6);
            if (i6 >= 51 && i6 <= 53 && i7 >= 28 && i7 <= 31) {
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(new File(str + "default.png"));
                    byte[] bArr2 = new byte[fileInputStream2.available()];
                    fileInputStream2.read(bArr2);
                    int i8 = this.f5820a;
                    Tile tile2 = new Tile(i8, i8, bArr2, true);
                    fileInputStream2.close();
                    return tile2;
                } catch (Exception e) {
                    e.printStackTrace();
                    return TileProvider.NO_TILE;
                }
            }
            return TileProvider.NO_TILE;
        } catch (IOException unused2) {
            return TileProvider.NO_TILE;
        }
    }

    @Override // com.amap.api.maps.model.TileProvider
    public final int getTileWidth() {
        return this.f5820a;
    }

    @Override // com.amap.api.maps.model.TileProvider
    public final int getTileHeight() {
        return this.f5820a;
    }

    /* JADX INFO: renamed from: a */
    private byte[] m3238a(int i, int i2, int i3, String str) {
        try {
            return new a(i, i2, i3, str).makeHttpRequestWithInterrupted();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.af$a */
    /* JADX INFO: compiled from: TerrainTileSourceProvider.java */
    public class a extends AbstractC3891df {

        /* JADX INFO: renamed from: b */
        public String f5824b;

        /* JADX INFO: renamed from: c */
        public String f5825c;

        public a(int i, int i2, int i3, String str) {
            this.f5824b = "";
            this.f5825c = "";
            String str2 = String.format(str, Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i2));
            if (!str2.contains("?")) {
                this.f5824b = str2 + "?";
                return;
            }
            String[] strArrSplit = str2.split("\\?");
            if (strArrSplit.length > 1) {
                this.f5824b = strArrSplit[0] + "?";
                this.f5825c = strArrSplit[1];
            }
        }

        @Override // com.amap.api.col.p0933l.AbstractC3891df, com.amap.api.col.p0933l.AbstractC4020ia
        public final Map<String, String> getRequestHead() {
            return super.getRequestHead();
        }

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public final String getURL() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(this.f5825c);
            stringBuffer.append("&key=");
            stringBuffer.append(C3945fg.m4293f(C3807ab.f5798a));
            stringBuffer.append("&channel=amapapi");
            return this.f5824b + appendTsScode(stringBuffer.toString());
        }
    }
}
