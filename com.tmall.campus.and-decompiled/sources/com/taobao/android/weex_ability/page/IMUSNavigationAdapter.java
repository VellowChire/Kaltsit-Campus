package com.taobao.android.weex_ability.page;

import android.view.Menu;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex_framework.MUSInstance;

/* JADX INFO: loaded from: classes6.dex */
public abstract class IMUSNavigationAdapter {

    public interface OnItemClickListener {
        void onClick(int i);
    }

    public abstract AliMSNavigationError getHeight(MUSInstance mUSInstance);

    public abstract AliMSNavigationError getStatusBarHeight(MUSInstance mUSInstance);

    public abstract AliMSNavigationError hasMenu(MUSInstance mUSInstance, JSONObject jSONObject);

    public abstract AliMSNavigationError hide(MUSInstance mUSInstance, JSONObject jSONObject);

    public abstract boolean onCreateOptionsMenu(MUSInstance mUSInstance, Menu menu);

    public abstract AliMSNavigationError setBadgeStyle(MUSInstance mUSInstance, JSONObject jSONObject);

    public abstract AliMSNavigationError setLeftItem(MUSInstance mUSInstance, JSONObject jSONObject, OnItemClickListener onItemClickListener);

    public abstract AliMSNavigationError setMoreItem(MUSInstance mUSInstance, JSONObject jSONObject, OnItemClickListener onItemClickListener);

    public abstract AliMSNavigationError setRightItem(MUSInstance mUSInstance, JSONObject jSONObject, OnItemClickListener onItemClickListener);

    public abstract AliMSNavigationError setStyle(MUSInstance mUSInstance, JSONObject jSONObject);

    public abstract AliMSNavigationError setTitle(MUSInstance mUSInstance, JSONObject jSONObject);

    public abstract AliMSNavigationError setTransparent(MUSInstance mUSInstance, JSONObject jSONObject);

    public abstract AliMSNavigationError show(MUSInstance mUSInstance, JSONObject jSONObject);

    public AliMSNavigationError showMenu(MUSInstance mUSInstance, JSONObject jSONObject) {
        return new AliMSNavigationError("WX_NOT_SUPPORTED", "Only Taobao app support showMenu(), check implement in TBNavBarAdapter");
    }
}
