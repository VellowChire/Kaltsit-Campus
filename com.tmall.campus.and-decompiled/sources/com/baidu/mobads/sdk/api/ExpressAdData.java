package com.baidu.mobads.sdk.api;

import com.baidu.mobads.sdk.internal.C5688a;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ExpressAdData {
    private String adPlaceId;
    private String desc;
    private String iconUrl;
    private String imageUrl;
    private List<String> multiPicUrls;

    /* JADX INFO: renamed from: pk */
    private String f20917pk;
    private String title;
    private String videoUrl;

    public ExpressAdData(C5688a c5688a, String str) {
        this.title = "";
        this.desc = "";
        this.iconUrl = "";
        this.f20917pk = "";
        this.imageUrl = "";
        this.videoUrl = "";
        this.multiPicUrls = null;
        this.adPlaceId = str;
        this.title = c5688a.m17841a();
        this.desc = c5688a.m17846b();
        this.iconUrl = c5688a.m17847c();
        this.f20917pk = c5688a.m17857m();
        this.imageUrl = c5688a.m17848d();
        this.videoUrl = c5688a.m17858n();
        this.multiPicUrls = c5688a.m17826L();
    }

    public String getTitle() {
        return this.title;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getAppPackage() {
        return this.f20917pk;
    }

    public List<String> getMultiPicUrls() {
        return this.multiPicUrls;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public String getAdPlaceId() {
        return this.adPlaceId;
    }
}
