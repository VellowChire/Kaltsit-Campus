package org.android.agoo.assist.filter.operator;

import org.android.agoo.assist.AssistCallback;
import org.android.agoo.assist.filter.Operator;

/* JADX INFO: loaded from: classes8.dex */
public class HonorOperator extends Operator {
    @Override // org.android.agoo.assist.filter.Operator
    public void onPayload(String str) {
    }

    @Override // org.android.agoo.assist.filter.Operator
    public void onToken(String str) {
    }

    @Override // org.android.agoo.assist.filter.Operator
    public void onRegister(AssistCallback assistCallback) {
        assistCallback.onRegisterHonor(this.context);
    }
}
