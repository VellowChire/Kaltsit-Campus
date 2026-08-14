package com.byazt.p354eq;

import android.text.TextUtils;
import com.byazt.p649se.AbstractC9902l;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.eq.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 27, 3})
public class C7681ju extends AbstractC9902l {

    /* JADX INFO: renamed from: a */
    public int f32730a;

    /* JADX INFO: renamed from: t */
    public int f32731t;

    /* JADX INFO: renamed from: vf */
    public String f32732vf;

    @Override // com.byazt.p649se.AbstractC9902l
    public double getDuration() {
        return 0.0d;
    }

    public C7681ju(String str) {
        this.f32732vf = str;
    }

    public C7681ju(String str, int i, int i2) {
        this.f32732vf = str;
        this.f32730a = i;
        this.f32731t = i2;
    }

    @Override // com.byazt.p649se.AbstractC9902l
    public int getHeight() {
        return this.f32731t;
    }

    @Override // com.byazt.p649se.AbstractC9902l
    public int getWidth() {
        return this.f32730a;
    }

    @Override // com.byazt.p649se.AbstractC9902l
    public String getImageUrl() {
        if (!TextUtils.isEmpty(this.f32732vf)) {
            return this.f32732vf;
        }
        return "";
    }

    @Override // com.byazt.p649se.AbstractC9902l
    public boolean isValid() {
        return !TextUtils.isEmpty(this.f32732vf);
    }
}
