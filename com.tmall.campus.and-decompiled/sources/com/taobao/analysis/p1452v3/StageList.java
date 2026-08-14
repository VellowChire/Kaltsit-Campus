package com.taobao.analysis.p1452v3;

import android.text.TextUtils;
import com.taobao.opentracing.impl.Utils;
import java.util.concurrent.CopyOnWriteArrayList;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
class StageList extends CopyOnWriteArrayList<FalcoStageImpl> {
    @Override // java.util.concurrent.CopyOnWriteArrayList
    public String toString() {
        try {
            StringBuilder sb = new StringBuilder();
            for (FalcoStageImpl falcoStageImpl : this) {
                if (falcoStageImpl.startTime > 0) {
                    if (sb.length() > 0) {
                        sb.append(SymbolExpUtil.SYMBOL_COMMA);
                    }
                    sb.append(falcoStageImpl.name());
                    sb.append("=");
                    sb.append(falcoStageImpl.startTime);
                    sb.append(SymbolExpUtil.SYMBOL_COLON);
                    sb.append(falcoStageImpl.duration);
                    sb.append(SymbolExpUtil.SYMBOL_COLON);
                    sb.append(!TextUtils.isEmpty(falcoStageImpl.errorCode) ? Utils.urlEncode(falcoStageImpl.errorCode) : "");
                }
            }
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        }
    }
}
