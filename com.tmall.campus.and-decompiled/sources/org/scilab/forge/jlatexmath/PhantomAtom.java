package org.scilab.forge.jlatexmath;

/* JADX INFO: loaded from: classes8.dex */
public class PhantomAtom extends Atom implements Row {

    /* JADX INFO: renamed from: d */
    private boolean f78645d;
    private RowAtom elements;

    /* JADX INFO: renamed from: h */
    private boolean f78646h;

    /* JADX INFO: renamed from: w */
    private boolean f78647w;

    public PhantomAtom(Atom atom) {
        this.f78647w = true;
        this.f78646h = true;
        this.f78645d = true;
        if (atom == null) {
            this.elements = new RowAtom();
        } else {
            this.elements = new RowAtom(atom);
        }
    }

    public PhantomAtom(Atom atom, boolean z, boolean z2, boolean z3) {
        this(atom);
        this.f78647w = z;
        this.f78646h = z2;
        this.f78645d = z3;
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        Box boxCreateBox = this.elements.createBox(teXEnvironment);
        return new StrutBox(this.f78647w ? boxCreateBox.getWidth() : 0.0f, this.f78646h ? boxCreateBox.getHeight() : 0.0f, this.f78645d ? boxCreateBox.getDepth() : 0.0f, boxCreateBox.getShift());
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public int getLeftType() {
        return this.elements.getLeftType();
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public int getRightType() {
        return this.elements.getRightType();
    }

    @Override // org.scilab.forge.jlatexmath.Row
    public void setPreviousAtom(Dummy dummy) {
        this.elements.setPreviousAtom(dummy);
    }
}
