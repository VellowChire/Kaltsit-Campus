package com.beizi.fusion;

import java.util.Stack;

/* JADX INFO: renamed from: com.beizi.fusion.el */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6176el {
    /* JADX INFO: renamed from: a */
    public static int m21085a(String str) {
        char cCharAt;
        Stack stack = new Stack();
        Stack stack2 = new Stack();
        int length = str.length();
        int i = 0;
        while (i < length) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                String str2 = "" + cCharAt2;
                while (true) {
                    int i2 = i + 1;
                    if (i2 >= length || (cCharAt = str.charAt(i2)) < '0' || cCharAt > '9') {
                        break;
                    }
                    str2 = str2 + cCharAt;
                    i = i2;
                }
                stack.push(str2);
            } else if (cCharAt2 == '(') {
                stack2.push("" + cCharAt2);
            } else if (cCharAt2 == ')') {
                while (!((String) stack2.peek()).equals("(")) {
                    stack.push("" + m21084a(Integer.parseInt((String) stack.pop()), (String) stack2.pop(), Integer.parseInt((String) stack.pop())));
                }
                stack2.pop();
            } else {
                if (!m21086a(cCharAt2)) {
                    throw new RuntimeException("无法识别" + cCharAt2);
                }
                if (stack2.empty()) {
                    stack2.push("" + cCharAt2);
                } else {
                    String str3 = "" + cCharAt2;
                    if (m21087b(str3) > m21087b((String) stack2.peek())) {
                        stack2.push(str3);
                    } else {
                        while (!stack2.empty() && m21087b(str3) <= m21087b((String) stack2.peek())) {
                            stack.push("" + m21084a(Integer.parseInt((String) stack.pop()), (String) stack2.pop(), Integer.parseInt((String) stack.pop())));
                        }
                        stack2.push(str3);
                    }
                }
            }
            i++;
        }
        while (!stack2.empty()) {
            stack.push("" + m21084a(Integer.parseInt((String) stack.pop()), (String) stack2.pop(), Integer.parseInt((String) stack.pop())));
        }
        return Integer.parseInt((String) stack.pop());
    }

    /* JADX INFO: renamed from: a */
    private static boolean m21086a(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '%';
    }

    /* JADX INFO: renamed from: b */
    private static float m21087b(String str) {
        str.getClass();
        switch (str) {
            case "%":
            case "*":
            case "/":
                return 2.0f;
            case "(":
                return 0.0f;
            case "+":
            case "-":
                return 1.0f;
            default:
                return -1.0f;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m21084a(int i, String str, int i2) {
        str.getClass();
        switch (str) {
            case "%":
                return i % i2;
            case "*":
                return i * i2;
            case "+":
                return i + i2;
            case "-":
                return i - i2;
            case "/":
                return i / i2;
            default:
                return 0;
        }
    }
}
