package com.huawei.agconnect.config.p841a;

import android.content.Context;
import com.huawei.agconnect.config.LazyInputStream;
import java.io.InputStream;

/* JADX INFO: renamed from: com.huawei.agconnect.config.a.b */
/* JADX INFO: loaded from: classes4.dex */
public class C12435b extends LazyInputStream {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ InputStream f52770a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12435b(Context context, InputStream inputStream) {
        super(context);
        this.f52770a = inputStream;
    }

    @Override // com.huawei.agconnect.config.LazyInputStream
    public InputStream get(Context context) {
        return this.f52770a;
    }
}
