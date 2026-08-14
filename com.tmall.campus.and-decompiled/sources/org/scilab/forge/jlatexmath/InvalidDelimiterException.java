package org.scilab.forge.jlatexmath;

/* JADX INFO: loaded from: classes8.dex */
public class InvalidDelimiterException extends JMathTeXException {
    private static final long serialVersionUID = 212553180078002724L;

    public InvalidDelimiterException(String str) {
        super("The symbol with the name '" + str + "' is not defined as a delimiter (del='true') in '" + TeXSymbolParser.RESOURCE_NAME + "'!");
    }

    public InvalidDelimiterException(char c, String str) {
        super("The character '" + c + "' is mapped to a symbol with the name '" + str + "', but that symbol is not defined as a delimiter (del='true') in '" + TeXSymbolParser.RESOURCE_NAME + "'!");
    }
}
