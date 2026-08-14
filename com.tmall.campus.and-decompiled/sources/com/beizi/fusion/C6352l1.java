package com.beizi.fusion;

import android.view.View;
import com.beizi.fusion.InterfaceC6307jc;
import com.beizi.fusion.InterfaceC6812z9;

/* JADX INFO: renamed from: com.beizi.fusion.l1 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6352l1 extends C6269i1 implements InterfaceC6307jc {
    @Override // com.beizi.fusion.C6269i1, com.beizi.fusion.AbstractC6110ca
    /* JADX INFO: renamed from: a */
    public C6784y9 mo20436a() {
        return new C6493pe();
    }

    @Override // com.beizi.fusion.AbstractC6305ja, com.beizi.fusion.InterfaceC6196fc
    /* JADX INFO: renamed from: a */
    public void mo20514a(View view, int i) {
        InterfaceC6307jc.a aVar = this.f23361e;
        if (aVar != null) {
            int iM22414b = aVar.m22414b();
            if (iM22414b == 0) {
                m22632a(view, Integer.valueOf(i));
                return;
            }
            if (!AbstractC6500pl.m23798a(this.f23361e.m22412a())) {
                m22632a(view, Integer.valueOf(i));
                return;
            }
            if (iM22414b == 1) {
                super.mo20514a(view, i);
            } else if (iM22414b == 2) {
                this.f23357a.mo23767a(InterfaceC6812z9.a.REWARD_TO_PRIVILEGE, view, Integer.valueOf(i));
            } else if (iM22414b == 3) {
                this.f23357a.mo23767a(InterfaceC6812z9.a.REWARD_TO_END_CARD, view, Integer.valueOf(i));
            } else if (iM22414b == 4) {
                this.f23357a.mo23767a(InterfaceC6812z9.a.AD_CLOSE, view, Integer.valueOf(i));
            } else if (iM22414b == 5) {
                this.f23357a.mo23767a(InterfaceC6812z9.a.REWARD_TO_RETAIN, view, Integer.valueOf(i));
            }
            this.f23361e.m22417e();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m22632a(View view, Integer num) {
        InterfaceC6307jc.a aVar = this.f23361e;
        if (aVar != null) {
            if (aVar.m22415c()) {
                this.f23357a.mo23767a(InterfaceC6812z9.a.REWARD_TO_END_CARD, view, num);
                return;
            } else {
                if (this.f23361e.m22416d()) {
                    this.f23357a.mo23767a(InterfaceC6812z9.a.REWARD_PRIMARY_CLOSE, view, num);
                    return;
                }
                return;
            }
        }
        this.f23357a.mo23767a(InterfaceC6812z9.a.REWARD_PRIMARY_CLOSE, view, num);
    }

    @Override // com.beizi.fusion.InterfaceC6307jc
    /* JADX INFO: renamed from: a */
    public void mo22411a(InterfaceC6307jc.a aVar) {
        this.f23361e = aVar;
    }
}
