package com.smartdigimkt.p1365m1;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.badge.BadgeDrawable;
import com.smartdigimkt.sdk.basead.mraid.MraidBaseWebView;

/* JADX INFO: renamed from: com.smartdigimkt.m1.n */
/* JADX INFO: loaded from: classes6.dex */
public final class DialogC18220n extends Dialog {

    /* JADX INFO: renamed from: a */
    public final String f67647a;

    /* JADX INFO: renamed from: b */
    public final boolean f67648b;

    /* JADX INFO: renamed from: c */
    public FrameLayout f67649c;

    /* JADX INFO: renamed from: d */
    public MraidBaseWebView f67650d;

    /* JADX INFO: renamed from: e */
    public TextView f67651e;

    /* JADX INFO: renamed from: f */
    public AbstractC18213g f67652f;

    /* JADX INFO: renamed from: g */
    public final C18219m f67653g;

    public DialogC18220n(Context context, Bundle bundle, AbstractC18213g abstractC18213g) {
        super(context);
        this.f67653g = new C18219m(this);
        this.f67647a = bundle.getString("url");
        this.f67648b = bundle.getBoolean("shouldUseCustomClose");
        this.f67652f = abstractC18213g;
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setCanceledOnTouchOutside(false);
        setCancelable(true);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f67649c = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        MraidBaseWebView mraidBaseWebView = new MraidBaseWebView(getContext().getApplicationContext());
        this.f67650d = mraidBaseWebView;
        mraidBaseWebView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f67649c.addView(this.f67650d);
        TextView textView = new TextView(getContext());
        this.f67651e = textView;
        textView.setBackgroundColor(0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(96, 96);
        layoutParams.gravity = BadgeDrawable.TOP_END;
        layoutParams.setMargins(30, 30, 30, 30);
        this.f67651e.setLayoutParams(layoutParams);
        this.f67651e.setVisibility(this.f67648b ? 4 : 0);
        this.f67651e.setOnClickListener(new ViewOnClickListenerC18215i(this));
        this.f67649c.addView(this.f67651e);
        setContentView(this.f67649c);
        if (getWindow() != null) {
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
            getWindow().getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            getWindow().setAttributes(attributes);
            getWindow().getDecorView().setSystemUiVisibility(4615);
        }
        this.f67650d.setWebViewListener(new C18217k(this));
        this.f67650d.setObject(this.f67653g);
        this.f67650d.loadUrl(this.f67647a);
        setOnDismissListener(new DialogInterfaceOnDismissListenerC18218l(this));
    }
}
