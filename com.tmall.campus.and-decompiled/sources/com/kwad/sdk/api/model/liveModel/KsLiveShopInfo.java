package com.kwad.sdk.api.model.liveModel;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class KsLiveShopInfo implements Serializable {
    private static final long serialVersionUID = 3745132899544688647L;
    private boolean haveCoupon;
    private String icon;
    private String name;
    private String originPrice;
    private String price;
    private String volume;

    public boolean isHaveCoupon() {
        return this.haveCoupon;
    }

    public void setHaveCoupon(boolean z) {
        this.haveCoupon = z;
    }

    public String getIcon() {
        return this.icon;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getPrice() {
        return this.price;
    }

    public void setPrice(String str) {
        this.price = str;
    }

    public String getOriginPrice() {
        return this.originPrice;
    }

    public void setOriginPrice(String str) {
        this.originPrice = str;
    }

    public String getVolume() {
        return this.volume;
    }

    public void setVolume(String str) {
        this.volume = str;
    }

    public String toString() {
        return "KsLiveShopInfo{icon='" + this.icon + DinamicTokenizer.TokenSQ + ", name='" + this.name + DinamicTokenizer.TokenSQ + ", price='" + this.price + DinamicTokenizer.TokenSQ + ", originPrice='" + this.originPrice + DinamicTokenizer.TokenSQ + ", volume='" + this.volume + DinamicTokenizer.TokenSQ + ", haveCoupon=" + this.haveCoupon + DinamicTokenizer.TokenRBR;
    }
}
