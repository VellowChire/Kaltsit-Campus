package com.amap.api.maps.model;

import com.amap.api.col.p0933l.AbstractC3891df;

/* JADX INFO: loaded from: classes2.dex */
public final class MVTTileProvider implements TileProvider {

    /* JADX INFO: renamed from: id */
    private String f9234id;
    private String key;
    private int tileSize = 256;
    private String url;

    public MVTTileProvider(String str, String str2, String str3) {
        this.url = str;
        this.key = str2;
        this.f9234id = str3;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getId() {
        return this.f9234id;
    }

    @Override // com.amap.api.maps.model.TileProvider
    public final Tile getTile(int i, int i2, int i3) {
        byte[] bArrM6903a = m6903a(i3, i, i2);
        if (bArrM6903a == null) {
            return TileProvider.NO_TILE;
        }
        int i4 = this.tileSize;
        return new Tile(i4, i4, bArrM6903a, false);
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
    private byte[] m6903a(int i, int i2, int i3) {
        try {
            return new C4289a(m6902a(i, i2, i3, this.tileSize)).makeHttpRequestWithInterrupted();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m6902a(int i, int i2, int i3, int i4) {
        return String.format(this.url + "?z=%d&x=%d&y=%d&size=%d&key=" + this.key + "&id=" + this.f9234id, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
    }

    /* JADX INFO: renamed from: com.amap.api.maps.model.MVTTileProvider$a */
    public class C4289a extends AbstractC3891df {

        /* JADX INFO: renamed from: a */
        String f9235a;

        public C4289a(String str) {
            this.isPostFlag = false;
            this.f9235a = str;
        }

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public final String getURL() {
            return this.f9235a;
        }
    }
}
