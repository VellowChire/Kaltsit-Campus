package com.byazt.p274bb;

import android.content.Context;
import android.text.TextUtils;
import android.widget.EditText;
import com.byazt.p369fl.C7796vf;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.common.MUSConstants;

/* JADX INFO: renamed from: com.byazt.bb.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 500, 16})
public class C7155vf extends AbstractViewOnTouchListenerC8137t<EditText> {

    /* JADX INFO: renamed from: cm */
    public String f29846cm;

    /* JADX INFO: renamed from: ef */
    public String f29847ef;

    /* JADX INFO: renamed from: fk */
    public float f29848fk;

    /* JADX INFO: renamed from: fy */
    public int f29849fy;

    /* JADX INFO: renamed from: gm */
    public String f29850gm;

    /* JADX INFO: renamed from: lz */
    public int f29851lz;

    /* JADX INFO: renamed from: st */
    public String f29852st;

    /* JADX INFO: renamed from: ud */
    public int f29853ud;

    /* JADX INFO: renamed from: vf */
    public int f29854vf;

    /* JADX INFO: renamed from: wm */
    public int f29855wm;

    public C7155vf(Context context) {
        super(context);
        this.f29854vf = 1;
        this.f29853ud = Integer.MAX_VALUE;
        this.f29849fy = 2;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: mj, reason: merged with bridge method [inline-methods] */
    public EditText mo29260vf() {
        UGEditText uGEditText = new UGEditText(this.f35222a);
        uGEditText.m29256vf(this);
        return uGEditText;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        ((EditText) this.f35261i).setInputType(this.f29854vf);
        ((EditText) this.f35261i).setText(this.f29847ef);
        ((EditText) this.f35261i).setTextSize(1, this.f29848fk);
        ((EditText) this.f35261i).setTextColor(this.f29851lz);
        ((EditText) this.f35261i).setLines(this.f29855wm);
        ((EditText) this.f35261i).setMaxLines(this.f29853ud);
        ((EditText) this.f35261i).setGravity(this.f29849fy);
        ((EditText) this.f35261i).setHint(this.f29846cm);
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
                this.f29849fy = m29257l(str2);
                break;
            case "textColor":
                this.f29851lz = C7796vf.m34329vf(str2);
                break;
            case "textStyle":
                this.f29852st = str2;
                break;
            case "textSize":
                this.f29848fk = Float.parseFloat(str2);
                break;
            case "hint":
                this.f29846cm = str2;
                break;
            case "text":
                this.f29847ef = str2;
                break;
            case "lines":
                this.f29855wm = Integer.parseInt(str2);
                break;
            case "maxLines":
                this.f29853ud = Integer.parseInt(str2);
                break;
            case "ellipsize":
                this.f29850gm = str2;
                break;
            case "inputType":
                this.f29854vf = m29258z(str2);
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /* JADX INFO: renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m29258z(String str) {
        byte b;
        switch (str.hashCode()) {
            case -1034364087:
                b = !str.equals("number") ? (byte) -1 : (byte) 2;
                break;
            case 3556653:
                if (str.equals("text")) {
                    b = 4;
                    break;
                }
                break;
            case 96619420:
                if (str.equals("email")) {
                    b = 3;
                    break;
                }
                break;
            case 106642798:
                if (str.equals("phone")) {
                    b = 1;
                    break;
                }
                break;
            case 1216985755:
                if (str.equals(MUSConstants.PASSWORD)) {
                    b = 0;
                    break;
                }
                break;
        }
        if (b == 0) {
            return 128;
        }
        if (b == 1) {
            return 3;
        }
        if (b != 2) {
            return b != 3 ? 1 : 32;
        }
        return 2;
    }

    /* JADX INFO: renamed from: l */
    private int m29257l(String str) {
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
