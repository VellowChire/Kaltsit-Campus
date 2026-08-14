package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.amap.api.maps.model.b */
/* JADX INFO: compiled from: TileCreator.java */
/* JADX INFO: loaded from: classes2.dex */
final class C4295b implements Parcelable.Creator<Tile> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Tile createFromParcel(Parcel parcel) {
        return m6933a(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Tile[] newArray(int i) {
        return m6934a(i);
    }

    /* JADX INFO: renamed from: a */
    private static Tile m6933a(Parcel parcel) {
        return new Tile(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.createByteArray(), parcel.readInt() == 1);
    }

    /* JADX INFO: renamed from: a */
    private static Tile[] m6934a(int i) {
        return new Tile[i];
    }
}
