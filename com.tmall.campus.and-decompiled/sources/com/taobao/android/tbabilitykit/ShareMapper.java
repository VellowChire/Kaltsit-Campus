package com.taobao.android.tbabilitykit;

import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.fastjson.JSONObject;
import com.taobao.accs.common.Constants;
import com.taobao.android.abilitykit.mega.Mapper;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ShareMapper.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ShareMapper implements Mapper {
    @Override // com.taobao.android.abilitykit.mega.Mapper
    @NotNull
    public ExecuteResult convertResultWithAsyncCall(@NotNull ExecuteResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return result;
    }

    @Override // com.taobao.android.abilitykit.mega.Mapper
    @NotNull
    public ExecuteResult convertResultWithSyncCall(@NotNull ExecuteResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return result;
    }

    @Override // com.taobao.android.abilitykit.mega.Mapper
    @Nullable
    public JSONObject convertParams(@Nullable JSONObject jSONObject) {
        if (jSONObject != null) {
            replaceKey(jSONObject, Constants.KEY_BUSINESSID, "businessID");
            replaceKey(jSONObject, XQRichTextView.IMAGE_URL, "imageURL");
        }
        return jSONObject;
    }

    private final void replaceKey(JSONObject jSONObject, String str, String str2) {
        jSONObject.put(str2, jSONObject.get(str));
        jSONObject.remove(str);
    }
}
