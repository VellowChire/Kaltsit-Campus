package com.taobao.android.weex_ability;

import android.graphics.Typeface;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex_framework.MUSDKManager;
import com.taobao.android.weex_framework.MUSEnvironment;
import com.taobao.android.weex_framework.adapter.IMUSFontAdapter;

/* JADX INFO: loaded from: classes6.dex */
public class MUSFontAdapter implements IMUSFontAdapter {

    @Nullable
    private static JSONObject sCurrentFontConfig;
    private static final JSONObject sDefaultFontConfig;

    static {
        JSONObject jSONObject = new JSONObject();
        sDefaultFontConfig = jSONObject;
        jSONObject.put("alibabafont-bold", (Object) "iconfonts/AlibabaSans102_v1_TaoBao-Bd.ttf");
    }

    private static void updateFontConfig() {
        if (sCurrentFontConfig != null) {
            return;
        }
        try {
            sCurrentFontConfig = JSON.parseObject(MUSDKManager.getInstance().getWeexConfigAdapter().getConfig("alimuise", "font2021Config", ""));
        } catch (Throwable unused) {
        }
    }

    @NonNull
    private static JSONObject getConfig() {
        JSONObject jSONObject = sCurrentFontConfig;
        return jSONObject == null ? sDefaultFontConfig : jSONObject;
    }

    @Override // com.taobao.android.weex_framework.adapter.IMUSFontAdapter
    public Typeface readTypeface(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        updateFontConfig();
        return Typeface.createFromAsset(MUSEnvironment.getApplication().getAssets(), getConfig().getString(str.toLowerCase()));
    }

    @Override // com.taobao.android.weex_framework.adapter.IMUSFontAdapter
    public boolean interceptTypeface(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        updateFontConfig();
        return getConfig().containsKey(str.toLowerCase());
    }
}
