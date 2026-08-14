package org.scilab.forge.jlatexmath;

import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: loaded from: classes8.dex */
public class NewEnvironmentMacro extends NewCommandMacro {
    public static void addNewEnvironment(String str, String str2, String str3, int i) throws ParseException {
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(" #");
        int i2 = i + 1;
        sb.append(i2);
        sb.append(TextNode.PADDING_TEXT);
        sb.append(str3);
        NewCommandMacro.addNewCommand(str + "@env", sb.toString(), i2);
    }

    public static void addReNewEnvironment(String str, String str2, String str3, int i) throws ParseException {
        if (NewCommandMacro.macrocode.get(str + "@env") == null) {
            throw new ParseException("Environment " + str + "is not defined ! Use newenvironment instead ...");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(" #");
        int i2 = i + 1;
        sb.append(i2);
        sb.append(TextNode.PADDING_TEXT);
        sb.append(str3);
        NewCommandMacro.addReNewCommand(str + "@env", sb.toString(), i2);
    }
}
