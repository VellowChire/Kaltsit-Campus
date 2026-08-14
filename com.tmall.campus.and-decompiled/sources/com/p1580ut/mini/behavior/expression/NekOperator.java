package com.p1580ut.mini.behavior.expression;

/* JADX INFO: loaded from: classes8.dex */
class NekOperator extends EkOperator {
    @Override // com.p1580ut.mini.behavior.expression.EkOperator, com.p1580ut.mini.behavior.expression.BinaryOperator
    public String getOperatorSymbol() {
        return "!ek";
    }

    @Override // com.p1580ut.mini.behavior.expression.EkOperator, com.p1580ut.mini.behavior.expression.BinaryOperator
    public boolean apply(Object obj, Object obj2) {
        return !super.apply(obj, obj2);
    }
}
