package p007cj.mobile;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import p007cj.mobile.adsdk.lib.tracking.ActionTrackManager;
import p007cj.mobile.p012fw.activity.PtgRewardVideoPortraitActivity;

/* JADX INFO: loaded from: classes.dex */
public final class _md implements View.OnClickListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _m5 f1947_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ Activity f1948_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ _m7 f1949_c;

    public _md(_m7 _m7Var, PtgRewardVideoPortraitActivity.C2065_a c2065_a, Activity activity) {
        this.f1949_c = _m7Var;
        this.f1947_a = c2065_a;
        this.f1948_b = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        TextView textView = this.f1949_c.f1887_J;
        int i = 0;
        if (textView != null) {
            Object tag = textView.getTag();
            int iIntValue = tag instanceof Integer ? ((Integer) tag).intValue() : 0;
            if (iIntValue >= 0) {
                i = iIntValue;
            }
        }
        long j = (long) (_m7._ae / 1000.0f);
        if (i == 0) {
            ActionTrackManager.m1198_a().m1200_a(_hr.m757_a(this.f1949_c.f1905_b), j);
            _m5 _m5Var = this.f1947_a;
            if (_m5Var != null) {
                PtgRewardVideoPortraitActivity.this.mo1239_a();
                return;
            }
            return;
        }
        _m7 _m7Var = this.f1949_c;
        Activity activity = this.f1948_b;
        _m5 _m5Var2 = this.f1947_a;
        String str = "再看" + i + "秒可领奖励";
        if (_m7Var._ad == null) {
            _b9 _b9Var = new _b9(activity);
            _m7Var._ad = _b9Var;
            _b9Var.f348_g = str;
            TextView textView2 = _b9Var.f345_d;
            if (textView2 != null) {
                textView2.setText(str);
            }
            _m7Var._ad.setOnDismissListener(new _ma(_m7Var));
            _b9 _b9Var2 = _m7Var._ad;
            _b9Var2.f349_h = new _mb(_m7Var, j, _m5Var2);
            _b9Var2.setOnKeyListener(new _mc());
            _m7Var._ad.show();
        }
    }
}
