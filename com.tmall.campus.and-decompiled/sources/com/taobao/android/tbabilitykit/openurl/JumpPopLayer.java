package com.taobao.android.tbabilitykit.openurl;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.AliNavServiceFetcher;
import com.taobao.android.AliNavServiceInterface;

/* JADX INFO: loaded from: classes6.dex */
public class JumpPopLayer implements IJumpNextPage {
    @Override // com.taobao.android.tbabilitykit.openurl.IJumpNextPage
    public void jumpNextPage(Context context, String str, JSONObject jSONObject, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Uri uri = Uri.parse(str);
        try {
            AliNavServiceInterface navService = AliNavServiceFetcher.getNavService();
            if (navService != null) {
                navService.from(context).toUri(uri);
            }
        } catch (Throwable unused) {
        }
    }
}
