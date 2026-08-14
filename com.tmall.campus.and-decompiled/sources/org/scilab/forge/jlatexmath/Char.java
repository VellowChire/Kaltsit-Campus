package org.scilab.forge.jlatexmath;

import ru.noties.jlatexmath.awt.Font;

/* JADX INFO: loaded from: classes8.dex */
public class Char {

    /* JADX INFO: renamed from: c */
    private final char f78622c;
    private final Font font;
    private final int fontCode;

    /* JADX INFO: renamed from: m */
    private final Metrics f78623m;

    public Char(char c, Font font, int i, Metrics metrics) {
        this.font = font;
        this.fontCode = i;
        this.f78622c = c;
        this.f78623m = metrics;
    }

    public CharFont getCharFont() {
        return new CharFont(this.f78622c, this.fontCode);
    }

    public char getChar() {
        return this.f78622c;
    }

    public Font getFont() {
        return this.font;
    }

    public int getFontCode() {
        return this.fontCode;
    }

    public float getWidth() {
        return this.f78623m.getWidth();
    }

    public float getItalic() {
        return this.f78623m.getItalic();
    }

    public float getHeight() {
        return this.f78623m.getHeight();
    }

    public float getDepth() {
        return this.f78623m.getDepth();
    }

    public Metrics getMetrics() {
        return this.f78623m;
    }
}
