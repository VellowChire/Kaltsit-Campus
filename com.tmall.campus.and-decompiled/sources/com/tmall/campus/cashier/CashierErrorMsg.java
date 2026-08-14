package com.tmall.campus.cashier;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.configcenter.Configuration;
import com.tmall.campus.configcenter.IConfigListener;
import com.tmall.campus.utils.Base64Utils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CashierErrorMsg.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/cashier/CashierErrorMsg;", "Lcom/tmall/campus/configcenter/IConfigListener;", "", "init", "()V", "", "errorCode", "defaultTips", "getMsg", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", WeexContainerFragment.KEY_CONFIG, "value", "onConfigChanged", "(Ljava/lang/String;Ljava/lang/String;)V", "parseToastMap", "(Ljava/lang/String;)V", "", "toastMap", "Ljava/util/Map;", "<init>", "campus_cashier_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CashierErrorMsg implements IConfigListener {

    @NotNull
    public static final CashierErrorMsg INSTANCE = new CashierErrorMsg();

    @Nullable
    public static volatile Map<String, String> toastMap;

    public final void init() {
        parseToastMap(ConfigUtils.readStringConfig("cashier_error_toast", ""));
        Configuration.INSTANCE.observe("cashier_error_toast", this);
    }

    public final void parseToastMap(String config) {
        if (config == null || config.length() == 0) {
            toastMap = null;
            return;
        }
        try {
            toastMap = (Map) JSON.parseObject(Base64Utils.INSTANCE.decodeToString(config), new TypeReference<Map<String, ? extends String>>() { // from class: com.tmall.campus.cashier.CashierErrorMsg.parseToastMap.1
            }, new Feature[0]);
        } catch (Exception e) {
            e.printStackTrace();
            toastMap = null;
        }
    }

    @Nullable
    public final String getMsg(@Nullable String errorCode, @Nullable String defaultTips) {
        Map<String, String> map = toastMap;
        if (map != null && map.containsKey(errorCode)) {
            Map<String, String> map2 = toastMap;
            if (map2 != null) {
                return map2.get(errorCode);
            }
        } else {
            if (defaultTips != null && defaultTips.length() != 0) {
                return defaultTips;
            }
            Map<String, String> map3 = toastMap;
            if (map3 != null) {
                return map3.get("ELSE");
            }
        }
        return null;
    }

    @Override // com.tmall.campus.configcenter.IConfigListener
    public void onConfigChanged(@NotNull String config, @Nullable String value) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config, "cashier_error_toast")) {
            parseToastMap(value);
        }
    }
}
