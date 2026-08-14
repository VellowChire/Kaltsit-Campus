package com.amap.api.col.p0933l;

import com.amap.api.maps.MapsInitializer;
import com.amap.api.maps.model.Tile;
import com.amap.api.maps.model.TileProvider;
import com.autonavi.base.amap.mapcore.MapConfig;
import java.io.IOException;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: renamed from: com.amap.api.col.3l.de */
/* JADX INFO: compiled from: BaseTileProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3890de implements TileProvider {

    /* JADX INFO: renamed from: c */
    public MapConfig f6262c;

    /* JADX INFO: renamed from: a */
    public final int f6260a = 256;

    /* JADX INFO: renamed from: b */
    public final int f6261b = 256;

    /* JADX INFO: renamed from: d */
    public final boolean f6263d = false;

    public C3890de(MapConfig mapConfig) {
        this.f6262c = mapConfig;
    }

    @Override // com.amap.api.maps.model.TileProvider
    public final Tile getTile(int i, int i2, int i3) {
        try {
            if (!this.f6263d) {
                if (this.f6262c.getMapLanguage().equals("zh_cn")) {
                    if (!MapsInitializer.isLoadWorldGridMap()) {
                        return TileProvider.NO_TILE;
                    }
                    if (i3 < 6 || C3901dq.m3886a(i, i2, i3)) {
                        return TileProvider.NO_TILE;
                    }
                } else if (!MapsInitializer.isLoadWorldGridMap() && i3 >= 6 && !C3901dq.m3886a(i, i2, i3)) {
                    return TileProvider.NO_TILE;
                }
            }
            MapConfig mapConfig = this.f6262c;
            byte[] bArrM3831a = m3831a(i, i2, i3, mapConfig != null ? mapConfig.getMapLanguage() : "zh_cn");
            if (bArrM3831a == null) {
                return TileProvider.NO_TILE;
            }
            return Tile.obtain(this.f6260a, this.f6261b, bArrM3831a);
        } catch (IOException unused) {
            return TileProvider.NO_TILE;
        }
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m3831a(int i, int i2, int i3, String str) throws IOException {
        try {
            return new a(i, i2, i3, str).makeHttpRequestWithInterrupted();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.amap.api.maps.model.TileProvider
    public final int getTileWidth() {
        return this.f6260a;
    }

    @Override // com.amap.api.maps.model.TileProvider
    public final int getTileHeight() {
        return this.f6261b;
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.de$a */
    /* JADX INFO: compiled from: BaseTileProvider.java */
    public class a extends AbstractC3891df {

        /* JADX INFO: renamed from: a */
        public Random f6264a = new Random();

        /* JADX INFO: renamed from: c */
        public int f6266c;

        /* JADX INFO: renamed from: d */
        public int f6267d;

        /* JADX INFO: renamed from: e */
        public int f6268e;

        /* JADX INFO: renamed from: f */
        public String f6269f;

        /* JADX INFO: renamed from: g */
        public String f6270g;

        public a(int i, int i2, int i3, String str) {
            this.f6270g = "";
            this.f6266c = i;
            this.f6267d = i2;
            this.f6268e = i3;
            this.f6269f = str;
            this.f6270g = m3832c();
        }

        /* JADX INFO: renamed from: c */
        private String m3832c() {
            if (C3901dq.m3886a(this.f6266c, this.f6267d, this.f6268e) || this.f6268e < 6) {
                return String.format(Locale.US, "http://wprd0%d.is.autonavi.com/appmaptile?", Integer.valueOf((this.f6264a.nextInt(100000) % 4) + 1));
            }
            if (MapsInitializer.isLoadWorldGridMap()) {
                return "http://restsdk.amap.com/v4/gridmap?";
            }
            return null;
        }

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public final String getURL() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("key=");
            stringBuffer.append(C3945fg.m4293f(C3807ab.f5798a));
            stringBuffer.append("&channel=amapapi");
            if (C3901dq.m3886a(this.f6266c, this.f6267d, this.f6268e) || this.f6268e < 6) {
                stringBuffer.append("&z=");
                stringBuffer.append(this.f6268e);
                stringBuffer.append("&x=");
                stringBuffer.append(this.f6266c);
                stringBuffer.append("&y=");
                stringBuffer.append(this.f6267d);
                stringBuffer.append("&lang=en&size=1&scale=1&style=7");
            } else if (MapsInitializer.isLoadWorldGridMap()) {
                stringBuffer.append("&x=");
                stringBuffer.append(this.f6266c);
                stringBuffer.append("&y=");
                stringBuffer.append(this.f6267d);
                stringBuffer.append("&z=");
                stringBuffer.append(this.f6268e);
                stringBuffer.append("&ds=0");
                stringBuffer.append("&dpitype=webrd");
                stringBuffer.append("&lang=");
                stringBuffer.append(this.f6269f);
                stringBuffer.append("&scale=2");
            }
            return this.f6270g + appendTsScode(stringBuffer.toString());
        }
    }
}
