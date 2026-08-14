package org.scilab.forge.jlatexmath;

/* JADX INFO: loaded from: classes8.dex */
public class StrikeThroughAtom extends Atom {

    /* JADX INFO: renamed from: at */
    private Atom f78671at;

    public StrikeThroughAtom(Atom atom) {
        this.f78671at = atom;
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        TeXFont teXFont = teXEnvironment.getTeXFont();
        int style = teXEnvironment.getStyle();
        float axisHeight = teXFont.getAxisHeight(style);
        float defaultRuleThickness = teXFont.getDefaultRuleThickness(style);
        Box boxCreateBox = this.f78671at.createBox(teXEnvironment);
        HorizontalRule horizontalRule = new HorizontalRule(defaultRuleThickness, boxCreateBox.getWidth(), (-axisHeight) + defaultRuleThickness, false);
        HorizontalBox horizontalBox = new HorizontalBox();
        horizontalBox.add(boxCreateBox);
        horizontalBox.add(new StrutBox(-boxCreateBox.getWidth(), 0.0f, 0.0f, 0.0f));
        horizontalBox.add(horizontalRule);
        return horizontalBox;
    }
}
