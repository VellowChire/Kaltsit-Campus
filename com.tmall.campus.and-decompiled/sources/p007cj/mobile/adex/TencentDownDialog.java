package p007cj.mobile.adex;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import p007cj.mobile.utils.Common;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class TencentDownDialog extends Dialog {
    public TencentDownDialogListener listener;

    /* JADX INFO: renamed from: ll */
    public LinearLayout f2450ll;
    public TextView tvCencle;
    public TextView tvSure;

    public TencentDownDialog(@NonNull Context context, TencentDownDialogListener tencentDownDialogListener) {
        super(context, C1244R.style.CJStyle_Dialog);
        this.listener = tencentDownDialogListener;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1244R.layout.ly_download_dialog);
        setCanceledOnTouchOutside(false);
        LinearLayout linearLayout = (LinearLayout) findViewById(C1244R.id.f171ll);
        this.f2450ll = linearLayout;
        linearLayout.getLayoutParams().width = (int) (((double) Common.width) * 0.8d);
        this.tvCencle = (TextView) findViewById(C1244R.id.tv_cencle);
        this.tvSure = (TextView) findViewById(C1244R.id.tv_sure);
        this.tvCencle.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.adex.TencentDownDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TencentDownDialog.this.listener.cencle();
                TencentDownDialog.this.dismiss();
            }
        });
        this.tvSure.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.adex.TencentDownDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TencentDownDialog.this.listener.sure();
                TencentDownDialog.this.dismiss();
            }
        });
    }
}
