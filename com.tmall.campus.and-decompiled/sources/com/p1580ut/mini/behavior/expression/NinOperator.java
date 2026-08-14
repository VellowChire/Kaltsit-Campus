package com.p1580ut.mini.behavior.expression;

/* JADX INFO: loaded from: classes8.dex */
class NinOperator extends InOperator {
    @Override // com.p1580ut.mini.behavior.expression.InOperator, com.p1580ut.mini.behavior.expression.BinaryOperator
    public String getOperatorSymbol() {
        return "!in";
    }

    @Override // com.p1580ut.mini.behavior.expression.InOperator, com.p1580ut.mini.behavior.expression.BinaryOperator
    public boolean apply(Object obj, Object obj2) {
        return !super.apply(obj, obj2);
    }
}
