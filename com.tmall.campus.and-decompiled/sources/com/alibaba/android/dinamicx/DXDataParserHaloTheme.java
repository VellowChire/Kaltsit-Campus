package com.alibaba.android.dinamicx;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.android.utils.AssetsUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;

/* JADX INFO: loaded from: classes2.dex */
public class DXDataParserHaloTheme extends DXAbsDinamicDataParser {
    public static final String FILE_PATH = "fusion-theme.json";
    public JSONObject fusionTheme;

    public DXDataParserHaloTheme(Context context, String str) {
        this.fusionTheme = JSON.parseObject(AssetsUtil.getTemplate(context, TextUtils.isEmpty(str) ? FILE_PATH : str));
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        if (objArr != null && objArr.length != 0) {
            try {
                String string = objArr[0].toString();
                String string2 = objArr.length > 1 ? objArr[1].toString() : "";
                if (!string.contains(".")) {
                    string = "Core." + string;
                }
                String str = (String) getValueByKeys(this.fusionTheme, string, String.class);
                return TextUtils.isEmpty(str) ? string2 : str;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final <T> T getValueByKeys(JSONObject jSONObject, String str, Class<T> cls) {
        String[] strArrSplit = str.split("\\.");
        for (int i = 0; i < strArrSplit.length; i++) {
            try {
                if (i == strArrSplit.length - 1) {
                    return (T) jSONObject.getObject(strArrSplit[i], (Class) cls);
                }
                jSONObject = jSONObject.getJSONObject(strArrSplit[i]);
            } catch (Exception unused) {
            }
            return null;
        }
        return null;
    }
}
