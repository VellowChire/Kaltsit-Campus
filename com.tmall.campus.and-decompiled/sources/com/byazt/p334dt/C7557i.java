package com.byazt.p334dt;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.ivl.C8455dt;
import com.byazt.kur.C8707vf;
import com.byazt.kur.InterfaceC8705dt;
import com.byazt.p440im.FlowLayout;
import com.byazt.p649se.C9907w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.luck.picture.lib.config.PictureMimeType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.dt.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 71, 73})
public class C7557i extends BaseAdapter {

    /* JADX INFO: renamed from: a */
    public final List<C9907w> f32023a;

    /* JADX INFO: renamed from: dt */
    public vf f32024dt;

    /* JADX INFO: renamed from: i */
    public boolean f32025i;

    /* JADX INFO: renamed from: t */
    public final Context f32026t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC7559vf f32027vf;

    /* JADX INFO: renamed from: com.byazt.dt.i$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo32284vf(int i, C9907w c9907w);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public C7557i(Context context, List<C9907w> list, boolean z, InterfaceC7559vf interfaceC7559vf) {
        this.f32025i = z;
        this.f32027vf = interfaceC7559vf;
        this.f32023a = list == null ? new ArrayList(0) : new ArrayList(list);
        this.f32026t = context != null ? context.getApplicationContext() : context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<C9907w> list = this.f32023a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.f32023a.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(final int i, View view, ViewGroup viewGroup) {
        View viewM38662a;
        a aVar;
        FrameLayout frameLayout;
        InterfaceC7559vf interfaceC7559vf;
        String str;
        if (view == null) {
            aVar = new a();
            viewM38662a = C8455dt.m38662a(this.f32026t, this.f32025i);
            aVar.f32034a = (TextView) viewM38662a.findViewById(2047279094);
            aVar.f32037t = (FlowLayout) viewM38662a.findViewById(2047279092);
            if (this.f32025i) {
                aVar.f32038vf = (ImageView) viewM38662a.findViewById(2047279093);
                aVar.f32035dt = (FrameLayout) viewM38662a.findViewById(2047279091);
            }
            viewM38662a.setTag(aVar);
        } else {
            viewM38662a = view;
            aVar = (a) view.getTag();
        }
        C9907w c9907w = this.f32023a.get(i);
        String id = c9907w.getId();
        ImageView imageView = aVar.f32038vf;
        if (imageView != null && id != null && (interfaceC7559vf = this.f32027vf) != null) {
            switch (id) {
                case "4:1":
                    str = "bu_fd_no_interest";
                    break;
                case "6:0":
                    str = "bu_fd_report";
                    break;
                case "7:1":
                    str = "bu_fd_no_close";
                    break;
                default:
                    str = "bu_fd_other";
                    break;
            }
            interfaceC7559vf.mo32306vf(imageView, "dislike/" + str + PictureMimeType.PNG);
        }
        FrameLayout frameLayout2 = aVar.f32035dt;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        aVar.f32034a.setText(c9907w.getName());
        if (c9907w.hasSecondOptions()) {
            aVar.f32037t.removeAllViews();
            List<C9907w> options = c9907w.getOptions();
            for (int i2 = 0; i2 < options.size(); i2++) {
                final C9907w c9907w2 = options.get(i2);
                TextView textViewM32285a = m32285a();
                textViewM32285a.setText(c9907w2.getName());
                textViewM32285a.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.dt.i.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (C7557i.this.f32024dt != null) {
                            C7557i.this.f32024dt.mo32284vf(i, c9907w2);
                        }
                    }
                });
                aVar.f32037t.addView(textViewM32285a);
            }
            aVar.f32037t.setVisibility(0);
        } else if ("99:1".equals(c9907w.getId()) && this.f32025i && (frameLayout = aVar.f32035dt) != null) {
            frameLayout.removeAllViews();
            aVar.f32035dt.setVisibility(0);
            aVar.f32035dt.addView(m32288vf(i, c9907w));
            aVar.f32037t.setVisibility(8);
        } else {
            aVar.f32034a.setBackground(m32287vf());
            aVar.f32037t.setVisibility(8);
        }
        return viewM38662a;
    }

    /* JADX INFO: renamed from: vf */
    private StateListDrawable m32287vf() {
        GradientDrawable gradientDrawableM32286vf = m32286vf(Color.parseColor("#FDE6E6E6"));
        GradientDrawable gradientDrawableM32286vf2 = m32286vf(Color.parseColor("#FDFFFFFF"));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawableM32286vf);
        stateListDrawable.addState(new int[0], gradientDrawableM32286vf2);
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: vf */
    private GradientDrawable m32286vf(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: vf */
    private View m32288vf(final int i, final C9907w c9907w) {
        InterfaceC8705dt interfaceC8705dtM40352a = C8707vf.m40352a();
        LinearLayout linearLayout = new LinearLayout(this.f32026t);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        TextView textView = new TextView(this.f32026t);
        textView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        textView.setTextSize(14.0f);
        textView.setText("无法关闭、展示异常等问题，需复制广告ID，在应用内反馈上报问题");
        textView.setTextColor(Color.parseColor("#80161823"));
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        TextView textView2 = new TextView(this.f32026t);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.dt.i.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C7557i.this.f32024dt != null) {
                    C7557i.this.f32024dt.mo32284vf(i, c9907w);
                }
            }
        });
        textView2.setText("点击复制广告ID");
        textView2.setTextColor(Color.parseColor("#161823"));
        textView2.setTextSize(14.0f);
        textView2.setGravity(17);
        GradientDrawable gradientDrawableM32286vf = m32286vf(Color.parseColor("#0A161823"));
        gradientDrawableM32286vf.setCornerRadius(interfaceC8705dtM40352a.mo34860vf(this.f32026t, 4.0f));
        textView2.setBackground(gradientDrawableM32286vf);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, interfaceC8705dtM40352a.mo34860vf(this.f32026t, 32.0f));
        layoutParams.setMargins(0, interfaceC8705dtM40352a.mo34860vf(this.f32026t, 12.0f), 0, interfaceC8705dtM40352a.mo34860vf(this.f32026t, 12.0f));
        linearLayout.addView(textView2, layoutParams);
        linearLayout.setClickable(false);
        return linearLayout;
    }

    /* JADX INFO: renamed from: a */
    private TextView m32285a() {
        TextView textView = new TextView(this.f32026t);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        InterfaceC8705dt interfaceC8705dtM40352a = C8707vf.m40352a();
        marginLayoutParams.setMargins(0, 0, interfaceC8705dtM40352a.mo34860vf(this.f32026t, 8.0f), interfaceC8705dtM40352a.mo34860vf(this.f32026t, 8.0f));
        textView.setLayoutParams(marginLayoutParams);
        int iMo34860vf = interfaceC8705dtM40352a.mo34860vf(this.f32026t, 21.0f);
        int iMo34860vf2 = interfaceC8705dtM40352a.mo34860vf(this.f32026t, 6.0f);
        textView.setPadding(iMo34860vf, iMo34860vf2, iMo34860vf, iMo34860vf2);
        GradientDrawable gradientDrawableM32286vf = m32286vf(Color.parseColor("#0A161823"));
        gradientDrawableM32286vf.setCornerRadius(interfaceC8705dtM40352a.mo34860vf(this.f32026t, 4.0f));
        textView.setBackground(gradientDrawableM32286vf);
        textView.setTextColor(Color.parseColor("#BF161823"));
        textView.setTextSize(14.0f);
        textView.setAlpha(0.75f);
        return textView;
    }

    /* JADX INFO: renamed from: vf */
    public void m32290vf(vf vfVar) {
        this.f32024dt = vfVar;
    }

    /* JADX INFO: renamed from: vf */
    public void m32291vf(List<C9907w> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f32023a.clear();
        this.f32023a.addAll(list);
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: com.byazt.dt.i$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 71, 842})
    public class a {

        /* JADX INFO: renamed from: a */
        public TextView f32034a;

        /* JADX INFO: renamed from: dt */
        public FrameLayout f32035dt;

        /* JADX INFO: renamed from: t */
        public FlowLayout f32037t;

        /* JADX INFO: renamed from: vf */
        public ImageView f32038vf;

        private a() {
        }
    }
}
