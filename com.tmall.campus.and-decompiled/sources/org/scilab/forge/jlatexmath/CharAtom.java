package org.scilab.forge.jlatexmath;

import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;

/* JADX INFO: loaded from: classes8.dex */
public class CharAtom extends CharSymbol {

    /* JADX INFO: renamed from: c */
    private final char f78624c;
    private boolean mathMode;
    private String textStyle;

    public CharAtom(char c, String str, boolean z) {
        this.f78624c = c;
        this.textStyle = str;
        this.mathMode = z;
    }

    public CharAtom(char c, String str) {
        this(c, str, false);
    }

    public boolean isMathMode() {
        return this.mathMode;
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        String textStyle;
        if (this.textStyle == null && (textStyle = teXEnvironment.getTextStyle()) != null) {
            this.textStyle = textStyle;
        }
        boolean smallCap = teXEnvironment.getSmallCap();
        CharBox charBox = new CharBox(getChar(teXEnvironment.getTeXFont(), teXEnvironment.getStyle(), smallCap));
        return (smallCap && Character.isLowerCase(this.f78624c)) ? new ScaleBox(charBox, 0.800000011920929d, 0.800000011920929d) : charBox;
    }

    public char getCharacter() {
        return this.f78624c;
    }

    private Char getChar(TeXFont teXFont, int i, boolean z) {
        char upperCase = this.f78624c;
        if (z && Character.isLowerCase(upperCase)) {
            upperCase = Character.toUpperCase(this.f78624c);
        }
        String str = this.textStyle;
        if (str == null) {
            return teXFont.getDefaultChar(upperCase, i);
        }
        return teXFont.getChar(upperCase, str, i);
    }

    @Override // org.scilab.forge.jlatexmath.CharSymbol
    public CharFont getCharFont(TeXFont teXFont) {
        return getChar(teXFont, 0, false).getCharFont();
    }

    public String toString() {
        return "CharAtom: '" + this.f78624c + DXBindingXConstant.SINGLE_QUOTE;
    }
}
