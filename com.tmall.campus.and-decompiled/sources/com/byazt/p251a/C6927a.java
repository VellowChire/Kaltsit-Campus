package com.byazt.p251a;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.RequiresApi;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.a.a */
/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(api = 26)
@InterfaceC10114vf(m49241vf = {0, 1, 63, 63})
public class C6927a extends AbstractC6936vf {
    public C6927a(Context context) {
        super(context, null, null);
    }

    @Override // com.byazt.p251a.InterfaceC6931i
    /* JADX INFO: renamed from: a */
    public Intent mo26484a() {
        Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + this.f28121vf.getPackageName()));
        intent.addFlags(1073741824);
        intent.addFlags(8388608);
        intent.addFlags(268435456);
        return intent;
    }
}
