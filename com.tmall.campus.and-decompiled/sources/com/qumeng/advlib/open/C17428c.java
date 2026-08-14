package com.qumeng.advlib.open;

import android.content.Context;
import android.text.TextUtils;
import com.qumeng.advlib.open.AliCheatParams;
import com.qumeng.advlib.open.oaid.InterfaceC17429a;
import com.qumeng.advlib.open.oaid.InterfaceC17430b;
import com.qumeng.advlib.open.oaid.qma.C17439d;
import com.qumeng.advlib.open.oaid.qma.C17440e;

/* JADX INFO: renamed from: com.qumeng.advlib.open.c */
/* JADX INFO: loaded from: classes6.dex */
public class C17428c {

    /* JADX INFO: renamed from: a */
    private static String f64929a = "";

    /* JADX INFO: renamed from: a */
    public static void m76410a(Context context, AliCheatParams.IListener iListener) {
        if (!TextUtils.isEmpty(f64929a)) {
            if (iListener != null) {
                iListener.onSuccess(f64929a);
                return;
            }
            return;
        }
        InterfaceC17430b interfaceC17430bM76453a = C17440e.m76453a(context);
        if (!(interfaceC17430bM76453a instanceof C17439d)) {
            interfaceC17430bM76453a.mo76411a(new a(iListener));
        } else if (iListener != null) {
            iListener.onError(new Exception("not support"));
        }
    }

    /* JADX INFO: renamed from: com.qumeng.advlib.open.c$a */
    public class a implements InterfaceC17429a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AliCheatParams.IListener f64930a;

        public a(AliCheatParams.IListener iListener) {
            this.f64930a = iListener;
        }

        @Override // com.qumeng.advlib.open.oaid.InterfaceC17429a
        /* JADX INFO: renamed from: a */
        public void mo76408a(String str) {
            String unused = C17428c.f64929a = str;
            try {
                AliCheatParams.IListener iListener = this.f64930a;
                if (iListener != null) {
                    iListener.onSuccess(str);
                }
            } catch (Throwable unused2) {
            }
        }

        @Override // com.qumeng.advlib.open.oaid.InterfaceC17429a
        /* JADX INFO: renamed from: a */
        public void mo76407a(Exception exc) {
            try {
                AliCheatParams.IListener iListener = this.f64930a;
                if (iListener != null) {
                    iListener.onError(exc);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
