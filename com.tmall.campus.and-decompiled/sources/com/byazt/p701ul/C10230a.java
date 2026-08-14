package com.byazt.p701ul;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.byazt.fim.C7777vf;
import com.byazt.hwf.InterfaceC8180t;
import com.byazt.p639ru.AbstractC9846t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.InterfaceC10159a;
import com.byazt.p688tw.InterfaceC10168mj;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.ul.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 207, 63})
public class C10230a extends AbstractC9846t {

    /* JADX INFO: renamed from: vf */
    public InterfaceC10159a f46226vf;

    public C10230a(Activity activity, Map<String, Object> map, InterfaceC8180t interfaceC8180t) {
        if (interfaceC8180t == null || activity == null) {
            return;
        }
        if (map != null) {
            this.f46226vf = interfaceC8180t.mo31597vf(activity, map);
        } else {
            this.f46226vf = interfaceC8180t.mo31596vf(activity);
        }
    }

    public C10230a(InterfaceC10159a interfaceC10159a) {
        this.f46226vf = interfaceC10159a;
    }

    @Override // com.byazt.p639ru.AbstractC9846t
    public void showDislikeDialog() {
        InterfaceC10159a interfaceC10159a = this.f46226vf;
        if (interfaceC10159a != null) {
            interfaceC10159a.mo31605vf();
        }
    }

    @Override // com.byazt.p639ru.AbstractC9846t
    public void setDislikeCallback(final C7777vf c7777vf) {
        InterfaceC10159a interfaceC10159a = this.f46226vf;
        if (interfaceC10159a != null) {
            interfaceC10159a.mo31606vf(new InterfaceC10168mj() { // from class: com.byazt.ul.a.1
                @Override // com.byazt.p688tw.InterfaceC10168mj
                /* JADX INFO: renamed from: vf */
                public void mo49588vf(int i, @Nullable String str) {
                    C7777vf c7777vf2 = c7777vf;
                    if (c7777vf2 != null) {
                        c7777vf2.m34286vf(i, str);
                    }
                }

                @Override // com.byazt.p688tw.InterfaceC10168mj
                /* JADX INFO: renamed from: vf */
                public void mo49587vf() {
                    C7777vf c7777vf2 = c7777vf;
                    if (c7777vf2 != null) {
                        c7777vf2.m34285vf();
                    }
                }

                @Override // com.byazt.p688tw.InterfaceC10168mj
                /* JADX INFO: renamed from: a */
                public void mo49586a() {
                    C7777vf c7777vf2 = c7777vf;
                    if (c7777vf2 != null) {
                        c7777vf2.m34284a();
                    }
                }
            });
        }
    }
}
