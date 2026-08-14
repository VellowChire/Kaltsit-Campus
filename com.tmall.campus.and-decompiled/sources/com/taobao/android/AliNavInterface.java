package com.taobao.android;

import android.net.Uri;
import android.os.Bundle;
import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public interface AliNavInterface {
    Uri createPostUri(String str, JSONObject jSONObject);

    AliNavInterface forResult(int i);

    boolean toUri(Uri uri);

    boolean toUri(String str);

    AliNavInterface withCategory(String str);

    AliNavInterface withExtras(Bundle bundle);

    AliNavInterface withFlags(int i);
}
