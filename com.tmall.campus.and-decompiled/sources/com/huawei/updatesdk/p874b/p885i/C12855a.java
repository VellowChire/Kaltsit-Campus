package com.huawei.updatesdk.p874b.p885i;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import com.huawei.updatesdk.p860a.p861a.C12793a;
import com.huawei.updatesdk.p860a.p861a.p866d.p867h.C12806c;
import com.huawei.updatesdk.p874b.p884h.C12851a;
import com.huawei.updatesdk.p874b.p884h.C12853c;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.i.a */
/* JADX INFO: loaded from: classes5.dex */
public class C12855a {

    /* JADX INFO: renamed from: a */
    private InterfaceC12856b f54082a;

    /* JADX INFO: renamed from: b */
    private Context f54083b;

    /* JADX INFO: renamed from: c */
    private String f54084c;

    /* JADX INFO: renamed from: d */
    private CharSequence f54085d;

    /* JADX INFO: renamed from: e */
    private AlertDialog f54086e;

    /* JADX INFO: renamed from: f */
    private AlertDialog.Builder f54087f;

    /* JADX INFO: renamed from: g */
    private DialogInterface.OnShowListener f54088g;

    /* JADX INFO: renamed from: h */
    private DialogInterface.OnDismissListener f54089h;

    /* JADX INFO: renamed from: com.huawei.updatesdk.b.i.a$a */
    public class a implements DialogInterface.OnShowListener {

        /* JADX INFO: renamed from: com.huawei.updatesdk.b.i.a$a$a, reason: collision with other inner class name */
        public class ViewOnClickListenerC26084a implements View.OnClickListener {
            public ViewOnClickListenerC26084a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C12855a.this.f54082a != null) {
                    C12855a.this.f54082a.mo57922a();
                }
            }
        }

        /* JADX INFO: renamed from: com.huawei.updatesdk.b.i.a$a$b */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C12855a.this.f54082a != null) {
                    C12855a.this.f54082a.mo57923b();
                }
            }
        }

        public a() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            AlertDialog alertDialog = (AlertDialog) dialogInterface;
            alertDialog.getButton(-1).setOnClickListener(new ViewOnClickListenerC26084a());
            Button button = alertDialog.getButton(-2);
            if (button != null) {
                button.setOnClickListener(new b());
            }
            if (C12855a.this.f54088g != null) {
                C12855a.this.f54088g.onShow(dialogInterface);
            }
        }
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.b.i.a$b */
    public class b implements DialogInterface.OnDismissListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (C12855a.this.f54089h != null) {
                C12855a.this.f54089h.onDismiss(dialogInterface);
            }
        }
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.b.i.a$c */
    public enum c {
        CONFIRM,
        CANCEL
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.b.i.a$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo57921a();
    }

    public C12855a(Context context, String str, CharSequence charSequence) {
        this.f54083b = context;
        this.f54084c = str;
        this.f54085d = charSequence;
        this.f54087f = C12806c.m57704i() ? new AlertDialog.Builder(context) : ((context.getResources().getConfiguration().uiMode & 48) != 32 || Build.VERSION.SDK_INT < 29) ? new AlertDialog.Builder(context, R.style.Theme.DeviceDefault.Light.Dialog.Alert) : new AlertDialog.Builder(context, R.style.Theme.DeviceDefault.Dialog.Alert);
        this.f54087f.setTitle(this.f54084c);
        this.f54087f.setPositiveButton(C12853c.m57900c(context, "upsdk_third_app_dl_sure_cancel_download"), (DialogInterface.OnClickListener) null);
        this.f54087f.setNegativeButton(C12853c.m57900c(context, "upsdk_cancel"), (DialogInterface.OnClickListener) null);
        this.f54087f.setMessage(this.f54085d);
    }

    /* JADX INFO: renamed from: a */
    public static C12855a m57906a(Context context, String str, CharSequence charSequence) {
        return new C12855a(context, str, charSequence);
    }

    /* JADX INFO: renamed from: a */
    public void m57910a() {
        try {
            AlertDialog alertDialog = this.f54086e;
            if (alertDialog != null) {
                alertDialog.dismiss();
                this.f54086e = null;
            }
        } catch (IllegalArgumentException unused) {
            C12793a.m57627b("BaseAlertDialog", "dialog dismiss IllegalArgumentException");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m57911a(DialogInterface.OnDismissListener onDismissListener) {
        this.f54089h = onDismissListener;
    }

    /* JADX INFO: renamed from: a */
    public void m57912a(DialogInterface.OnKeyListener onKeyListener) {
        AlertDialog alertDialog = this.f54086e;
        if (alertDialog != null) {
            alertDialog.setOnKeyListener(onKeyListener);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m57913a(DialogInterface.OnShowListener onShowListener) {
        this.f54088g = onShowListener;
    }

    /* JADX INFO: renamed from: a */
    public void m57914a(View view) {
        ImageView imageView;
        if (this.f54087f != null) {
            if (C12851a.m57882d().m57883a() >= 17 && (imageView = (ImageView) view.findViewById(C12853c.m57896a(view.getContext(), "divider"))) != null) {
                imageView.setVisibility(8);
            }
            this.f54087f.setMessage((CharSequence) null);
            this.f54087f.setView(view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0018 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0019  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m57915a(c cVar, String str) {
        Button button;
        int i;
        AlertDialog alertDialog = this.f54086e;
        if (alertDialog == null) {
            return;
        }
        if (cVar == c.CONFIRM) {
            i = -1;
        } else {
            if (cVar != c.CANCEL) {
                button = null;
                if (button != null) {
                    return;
                }
                button.setText(str);
                button.setAllCaps(true);
                return;
            }
            i = -2;
        }
        button = alertDialog.getButton(i);
        if (button != null) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m57916a(d dVar) {
        StringBuilder sb;
        Context context = this.f54083b;
        if (context == null || ((Activity) context).isFinishing()) {
            C12793a.m57627b("BaseAlertDialog", "context == null or activity isFinishing");
            if (dVar != null) {
                dVar.mo57921a();
                return;
            }
            return;
        }
        if (m57919b()) {
            sb = new StringBuilder();
            sb.append("show dlg error, mContext = ");
            sb.append(this.f54083b);
            sb.append(", mContext.isFinishing is ");
            Context context2 = this.f54083b;
            sb.append(context2 == null ? "mContext == null" : Boolean.valueOf(((Activity) context2).isFinishing()));
        } else {
            try {
                AlertDialog alertDialogCreate = this.f54087f.create();
                this.f54086e = alertDialogCreate;
                alertDialogCreate.setCanceledOnTouchOutside(false);
                this.f54086e.setOnShowListener(new a());
                this.f54086e.setOnDismissListener(new b());
                this.f54086e.show();
                this.f54086e.getButton(-1).requestFocus();
                return;
            } catch (Exception e) {
                if (dVar != null) {
                    dVar.mo57921a();
                }
                sb = new StringBuilder();
                sb.append("show dlg error, e: ");
                sb.append(e.toString());
            }
        }
        C12793a.m57626a("BaseAlertDialog", sb.toString());
    }

    /* JADX INFO: renamed from: a */
    public void m57917a(InterfaceC12856b interfaceC12856b) {
        this.f54082a = interfaceC12856b;
    }

    /* JADX INFO: renamed from: a */
    public void m57918a(boolean z) {
        AlertDialog alertDialog = this.f54086e;
        if (alertDialog != null) {
            alertDialog.setCancelable(z);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m57919b() {
        AlertDialog alertDialog = this.f54086e;
        return alertDialog != null && alertDialog.isShowing();
    }

    /* JADX INFO: renamed from: c */
    public void m57920c() {
        AlertDialog.Builder builder = this.f54087f;
        if (builder == null) {
            return;
        }
        builder.setNegativeButton((CharSequence) null, (DialogInterface.OnClickListener) null);
    }
}
