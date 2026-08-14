package p007cj.mobile.content.shortvideo;

import android.graphics.Bitmap;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class ShortVideoBean {

    /* JADX INFO: renamed from: ad */
    public View f2697ad;
    public Bitmap bitmap;

    /* JADX INFO: renamed from: id */
    public String f2698id;
    public String videoUrl;

    public ShortVideoBean(String str, String str2) {
        this.f2698id = str2;
        this.videoUrl = str;
    }

    public View getAd() {
        return this.f2697ad;
    }

    public Bitmap getBitmap() {
        return this.bitmap;
    }

    public String getId() {
        return this.f2698id;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public void setAd(View view) {
        this.f2697ad = view;
    }

    public void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public void setId(String str) {
        this.f2698id = str;
    }

    public void setVideoUrl(String str) {
        this.videoUrl = str;
    }

    public ShortVideoBean(View view) {
        this.f2697ad = view;
    }
}
