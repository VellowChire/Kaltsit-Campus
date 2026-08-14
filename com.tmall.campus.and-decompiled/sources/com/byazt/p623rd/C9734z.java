package com.byazt.p623rd;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.Window;
import android.view.WindowManager;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p703uo.AlertDialogC10240fo;
import com.byazt.p817zn.C11124i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.byazt.rd.z */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C9734z {

    /* JADX INFO: renamed from: com.byazt.rd.z$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FFMPEG_LOG_LEVEL})
    public static class vf implements DialogInterface {
        private vf() {
        }

        @Override // android.content.DialogInterface
        public void cancel() {
        }

        @Override // android.content.DialogInterface
        public void dismiss() {
        }
    }

    /* JADX INFO: renamed from: vf */
    private static AlertDialog m46956vf(Activity activity, final C9731vf c9731vf) {
        return new AlertDialogC10240fo(activity).m49984vf(c9731vf.f43796vf).m49978a(c9731vf.f43792a).m49980t(c9731vf.f43795t).m49979dt(c9731vf.f43793dt).m49982vf(c9731vf.f43794i).m49983vf(new AlertDialogC10240fo.vf() { // from class: com.byazt.rd.z.2
            @Override // com.byazt.p703uo.AlertDialogC10240fo.vf
            /* JADX INFO: renamed from: vf */
            public void mo46960vf(Dialog dialog) {
                InterfaceC9719a interfaceC9719a = c9731vf.f43797w;
                if (interfaceC9719a != null) {
                    interfaceC9719a.mo46814vf(dialog);
                }
            }

            @Override // com.byazt.p703uo.AlertDialogC10240fo.vf
            /* JADX INFO: renamed from: a */
            public void mo46959a(Dialog dialog) {
                InterfaceC9719a interfaceC9719a = c9731vf.f43797w;
                if (interfaceC9719a != null) {
                    interfaceC9719a.mo46812a(dialog);
                }
            }
        }).m49981vf(new DialogInterface.OnCancelListener() { // from class: com.byazt.rd.z.1
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                InterfaceC9719a interfaceC9719a = c9731vf.f43797w;
                if (interfaceC9719a != null) {
                    interfaceC9719a.mo46813t(dialogInterface);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m46958vf(WeakReference<Context> weakReference, boolean z, final C9731vf c9731vf) {
        C11124i.vf vfVar = new C11124i.vf() { // from class: com.byazt.rd.z.3
            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: vf */
            public void mo29387vf() {
                InterfaceC9719a interfaceC9719a = c9731vf.f43797w;
                if (interfaceC9719a != null) {
                    interfaceC9719a.mo46814vf(new vf());
                }
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: a */
            public void mo29385a() {
                InterfaceC9719a interfaceC9719a = c9731vf.f43797w;
                if (interfaceC9719a != null) {
                    interfaceC9719a.mo46812a(new vf());
                }
            }

            @Override // com.byazt.p817zn.C11124i.vf
            /* JADX INFO: renamed from: t */
            public void mo29386t() {
                InterfaceC9719a interfaceC9719a = c9731vf.f43797w;
                if (interfaceC9719a != null) {
                    interfaceC9719a.mo46813t(new vf());
                }
            }
        };
        if (z) {
            C11124i.m54380vf(weakReference.get(), String.valueOf(c9731vf.hashCode()), c9731vf.f43796vf, c9731vf.f43792a, c9731vf.f43795t, c9731vf.f43793dt, vfVar);
        } else {
            C11124i.m54377vf(weakReference.get(), String.valueOf(c9731vf.hashCode()), c9731vf.f43796vf, c9731vf.f43792a, vfVar);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static AlertDialog m46957vf(Activity activity, boolean z, C9731vf c9731vf) {
        if (z) {
            AlertDialog alertDialogM46956vf = m46956vf(activity, c9731vf);
            if (activity != null && !activity.isFinishing()) {
                alertDialogM46956vf.show();
            }
            return alertDialogM46956vf;
        }
        return m46955vf(activity, R.style.Theme.DeviceDefault.Light.Dialog, c9731vf);
    }

    /* JADX INFO: renamed from: vf */
    private static AlertDialog m46955vf(Activity activity, int i, final C9731vf c9731vf) {
        AlertDialog.Builder onCancelListener = new AlertDialog.Builder(activity, i).setTitle(c9731vf.f43796vf).setMessage(c9731vf.f43792a).setPositiveButton(c9731vf.f43795t, new DialogInterface.OnClickListener() { // from class: com.byazt.rd.z.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                InterfaceC9719a interfaceC9719a = c9731vf.f43797w;
                if (interfaceC9719a != null) {
                    interfaceC9719a.mo46814vf(dialogInterface);
                }
            }
        }).setNegativeButton(c9731vf.f43793dt, new DialogInterface.OnClickListener() { // from class: com.byazt.rd.z.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                InterfaceC9719a interfaceC9719a = c9731vf.f43797w;
                if (interfaceC9719a != null) {
                    interfaceC9719a.mo46812a(dialogInterface);
                }
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.byazt.rd.z.4
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                InterfaceC9719a interfaceC9719a = c9731vf.f43797w;
                if (interfaceC9719a != null) {
                    interfaceC9719a.mo46813t(dialogInterface);
                }
            }
        });
        Drawable drawable = c9731vf.f43794i;
        if (drawable != null) {
            onCancelListener.setIcon(drawable);
        }
        AlertDialog alertDialogCreate = onCancelListener.create();
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 17;
            window.setAttributes(attributes);
        }
        if (activity != null && !activity.isFinishing()) {
            alertDialogCreate.show();
        }
        return alertDialogCreate;
    }
}
