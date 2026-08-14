package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.autonavi.base.amap.mapcore.jbinding.JBindingInclude;
import com.autonavi.base.p230ae.gmap.bean.TileProviderInner;

/* JADX INFO: loaded from: classes2.dex */
@JBindingInclude
public class MVTTileOverlayOptions extends BaseOptions implements Parcelable {
    public static final Parcelable.Creator<MVTTileOverlayOptions> CREATOR = new Parcelable.Creator<MVTTileOverlayOptions>() { // from class: com.amap.api.maps.model.MVTTileOverlayOptions.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ MVTTileOverlayOptions createFromParcel(Parcel parcel) {
            return m6899a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ MVTTileOverlayOptions[] newArray(int i) {
            return m6900a(i);
        }

        /* JADX INFO: renamed from: a */
        private static MVTTileOverlayOptions m6899a(Parcel parcel) {
            TileProvider tileProvider = (TileProvider) parcel.readValue(TileProvider.class.getClassLoader());
            MVTTileOverlayOptions mVTTileOverlayOptions = new MVTTileOverlayOptions(parcel.readString(), parcel.readString(), parcel.readString());
            if (tileProvider != null) {
                mVTTileOverlayOptions.setTileProvider(tileProvider);
            }
            return mVTTileOverlayOptions;
        }

        /* JADX INFO: renamed from: a */
        private static MVTTileOverlayOptions[] m6900a(int i) {
            return new MVTTileOverlayOptions[i];
        }
    };

    @JBindingInclude
    private String layerId;
    private TileProvider tileProvider;

    @JBindingInclude
    private TileProviderInner tileProviderInner;

    @JBindingInclude
    private boolean visible;

    @JBindingInclude
    private float zIndex;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MVTTileOverlayOptions(String str, String str2, String str3) {
        this.type = "MVTTileOverlayOptions";
        MVTTileProvider mVTTileProvider = new MVTTileProvider(str, str2, str3);
        this.tileProvider = mVTTileProvider;
        this.tileProviderInner = new TileProviderInner(mVTTileProvider);
        this.layerId = str3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.tileProviderInner);
    }

    public void setTileProvider(TileProvider tileProvider) {
        this.tileProvider = tileProvider;
    }

    public TileProviderInner getTileProviderInner() {
        return this.tileProviderInner;
    }

    public void setZIndex(float f) {
        this.zIndex = f;
    }

    public float getZIndex() {
        return this.zIndex;
    }

    public void setVisible(boolean z) {
        this.visible = z;
    }

    public boolean visible() {
        return this.visible;
    }

    public static class Builder {

        /* JADX INFO: renamed from: id */
        private String f9233id;
        private String key;
        private String url;
        private float zIndex = 0.0f;
        private boolean visible = true;

        public Builder url(String str) {
            this.url = str;
            return this;
        }

        public Builder key(String str) {
            this.key = str;
            return this;
        }

        /* JADX INFO: renamed from: id */
        public Builder m6901id(String str) {
            this.f9233id = str;
            return this;
        }

        public Builder zIndex(float f) {
            this.zIndex = f;
            return this;
        }

        public Builder visible(boolean z) {
            this.visible = z;
            return this;
        }

        public MVTTileOverlayOptions build() {
            MVTTileOverlayOptions mVTTileOverlayOptions = new MVTTileOverlayOptions(this.url, this.key, this.f9233id);
            mVTTileOverlayOptions.setZIndex(this.zIndex);
            mVTTileOverlayOptions.setVisible(this.visible);
            return mVTTileOverlayOptions;
        }
    }
}
