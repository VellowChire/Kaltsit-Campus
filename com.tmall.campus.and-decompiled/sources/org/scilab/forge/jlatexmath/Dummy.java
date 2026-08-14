package org.scilab.forge.jlatexmath;

/* JADX INFO: loaded from: classes8.dex */
public class Dummy {

    /* JADX INFO: renamed from: el */
    private Atom f78628el;
    private boolean textSymbol = false;
    private int type = -1;

    public Dummy(Atom atom) {
        this.f78628el = atom;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getType() {
        return this.type;
    }

    public int getLeftType() {
        int i = this.type;
        return i >= 0 ? i : this.f78628el.getLeftType();
    }

    public int getRightType() {
        int i = this.type;
        return i >= 0 ? i : this.f78628el.getRightType();
    }

    public boolean isCharSymbol() {
        return this.f78628el instanceof CharSymbol;
    }

    public boolean isCharInMathMode() {
        Atom atom = this.f78628el;
        return (atom instanceof CharAtom) && ((CharAtom) atom).isMathMode();
    }

    public CharFont getCharFont(TeXFont teXFont) {
        return ((CharSymbol) this.f78628el).getCharFont(teXFont);
    }

    public void changeAtom(FixedCharAtom fixedCharAtom) {
        this.textSymbol = false;
        this.type = -1;
        this.f78628el = fixedCharAtom;
    }

    public Box createBox(TeXEnvironment teXEnvironment) {
        if (this.textSymbol) {
            ((CharSymbol) this.f78628el).markAsTextSymbol();
        }
        Box boxCreateBox = this.f78628el.createBox(teXEnvironment);
        if (this.textSymbol) {
            ((CharSymbol) this.f78628el).removeMark();
        }
        return boxCreateBox;
    }

    public void markAsTextSymbol() {
        this.textSymbol = true;
    }

    public boolean isKern() {
        return this.f78628el instanceof SpaceAtom;
    }

    public void setPreviousAtom(Dummy dummy) {
        Cloneable cloneable = this.f78628el;
        if (cloneable instanceof Row) {
            ((Row) cloneable).setPreviousAtom(dummy);
        }
    }
}
