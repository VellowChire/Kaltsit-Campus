package com.kwad.components.p890ad.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.page.widget.TextProgressBar;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadProgressView extends FrameLayout {

    /* JADX INFO: renamed from: Oa */
    protected TextView f58413Oa;

    /* JADX INFO: renamed from: Ob */
    @ColorInt
    private int f58414Ob;

    /* JADX INFO: renamed from: Oc */
    @ColorInt
    private int f58415Oc;

    /* JADX INFO: renamed from: Od */
    @ColorInt
    private int f58416Od;

    /* JADX INFO: renamed from: Oe */
    private int f58417Oe;

    /* JADX INFO: renamed from: Of */
    protected Drawable f58418Of;

    /* JADX INFO: renamed from: Og */
    protected Drawable f58419Og;

    /* JADX INFO: renamed from: Oh */
    private String f58420Oh;

    /* JADX INFO: renamed from: en */
    private final KsAppDownloadListener f58421en;

    /* JADX INFO: renamed from: gl */
    protected TextProgressBar f58422gl;
    protected AdInfo mAdInfo;
    protected AdTemplate mAdTemplate;

    public DownloadProgressView(@NonNull Context context) {
        this(context, null);
    }

    public DownloadProgressView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DownloadProgressView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(C15668m.wrapContextIfNeed(context), attributeSet, i);
        this.f58421en = new AbstractC15004a() { // from class: com.kwad.components.ad.widget.DownloadProgressView.2
            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                DownloadProgressView downloadProgressView = DownloadProgressView.this;
                downloadProgressView.f58413Oa.setText(C15132a.m68801aK(downloadProgressView.mAdInfo));
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i2) {
                DownloadProgressView.this.f58413Oa.setVisibility(8);
                DownloadProgressView.this.f58422gl.setVisibility(0);
                DownloadProgressView downloadProgressView = DownloadProgressView.this;
                downloadProgressView.f58422gl.m64365e(C15132a.m68989y(i2, downloadProgressView.f58420Oh), i2);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                DownloadProgressView.this.f58413Oa.setVisibility(8);
                DownloadProgressView.this.f58422gl.setVisibility(0);
                DownloadProgressView downloadProgressView = DownloadProgressView.this;
                downloadProgressView.f58422gl.m64365e(C15132a.m68907cK(downloadProgressView.mAdTemplate), DownloadProgressView.this.f58422gl.getMax());
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                DownloadProgressView downloadProgressView = DownloadProgressView.this;
                downloadProgressView.f58413Oa.setText(C15132a.m68801aK(downloadProgressView.mAdInfo));
                DownloadProgressView.this.f58413Oa.setVisibility(0);
                DownloadProgressView.this.f58422gl.setVisibility(8);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                DownloadProgressView.this.f58413Oa.setVisibility(8);
                DownloadProgressView.this.f58422gl.setVisibility(0);
                DownloadProgressView downloadProgressView = DownloadProgressView.this;
                downloadProgressView.f58422gl.m64365e(C15132a.m68822af(downloadProgressView.mAdInfo), DownloadProgressView.this.f58422gl.getMax());
            }

            @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a
            public final void onPaused(int i2) {
                DownloadProgressView.this.f58413Oa.setVisibility(8);
                DownloadProgressView.this.f58422gl.setVisibility(0);
                DownloadProgressView.this.f58422gl.m64365e(C15132a.m68777Nx(), i2);
            }
        };
        initAttrs(context, attributeSet);
        initView();
    }

    @SuppressLint({"CustomViewStyleable"})
    private void initAttrs(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C14385R.styleable.ksad_DownloadProgressView);
        this.f58414Ob = typedArrayObtainStyledAttributes.getColor(C14385R.styleable.ksad_DownloadProgressView_ksad_downloadTextColor, -117146);
        this.f58415Oc = typedArrayObtainStyledAttributes.getColor(C14385R.styleable.ksad_DownloadProgressView_ksad_downloadLeftTextColor, -1);
        this.f58416Od = typedArrayObtainStyledAttributes.getColor(C14385R.styleable.ksad_DownloadProgressView_ksad_downloadRightTextColor, -117146);
        this.f58417Oe = typedArrayObtainStyledAttributes.getDimensionPixelSize(C14385R.styleable.ksad_DownloadProgressView_ksad_downloadTextSize, C14445a.m66635a(getContext(), 11.0f));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C14385R.styleable.ksad_DownloadProgressView_ksad_progressDrawable);
        this.f58418Of = drawable;
        if (drawable == null) {
            mo62932ou();
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(C14385R.styleable.ksad_DownloadProgressView_ksad_backgroundDrawable);
        this.f58419Og = drawable2;
        if (drawable2 == null) {
            mo62933ov();
        }
        String string = typedArrayObtainStyledAttributes.getString(C14385R.styleable.ksad_DownloadProgressView_ksad_downloadingFormat);
        this.f58420Oh = string;
        if (string == null) {
            this.f58420Oh = "下载中  %s%%";
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: ot */
    public void mo62931ot() {
        C15668m.inflate(getContext(), C14385R.layout.ksad_download_progress_layout, this);
    }

    /* JADX INFO: renamed from: ou */
    public void mo62932ou() {
        this.f58418Of = getResources().getDrawable(C14385R.drawable.ksad_feed_download_progress);
    }

    /* JADX INFO: renamed from: ov */
    public void mo62933ov() {
        this.f58419Og = getResources().getDrawable(C14385R.drawable.ksad_feed_app_download_before_bg);
    }

    private void initView() {
        mo62931ot();
        TextProgressBar textProgressBar = (TextProgressBar) findViewById(C14385R.id.ksad_progress_bar);
        this.f58422gl = textProgressBar;
        textProgressBar.setTextDimen(this.f58417Oe);
        this.f58422gl.setTextColor(this.f58415Oc, this.f58416Od);
        this.f58422gl.setProgressDrawable(this.f58418Of);
        TextView textView = (TextView) findViewById(C14385R.id.ksad_normal_text);
        this.f58413Oa = textView;
        textView.setTextColor(this.f58414Ob);
        this.f58413Oa.setTextSize(0, this.f58417Oe);
        this.f58413Oa.setVisibility(0);
        this.f58413Oa.setBackground(this.f58419Og);
        findViewById(C14385R.id.ksad_foreground_cover).setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.widget.DownloadProgressView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DownloadProgressView.this.performClick();
            }
        });
    }

    /* JADX INFO: renamed from: aA */
    public final void m62935aA(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        this.mAdInfo = adInfoM69168eO;
        this.f58413Oa.setText(C15132a.m68801aK(adInfoM69168eO));
        this.f58422gl.setVisibility(8);
        this.f58413Oa.setVisibility(0);
    }

    public KsAppDownloadListener getAppDownloadListener() {
        return this.f58421en;
    }
}
