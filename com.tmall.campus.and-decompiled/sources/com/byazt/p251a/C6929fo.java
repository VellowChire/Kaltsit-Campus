package com.byazt.p251a;

import android.content.Context;
import android.content.Intent;
import com.byazt.p425hx.C8187vf;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.a.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 63, 88})
public class C6929fo extends AbstractC6936vf {
    public C6929fo(Context context, C8187vf c8187vf, String str) {
        super(context, c8187vf, str);
    }

    @Override // com.byazt.p251a.InterfaceC6931i
    /* JADX INFO: renamed from: a */
    public Intent mo26484a() {
        Intent intent = new Intent("com.android.filemanager.FILE_OPEN");
        intent.putExtra("FilePathToBeOpenAfterScan", this.f28120t);
        intent.putExtra("com.iqoo.secure", true);
        intent.putExtra("OpenParentAndLocationDestFile", true);
        intent.addFlags(268435456);
        intent.addFlags(32768);
        intent.addFlags(1073741824);
        return intent;
    }
}
