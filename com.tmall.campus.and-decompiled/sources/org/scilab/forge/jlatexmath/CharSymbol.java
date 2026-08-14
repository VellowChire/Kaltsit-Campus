package org.scilab.forge.jlatexmath;

/* JADX INFO: loaded from: classes8.dex */
public abstract class CharSymbol extends Atom {
    private boolean textSymbol = false;

    public abstract CharFont getCharFont(TeXFont teXFont);

    public void markAsTextSymbol() {
        this.textSymbol = true;
    }

    public void removeMark() {
        this.textSymbol = false;
    }

    public boolean isMarkedAsTextSymbol() {
        return this.textSymbol;
    }
}
