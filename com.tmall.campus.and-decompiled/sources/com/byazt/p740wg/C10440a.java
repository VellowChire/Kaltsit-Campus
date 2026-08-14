package com.byazt.p740wg;

import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.byazt.lnd.AbstractC8837vf;
import com.byazt.p316cy.AbstractC7466vf;
import com.byazt.p318da.AbstractC7474vf;
import com.byazt.p408hf.AbstractC8122vf;
import com.byazt.p488kq.AbstractC8683vf;
import com.byazt.p529mt.AbstractC8994vf;
import com.byazt.p562oh.C9289dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p725vp.AbstractC10352vf;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.byazt.wg.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1187, 63})
public class C10440a {

    /* JADX INFO: renamed from: a */
    public final String f47481a;

    /* JADX INFO: renamed from: dt */
    public final String f47482dt;

    /* JADX INFO: renamed from: fo */
    public final String f47483fo;

    /* JADX INFO: renamed from: g */
    public final String f47484g;

    /* JADX INFO: renamed from: i */
    public final String f47485i;

    /* JADX INFO: renamed from: l */
    public final String f47486l;

    /* JADX INFO: renamed from: mj */
    public final String f47487mj;

    /* JADX INFO: renamed from: t */
    public final String f47488t;

    /* JADX INFO: renamed from: vf */
    public final String f47489vf;

    /* JADX INFO: renamed from: w */
    public final String f47490w;

    /* JADX INFO: renamed from: y */
    public final String f47491y;

    /* JADX INFO: renamed from: z */
    public final String f47492z;

    public C10440a() {
        this.f47488t = "";
        this.f47489vf = "";
        this.f47481a = "";
        this.f47482dt = "";
        this.f47485i = "";
        this.f47490w = "";
        this.f47487mj = "";
        this.f47491y = "";
        this.f47484g = "";
        this.f47483fo = "";
        this.f47492z = "";
        this.f47486l = "";
    }

    public C10440a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.f47488t = str;
        this.f47489vf = str2;
        this.f47481a = str3;
        this.f47482dt = str4;
        this.f47485i = str5;
        this.f47490w = str6;
        this.f47487mj = str7;
        this.f47491y = str8;
        this.f47484g = str9;
        this.f47483fo = str10;
        this.f47492z = str11;
        this.f47486l = str12;
    }

    /* JADX INFO: renamed from: vf */
    public SparseArray<Object> m50973vf() {
        C9289dt c9289dtM43885vf = C9289dt.m43885vf();
        c9289dtM43885vf.m43889vf(8003, this.f47488t);
        c9289dtM43885vf.m43889vf(8534, this.f47489vf);
        c9289dtM43885vf.m43889vf(8535, this.f47481a);
        c9289dtM43885vf.m43889vf(8536, this.f47482dt);
        c9289dtM43885vf.m43889vf(8537, this.f47485i);
        c9289dtM43885vf.m43889vf(8538, this.f47490w);
        c9289dtM43885vf.m43889vf(8539, this.f47487mj);
        c9289dtM43885vf.m43889vf(8540, this.f47491y);
        c9289dtM43885vf.m43889vf(8541, this.f47484g);
        c9289dtM43885vf.m43889vf(8542, this.f47483fo);
        c9289dtM43885vf.m43889vf(8543, this.f47492z);
        c9289dtM43885vf.m43889vf(8544, this.f47486l);
        return c9289dtM43885vf.m43887a();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public String m50970a() {
        return this.f47488t;
    }

    @Nullable
    /* JADX INFO: renamed from: t */
    public String m50972t() {
        return this.f47482dt;
    }

    @Nullable
    /* JADX INFO: renamed from: vf */
    public C10442vf m50974vf(int i, int i2) {
        switch (i) {
            case 1:
                return new C10442vf(this.f47485i, AbstractC10352vf.class);
            case 2:
                return new C10442vf(this.f47490w, AbstractC7466vf.class);
            case 3:
                return new C10442vf(this.f47484g, AbstractC8122vf.class);
            case 4:
            case 6:
            default:
                return null;
            case 5:
                if (i2 == 4) {
                    return new C10442vf(this.f47483fo, AbstractC7474vf.class);
                }
                if (i2 == 5) {
                    return new C10442vf(this.f47492z, AbstractC8994vf.class);
                }
                if (i2 == 3) {
                    return new C10442vf(this.f47485i, AbstractC10352vf.class);
                }
                return new C10442vf(this.f47483fo, AbstractC7474vf.class);
            case 7:
                if (i2 == 6) {
                    return new C10442vf(this.f47487mj, AbstractC8683vf.class);
                }
                if (i2 == 7) {
                    return new C10442vf(this.f47491y, AbstractC8837vf.class);
                }
                if (i2 == 8) {
                    return new C10442vf(this.f47490w, AbstractC7466vf.class);
                }
                return new C10442vf(this.f47487mj, AbstractC8683vf.class);
            case 8:
                return new C10442vf(this.f47491y, AbstractC8837vf.class);
            case 9:
                break;
            case 10:
                if (i2 == 1) {
                    return new C10442vf(this.f47490w, AbstractC7466vf.class);
                }
                if (i2 == 2) {
                    return new C10442vf(this.f47491y, AbstractC8837vf.class);
                }
                break;
        }
        return new C10442vf(this.f47492z, AbstractC8994vf.class);
    }

    /* JADX INFO: renamed from: dt */
    public boolean m50971dt() {
        return TextUtils.equals(this.f47486l, "1");
    }

    public String toString() {
        return "GMCustomInitConfig{mAppId='" + this.f47489vf + DinamicTokenizer.TokenSQ + ", mAppKey='" + this.f47481a + DinamicTokenizer.TokenSQ + ", mADNName='" + this.f47488t + DinamicTokenizer.TokenSQ + ", mAdnInitClassName='" + this.f47482dt + DinamicTokenizer.TokenSQ + ", mBannerClassName='" + this.f47485i + DinamicTokenizer.TokenSQ + ", mInterstitialClassName='" + this.f47490w + DinamicTokenizer.TokenSQ + ", mRewardClassName='" + this.f47487mj + DinamicTokenizer.TokenSQ + ", mFullVideoClassName='" + this.f47491y + DinamicTokenizer.TokenSQ + ", mSplashClassName='" + this.f47484g + DinamicTokenizer.TokenSQ + ", mDrawClassName='" + this.f47492z + DinamicTokenizer.TokenSQ + ", mFeedClassName='" + this.f47483fo + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
