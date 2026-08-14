package com.taobao.android.tbabilitykit.openurl;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.AliNavServiceFetcher;
import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;

/* JADX INFO: loaded from: classes6.dex */
public class JumpH5 implements IJumpNextPage {
    @Override // com.taobao.android.tbabilitykit.openurl.IJumpNextPage
    public void jumpNextPage(Context context, String str, JSONObject jSONObject, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String jSONString = jSONObject != null ? jSONObject.toJSONString() : null;
        if (TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_METHOD_POST.equals(str2)) {
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(jSONString)) {
                try {
                    bundle.putString(TAKOpenUrlAbilityImpl.KEY_H5_POST_DATA, Uri.encode(jSONString));
                } catch (Exception unused) {
                }
            }
            bundle.putBoolean(TAKOpenUrlAbilityImpl.KEY_OPEN_URL_H5_IS_POST_URL, true);
            AliNavServiceFetcher.getNavService().from(context).withExtras(bundle).toUri(AliNavServiceFetcher.getNavService().from(context).createPostUri(str, jSONObject));
            return;
        }
        AliNavServiceFetcher.getNavService().from(context).toUri(str);
    }
}
