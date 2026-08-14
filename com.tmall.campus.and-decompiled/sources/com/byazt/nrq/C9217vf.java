package com.byazt.nrq;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import com.byazt.p283bm.C7247i;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.nrq.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 858, 16})
public class C9217vf extends AbstractViewOnTouchListenerC8137t<UgenGif> {

    /* JADX INFO: renamed from: lz */
    public ImageView.ScaleType f41014lz;

    /* JADX INFO: renamed from: vf */
    public String f41015vf;

    public C9217vf(Context context) {
        super(context);
        this.f41014lz = ImageView.ScaleType.FIT_CENTER;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: mj, reason: merged with bridge method [inline-methods] */
    public UgenGif mo29260vf() {
        UgenGif ugenGif = new UgenGif(this.f35222a);
        this.f35261i = ugenGif;
        ugenGif.m43473vf(this);
        return (UgenGif) this.f35261i;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        m43474y();
        ((UgenGif) this.f35261i).setScaleType(this.f41014lz);
    }

    /* JADX INFO: renamed from: y */
    private void m43474y() {
        if (TextUtils.isEmpty(this.f41015vf)) {
            return;
        }
        if (this.f41015vf.startsWith("local://")) {
            try {
                C8819lg.m41042vf(this.f35222a, this.f41015vf.replace("local://", ""), (ImageView) this.f35261i, 320);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        C7247i.m29957vf().m29959a().mo29971vf(this.f35252g, this.f41015vf, (ImageView) this.f35261i, null);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        super.mo27549vf(str, str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.hashCode();
        if (str.equals("scaleType")) {
            this.f41014lz = m43475z(str2);
        } else if (str.equals("src")) {
            this.f41015vf = str2;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: z */
    private ImageView.ScaleType m43475z(String str) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    b = 0;
                }
                break;
            case -1274298614:
                if (str.equals("fitEnd")) {
                    b = 1;
                }
                break;
            case -522179887:
                if (str.equals("fitStart")) {
                    b = 2;
                }
                break;
            case -340708175:
                if (str.equals("centerInside")) {
                    b = 3;
                }
                break;
            case 97441490:
                if (str.equals("fitXY")) {
                    b = 4;
                }
                break;
            case 520762310:
                if (str.equals("fitCenter")) {
                    b = 5;
                }
                break;
            case 1161480325:
                if (str.equals("centerCrop")) {
                    b = 6;
                }
                break;
        }
        switch (b) {
            case 0:
                return ImageView.ScaleType.CENTER;
            case 1:
                return ImageView.ScaleType.FIT_END;
            case 2:
                return ImageView.ScaleType.FIT_START;
            case 3:
                return ImageView.ScaleType.CENTER_INSIDE;
            case 4:
            default:
                return scaleType;
            case 5:
                return ImageView.ScaleType.FIT_CENTER;
            case 6:
                return ImageView.ScaleType.CENTER_CROP;
        }
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t, com.byazt.p283bm.InterfaceC7246dt
    /* JADX INFO: renamed from: i */
    public void mo29948i() {
        super.mo29948i();
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t, com.byazt.p283bm.InterfaceC7246dt
    /* JADX INFO: renamed from: vf */
    public void mo29954vf(boolean z) {
        super.mo29954vf(z);
        if (z) {
            mo27545a();
        }
    }
}
