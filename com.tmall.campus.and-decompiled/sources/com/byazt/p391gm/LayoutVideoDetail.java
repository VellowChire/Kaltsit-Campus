package com.byazt.p391gm;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.ivl.C8456i;
import com.byazt.ivl.C8457mj;
import com.byazt.ivl.C8459vf;
import com.byazt.p440im.TTProgressBar;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p743wj.InterfaceC10458vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.xtd.C10845a;
import com.byazt.xtd.TTViewStub;
import com.google.android.material.badge.BadgeDrawable;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, 2161})
public class LayoutVideoDetail extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public Drawable f34506a;

    /* JADX INFO: renamed from: vf */
    public Drawable f34507vf;

    public LayoutVideoDetail(Context context) {
        super(context);
        m35703vf(context);
    }

    /* JADX INFO: renamed from: vf */
    private void m35703vf(Context context) {
        setId(2114387714);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        setBackgroundColor(-1);
        addView(m35695a(context));
        addView(new C7992dt().inflate(context));
        addView(m35701t(context));
        addView(m35696dt(context));
        addView(m35699i(context));
        addView(m35706w(context));
        addView(m35700mj(context));
        addView(m35707y(context));
        TTViewStub tTViewStub = new TTViewStub(context, new C7997w());
        tTViewStub.setId(2114387744);
        tTViewStub.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        addView(tTViewStub);
        TTViewStub tTViewStub2 = new TTViewStub(context, new C7991a());
        tTViewStub2.setId(2114387666);
        tTViewStub2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        addView(tTViewStub2);
        addView(m35698g(context));
    }

    /* JADX INFO: renamed from: a */
    private View m35695a(final Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setId(2114387900);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        relativeLayout.setBackgroundColor(0);
        relativeLayout.setGravity(17);
        ImageView imageView = new ImageView(context);
        imageView.setId(2114387651);
        imageView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        final TTProgressBar tTProgressBar = new TTProgressBar(context);
        tTProgressBar.setId(2114387631);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C11112ab.m54256t(context, 60.0f), C11112ab.m54256t(context, 60.0f));
        layoutParams.addRule(13);
        tTProgressBar.setLayoutParams(layoutParams);
        C8819lg.m41043vf(context, "tt_normalscreen_loading", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.gm.LayoutVideoDetail.1
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(Bitmap bitmap) {
                tTProgressBar.setIndeterminateDrawable(C8456i.m38669vf(context, new BitmapDrawable(context.getResources(), bitmap), 0, 360, 0.5f, 0.5f));
            }
        }, 320);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setId(2114387823);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        linearLayout.setLayoutParams(layoutParams2);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setVisibility(8);
        final ImageView imageView2 = new ImageView(context);
        imageView2.setId(2114387618);
        imageView2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        C8819lg.m41043vf(context, "tt_refreshing_video_textpage_pressed", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.gm.LayoutVideoDetail.2
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(Bitmap bitmap) {
                LayoutVideoDetail.this.f34507vf = new BitmapDrawable(context.getResources(), bitmap);
                LayoutVideoDetail.this.m35704vf(context, imageView2);
            }
        }, 320);
        C8819lg.m41043vf(context, "tt_refreshing_video_textpage_normal", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.gm.LayoutVideoDetail.3
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(Bitmap bitmap) {
                LayoutVideoDetail.this.f34506a = new BitmapDrawable(context.getResources(), bitmap);
                LayoutVideoDetail.this.m35704vf(context, imageView2);
            }
        }, 320);
        TextView textView = new TextView(context);
        textView.setId(2114387860);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setText("加载失败，点击重试");
        textView.setTextColor(10066329);
        linearLayout.addView(imageView2);
        linearLayout.addView(textView);
        relativeLayout.addView(imageView);
        relativeLayout.addView(tTProgressBar);
        relativeLayout.addView(linearLayout);
        return relativeLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m35704vf(Context context, ImageView imageView) {
        Drawable drawable;
        Drawable drawable2 = this.f34507vf;
        if (drawable2 == null || (drawable = this.f34506a) == null) {
            return;
        }
        imageView.setImageDrawable(C8456i.m38670vf(context, drawable2, drawable));
    }

    /* JADX INFO: renamed from: t */
    private View m35701t(Context context) {
        ImageView imageView = new ImageView(context);
        imageView.setId(2114387626);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        imageView.setLayoutParams(layoutParams);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        C8819lg.m41042vf(context, "tt_new_play_video", imageView, 320);
        imageView.setVisibility(8);
        return imageView;
    }

    /* JADX INFO: renamed from: dt */
    private View m35696dt(Context context) {
        ImageView imageView = new ImageView(context);
        imageView.setId(2114387678);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#26000000"));
        gradientDrawable.setCornerRadius(C11112ab.m54256t(context, 4.0f));
        imageView.setBackground(gradientDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int color = Color.parseColor("#959595");
        C8459vf c8459vf = new C8459vf(48);
        c8459vf.m38683vf(color);
        float fM54256t = C11112ab.m54256t(context, 2.0f);
        c8459vf.m38682vf(fM54256t);
        int color2 = Color.parseColor("#FFFFFF");
        C8459vf c8459vf2 = new C8459vf(48);
        c8459vf2.m38683vf(color2);
        c8459vf2.m38682vf(fM54256t);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, c8459vf);
        stateListDrawable.addState(new int[0], c8459vf2);
        imageView.setImageDrawable(stateListDrawable);
        int iM54256t = C11112ab.m54256t(context, 30.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM54256t, iM54256t);
        layoutParams.addRule(21);
        layoutParams.addRule(11);
        int iM54256t2 = C11112ab.m54256t(context, 7.0f);
        layoutParams.setMargins(0, iM54256t2, iM54256t2, 0);
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    /* JADX INFO: renamed from: i */
    private View m35699i(Context context) {
        TextView textView = new TextView(context);
        textView.setId(2114387730);
        textView.setGravity(BadgeDrawable.TOP_START);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(false);
        textView.setTextSize(2, 17.0f);
        textView.setTextColor(-1);
        textView.setVisibility(8);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setColors(new int[]{Color.parseColor("#FF1A1A1A"), Color.parseColor("#00000000")});
        textView.setBackground(gradientDrawable);
        int i = C10845a.vf.f49390dt;
        textView.setPadding(i, C10845a.vf.f49391i, i, 0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(9);
        layoutParams.addRule(20);
        layoutParams.addRule(10);
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    /* JADX INFO: renamed from: w */
    private View m35706w(Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setId(2114387605);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(10);
        relativeLayout.setLayoutParams(layoutParams);
        relativeLayout.setVisibility(8);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setColors(new int[]{Color.parseColor("#FF1A1A1A"), Color.parseColor("#00000000")});
        relativeLayout.setBackground(gradientDrawable);
        relativeLayout.setGravity(16);
        ImageView imageView = new ImageView(context);
        imageView.setId(2114387897);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams2.leftMargin = C11112ab.m54256t(context, 12.0f);
        imageView.setLayoutParams(layoutParams2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int color = Color.parseColor("#959595");
        C8459vf c8459vf = new C8459vf(48);
        c8459vf.m38683vf(color);
        float fM54256t = C11112ab.m54256t(context, 2.0f);
        c8459vf.m38682vf(fM54256t);
        int color2 = Color.parseColor("#FFFFFF");
        C8459vf c8459vf2 = new C8459vf(48);
        c8459vf2.m38683vf(color2);
        c8459vf2.m38682vf(fM54256t);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, c8459vf);
        stateListDrawable.addState(new int[0], c8459vf2);
        imageView.setImageDrawable(stateListDrawable);
        relativeLayout.addView(imageView);
        TextView textView = new TextView(context);
        textView.setId(2114387706);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -1));
        textView.setGravity(16);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        textView.setTextSize(2, 17.0f);
        textView.setTextColor(-1);
        int i = C10845a.vf.f49390dt;
        textView.setPadding(i, 0, i, 0);
        relativeLayout.addView(textView);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setId(2114387797);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        linearLayout.setGravity(16);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(i, 0, i, 0);
        TextView textView2 = new TextView(context);
        textView2.setId(2114387846);
        textView2.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        textView2.setGravity(17);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setTextSize(2, 12.0f);
        textView2.setTextColor(-1);
        linearLayout.addView(textView2);
        relativeLayout.addView(linearLayout);
        return relativeLayout;
    }

    /* JADX INFO: renamed from: mj */
    private View m35700mj(Context context) {
        TTProgressBar tTProgressBar = new TTProgressBar(context, null, R.style.Widget.ProgressBar.Horizontal);
        tTProgressBar.setIndeterminate(false);
        tTProgressBar.setId(2114387653);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, C11112ab.m54256t(context, 1.5f));
        layoutParams.addRule(12);
        tTProgressBar.setLayoutParams(layoutParams);
        tTProgressBar.setBackground(null);
        tTProgressBar.setMax(100);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#A5FFFFFF"));
        float fM54256t = C11112ab.m54256t(context, 1.0f);
        gradientDrawable.setCornerRadius(fM54256t);
        int iM54256t = C11112ab.m54256t(context, 2.0f);
        gradientDrawable.setSize(-1, iM54256t);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(Color.parseColor("#FFFFFFFF"));
        gradientDrawable2.setCornerRadius(fM54256t);
        gradientDrawable2.setSize(-1, iM54256t);
        ClipDrawable clipDrawable = new ClipDrawable(gradientDrawable2, 3, 1);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(Color.parseColor("#FFF85959"));
        gradientDrawable3.setCornerRadius(fM54256t);
        gradientDrawable3.setSize(-1, iM54256t);
        C8457mj.m38677vf(tTProgressBar, new LayerDrawable(new Drawable[]{gradientDrawable, clipDrawable, new ClipDrawable(gradientDrawable3, 3, 1)}));
        tTProgressBar.setVisibility(8);
        return tTProgressBar;
    }

    /* JADX INFO: renamed from: y */
    private View m35707y(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setId(2114387628);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, C11112ab.m54256t(context, 40.0f));
        layoutParams.addRule(12);
        layoutParams.addRule(11);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(8);
        TextView textView = new TextView(context);
        textView.setId(2114387811);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(C11112ab.m54256t(context, 16.0f), 0, C11112ab.m54256t(context, 12.0f), 0);
        textView.setLayoutParams(layoutParams2);
        textView.setText("00:00");
        textView.setTextColor(-1);
        textView.setTextSize(2, 10.0f);
        linearLayout.addView(textView);
        SeekBar seekBar = new SeekBar(context);
        seekBar.setId(2114387872);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams3.gravity = 16;
        seekBar.setLayoutParams(layoutParams3);
        seekBar.setBackground(null);
        seekBar.setMax(100);
        if (Build.VERSION.SDK_INT >= 29) {
            seekBar.setMaxHeight(C11112ab.m54256t(context, 4.0f));
            seekBar.setMinHeight(C11112ab.m54256t(context, 4.0f));
        } else {
            layoutParams3.height = C11112ab.m54256t(context, 4.0f);
        }
        seekBar.setPadding(0, 0, 0, 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#A5FFFFFF"));
        float fM54256t = C11112ab.m54256t(context, 1.0f);
        gradientDrawable.setCornerRadius(fM54256t);
        int iM54256t = C11112ab.m54256t(context, 2.0f);
        gradientDrawable.setSize(-1, iM54256t);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(Color.parseColor("#FFFFFFFF"));
        gradientDrawable2.setCornerRadius(fM54256t);
        gradientDrawable2.setSize(-1, iM54256t);
        ClipDrawable clipDrawable = new ClipDrawable(gradientDrawable2, 3, 1);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(Color.parseColor("#FFF85959"));
        gradientDrawable3.setCornerRadius(fM54256t);
        gradientDrawable3.setSize(-1, iM54256t);
        seekBar.setProgressDrawable(new LayerDrawable(new Drawable[]{gradientDrawable, clipDrawable, new ClipDrawable(gradientDrawable3, 3, 1)}));
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        Paint paint = shapeDrawable.getPaint();
        paint.setColor(Color.parseColor("#FFFFFFFF"));
        int iM54256t2 = C11112ab.m54256t(context, 15.0f);
        shapeDrawable.setIntrinsicWidth(iM54256t2);
        shapeDrawable.setIntrinsicHeight(iM54256t2);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(C11112ab.m54256t(context, 1.0f));
        paint.setColor(Color.parseColor("#1E000000"));
        seekBar.setThumb(shapeDrawable);
        seekBar.setThumbOffset(0);
        linearLayout.addView(seekBar);
        TextView textView2 = new TextView(context);
        textView2.setId(2114387668);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.setMargins(C11112ab.m54256t(context, 12.0f), 0, C11112ab.m54256t(context, 16.0f), 0);
        textView2.setLayoutParams(layoutParams4);
        textView2.setText("00:00");
        textView2.setTextColor(-1);
        textView2.setTextSize(2, 10.0f);
        linearLayout.addView(textView2);
        ImageView imageView = new ImageView(context);
        imageView.setId(2114387661);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -1);
        layoutParams5.setMargins(C11112ab.m54256t(context, 16.0f), 0, C11112ab.m54256t(context, 16.0f), 0);
        imageView.setLayoutParams(layoutParams5);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setVisibility(8);
        C8819lg.m41042vf(context, "tt_enlarge_video", imageView, 320);
        linearLayout.addView(imageView);
        return linearLayout;
    }

    /* JADX INFO: renamed from: g */
    private View m35698g(Context context) {
        TextView textView = new TextView(context);
        textView.setId(2114387759);
        textView.setBackgroundColor(0);
        textView.setMinHeight(C11112ab.m54256t(context, 44.0f));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = C11112ab.m54256t(context, 12.0f);
        textView.setLayoutParams(layoutParams);
        textView.setCompoundDrawablesWithIntrinsicBounds(m35697fo(context), (Drawable) null, (Drawable) null, (Drawable) null);
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(m35697fo(context), (Drawable) null, (Drawable) null, (Drawable) null);
        textView.setText("关闭");
        return textView;
    }

    /* JADX INFO: renamed from: fo */
    private StateListDrawable m35697fo(Context context) {
        int color = Color.parseColor("#959595");
        C8459vf c8459vf = new C8459vf(48);
        c8459vf.m38683vf(color);
        float fM54256t = C11112ab.m54256t(context, 2.0f);
        c8459vf.m38682vf(fM54256t);
        int color2 = Color.parseColor("#FFFFFF");
        C8459vf c8459vf2 = new C8459vf(48);
        c8459vf2.m38683vf(color2);
        c8459vf2.m38682vf(fM54256t);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, c8459vf);
        stateListDrawable.addState(new int[0], c8459vf2);
        return stateListDrawable;
    }
}
