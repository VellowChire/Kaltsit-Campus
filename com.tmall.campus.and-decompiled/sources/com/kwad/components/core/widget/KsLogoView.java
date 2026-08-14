package com.kwad.components.core.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.imageloader.core.assist.FailReason;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: loaded from: classes5.dex */
public class KsLogoView extends LinearLayout {
    private boolean awr;
    TextView aws;
    ImageView awt;
    private InterfaceC14201a awu;

    /* JADX INFO: renamed from: hU */
    private SimpleImageLoadingListener f59524hU;

    /* JADX INFO: renamed from: com.kwad.components.core.widget.KsLogoView$a */
    public interface InterfaceC14201a {
        /* JADX INFO: renamed from: bK */
        void mo59446bK();
    }

    public TextView getTextView() {
        return this.aws;
    }

    public ImageView getIcon() {
        return this.awt;
    }

    public KsLogoView(Context context) {
        this(context, (AttributeSet) null);
    }

    public KsLogoView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public KsLogoView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(C15668m.wrapContextIfNeed(context), attributeSet, i);
        this.f59524hU = new SimpleImageLoadingListener() { // from class: com.kwad.components.core.widget.KsLogoView.1
            @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
            public final void onLoadingFailed(String str, View view, FailReason failReason) {
                KsLogoView.this.m65453zW();
                if (KsLogoView.this.awu != null) {
                    KsLogoView.this.awu.mo59446bK();
                }
            }

            @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
            public final void onLoadingComplete(String str, View view, DecodedResult decodedResult) {
                if (KsLogoView.this.awu != null) {
                    KsLogoView.this.awu.mo59446bK();
                }
            }
        };
        init();
    }

    public KsLogoView(Context context, boolean z) {
        super(C15668m.wrapContextIfNeed(context));
        this.f59524hU = new SimpleImageLoadingListener() { // from class: com.kwad.components.core.widget.KsLogoView.1
            @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
            public final void onLoadingFailed(String str, View view, FailReason failReason) {
                KsLogoView.this.m65453zW();
                if (KsLogoView.this.awu != null) {
                    KsLogoView.this.awu.mo59446bK();
                }
            }

            @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
            public final void onLoadingComplete(String str, View view, DecodedResult decodedResult) {
                if (KsLogoView.this.awu != null) {
                    KsLogoView.this.awu.mo59446bK();
                }
            }
        };
        if (z) {
            setBackground(getResources().getDrawable(C14385R.drawable.ksad_splash_logo_bg));
        }
        init();
    }

    private void init() {
        C15668m.inflate(getContext(), C14385R.layout.ksad_logo_layout, this);
        this.aws = (TextView) findViewById(C14385R.id.ksad_logo_text);
        this.awt = (ImageView) findViewById(C14385R.id.ksad_logo_icon);
        boolean z = getBackground() == null;
        this.awr = z;
        if (z) {
            this.awt.setImageDrawable(getResources().getDrawable(C14385R.drawable.ksad_logo_gray));
            this.aws.setTextColor(-6513508);
        } else {
            this.awt.setImageDrawable(getResources().getDrawable(C14385R.drawable.ksad_logo_white));
            this.aws.setTextColor(-1711276033);
        }
    }

    /* JADX INFO: renamed from: bl */
    public final void m65454bl(AdTemplate adTemplate) {
        View viewFindViewById = findViewById(C14385R.id.ksad_logo_container);
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        String str = this.awr ? adInfoM69168eO.adBaseInfo.adGrayMarkIcon : adInfoM69168eO.adBaseInfo.adMarkIcon;
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(adInfoM69168eO.adBaseInfo.adSourceDescription)) {
            this.aws.setVisibility(0);
            this.aws.setText(C15132a.m68800aJ(adInfoM69168eO));
            this.awt.setVisibility(0);
            m65453zW();
            InterfaceC14201a interfaceC14201a = this.awu;
            if (interfaceC14201a != null) {
                interfaceC14201a.mo59446bK();
            }
        } else {
            if (!TextUtils.isEmpty(adInfoM69168eO.adBaseInfo.adSourceDescription)) {
                this.aws.setText(C15132a.m68800aJ(adInfoM69168eO));
                this.aws.setVisibility(0);
            } else {
                this.aws.setVisibility(8);
                this.aws.setText("");
            }
            if (!TextUtils.isEmpty(str)) {
                KSImageLoader.loadFeeImage(this.awt, str, adTemplate, this.f59524hU);
                this.awt.setVisibility(0);
            } else {
                this.awt.setVisibility(8);
                this.awt.setImageDrawable(null);
                InterfaceC14201a interfaceC14201a2 = this.awu;
                if (interfaceC14201a2 != null) {
                    interfaceC14201a2.mo59446bK();
                }
            }
        }
        viewFindViewById.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zW */
    public void m65453zW() {
        this.awt.setImageDrawable(getContext().getResources().getDrawable(this.awr ? C14385R.drawable.ksad_logo_gray : C14385R.drawable.ksad_logo_white));
    }

    public void setLogoLoadFinishListener(InterfaceC14201a interfaceC14201a) {
        this.awu = interfaceC14201a;
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m65450a(KsLogoView ksLogoView) {
        TextView textView = ksLogoView.getTextView();
        int iCeil = ((ksLogoView.getVisibility() != 0 || textView.getText() == null || textView.getText().length() <= 0) ? 0 : ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()))) + textView.getPaddingLeft() + textView.getPaddingRight()) + (ksLogoView.getIcon().getVisibility() == 0 ? C14445a.m66635a(ksLogoView.getContext(), 18.0f) : 0);
        int iM66635a = C14445a.m66635a(ksLogoView.getContext(), 16.0f);
        ksLogoView.measure(iCeil, iM66635a);
        ksLogoView.layout(0, 0, iCeil, iM66635a);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(ksLogoView.getWidth(), ksLogoView.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0);
        ksLogoView.draw(canvas);
        return bitmapCreateBitmap;
    }
}
