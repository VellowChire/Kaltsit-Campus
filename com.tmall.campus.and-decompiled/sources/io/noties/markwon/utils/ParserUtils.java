package io.noties.markwon.utils;

import androidx.annotation.NonNull;
import org.commonmark.node.Node;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ParserUtils {
    public static void moveChildren(@NonNull Node node, @NonNull Node node2) {
        Node next = node2.getNext();
        while (next != null) {
            Node next2 = next.getNext();
            node.appendChild(next);
            next = next2;
        }
    }

    private ParserUtils() {
    }
}
