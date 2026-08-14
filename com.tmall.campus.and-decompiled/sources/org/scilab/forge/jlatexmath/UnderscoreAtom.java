package org.scilab.forge.jlatexmath;

/* JADX INFO: loaded from: classes8.dex */
public class UnderscoreAtom extends Atom {

    /* JADX INFO: renamed from: w */
    public static SpaceAtom f78678w = new SpaceAtom(0, 0.7f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: s */
    public static SpaceAtom f78677s = new SpaceAtom(0, 0.06f, 0.0f, 0.0f);

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        float defaultRuleThickness = teXEnvironment.getTeXFont().getDefaultRuleThickness(teXEnvironment.getStyle());
        HorizontalBox horizontalBox = new HorizontalBox(f78677s.createBox(teXEnvironment));
        horizontalBox.add(new HorizontalRule(defaultRuleThickness, f78678w.createBox(teXEnvironment).getWidth(), 0.0f));
        return horizontalBox;
    }
}
