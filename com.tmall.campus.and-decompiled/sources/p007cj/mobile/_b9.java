package p007cj.mobile;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import p007cj.mobile.p012fw.component.widgets.PtgConfirmBtn;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public final class _b9 extends _ao {

    /* JADX INFO: renamed from: _c */
    public ImageView f344_c;

    /* JADX INFO: renamed from: _d */
    public TextView f345_d;

    /* JADX INFO: renamed from: _e */
    public TextView f346_e;

    /* JADX INFO: renamed from: _f */
    public PtgConfirmBtn f347_f;

    /* JADX INFO: renamed from: _g */
    public String f348_g;

    /* JADX INFO: renamed from: _h */
    public InterfaceC1466_a f349_h;

    /* JADX INFO: renamed from: cj.mobile._b9$_a */
    public interface InterfaceC1466_a {
    }

    public _b9(Activity activity) {
        super(activity, C1244R.style.fw_style_alert_dialog);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1244R.layout.fw_dialog_close_video);
        setCanceledOnTouchOutside(false);
        this.f283_b = getWindow().getDecorView().findViewById(R.id.content);
        this.f344_c = (ImageView) findViewById(C1244R.id.ptg_close_iv);
        this.f345_d = (TextView) findViewById(C1244R.id.ptg_title_tv);
        this.f346_e = (TextView) findViewById(C1244R.id.ptg_cancel_btn);
        this.f347_f = (PtgConfirmBtn) findViewById(C1244R.id.ptg_continue_btn);
        this.f344_c.setOnClickListener(new _b6(this));
        this.f346_e.setOnClickListener(new _b7(this));
        this.f347_f.setOnClickListener(new _b8(this));
        TextView textView = this.f345_d;
        if (textView != null) {
            textView.setText(this.f348_g);
        }
    }
}
