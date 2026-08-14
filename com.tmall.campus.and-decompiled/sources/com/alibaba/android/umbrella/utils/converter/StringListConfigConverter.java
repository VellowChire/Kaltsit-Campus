package com.alibaba.android.umbrella.utils.converter;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.android.umbrella.utils.IConfigItemConverter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class StringListConfigConverter implements IConfigItemConverter<List<String>> {
    @Override // com.alibaba.android.umbrella.utils.IConfigItemConverter
    @NonNull
    public List<String> convert(String str) {
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        String[] strArrSplit = str.split(SymbolExpUtil.SYMBOL_COMMA);
        if (strArrSplit.length == 0) {
            return Collections.emptyList();
        }
        return Arrays.asList(strArrSplit);
    }
}
