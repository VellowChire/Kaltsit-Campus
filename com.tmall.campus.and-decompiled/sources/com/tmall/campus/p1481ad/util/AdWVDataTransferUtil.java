package com.tmall.campus.p1481ad.util;

import android.taobao.windvane.jsbridge.WVResult;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: compiled from: AdWVDataTransferUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/ad/util/AdWVDataTransferUtil;", "", "()V", "adWVResult", "Landroid/taobao/windvane/jsbridge/WVResult;", "adValue", "", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AdWVDataTransferUtil {

    @NotNull
    public static final AdWVDataTransferUtil INSTANCE = new AdWVDataTransferUtil();

    @NotNull
    public final WVResult adWVResult(boolean adValue) {
        HashMap map = new HashMap();
        WVResult wVResult = new WVResult();
        map.put("result", Boolean.valueOf(adValue));
        try {
            wVResult.addData("data", new JSONObject((Map<?, ?>) map));
        } catch (Exception e) {
            e.printStackTrace();
            wVResult.addData("data", new JSONObject());
        }
        return wVResult;
    }
}
