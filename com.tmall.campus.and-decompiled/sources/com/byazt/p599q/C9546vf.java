package com.byazt.p599q;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.byazt.p669t.AbstractC10080a;
import com.byazt.p669t.InterfaceC10086ju;
import com.byazt.p669t.InterfaceC10087l;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.q.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1423, 16})
public class C9546vf extends AbstractC10080a {

    /* JADX INFO: renamed from: vf */
    public AlertDialog.Builder f42872vf;

    public C9546vf(Context context) {
        this.f42872vf = new AlertDialog.Builder(context);
    }

    @Override // com.byazt.p669t.InterfaceC10086ju
    /* JADX INFO: renamed from: vf */
    public InterfaceC10086ju mo45771vf(CharSequence charSequence) {
        AlertDialog.Builder builder = this.f42872vf;
        if (builder != null) {
            builder.setTitle(charSequence);
        }
        return this;
    }

    @Override // com.byazt.p669t.InterfaceC10086ju
    /* JADX INFO: renamed from: vf */
    public InterfaceC10086ju mo45773vf(String str) {
        AlertDialog.Builder builder = this.f42872vf;
        if (builder != null) {
            builder.setMessage(str);
        }
        return this;
    }

    @Override // com.byazt.p669t.InterfaceC10086ju
    /* JADX INFO: renamed from: vf */
    public InterfaceC10086ju mo45772vf(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder = this.f42872vf;
        if (builder != null) {
            builder.setPositiveButton(charSequence, onClickListener);
        }
        return this;
    }

    @Override // com.byazt.p669t.InterfaceC10086ju
    /* JADX INFO: renamed from: a */
    public InterfaceC10086ju mo45769a(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder = this.f42872vf;
        if (builder != null) {
            builder.setNegativeButton(charSequence, onClickListener);
        }
        return this;
    }

    @Override // com.byazt.p669t.InterfaceC10086ju
    /* JADX INFO: renamed from: vf */
    public InterfaceC10086ju mo45770vf(DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog.Builder builder = this.f42872vf;
        if (builder != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        return this;
    }

    @Override // com.byazt.p669t.InterfaceC10086ju
    /* JADX INFO: renamed from: vf */
    public InterfaceC10087l mo45774vf() {
        return new vf(this.f42872vf);
    }

    /* JADX INFO: renamed from: com.byazt.q.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1423, 303})
    public static class vf implements InterfaceC10087l {

        /* JADX INFO: renamed from: vf */
        public AlertDialog f42873vf;

        public vf(AlertDialog.Builder builder) {
            if (builder != null) {
                this.f42873vf = builder.show();
            }
        }

        @Override // com.byazt.p669t.InterfaceC10087l
        /* JADX INFO: renamed from: vf */
        public void mo45776vf() {
            AlertDialog alertDialog = this.f42873vf;
            if (alertDialog != null) {
                alertDialog.show();
            }
        }

        @Override // com.byazt.p669t.InterfaceC10087l
        /* JADX INFO: renamed from: a */
        public boolean mo45775a() {
            AlertDialog alertDialog = this.f42873vf;
            if (alertDialog != null) {
                return alertDialog.isShowing();
            }
            return false;
        }
    }
}
