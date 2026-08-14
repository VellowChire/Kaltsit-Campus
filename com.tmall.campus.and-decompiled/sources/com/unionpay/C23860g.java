package com.unionpay;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.ubixnow.ooooo.o0OO000;
import com.unionpay.utils.C23892b;
import com.unionpay.utils.UPUtils;
import java.util.ArrayList;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.unionpay.g */
/* JADX INFO: loaded from: classes8.dex */
public final class C23860g {

    /* JADX INFO: renamed from: c */
    private IUnionCallback f75414c;

    /* JADX INFO: renamed from: a */
    private Handler f75412a = null;

    /* JADX INFO: renamed from: b */
    private volatile boolean f75413b = false;

    /* JADX INFO: renamed from: d */
    private final Handler.Callback f75415d = new C23861h(this);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public ArrayList m83220a(Context context, String str, String str2) {
        ArrayList arrayListM83279b = null;
        try {
            String strM83269a = C23892b.m83269a(str, str2);
            if (!TextUtils.isEmpty(strM83269a)) {
                if (this.f75414c != null && !this.f75413b) {
                    arrayListM83279b = C23892b.m83279b(context, strM83269a);
                }
                UPUtils.m83257a(context, str, "direct_configs");
                UPUtils.m83257a(context, str2, "direct_mode");
            }
        } catch (Exception unused) {
        }
        return arrayListM83279b;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m83224c(C23860g c23860g) {
        c23860g.f75413b = true;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m83226a(Context context, String str, String str2, IUnionCallback iUnionCallback, boolean z) {
        String strM83263d = UPUtils.m83263d(C23892b.m83266a(str));
        this.f75413b = z;
        this.f75414c = iUnionCallback;
        if (this.f75412a == null) {
            this.f75412a = new Handler(this.f75415d);
        }
        if (!TextUtils.isEmpty(strM83263d)) {
            Executors.newSingleThreadExecutor().execute(new RunnableC23862i(this, strM83263d, str2, context, str, iUnionCallback));
        } else {
            if (z || iUnionCallback == null) {
                return;
            }
            iUnionCallback.onError(o0OO000.OooO0OO.OooO0oo, "unknown error");
            this.f75413b = true;
        }
    }
}
