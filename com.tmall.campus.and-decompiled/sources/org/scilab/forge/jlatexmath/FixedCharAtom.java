package org.scilab.forge.jlatexmath;

/* JADX INFO: loaded from: classes8.dex */
public class FixedCharAtom extends CharSymbol {

    /* JADX INFO: renamed from: cf */
    private final CharFont f78632cf;

    public FixedCharAtom(CharFont charFont) {
        this.f78632cf = charFont;
    }

    @Override // org.scilab.forge.jlatexmath.CharSymbol
    public CharFont getCharFont(TeXFont teXFont) {
        return this.f78632cf;
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        return new CharBox(teXEnvironment.getTeXFont().getChar(this.f78632cf, teXEnvironment.getStyle()));
    }
}
