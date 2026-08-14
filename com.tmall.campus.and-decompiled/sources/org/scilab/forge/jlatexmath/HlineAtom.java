package org.scilab.forge.jlatexmath;

/* JADX INFO: loaded from: classes8.dex */
public class HlineAtom extends Atom {
    private float shift;
    private float width;

    public void setWidth(float f) {
        this.width = f;
    }

    public void setShift(float f) {
        this.shift = f;
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        HorizontalRule horizontalRule = new HorizontalRule(teXEnvironment.getTeXFont().getDefaultRuleThickness(teXEnvironment.getStyle()), this.width, this.shift, false);
        VerticalBox verticalBox = new VerticalBox();
        verticalBox.add(horizontalRule);
        verticalBox.type = 13;
        return verticalBox;
    }
}
