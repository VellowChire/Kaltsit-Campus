package p007cj.mobile.content.news;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NewsBean {

    /* JADX INFO: renamed from: ad */
    public View f2695ad;
    public String author_name;
    public String date;
    public String html_data;
    public List<String> images;
    public boolean isAd;
    public String title;
    public String uniquekey;
    public String url;

    public NewsBean() {
    }

    public View getAd() {
        return this.f2695ad;
    }

    public String getAuthor_name() {
        return this.author_name;
    }

    public String getDate() {
        return this.date;
    }

    public String getHtml_data() {
        return this.html_data;
    }

    public List<String> getImages() {
        return this.images;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUniquekey() {
        return this.uniquekey;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isAd() {
        return this.isAd;
    }

    public void setAd(boolean z) {
        this.isAd = z;
    }

    public void setAuthor_name(String str) {
        this.author_name = str;
    }

    public void setDate(String str) {
        this.date = str;
    }

    public void setHtml_data(String str) {
        this.html_data = str;
    }

    public void setImages(List<String> list) {
        this.images = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUniquekey(String str) {
        this.uniquekey = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public NewsBean(View view) {
        this.f2695ad = view;
        this.isAd = true;
    }

    public void setAd(View view) {
        this.f2695ad = view;
    }
}
