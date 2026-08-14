package com.tmall.campus.asr.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.idst.nui.AsrResult;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/asr/utils/Utils;", "", "()V", "getFullText", "", "asrResult", "Lcom/alibaba/idst/nui/AsrResult;", "campus_asr_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class Utils {

    @NotNull
    public static final Utils INSTANCE = new Utils();

    @Nullable
    public final String getFullText(@Nullable AsrResult asrResult) {
        if (asrResult == null) {
            return null;
        }
        String str = asrResult.asrResult;
        if (str == null || str.length() == 0) {
            return "";
        }
        try {
            JSONArray jSONArray = JSON.parseObject(str).getJSONObject("flash_result").getJSONArray("sentences");
            StringBuilder sb = new StringBuilder();
            int size = jSONArray.size();
            for (int i = 0; i < size; i++) {
                String string = jSONArray.getJSONObject(i).getString("text");
                if (string != null && string.length() != 0) {
                    sb.append(string);
                    if (i < jSONArray.size() - 1) {
                        sb.append(TextNode.PADDING_TEXT);
                    }
                }
            }
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
