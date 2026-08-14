package com.kwad.sdk.api.model;

import androidx.annotation.Keep;
import com.kwad.sdk.api.core.KsAdSdkApi;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@KsAdSdkApi
@Keep
public class KSAdInfoData implements Serializable {
    private static final long serialVersionUID = 689744866207726843L;
    private String adDescription;
    private String adSource;
    private String appIconUrl;
    private String appName;
    private int convertType;
    private long creativeId;
    private List<String> imageUrlArray;
    private int interactionType;
    private String llsid;
    private int materialType;
    private String productName;
    private String videoCoverImageUrl;
    private String videoUrl;

    private KSAdInfoData() {
    }

    public static KSAdInfoData obtain() {
        return new KSAdInfoData();
    }

    public KSAdInfoData setLlisd(String str) {
        this.llsid = str;
        return this;
    }

    public KSAdInfoData setAdDescription(String str) {
        this.adDescription = str;
        return this;
    }

    public KSAdInfoData setProductName(String str) {
        this.productName = str;
        return this;
    }

    public KSAdInfoData setAdSource(String str) {
        this.adSource = str;
        return this;
    }

    public KSAdInfoData setImageList(List<String> list) {
        this.imageUrlArray = list;
        return this;
    }

    public KSAdInfoData setVideoUrl(String str) {
        this.videoUrl = str;
        return this;
    }

    public KSAdInfoData setVideoCoverImageUrl(String str) {
        this.videoCoverImageUrl = str;
        return this;
    }

    public KSAdInfoData setMaterialType(int i) {
        this.materialType = i;
        return this;
    }

    public KSAdInfoData setAppIconUrl(String str) {
        this.appIconUrl = str;
        return this;
    }

    public KSAdInfoData setAppName(String str) {
        this.appName = str;
        return this;
    }

    public KSAdInfoData setCreativeId(long j) {
        this.creativeId = j;
        return this;
    }

    public KSAdInfoData setInteractionType(int i) {
        this.interactionType = i;
        return this;
    }

    public KSAdInfoData setConvertType(int i) {
        this.convertType = i;
        return this;
    }

    public int getConvertType() {
        return this.convertType;
    }

    public String getAdDescription() {
        return this.adDescription;
    }

    public String getProductName() {
        return this.productName;
    }

    public String getAdSource() {
        return this.adSource;
    }

    public List<String> getImageUrlArray() {
        return this.imageUrlArray;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public String getVideoCoverImageUrl() {
        return this.videoCoverImageUrl;
    }

    public int getMaterialType() {
        return this.materialType;
    }

    public String getAppIconUrl() {
        return this.appIconUrl;
    }

    public String getAppName() {
        return this.appName;
    }

    public int getInteractionType() {
        return this.interactionType;
    }

    public long getCreativeId() {
        return this.creativeId;
    }

    public String getLlsid() {
        return this.llsid;
    }

    public String toString() {
        return "KSAdInfoData{adDescription='" + this.adDescription + DinamicTokenizer.TokenSQ + ", productName='" + this.productName + DinamicTokenizer.TokenSQ + ", adSource='" + this.adSource + DinamicTokenizer.TokenSQ + ", imageUrlArray=" + this.imageUrlArray + ", videoUrl='" + this.videoUrl + DinamicTokenizer.TokenSQ + ", videoCoverImageUrl='" + this.videoCoverImageUrl + DinamicTokenizer.TokenSQ + ", materialType=" + this.materialType + ", appIconUrl='" + this.appIconUrl + DinamicTokenizer.TokenSQ + ", appName='" + this.appName + DinamicTokenizer.TokenSQ + ", interactionType=" + this.interactionType + ", creativeId=" + this.creativeId + ", convertType=" + this.convertType + ", llsid='" + this.llsid + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
