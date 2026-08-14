package com.taobao.android.dinamicx.parser;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.android.dinamic.Dinamic;
import com.taobao.android.dinamic.expression.parser.AbsDinamicDataParser;

/* JADX INFO: loaded from: classes6.dex */
public class LocalImageParser extends AbsDinamicDataParser {
    public static final String TAG = "LocalImageParser";

    @Override // com.taobao.android.dinamic.expression.parser.AbsDinamicDataParser, com.taobao.android.dinamic.expression.parser.DinamicDataParser
    public Object parser(String str, Object obj) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Context context = Dinamic.getContext();
        int drawableId = getDrawableId(Dinamic.getContext(), str);
        if (drawableId == 0) {
            return null;
        }
        return context.getDrawable(drawableId);
    }

    public int getDrawableId(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return context.getResources().getIdentifier(str, "drawable", context.getPackageName());
        } catch (Exception e) {
            Log.e(TAG, "Get layout parser exception", e);
            return 0;
        }
    }
}
