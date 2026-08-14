package com.xiaomi.push;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: com.xiaomi.push.x */
/* JADX INFO: loaded from: classes8.dex */
public final class C24530x extends AbstractRunnableC24529w {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Runnable f78176a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24530x(Context context, File file, Runnable runnable) {
        super(context, file, null);
        this.f78176a = runnable;
    }

    @Override // com.xiaomi.push.AbstractRunnableC24529w
    /* JADX INFO: renamed from: a */
    public void mo86366a(Context context) {
        Runnable runnable = this.f78176a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
