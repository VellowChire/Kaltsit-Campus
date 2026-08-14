package com.p1580ut.mini.behavior.expression;

/* JADX INFO: loaded from: classes8.dex */
class EkOperator extends BinaryOperator {
    @Override // com.p1580ut.mini.behavior.expression.BinaryOperator
    public boolean apply(Object obj, Object obj2) {
        return obj != null;
    }

    @Override // com.p1580ut.mini.behavior.expression.BinaryOperator
    public String getOperatorSymbol() {
        return "ek";
    }
}
