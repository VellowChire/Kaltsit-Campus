package org.scilab.forge.jlatexmath;

/* JADX INFO: loaded from: classes8.dex */
public class StyleAtom extends Atom {

    /* JADX INFO: renamed from: at */
    private Atom f78672at;
    private int style;

    public StyleAtom(int i, Atom atom) {
        this.style = i;
        this.f78672at = atom;
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        int style = teXEnvironment.getStyle();
        teXEnvironment.setStyle(this.style);
        Box boxCreateBox = this.f78672at.createBox(teXEnvironment);
        teXEnvironment.setStyle(style);
        return boxCreateBox;
    }
}
