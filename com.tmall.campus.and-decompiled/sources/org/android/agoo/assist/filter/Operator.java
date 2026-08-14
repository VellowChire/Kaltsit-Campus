package org.android.agoo.assist.filter;

import android.content.Context;
import org.android.agoo.assist.AssistCallback;

/* JADX INFO: loaded from: classes8.dex */
public abstract class Operator {
    public static Operator empty = new Operator() { // from class: org.android.agoo.assist.filter.Operator.1
        @Override // org.android.agoo.assist.filter.Operator
        public void onPayload(String str) {
        }

        @Override // org.android.agoo.assist.filter.Operator
        public void onRegister(AssistCallback assistCallback) {
        }

        @Override // org.android.agoo.assist.filter.Operator
        public void onToken(String str) {
        }
    };
    public Context context;

    @Deprecated
    public abstract void onPayload(String str);

    public abstract void onRegister(AssistCallback assistCallback);

    @Deprecated
    public abstract void onToken(String str);

    public void init(Context context) {
        this.context = context.getApplicationContext();
    }
}
