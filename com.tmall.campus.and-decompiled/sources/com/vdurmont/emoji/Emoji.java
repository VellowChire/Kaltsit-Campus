package com.vdurmont.emoji;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.UnsupportedEncodingException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class Emoji {
    public final List<String> aliases;
    public final String description;
    public final String htmlDec;
    public final String htmlHex;
    public final boolean supportsFitzpatrick;
    public final List<String> tags;
    public final String unicode;

    public Emoji(String str, boolean z, List<String> list, List<String> list2, byte... bArr) {
        this.description = str;
        this.supportsFitzpatrick = z;
        this.aliases = Collections.unmodifiableList(list);
        this.tags = Collections.unmodifiableList(list2);
        try {
            this.unicode = new String(bArr, "UTF-8");
            int length = getUnicode().length();
            String[] strArr = new String[length];
            String[] strArr2 = new String[length];
            int iCharCount = 0;
            int i = 0;
            while (iCharCount < length) {
                int iCodePointAt = getUnicode().codePointAt(iCharCount);
                strArr[i] = String.format("&#%d;", Integer.valueOf(iCodePointAt));
                strArr2[i] = String.format("&#x%x;", Integer.valueOf(iCodePointAt));
                iCharCount += Character.charCount(iCodePointAt);
                i++;
            }
            this.htmlDec = stringJoin(strArr, i);
            this.htmlHex = stringJoin(strArr2, i);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    public final String stringJoin(String[] strArr, int i) {
        String str = "";
        for (int i2 = 0; i2 < i; i2++) {
            str = str + strArr[i2];
        }
        return str;
    }

    public List<String> getAliases() {
        return this.aliases;
    }

    public List<String> getTags() {
        return this.tags;
    }

    public String getUnicode() {
        return this.unicode;
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof Emoji) && ((Emoji) obj).getUnicode().equals(getUnicode());
    }

    public int hashCode() {
        return this.unicode.hashCode();
    }

    public String toString() {
        return "Emoji{description='" + this.description + DinamicTokenizer.TokenSQ + ", supportsFitzpatrick=" + this.supportsFitzpatrick + ", aliases=" + this.aliases + ", tags=" + this.tags + ", unicode='" + this.unicode + DinamicTokenizer.TokenSQ + ", htmlDec='" + this.htmlDec + DinamicTokenizer.TokenSQ + ", htmlHex='" + this.htmlHex + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
