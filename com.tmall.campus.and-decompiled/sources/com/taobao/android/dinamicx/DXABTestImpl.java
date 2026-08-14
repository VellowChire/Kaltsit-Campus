package com.taobao.android.dinamicx;

import android.text.TextUtils;
import com.alibaba.ut.abtest.UTABTest;
import com.alibaba.ut.abtest.Variation;
import com.alibaba.ut.abtest.VariationSet;
import com.taobao.android.dinamicx.widget.IDXAbTestInterface;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXABTestImpl implements IDXAbTestInterface {
    @Override // com.taobao.android.dinamicx.widget.IDXAbTestInterface
    public Map<String, Object> getClientABInfo(String str, String str2) {
        VariationSet<Variation> variationSetActivate;
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (variationSetActivate = UTABTest.activate(str, str2)) != null && (r4 = variationSetActivate.iterator()) != null) {
            for (Variation variation : variationSetActivate) {
                map.put(variation.getName(), variation.getValue((Object) null));
            }
        }
        return map;
    }
}
