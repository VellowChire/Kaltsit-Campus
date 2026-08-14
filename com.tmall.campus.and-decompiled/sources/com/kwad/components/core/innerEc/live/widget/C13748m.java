package com.kwad.components.core.innerEc.live.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.m */
/* JADX INFO: loaded from: classes5.dex */
public final class C13748m {

    @NonNull
    private final SpannableStringBuilder aaf;
    private boolean aag = true;
    private Context mContext;

    public C13748m(Context context, @Nullable SpannableStringBuilder spannableStringBuilder) {
        this.aaf = spannableStringBuilder;
        this.mContext = context;
    }

    /* JADX INFO: renamed from: b */
    private C13748m m63880b(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return this;
        }
        this.aaf.append(charSequence);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final C13748m m63881a(@Nullable final a aVar) {
        if (aVar != null && !TextUtils.isEmpty(aVar.aaj)) {
            m63880b(aVar.aaj);
            int length = length();
            int length2 = length - aVar.length();
            if (aVar.aak != 0) {
                m63879a(new ForegroundColorSpan(aVar.aak) { // from class: com.kwad.components.core.innerEc.live.widget.m.1
                    @Override // android.text.style.ForegroundColorSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(@NonNull TextPaint textPaint) {
                        super.updateDrawState(textPaint);
                        if (aVar.aam) {
                            textPaint.setFakeBoldText(true);
                        }
                        if (aVar.aan != null) {
                            textPaint.setTypeface(aVar.aan);
                        }
                    }
                }, length2, length);
            }
            if (aVar.f59313Fx != 0) {
                C13750o c13750o = new C13750o(3.0f, 0.0f, 3.0f, aVar.f59313Fx);
                c13750o.m63894aO(true);
                m63879a(c13750o, length2, length);
            }
            if (aVar.aal > 0) {
                m63879a(new AbsoluteSizeSpan(aVar.aal), length2, length);
            }
            if (aVar.aao != null) {
                m63879a(new C13749n(aVar.aao), length2, length);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    private C13748m m63879a(Object obj, int i, int i2) {
        this.aaf.setSpan(obj, i, i2, 33);
        return this;
    }

    private int length() {
        return this.aaf.length();
    }

    /* JADX INFO: renamed from: ti */
    public final SpannableStringBuilder m63882ti() {
        return this.aaf;
    }

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.m$a */
    public static class a {

        /* JADX INFO: renamed from: Fx */
        @ColorInt
        private int f59313Fx;

        @NonNull
        private CharSequence aaj;

        @ColorInt
        private int aak;
        private int aal;
        private boolean aam;
        private Typeface aan;
        private View.OnClickListener aao;
        private Context mContext;

        public a(@NonNull CharSequence charSequence, Context context) {
            this.aaj = charSequence;
            this.mContext = context;
        }

        /* JADX INFO: renamed from: bk */
        public final a m63892bk(@ColorRes int i) {
            m63884bl(ContextCompat.getColor(this.mContext, i));
            return this;
        }

        /* JADX INFO: renamed from: bl */
        private a m63884bl(@ColorInt int i) {
            this.aak = i;
            return this;
        }

        /* JADX INFO: renamed from: bm */
        public final a m63893bm(@ColorRes int i) {
            if (i != 0) {
                m63885bn(ContextCompat.getColor(this.mContext, i));
            }
            return this;
        }

        /* JADX INFO: renamed from: bn */
        private a m63885bn(@ColorInt int i) {
            this.f59313Fx = i;
            return this;
        }

        public final int length() {
            return this.aaj.length();
        }
    }
}
