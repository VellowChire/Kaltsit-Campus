package org.scilab.forge.jlatexmath;

/* JADX INFO: loaded from: classes8.dex */
public class RuleAtom extends Atom {

    /* JADX INFO: renamed from: h */
    private float f78665h;
    private int hunit;

    /* JADX INFO: renamed from: r */
    private float f78666r;
    private int runit;

    /* JADX INFO: renamed from: w */
    private float f78667w;
    private int wunit;

    public RuleAtom(int i, float f, int i2, float f2, int i3, float f3) {
        this.wunit = i;
        this.hunit = i2;
        this.runit = i3;
        this.f78667w = f;
        this.f78665h = f2;
        this.f78666r = f3;
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        return new HorizontalRule(this.f78665h * SpaceAtom.getFactor(this.hunit, teXEnvironment), this.f78667w * SpaceAtom.getFactor(this.wunit, teXEnvironment), this.f78666r * SpaceAtom.getFactor(this.runit, teXEnvironment));
    }
}
