package com.byazt.p648sd;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.byazt.p259aj.C6983a;
import com.byazt.p295cb.C7321l;
import com.byazt.p533my.C9038z;
import com.byazt.p669t.C10091vf;
import com.byazt.p669t.InterfaceC10086ju;
import com.byazt.p669t.InterfaceC10087l;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.sd.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, 120})
public class C9890mj extends C10091vf {

    /* JADX INFO: renamed from: vf */
    public static String f44583vf = "mj";

    @Override // com.byazt.p669t.C10091vf, com.byazt.p669t.InterfaceC10081dt
    /* JADX INFO: renamed from: vf */
    public InterfaceC10086ju mo47796vf(Context context) {
        return new InterfaceC10086ju(context) { // from class: com.byazt.sd.mj.1

            /* JADX INFO: renamed from: dt */
            public DialogInterface.OnClickListener f44585dt;

            /* JADX INFO: renamed from: i */
            public DialogInterface.OnClickListener f44586i;

            /* JADX INFO: renamed from: t */
            public C6983a.vf f44587t;

            /* JADX INFO: renamed from: vf */
            public final /* synthetic */ Context f44588vf;

            /* JADX INFO: renamed from: w */
            public DialogInterface.OnCancelListener f44589w;

            {
                this.f44588vf = context;
                this.f44587t = new C6983a.vf(context);
            }

            @Override // com.byazt.p669t.InterfaceC10086ju
            /* JADX INFO: renamed from: vf */
            public InterfaceC10086ju mo45771vf(CharSequence charSequence) {
                this.f44587t.m26759vf((String) charSequence);
                return this;
            }

            @Override // com.byazt.p669t.InterfaceC10086ju
            /* JADX INFO: renamed from: vf */
            public InterfaceC10086ju mo45773vf(String str) {
                this.f44587t.m26753a(str);
                return this;
            }

            @Override // com.byazt.p669t.InterfaceC10086ju
            /* JADX INFO: renamed from: vf */
            public InterfaceC10086ju mo45772vf(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
                this.f44587t.m26755t((String) charSequence);
                this.f44585dt = onClickListener;
                return this;
            }

            @Override // com.byazt.p669t.InterfaceC10086ju
            /* JADX INFO: renamed from: a */
            public InterfaceC10086ju mo45769a(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
                this.f44587t.m26754dt((String) charSequence);
                this.f44586i = onClickListener;
                return this;
            }

            @Override // com.byazt.p669t.InterfaceC10086ju
            /* JADX INFO: renamed from: vf */
            public InterfaceC10086ju mo45770vf(DialogInterface.OnCancelListener onCancelListener) {
                this.f44589w = onCancelListener;
                return this;
            }

            @Override // com.byazt.p669t.InterfaceC10086ju
            /* JADX INFO: renamed from: vf */
            public InterfaceC10086ju mo47800vf(boolean z) {
                this.f44587t.m26760vf(z);
                return this;
            }

            @Override // com.byazt.p669t.InterfaceC10086ju
            /* JADX INFO: renamed from: vf */
            public InterfaceC10087l mo45774vf() {
                this.f44587t.m26758vf(new C6983a.a() { // from class: com.byazt.sd.mj.1.1
                    @Override // com.byazt.p259aj.C6983a.a
                    /* JADX INFO: renamed from: vf */
                    public void mo26744vf(DialogInterface dialogInterface) {
                        if (AnonymousClass1.this.f44585dt != null) {
                            AnonymousClass1.this.f44585dt.onClick(dialogInterface, -1);
                        }
                    }

                    @Override // com.byazt.p259aj.C6983a.a
                    /* JADX INFO: renamed from: a */
                    public void mo26742a(DialogInterface dialogInterface) {
                        if (AnonymousClass1.this.f44586i != null) {
                            AnonymousClass1.this.f44586i.onClick(dialogInterface, -2);
                        }
                    }

                    @Override // com.byazt.p259aj.C6983a.a
                    /* JADX INFO: renamed from: t */
                    public void mo26743t(DialogInterface dialogInterface) {
                        if (AnonymousClass1.this.f44589w == null || dialogInterface == null) {
                            return;
                        }
                        AnonymousClass1.this.f44589w.onCancel(dialogInterface);
                    }
                });
                C9038z.m42501vf(C9890mj.f44583vf, "getThemedAlertDlgBuilder", null);
                this.f44587t.m26756vf(3);
                return new vf(C7321l.m30812t().mo39043a(this.f44587t.m26761vf()));
            }
        };
    }

    /* JADX INFO: renamed from: com.byazt.sd.mj$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD})
    public static class vf implements InterfaceC10087l {

        /* JADX INFO: renamed from: vf */
        public Dialog f44591vf;

        public vf(Dialog dialog) {
            if (dialog != null) {
                this.f44591vf = dialog;
                mo45776vf();
            }
        }

        @Override // com.byazt.p669t.InterfaceC10087l
        /* JADX INFO: renamed from: vf */
        public void mo45776vf() {
            Dialog dialog = this.f44591vf;
            if (dialog != null) {
                dialog.show();
            }
        }

        @Override // com.byazt.p669t.InterfaceC10087l
        /* JADX INFO: renamed from: a */
        public boolean mo45775a() {
            Dialog dialog = this.f44591vf;
            if (dialog != null) {
                return dialog.isShowing();
            }
            return false;
        }
    }
}
