package com.taobao.android.dinamic.expression.parser.resolver;

import android.text.TextUtils;
import android.util.Log;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
class ListValueResolver implements ValueResolver {
    @Override // com.taobao.android.dinamic.expression.parser.resolver.ValueResolver
    public boolean canResolve(Object obj, Class<?> cls, String str) {
        return obj instanceof List;
    }

    @Override // com.taobao.android.dinamic.expression.parser.resolver.ValueResolver
    public Object resolve(Object obj, Class<?> cls, String str) {
        List list = (List) obj;
        try {
            if (!TextUtils.isEmpty(str) && list != null && list.size() > 0) {
                return list.get(Integer.parseInt(str));
            }
            return null;
        } catch (Exception e) {
            Log.w("ListValueResolver", e.getMessage());
            return null;
        }
    }
}
