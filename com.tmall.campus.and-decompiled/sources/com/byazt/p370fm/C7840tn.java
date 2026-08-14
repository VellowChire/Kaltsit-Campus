package com.byazt.p370fm;

import android.os.Looper;
import android.view.View;
import com.byazt.p575oy.C9400jq;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p702um.ThemeStatusBroadcastReceiver;
import com.byazt.p762xc.AbstractC10659vf;
import com.byazt.p762xc.C10651h;
import com.byazt.p762xc.C10653ju;
import com.byazt.p762xc.InterfaceC10656mj;
import com.byazt.p762xc.InterfaceC10658t;

/* JADX INFO: renamed from: com.byazt.fm.tn */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, 86})
public class C7840tn extends AbstractC10659vf<BackupView> {

    /* JADX INFO: renamed from: a */
    public View f33603a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC10658t f33604dt;

    /* JADX INFO: renamed from: i */
    public InterfaceC10656mj f33605i;

    /* JADX INFO: renamed from: t */
    public ThemeStatusBroadcastReceiver f33606t;

    /* JADX INFO: renamed from: vf */
    public BackupView f33607vf;

    /* JADX INFO: renamed from: w */
    public C10653ju f33608w;

    public C7840tn(View view, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, C10653ju c10653ju) {
        this.f33603a = view;
        this.f33606t = themeStatusBroadcastReceiver;
        this.f33608w = c10653ju;
    }

    @Override // com.byazt.p762xc.InterfaceC10648dt
    /* JADX INFO: renamed from: vf */
    public void mo34607vf(InterfaceC10656mj interfaceC10656mj) {
        this.f33605i = interfaceC10656mj;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m34603a();
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.fm.tn.1
                @Override // java.lang.Runnable
                public void run() {
                    C7840tn.this.m34603a();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m34603a() {
        InterfaceC10658t interfaceC10658t = this.f33604dt;
        if (interfaceC10658t == null || !interfaceC10658t.mo34597vf((NativeExpressView) this.f33603a, 0)) {
            this.f33605i.mo30413vf(107, (String) null);
            return;
        }
        this.f33608w.m52006mj().mo34480fo();
        BackupView backupView = (BackupView) this.f33603a.findViewWithTag("tt_express_backup_fl_tag_26");
        this.f33607vf = backupView;
        if (backupView != null) {
            backupView.setThemeChangeReceiver(this.f33606t);
            C10651h c10651h = new C10651h();
            BackupView backupView2 = this.f33607vf;
            float realWidth = backupView2 == null ? 0.0f : backupView2.getRealWidth();
            BackupView backupView3 = this.f33607vf;
            float realHeight = backupView3 != null ? backupView3.getRealHeight() : 0.0f;
            c10651h.m51985vf(true);
            c10651h.m51980vf(realWidth);
            c10651h.m51960a(realHeight);
            this.f33605i.mo30414vf(this.f33607vf, c10651h);
            return;
        }
        this.f33605i.mo30413vf(107, (String) null);
    }

    @Override // com.byazt.p762xc.InterfaceC10648dt
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public BackupView mo34605mj() {
        return this.f33607vf;
    }

    @Override // com.byazt.p762xc.AbstractC10659vf
    /* JADX INFO: renamed from: vf */
    public void mo34608vf(InterfaceC10658t interfaceC10658t) {
        this.f33604dt = interfaceC10658t;
    }
}
