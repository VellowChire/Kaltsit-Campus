package p007cj.mobile;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import p007cj.mobile.p012fw.component.widgets.PtgConfirmBtn;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public final class _cp extends _ao {

    /* JADX INFO: renamed from: _c */
    public ImageView f630_c;

    /* JADX INFO: renamed from: _d */
    public TextView f631_d;

    /* JADX INFO: renamed from: _e */
    public PtgConfirmBtn f632_e;

    /* JADX INFO: renamed from: _f */
    public String f633_f;

    /* JADX INFO: renamed from: _g */
    public InterfaceC1483_a f634_g;

    /* JADX INFO: renamed from: cj.mobile._cp$_a */
    public interface InterfaceC1483_a {
    }

    public _cp(Activity activity) {
        super(activity, C1244R.style.fw_style_alert_dialog);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1244R.layout.fw_dialog_download);
        setCanceledOnTouchOutside(true);
        this.f283_b = getWindow().getDecorView().findViewById(R.id.content);
        this.f630_c = (ImageView) findViewById(C1244R.id.ptg_close_iv);
        this.f631_d = (TextView) findViewById(C1244R.id.ptg_title_tv);
        this.f632_e = (PtgConfirmBtn) findViewById(C1244R.id.ptg_continue_btn);
        this.f630_c.setOnClickListener(new _cn(this));
        this.f632_e.setOnClickListener(new _co(this));
        TextView textView = this.f631_d;
        if (textView != null) {
            textView.setText(this.f633_f);
        }
    }
}
