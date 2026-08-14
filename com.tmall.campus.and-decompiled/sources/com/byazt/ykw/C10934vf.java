package com.byazt.ykw;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p635rq.C9834a;
import com.byazt.p635rq.UGTextView;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ykw.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 81, 16})
public class C10934vf extends C9834a {

    /* JADX INFO: renamed from: fk */
    public String f49793fk;

    /* JADX INFO: renamed from: st */
    public String f49794st;

    /* JADX INFO: renamed from: ud */
    public String f49795ud;

    public C10934vf(Context context) {
        super(context);
    }

    @Override // com.byazt.p635rq.C9834a, com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        if (TextUtils.isEmpty(this.f49795ud) || TextUtils.equals(this.f49795ud, "null")) {
            this.f49795ud = "";
        }
        if (TextUtils.isEmpty(this.f49794st) || TextUtils.equals(this.f49794st, "null")) {
            this.f49794st = "";
        }
        String str = this.f49794st + this.f49795ud;
        ((C9834a) this).f44135vf = str;
        m53373z(str);
        ((UGTextView) this.f35261i).setGravity(17);
    }

    /* JADX INFO: renamed from: vf */
    public void mo53370vf(int i, int i2, int i3) {
        if (i <= 0 && !TextUtils.isEmpty(this.f49793fk)) {
            String str = this.f49793fk;
            ((C9834a) this).f44135vf = str;
            m53373z(str);
            return;
        }
        if (TextUtils.isEmpty(this.f49795ud) || TextUtils.equals(this.f49795ud, "null")) {
            this.f49795ud = "";
        }
        if (TextUtils.isEmpty(this.f49794st) || TextUtils.equals(this.f49794st, "null")) {
            this.f49794st = "";
        }
        String str2 = this.f49794st + i + this.f49795ud;
        ((C9834a) this).f44135vf = str2;
        m53373z(str2);
    }

    /* JADX INFO: renamed from: z */
    public void m53373z(String str) {
        ((UGTextView) this.f35261i).setText(str);
        try {
            float fMeasureText = ((UGTextView) this.f35261i).getPaint().measureText(str);
            if (fMeasureText >= 0.0f) {
                m36671dt((int) fMeasureText);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.p635rq.C9834a, com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        super.mo27549vf(str, str2);
        str.hashCode();
        switch (str) {
            case "before":
                this.f49794st = str2;
                break;
            case "finish":
                this.f49793fk = str2;
                break;
            case "after":
                this.f49795ud = str2;
                break;
        }
    }
}
