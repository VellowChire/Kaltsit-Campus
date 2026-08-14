package com.taobao.android.weex_ability.page;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex_framework.util.MUSLog;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MSNavBarAdapter extends IMUSNavigationAdapter implements IActivityNavBarSetter {
    private static final String TAG = "WXNavBarAdapter";
    private FragmentActivity mActivity;

    @Override // com.taobao.android.weex_ability.page.IActivityNavBarSetter
    public boolean pop(String str) {
        return false;
    }

    public abstract void push(Activity activity, String str, JSONObject jSONObject);

    public MSNavBarAdapter(FragmentActivity fragmentActivity) {
        this.mActivity = fragmentActivity;
    }

    @Override // com.taobao.android.weex_ability.page.IActivityNavBarSetter
    public boolean push(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            JSONObject object = JSON.parseObject(str);
            String string = object.getString("url");
            if (TextUtils.isEmpty(string)) {
                return true;
            }
            Uri uri = Uri.parse(string);
            String scheme = uri.getScheme();
            Uri.Builder builderBuildUpon = uri.buildUpon();
            if (!TextUtils.equals(scheme, "http") && !TextUtils.equals(scheme, "https")) {
                builderBuildUpon.scheme("http");
            }
            push(getFragmentActivity(), string, object);
            return true;
        } catch (Exception e) {
            MUSLog.m78527e(TAG, e);
            return true;
        }
    }

    public void destroy() {
        this.mActivity = null;
    }

    public FragmentActivity getFragmentActivity() {
        return this.mActivity;
    }
}
