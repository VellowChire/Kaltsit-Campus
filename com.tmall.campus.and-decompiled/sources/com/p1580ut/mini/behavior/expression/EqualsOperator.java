package com.p1580ut.mini.behavior.expression;

import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes8.dex */
class EqualsOperator extends BinaryOperator {
    @Override // com.p1580ut.mini.behavior.expression.BinaryOperator
    public String getOperatorSymbol() {
        return DinamicConstant.EQUAL_PREFIX;
    }

    @Override // com.p1580ut.mini.behavior.expression.BinaryOperator
    public boolean apply(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null) {
            obj = "";
        }
        if (obj2 == null) {
            obj2 = "";
        }
        if (obj instanceof String) {
            return ExpressionUtils.coerceToString(obj).equals(ExpressionUtils.coerceToString(obj2));
        }
        return false;
    }
}
