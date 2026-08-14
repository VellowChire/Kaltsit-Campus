package com.taobao.android.megadesign.imagepreview.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes6.dex */
public class PreviewSourceModel implements Parcelable {
    public static final Parcelable.Creator<PreviewSourceModel> CREATOR = new Parcelable.Creator<PreviewSourceModel>() { // from class: com.taobao.android.megadesign.imagepreview.model.PreviewSourceModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PreviewSourceModel createFromParcel(Parcel parcel) {
            return new PreviewSourceModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PreviewSourceModel[] newArray(int i) {
            return new PreviewSourceModel[i];
        }
    };
    private String pictureURL;
    private String type;
    private String videoURL;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PreviewSourceModel(String str, String str2, String str3) {
        this.type = str;
        this.pictureURL = str2;
        this.videoURL = str3;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public String getPictureURL() {
        return this.pictureURL;
    }

    public void setPictureURL(String str) {
        this.pictureURL = str;
    }

    public String getVideoURL() {
        return this.videoURL;
    }

    public void setVideoURL(String str) {
        this.videoURL = str;
    }

    public PreviewSourceModel(Parcel parcel) {
        this.type = parcel.readString();
        this.pictureURL = parcel.readString();
        this.videoURL = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.type);
        parcel.writeString(this.pictureURL);
        parcel.writeString(this.videoURL);
    }
}
