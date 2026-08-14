package com.amap.api.maps.model.amap3dmodeltile;

import com.amap.api.col.p0933l.AbstractC3891df;
import com.amap.api.maps.model.Tile;
import com.amap.api.maps.model.TileProvider;

/* JADX INFO: loaded from: classes2.dex */
public final class AMap3DModelTileProvider implements TileProvider {
    private static final String DEFAULT_URL = "https://lbs-3dtiles-service.amap.com/basemap/tiles/staging?compose=building@1669011850923&compose=tree@1668678765481&z=%d&x=%d&y=%d";
    private int tileSize = 256;
    private String url;

    public final String getUrl() {
        return this.url;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    @Override // com.amap.api.maps.model.TileProvider
    public final Tile getTile(int i, int i2, int i3) {
        byte[] bArrM6928a = m6928a(i3, i, i2);
        if (bArrM6928a == null) {
            return TileProvider.NO_TILE;
        }
        int i4 = this.tileSize;
        return new Tile(i4, i4, bArrM6928a, false);
    }

    @Override // com.amap.api.maps.model.TileProvider
    public final int getTileWidth() {
        return this.tileSize;
    }

    @Override // com.amap.api.maps.model.TileProvider
    public final int getTileHeight() {
        return this.tileSize;
    }

    /* JADX INFO: renamed from: a */
    private byte[] m6928a(int i, int i2, int i3) {
        try {
            return new AMap3DModelRequest(m6929b(i, i2, i3)).makeHttpRequestWithInterrupted();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private String m6929b(int i, int i2, int i3) {
        String str = this.url;
        if (str == null) {
            str = DEFAULT_URL;
        }
        return String.format(str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public static class AMap3DModelRequest extends AbstractC3891df {

        /* JADX INFO: renamed from: a */
        String f9257a;

        public AMap3DModelRequest(String str) {
            this.isPostFlag = false;
            this.f9257a = str;
        }

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public String getURL() {
            return this.f9257a;
        }
    }
}
