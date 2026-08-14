package org.scilab.forge.jlatexmath;

/* JADX INFO: loaded from: classes8.dex */
public class SmashedAtom extends Atom {

    /* JADX INFO: renamed from: at */
    private Atom f78668at;

    /* JADX INFO: renamed from: d */
    private boolean f78669d;

    /* JADX INFO: renamed from: h */
    private boolean f78670h;

    public SmashedAtom(Atom atom, String str) {
        this.f78670h = true;
        this.f78669d = true;
        this.f78668at = atom;
        if ("t".equals(str)) {
            this.f78669d = false;
        } else if ("b".equals(str)) {
            this.f78670h = false;
        }
    }

    public SmashedAtom(Atom atom) {
        this.f78670h = true;
        this.f78669d = true;
        this.f78668at = atom;
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        Box boxCreateBox = this.f78668at.createBox(teXEnvironment);
        if (this.f78670h) {
            boxCreateBox.setHeight(0.0f);
        }
        if (this.f78669d) {
            boxCreateBox.setDepth(0.0f);
        }
        return boxCreateBox;
    }
}
