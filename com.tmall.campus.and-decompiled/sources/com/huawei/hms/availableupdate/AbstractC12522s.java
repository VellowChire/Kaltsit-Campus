package com.huawei.hms.availableupdate;

import android.app.AlertDialog;
import android.content.DialogInterface;

/* JADX INFO: renamed from: com.huawei.hms.availableupdate.s */
/* JADX INFO: compiled from: ConfirmDialogs.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12522s extends AbstractC12518o {

    /* JADX INFO: renamed from: com.huawei.hms.availableupdate.s$a */
    /* JADX INFO: compiled from: ConfirmDialogs.java */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            AbstractC12522s.this.m56369d();
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.availableupdate.s$b */
    /* JADX INFO: compiled from: ConfirmDialogs.java */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            AbstractC12522s.this.m56365a();
        }
    }

    public AbstractC12522s() {
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12518o
    /* JADX INFO: renamed from: g */
    public AlertDialog mo56292g() {
        AlertDialog.Builder builder = new AlertDialog.Builder(m56370e(), m56371f());
        builder.setMessage(mo56375h());
        builder.setPositiveButton(mo56377j(), new a());
        builder.setNegativeButton(mo56376i(), new b());
        return builder.create();
    }

    /* JADX INFO: renamed from: h */
    public abstract int mo56375h();

    /* JADX INFO: renamed from: i */
    public abstract int mo56376i();

    /* JADX INFO: renamed from: j */
    public abstract int mo56377j();
}
