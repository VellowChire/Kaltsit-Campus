package com.tmall.campus.p1481ad.ubixad.splashad.utils;

import android.os.Build;
import com.alibaba.fastjson.JSON;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.AdvertCacheDBModel;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.bean.AdResourceCode;
import com.tmall.campus.p1481ad.mapper.AdMapper;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SplashAdUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/ad/ubixad/splashad/utils/SplashAdUtil;", "", "", "adResource", "", "splashResourceIsExit", "(Ljava/lang/String;)Z", "operateAdSwitch", "()Z", "takuAdSwitch", "Lcom/tmall/campus/ad/bean/AdResourceCode;", "data", "", "compareAdCache", "(Lcom/tmall/campus/ad/bean/AdResourceCode;)V", AdvertCacheDBModel.COLUMN_CACHE_DATA, "compareAdResource", "(Ljava/lang/String;Ljava/lang/String;)V", "handleAdResource", "(Ljava/lang/String;)Lcom/tmall/campus/ad/bean/AdResourceCode;", "<init>", "()V", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class SplashAdUtil {

    @NotNull
    public static final SplashAdUtil INSTANCE = new SplashAdUtil();

    public final void compareAdResource(String adResource, String cacheData) {
        AdMapper adMapper = AdMapper.INSTANCE;
        if (Intrinsics.areEqual(adMapper.getAdDownloadUrl(handleAdResource(cacheData)), adMapper.getAdDownloadUrl(handleAdResource(adResource)))) {
            return;
        }
        KVPreferences.INSTANCE.put("ad_resource_splash_position", -1);
    }

    public final boolean splashResourceIsExit(@NotNull String adResource) {
        Intrinsics.checkNotNullParameter(adResource, "adResource");
        return AdMapper.INSTANCE.splashResourceExist(handleAdResource(adResource));
    }

    public final AdResourceCode handleAdResource(String adResource) {
        try {
            return (AdResourceCode) JSON.parseObject(adResource, AdResourceCode.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean operateAdSwitch() {
        if (ConfigUtils.readBoolConfig("advertisement_operate_switch", true)) {
            return true;
        }
        KVPreferences.INSTANCE.remove("ad_resource_list");
        return false;
    }

    public final boolean takuAdSwitch() {
        boolean boolConfig = ConfigUtils.readBoolConfig("advertisement_taku_init_switch", true);
        Logger.e$default(Logger.INSTANCE, "TakuAdSwitch", "switch: " + boolConfig + ", sdk: " + Build.VERSION.SDK_INT, null, 4, null);
        return boolConfig;
    }

    public final void compareAdCache(@NotNull AdResourceCode data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            KVPreferences kVPreferences = KVPreferences.INSTANCE;
            String str = (String) kVPreferences.get("ad_resource_list", "");
            String jSONString = JSON.toJSONString(data);
            Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
            compareAdResource(jSONString, str);
            if (Intrinsics.areEqual(data, (AdResourceCode) JSON.parseObject(str, AdResourceCode.class))) {
                return;
            }
            kVPreferences.put("ad_resource_list", JSON.toJSONString(data));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
