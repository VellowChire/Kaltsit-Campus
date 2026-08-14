package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.graphics.Color;
import android.text.Html;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class CloseHeaderView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public ViewGroup f69179a;

    /* JADX INFO: renamed from: b */
    public CloseImageView f69180b;

    /* JADX INFO: renamed from: c */
    public TextView f69181c;

    /* JADX INFO: renamed from: d */
    public String f69182d;

    /* JADX INFO: renamed from: e */
    public String f69183e;

    /* JADX INFO: renamed from: f */
    public long f69184f;

    public CloseHeaderView(Context context) {
        super(context);
        this.f69182d = "";
        this.f69183e = "";
        m77782a();
    }

    /* JADX INFO: renamed from: a */
    public final void m77782a() {
        setBackgroundColor(Color.parseColor("#000000"));
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_close_header_view", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        this.f69179a = (ViewGroup) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_feedback_ll_nobg_id", "id"));
        this.f69180b = (CloseImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_btn_close_ch_id", "id"));
        this.f69181c = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_tv_countdown_text", "id"));
        this.f69182d = getContext().getString(AbstractC19247k.m78322a(getContext(), "myoffer_count_down_to_rewarded", "string"));
        this.f69183e = getContext().getString(AbstractC19247k.m78322a(getContext(), "myoffer_count_down_finish_rewarded", "string"));
    }

    public CloseImageView getCloseImageView() {
        return this.f69180b;
    }

    public ViewGroup getFeedbackButton() {
        return this.f69179a;
    }

    public void refresh(long j) {
        if (j >= this.f69184f) {
            this.f69181c.setText(this.f69183e);
            this.f69181c.setTextColor(-1);
        } else {
            this.f69181c.setText(Html.fromHtml(String.format(this.f69182d, Integer.valueOf((int) Math.ceil((r0 - j) / 1000.0d)))));
        }
    }

    public void setDuration(long j) {
        this.f69184f = j;
    }

    public CloseHeaderView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69182d = "";
        this.f69183e = "";
        m77782a();
    }

    public CloseHeaderView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69182d = "";
        this.f69183e = "";
        m77782a();
    }
}
