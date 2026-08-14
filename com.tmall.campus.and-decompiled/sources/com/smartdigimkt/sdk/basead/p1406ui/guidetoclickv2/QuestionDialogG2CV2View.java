package com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.widget.TextView;
import com.smartdigimkt.p1310d2.ViewOnClickListenerC17652a1;
import com.smartdigimkt.p1310d2.ViewOnClickListenerC17655b1;
import com.smartdigimkt.p1310d2.ViewOnClickListenerC17709z0;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class QuestionDialogG2CV2View extends BaseG2CV2View {

    /* JADX INFO: renamed from: h */
    public TextView f69746h;

    /* JADX INFO: renamed from: i */
    public TextView f69747i;

    /* JADX INFO: renamed from: j */
    public String f69748j;

    /* JADX INFO: renamed from: k */
    public String f69749k;

    public QuestionDialogG2CV2View(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void initView(int i, int i2) {
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_v2_question_dialog", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        TextView textView = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_question_answer1", "id"));
        this.f69746h = textView;
        textView.setOnClickListener(new ViewOnClickListenerC17709z0(this));
        TextView textView2 = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_question_answer2", "id"));
        this.f69747i = textView2;
        textView2.setOnClickListener(new ViewOnClickListenerC17652a1(this));
        if (!TextUtils.isEmpty(this.f69748j)) {
            this.f69746h.setText(this.f69748j);
        }
        if (!TextUtils.isEmpty(this.f69749k)) {
            this.f69747i.setText(this.f69749k);
        }
        setOnClickListener(new ViewOnClickListenerC17655b1());
    }

    public void setQuestionAnswer(String str, String str2) {
        this.f69748j = str;
        this.f69749k = str2;
    }
}
