package com.ubixnow.adtype.banner.custom;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.OooO0o;
import com.ubixnow.ooooo.OooOO0O;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o000O00O;
import com.ubixnow.ooooo.o000O0o;
import com.ubixnow.ooooo.o0O0ooO;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.ooooo.oO00o00;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class UMNCustomBannerAdapter extends o0O0ooO {
    public OooO0o eventListener;
    public boolean hasCallBack;
    public String customTag = "----ubixbanner_lm_";
    public OooOO0O<UMNCustomBannerAdapter> absUbixInfo = new OooOO0O<UMNCustomBannerAdapter>() { // from class: com.ubixnow.adtype.banner.custom.UMNCustomBannerAdapter.1
    };
    public int bannerRefreshTime = 30;

    public void createADInfo(o0000O o0000o) {
        this.absUbixInfo.setAbsBaseAdapter(this);
        OooOO0O<UMNCustomBannerAdapter> oooOO0O = this.absUbixInfo;
        oooOO0O.adType = o0OO000.OooO0OO.OooO;
        oooOO0O.setBaseAdConfig(o0000o);
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public o000O00O getUbixInfo() {
        return this.absUbixInfo;
    }

    public abstract View getView();

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void innerLoad(Context context, o0000O o0000o, Object... objArr) {
        super.innerLoad(context, o0000o, objArr);
        loadBannerAd(context, o0000o);
    }

    public abstract void loadBannerAd(Context context, o0000O o0000o);

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void loadCustomAd(Context context, o0000O o0000o, Object... objArr) {
    }

    public int parseBannerRefreshTime(String str) {
        if (str != null) {
            try {
                return Integer.parseInt(new JSONObject(str).optJSONObject("advCo").optString(o000O0o.OooO0oo));
            } catch (Exception unused) {
            }
        }
        return -1;
    }

    public void renderFail(String str, String str2) {
        showLog(this.customTag + getClass().getSimpleName(), "onRenderFail code=" + str + " msg=" + str2);
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onAdRenderFail(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, str, str2).setInfo((Object) this.absUbixInfo));
        }
    }

    public void setEventListener(OooO0o oooO0o) {
        this.eventListener = oooO0o;
    }

    public abstract void show(ViewGroup viewGroup);
}
