package com.byazt.p635rq;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p369fl.C7796vf;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.rq.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 74, 16})
public class C9835vf extends AbstractViewOnTouchListenerC8137t<RichTextView> {

    /* JADX INFO: renamed from: fk */
    public float f44138fk;

    /* JADX INFO: renamed from: fy */
    public int f44139fy;

    /* JADX INFO: renamed from: gm */
    public String f44140gm;

    /* JADX INFO: renamed from: lz */
    public int f44141lz;

    /* JADX INFO: renamed from: st */
    public String f44142st;

    /* JADX INFO: renamed from: ud */
    public int f44143ud;

    /* JADX INFO: renamed from: vf */
    public String f44144vf;

    /* JADX INFO: renamed from: wm */
    public int f44145wm;

    public C9835vf(Context context) {
        super(context);
        this.f44143ud = Integer.MAX_VALUE;
        this.f44139fy = 2;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: mj, reason: merged with bridge method [inline-methods] */
    public RichTextView mo29260vf() {
        RichTextView richTextView = new RichTextView(this.f35222a);
        richTextView.m47236vf(this);
        return richTextView;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        ((RichTextView) this.f35261i).setRichText(this.f44144vf);
        ((RichTextView) this.f35261i).setTextSize(1, this.f44138fk);
        ((RichTextView) this.f35261i).setTextColor(this.f44141lz);
        ((RichTextView) this.f35261i).setLines(this.f44145wm);
        ((RichTextView) this.f35261i).setMaxLines(this.f44143ud);
        ((RichTextView) this.f35261i).setGravity(this.f44139fy);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.mo27549vf(str, str2);
        str.hashCode();
        switch (str) {
            case "textAlign":
                this.f44139fy = m47252z(str2);
                break;
            case "textColor":
                this.f44141lz = C7796vf.m34329vf(str2);
                break;
            case "textStyle":
                this.f44142st = str2;
                break;
            case "textSize":
                this.f44138fk = Float.parseFloat(str2);
                break;
            case "text":
                this.f44144vf = str2;
                break;
            case "lines":
                this.f44145wm = Integer.parseInt(str2);
                break;
            case "maxLines":
                this.f44143ud = Integer.parseInt(str2);
                break;
            case "ellipsize":
                this.f44140gm = str2;
                break;
        }
    }

    /* JADX INFO: renamed from: z */
    private int m47252z(String str) {
        str.hashCode();
        switch (str) {
            case "center":
                return 17;
            case "left":
                return 3;
            case "right":
                return 5;
            default:
                return 2;
        }
    }
}
