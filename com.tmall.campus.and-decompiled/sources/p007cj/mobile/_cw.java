package p007cj.mobile;

import android.content.Context;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class _cw implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ Context f661_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ C1522_f f662_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ String f663_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ String f664_d;

    /* JADX INFO: renamed from: _e */
    public final /* synthetic */ _eq f665_e;

    public _cw(Context context, C1522_f c1522_f, String str, String str2, _eq _eqVar) {
        this.f661_a = context;
        this.f662_b = c1522_f;
        this.f663_c = str;
        this.f664_d = str2;
        this.f665_e = _eqVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (i == -1) {
            _cv.m543_a(this.f661_a, this.f662_b, this.f663_c, this.f664_d);
        }
        _eq _eqVar = this.f665_e;
        if (_eqVar != null) {
            _eqVar.mo627_a(i);
        }
    }
}
