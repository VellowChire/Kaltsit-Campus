package com.byazt.ykw;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.byazt.p283bm.C7247i;
import com.byazt.p283bm.InterfaceC7249vf;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ykw.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 81, 63})
public class C10931a extends AbstractViewOnTouchListenerC8137t<CycleCountDownView> {

    /* JADX INFO: renamed from: fk */
    public String f49779fk;

    /* JADX INFO: renamed from: lz */
    public String f49780lz;

    /* JADX INFO: renamed from: st */
    public String f49781st;

    /* JADX INFO: renamed from: vf */
    public String f49782vf;

    public C10931a(@NonNull Context context) {
        super(context);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: mj, reason: merged with bridge method [inline-methods] */
    public CycleCountDownView mo29260vf() {
        return new CycleCountDownView(this.f35222a);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        super.mo27549vf(str, str2);
        str.hashCode();
        switch (str) {
            case "boxImage":
                ((CycleCountDownView) this.f35261i).setBoxImage(null);
                C7247i.m29957vf().m29959a().mo29972vf(this.f35252g, str2, new InterfaceC7249vf.vf() { // from class: com.byazt.ykw.a.1
                    @Override // com.byazt.p283bm.InterfaceC7249vf.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo27550vf(Bitmap bitmap) {
                        ((CycleCountDownView) C10931a.this.f35261i).setBoxImage(bitmap);
                    }
                });
                break;
            case "before":
                this.f49782vf = str2;
                break;
            case "finish":
                this.f49781st = str2;
                break;
            case "text":
                this.f49779fk = str2;
                break;
            case "after":
                this.f49780lz = str2;
                break;
            case "boxFinishImage":
                C7247i.m29957vf().m29959a().mo29972vf(this.f35252g, str2, new InterfaceC7249vf.vf() { // from class: com.byazt.ykw.a.2
                    @Override // com.byazt.p283bm.InterfaceC7249vf.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo27550vf(Bitmap bitmap) {
                        ((CycleCountDownView) C10931a.this.f35261i).setBoxFinish(bitmap);
                    }
                });
                break;
        }
        ((CycleCountDownView) this.f35261i).m53365vf(this.f49782vf, this.f49780lz, this.f49779fk, this.f49781st);
    }

    /* JADX INFO: renamed from: vf */
    public void m53369vf(int i, int i2, int i3, boolean z) {
        T t = this.f35261i;
        if (t != 0) {
            ((CycleCountDownView) t).m53364vf(i, i2, i3);
            ((CycleCountDownView) this.f35261i).setCanSkip(z);
            ((CycleCountDownView) this.f35261i).setClickable(z);
            ((CycleCountDownView) this.f35261i).setEnabled(z);
        }
    }
}
