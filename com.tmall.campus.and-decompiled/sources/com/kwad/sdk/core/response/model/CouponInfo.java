package com.kwad.sdk.core.response.model;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import java.io.Serializable;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class CouponInfo extends C15131a implements InterfaceC14555b, Serializable {
    private static final float COUPON_DISCOUNT_THRESHOLD = 20.0f;
    public static final String JINNIIU_DISCOUNT = "2";
    public static final String JINNIIU_PRICE_BREAK_DISCOUNT = "1";
    private static final long serialVersionUID = -9143537899646897962L;
    public String displayActionWords;
    public String displayBase;
    public String displayDiscount;
    public String displayName;
    public String displayTitle;
    public String displayType;
    public String displayValue;
    public String endFetchTime;
    public String startFetchTime;

    public String getStartFetchTime() {
        return this.startFetchTime;
    }

    public void setStartFetchTime(String str) {
        this.startFetchTime = str;
    }

    public String getEndFetchTime() {
        return this.endFetchTime;
    }

    public void setEndFetchTime(String str) {
        this.endFetchTime = str;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getDisplayTitle() {
        return this.displayTitle;
    }

    public String getDisplayValue() {
        return this.displayValue;
    }

    public String getDisplayBase() {
        return this.displayBase;
    }

    public boolean isNoPreRequirement() {
        String str = this.displayBase;
        if (str == null) {
            return false;
        }
        try {
            return Float.parseFloat(str) <= 0.0f;
        } catch (Exception unused) {
            return false;
        }
    }

    public String getDisplayType() {
        return this.displayType;
    }

    public String getFormattedJinniuPrefix() {
        String displayType = getDisplayType();
        if (isNoPreRequirement()) {
            return "券";
        }
        if ("1".equals(displayType)) {
            return "满";
        }
        if ("2".equals(displayType)) {
            return "券";
        }
        return null;
    }

    public String getDisplayActionWords() {
        return this.displayActionWords;
    }

    @Nullable
    public String getFormattedDisplayDiscount() {
        try {
            return new DecimalFormat("#.#").format(Float.valueOf(this.displayDiscount).floatValue() / 10.0f);
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return null;
        }
    }

    public void setDisplayDiscount(String str) {
        this.displayDiscount = str;
    }

    @Nullable
    public static String jinniuFormatCoupon(CouponInfo couponInfo) {
        String str = null;
        if (couponInfo == null) {
            return null;
        }
        String displayType = couponInfo.getDisplayType();
        String strRinToYuan = rinToYuan(couponInfo.getDisplayValue());
        displayType.hashCode();
        if (displayType.equals("1")) {
            String strRinToYuan2 = rinToYuan(couponInfo.getDisplayBase());
            if (TextUtils.isEmpty(strRinToYuan2) || TextUtils.isEmpty(strRinToYuan)) {
                return null;
            }
            if (couponInfo.isNoPreRequirement()) {
                return "¥" + strRinToYuan;
            }
            return strRinToYuan2 + "减" + strRinToYuan;
        }
        if (!displayType.equals("2") || TextUtils.isEmpty(strRinToYuan)) {
            return null;
        }
        try {
            if (Float.parseFloat(strRinToYuan) >= 20.0f) {
                str = "¥" + strRinToYuan;
            } else {
                str = couponInfo.getFormattedDisplayDiscount() + "折";
            }
            return str;
        } catch (Exception unused) {
            return str;
        }
    }

    @Nullable
    public static String rinToYuan(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new DecimalFormat("#.#").format(Float.parseFloat(str) / 1000.0f);
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return null;
        }
    }
}
