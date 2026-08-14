package com.byazt.p460jh;

import android.app.Activity;
import android.content.Context;
import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p756ww.InterfaceC10566g;
import com.byazt.p756ww.InterfaceC10574ot;

/* JADX INFO: renamed from: com.byazt.jh.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 774, 63})
public class C8522a implements InterfaceC10566g {

    /* JADX INFO: renamed from: vf */
    public InterfaceC10574ot f37500vf;

    @Override // com.byazt.p756ww.InterfaceC10566g
    /* JADX INFO: renamed from: vf */
    public void mo39040vf(@NonNull Activity activity, @NonNull String[] strArr, InterfaceC10574ot interfaceC10574ot) {
        this.f37500vf = interfaceC10574ot;
        activity.requestPermissions(strArr, 1);
    }

    @Override // com.byazt.p756ww.InterfaceC10566g
    /* JADX INFO: renamed from: vf */
    public boolean mo39041vf(@Nullable Context context, @NonNull String str) {
        return (context == null || str == null || context.checkPermission(str, Process.myPid(), Process.myUid()) != 0) ? false : true;
    }

    @Override // com.byazt.p756ww.InterfaceC10566g
    /* JADX INFO: renamed from: vf */
    public void mo39039vf(@NonNull Activity activity, int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        InterfaceC10574ot interfaceC10574ot;
        if (iArr.length <= 0 || (interfaceC10574ot = this.f37500vf) == null) {
            return;
        }
        int i2 = iArr[0];
        if (i2 == -1) {
            interfaceC10574ot.mo30783vf(strArr[0]);
        } else if (i2 == 0) {
            interfaceC10574ot.mo30782vf();
        }
    }
}
