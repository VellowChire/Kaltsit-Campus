package com.byazt.p460jh;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p259aj.C6983a;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p756ww.InterfaceC10570ju;

/* JADX INFO: renamed from: com.byazt.jh.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 774, 16})
public class C8523vf implements InterfaceC10570ju {
    @Override // com.byazt.p756ww.InterfaceC10570ju
    /* JADX INFO: renamed from: vf */
    public void mo39044vf(int i, @Nullable Context context, DownloadModel downloadModel, String str, Drawable drawable, int i2) {
        Toast.makeText(context, str, 0).show();
    }

    @Override // com.byazt.p756ww.InterfaceC10570ju
    /* JADX INFO: renamed from: a */
    public Dialog mo39043a(@NonNull C6983a c6983a) {
        return m39042vf(c6983a);
    }

    /* JADX INFO: renamed from: vf */
    private static Dialog m39042vf(final C6983a c6983a) {
        if (c6983a == null) {
            return null;
        }
        AlertDialog alertDialogShow = new AlertDialog.Builder(c6983a.f28251vf).setTitle(c6983a.f28244a).setMessage(c6983a.f28250t).setPositiveButton(c6983a.f28245dt, new DialogInterface.OnClickListener() { // from class: com.byazt.jh.vf.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                C6983a.a aVar = c6983a.f28253y;
                if (aVar != null) {
                    aVar.mo26744vf(dialogInterface);
                }
            }
        }).setNegativeButton(c6983a.f28248i, new DialogInterface.OnClickListener() { // from class: com.byazt.jh.vf.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                C6983a.a aVar = c6983a.f28253y;
                if (aVar != null) {
                    aVar.mo26742a(dialogInterface);
                }
            }
        }).show();
        alertDialogShow.setCanceledOnTouchOutside(c6983a.f28252w);
        alertDialogShow.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.byazt.jh.vf.3
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                C6983a.a aVar = c6983a.f28253y;
                if (aVar != null) {
                    aVar.mo26743t(dialogInterface);
                }
            }
        });
        Drawable drawable = c6983a.f28249mj;
        if (drawable != null) {
            alertDialogShow.setIcon(drawable);
        }
        return alertDialogShow;
    }
}
