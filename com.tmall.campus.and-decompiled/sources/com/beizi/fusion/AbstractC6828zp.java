package com.beizi.fusion;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.ImageButton;

/* JADX INFO: renamed from: com.beizi.fusion.zp */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6828zp extends AbstractC6565s3 {

    /* JADX INFO: renamed from: a */
    private WebChromeClient.CustomViewCallback f28055a;

    /* JADX INFO: renamed from: b */
    private FrameLayout f28056b;

    /* JADX INFO: renamed from: c */
    private Activity f28057c;

    /* JADX INFO: renamed from: com.beizi.fusion.zp$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractC6828zp.this.onHideCustomView();
        }
    }

    public AbstractC6828zp(Activity activity) {
        this.f28057c = activity;
    }

    /* JADX INFO: renamed from: a */
    private void m26392a(FrameLayout frameLayout) {
        ImageButton imageButton = new ImageButton(this.f28057c);
        imageButton.setImageDrawable(this.f28057c.getResources().getDrawable(android.R.drawable.ic_menu_close_clear_cancel));
        imageButton.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 53));
        imageButton.setBackgroundColor(0);
        imageButton.setOnClickListener(new a());
        frameLayout.addView(imageButton);
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsHidePrompt() {
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        ViewGroup viewGroup;
        super.onHideCustomView();
        Activity activity = this.f28057c;
        if (activity == null || this.f28056b == null || (viewGroup = (ViewGroup) activity.findViewById(android.R.id.content)) == null) {
            return;
        }
        viewGroup.removeView(this.f28056b);
        WebChromeClient.CustomViewCallback customViewCallback = this.f28055a;
        if (customViewCallback != null) {
            try {
                customViewCallback.onCustomViewHidden();
            } catch (NullPointerException unused) {
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        onShowCustomView(view, customViewCallback);
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        ViewGroup viewGroup;
        super.onShowCustomView(view, customViewCallback);
        Activity activity = this.f28057c;
        if (activity == null || (viewGroup = (ViewGroup) activity.findViewById(android.R.id.content)) == null) {
            return;
        }
        this.f28055a = customViewCallback;
        if (!(view instanceof FrameLayout)) {
            this.f28056b = null;
            return;
        }
        FrameLayout frameLayout = (FrameLayout) view;
        this.f28056b = frameLayout;
        frameLayout.setClickable(true);
        this.f28056b.setBackgroundColor(-16777216);
        try {
            m26392a(this.f28056b);
            viewGroup.addView(this.f28056b, new ViewGroup.LayoutParams(-1, -1));
        } catch (Exception unused) {
        }
    }
}
