package org.scilab.forge.jlatexmath;

/* JADX INFO: loaded from: classes8.dex */
public class TextCircledAtom extends Atom {

    /* JADX INFO: renamed from: at */
    private Atom f78675at;

    public TextCircledAtom(Atom atom) {
        this.f78675at = atom;
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        Box boxCreateBox = SymbolAtom.get("bigcirc").createBox(teXEnvironment);
        boxCreateBox.setShift(SpaceAtom.getFactor(1, teXEnvironment) * (-0.07f));
        HorizontalBox horizontalBox = new HorizontalBox(this.f78675at.createBox(teXEnvironment), boxCreateBox.getWidth(), 2);
        horizontalBox.add(new StrutBox(-horizontalBox.getWidth(), 0.0f, 0.0f, 0.0f));
        horizontalBox.add(boxCreateBox);
        return horizontalBox;
    }
}
