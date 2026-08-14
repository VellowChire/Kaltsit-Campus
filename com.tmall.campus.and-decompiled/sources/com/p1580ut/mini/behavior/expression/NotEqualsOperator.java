package com.p1580ut.mini.behavior.expression;

/* JADX INFO: loaded from: classes8.dex */
class NotEqualsOperator extends EqualsOperator {
    @Override // com.p1580ut.mini.behavior.expression.EqualsOperator, com.p1580ut.mini.behavior.expression.BinaryOperator
    public String getOperatorSymbol() {
        return "!eq";
    }

    @Override // com.p1580ut.mini.behavior.expression.EqualsOperator, com.p1580ut.mini.behavior.expression.BinaryOperator
    public boolean apply(Object obj, Object obj2) {
        return !super.apply(obj, obj2);
    }
}
