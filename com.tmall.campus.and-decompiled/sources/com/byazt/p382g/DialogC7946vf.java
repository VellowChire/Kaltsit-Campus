package com.byazt.p382g;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.byazt.p295cb.C7321l;
import com.byazt.p382g.C7942dt;
import com.byazt.p493kx.C8752a;
import com.byazt.p533my.C9031ju;
import com.byazt.p561og.C9280vf;
import com.byazt.p620r.C9696t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p707uv.ClipImageView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.g.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS, 16})
public class DialogC7946vf extends Dialog {

    /* JADX INFO: renamed from: a */
    public TextView f34076a;

    /* JADX INFO: renamed from: dt */
    public TextView f34077dt;

    /* JADX INFO: renamed from: fo */
    public final long f34078fo;

    /* JADX INFO: renamed from: g */
    public Activity f34079g;

    /* JADX INFO: renamed from: i */
    public TextView f34080i;

    /* JADX INFO: renamed from: l */
    public final C8752a f34081l;

    /* JADX INFO: renamed from: mj */
    public ClipImageView f34082mj;

    /* JADX INFO: renamed from: t */
    public TextView f34083t;

    /* JADX INFO: renamed from: vf */
    public TextView f34084vf;

    /* JADX INFO: renamed from: w */
    public TextView f34085w;

    /* JADX INFO: renamed from: y */
    public LinearLayout f34086y;

    /* JADX INFO: renamed from: z */
    public long f34087z;

    public DialogC7946vf(@NonNull Activity activity, long j) {
        super(activity);
        this.f34079g = activity;
        this.f34078fo = j;
        this.f34081l = C7945t.m35284vf().get(Long.valueOf(j));
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.f34081l == null) {
            dismiss();
            return;
        }
        requestWindowFeature(1);
        setContentView(m35292vf());
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        this.f34087z = this.f34081l.f38826a;
        m35289a();
        C7944mj.m35278a("lp_app_dialog_show", this.f34087z);
        setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.byazt.g.vf.1
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                C7944mj.m35281vf("lp_app_dialog_cancel", DialogC7946vf.this.f34087z);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private View m35292vf() {
        LinearLayout linearLayout = new LinearLayout(this.f34079g);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(C9031ju.m42403vf(this.f34079g, 6.0f));
        linearLayout.setBackgroundDrawable(gradientDrawable);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(C9031ju.m42403vf(this.f34079g, 300.0f), -2));
        this.f34082mj = new ClipImageView(this.f34079g);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C9031ju.m42403vf(this.f34079g, 60.0f), C9031ju.m42403vf(this.f34079g, 60.0f));
        layoutParams.topMargin = C9031ju.m42403vf(this.f34079g, 32.0f);
        this.f34082mj.setScaleType(ImageView.ScaleType.CENTER_CROP);
        linearLayout.addView(this.f34082mj, layoutParams);
        this.f34084vf = new TextView(this.f34079g);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = C9031ju.m42403vf(this.f34079g, 8.0f);
        this.f34084vf.setTextSize(1, 18.0f);
        this.f34084vf.setTextColor(Color.parseColor("#161823"));
        this.f34084vf.getPaint().setFakeBoldText(true);
        linearLayout.addView(this.f34084vf, layoutParams2);
        this.f34076a = new TextView(this.f34079g);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = C9031ju.m42403vf(this.f34079g, 8.0f);
        this.f34076a.setTextSize(1, 12.0f);
        this.f34076a.setTextColor(Color.parseColor("#4D161823"));
        linearLayout.addView(this.f34076a, layoutParams3);
        this.f34083t = new TextView(this.f34079g);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = C9031ju.m42403vf(this.f34079g, 4.0f);
        this.f34083t.setTextSize(1, 12.0f);
        this.f34083t.setTextColor(Color.parseColor("#4D161823"));
        linearLayout.addView(this.f34083t, layoutParams4);
        LinearLayout linearLayout2 = new LinearLayout(this.f34079g);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setPadding(0, C9031ju.m42403vf(this.f34079g, 4.0f), 0, C9031ju.m42403vf(this.f34079g, 4.0f));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.topMargin = C9031ju.m42403vf(this.f34079g, 14.0f);
        TextView textView = new TextView(this.f34079g);
        this.f34077dt = textView;
        textView.setText("权限详情");
        this.f34077dt.setTextSize(1, 12.0f);
        this.f34077dt.setTextColor(Color.parseColor("#4E90FF"));
        linearLayout2.addView(this.f34077dt);
        View view = new View(this.f34079g);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams((int) ((((double) this.f34079g.getResources().getDisplayMetrics().density) * 0.5d) + 0.5d), C9031ju.m42403vf(this.f34079g, 9.0f));
        layoutParams6.leftMargin = C9031ju.m42403vf(this.f34079g, 32.0f);
        layoutParams6.rightMargin = C9031ju.m42403vf(this.f34079g, 32.0f);
        view.setBackgroundColor(Color.parseColor("#D8D8D8"));
        linearLayout2.addView(view, layoutParams6);
        TextView textView2 = new TextView(this.f34079g);
        this.f34080i = textView2;
        textView2.setText("隐私政策");
        this.f34080i.setTextSize(1, 12.0f);
        this.f34080i.setTextColor(Color.parseColor("#4E90FF"));
        linearLayout2.addView(this.f34080i);
        linearLayout.addView(linearLayout2, layoutParams5);
        LinearLayout linearLayout3 = new LinearLayout(this.f34079g);
        this.f34086y = linearLayout3;
        linearLayout3.setOrientation(0);
        this.f34086y.setGravity(17);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(Color.parseColor("#4E90FF"));
        gradientDrawable2.setCornerRadius(C9031ju.m42403vf(this.f34079g, 2.0f));
        this.f34086y.setBackgroundDrawable(gradientDrawable2);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(C9031ju.m42403vf(this.f34079g, 276.0f), C9031ju.m42403vf(this.f34079g, 36.0f));
        layoutParams7.topMargin = C9031ju.m42403vf(this.f34079g, 16.0f);
        ImageView imageView = new ImageView(this.f34079g);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(C9031ju.m42403vf(this.f34079g, 16.0f), C9031ju.m42403vf(this.f34079g, 16.0f));
        layoutParams8.rightMargin = C9031ju.m42403vf(this.f34079g, 4.0f);
        this.f34086y.addView(imageView, layoutParams8);
        TextView textView3 = new TextView(this.f34079g);
        textView3.setText("立即下载");
        textView3.setTextColor(-1);
        textView3.setTextSize(1, 14.0f);
        this.f34086y.addView(textView3);
        linearLayout.addView(this.f34086y, layoutParams7);
        TextView textView4 = new TextView(this.f34079g);
        this.f34085w = textView4;
        textView4.setText("放弃下载");
        this.f34085w.setTextSize(1, 12.0f);
        this.f34085w.setTextColor(Color.parseColor("#4D161823"));
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams9.topMargin = C9031ju.m42403vf(this.f34079g, 11.0f);
        layoutParams9.bottomMargin = C9031ju.m42403vf(this.f34079g, 15.0f);
        linearLayout.addView(this.f34085w, layoutParams9);
        imageView.setImageDrawable(new C9280vf());
        return linearLayout;
    }

    /* JADX INFO: renamed from: a */
    private void m35289a() {
        this.f34084vf.setText(C9031ju.m42414vf(this.f34081l.f38829i, "--"));
        this.f34076a.setText("版本号：" + C9031ju.m42414vf(this.f34081l.f38833w, "--"));
        this.f34083t.setText("开发者：" + C9031ju.m42414vf(this.f34081l.f38830mj, "应用信息正在完善中"));
        this.f34082mj.setRoundRadius(C9031ju.m42403vf(C7321l.getContext(), 8.0f));
        this.f34082mj.setBackgroundColor(Color.parseColor("#EBEBEB"));
        C7942dt.m35216vf().m35219vf(this.f34078fo, new C7942dt.vf() { // from class: com.byazt.g.vf.2
            @Override // com.byazt.p382g.C7942dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo35221vf(Bitmap bitmap) {
                if (bitmap != null) {
                    DialogC7946vf.this.f34082mj.setImageBitmap(bitmap);
                } else {
                    C7944mj.m35279vf(8, DialogC7946vf.this.f34087z);
                }
            }
        });
        this.f34077dt.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.g.vf.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C7941a.m35202vf().m35207vf(DialogC7946vf.this.f34079g);
                C7944mj.m35281vf("lp_app_dialog_click_detail", DialogC7946vf.this.f34087z);
            }
        });
        this.f34080i.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.g.vf.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C7941a.m35202vf().m35207vf(DialogC7946vf.this.f34079g);
                C7944mj.m35281vf("lp_app_dialog_click_privacy", DialogC7946vf.this.f34087z);
            }
        });
        this.f34085w.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.g.vf.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC7946vf.this.dismiss();
                C7944mj.m35281vf("lp_app_dialog_click_giveup", DialogC7946vf.this.f34087z);
            }
        });
        this.f34086y.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.g.vf.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C7944mj.m35281vf("lp_app_dialog_click_download", DialogC7946vf.this.f34087z);
                C7941a.m35202vf().m35205a(DialogC7946vf.this.f34087z);
                DialogC7946vf.this.dismiss();
            }
        });
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        C9696t.m46478vf(this.f34079g);
    }
}
