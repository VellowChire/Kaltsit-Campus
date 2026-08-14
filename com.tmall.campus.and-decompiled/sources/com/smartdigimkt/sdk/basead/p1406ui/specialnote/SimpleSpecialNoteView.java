package com.smartdigimkt.sdk.basead.p1406ui.specialnote;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.TextView;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleSpecialNoteView extends BaseSpecialNoteView {
    public SimpleSpecialNoteView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.specialnote.BaseSpecialNoteView
    /* JADX INFO: renamed from: a */
    public final void mo77845a() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, getMeasuredHeight(), 0.0f);
        translateAnimation.setDuration(500L);
        startAnimation(translateAnimation);
        super.mo77845a();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.specialnote.BaseSpecialNoteView
    /* JADX INFO: renamed from: c */
    public final void mo77847c() {
        this.f69850l = getContext().getString(AbstractC19247k.m78322a(C19229g.m78213f().m78225d(), "myoffer_special_note_delay_click_simple", "string"));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.specialnote.BaseSpecialNoteView
    /* JADX INFO: renamed from: d */
    public final void mo77848d() {
        setOrientation(0);
        int iM78321a = AbstractC19247k.m78321a(getContext(), 5.0f);
        setPadding(iM78321a, 0, iM78321a, 0);
        setGravity(16);
        setBackgroundColor(Color.parseColor("#80000000"));
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_special_note_simple", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
        this.f69848j = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_special_countdown_text", "id"));
        this.f69849k = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_special_cancel_text", "id"));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.specialnote.BaseSpecialNoteView
    /* JADX INFO: renamed from: e */
    public final boolean mo77849e() {
        return true;
    }

    public SimpleSpecialNoteView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
