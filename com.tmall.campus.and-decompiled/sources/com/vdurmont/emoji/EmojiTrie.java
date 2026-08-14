package com.vdurmont.emoji;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class EmojiTrie {
    public final int maxDepth;
    public final Node root = new Node();

    public EmojiTrie(Collection<Emoji> collection) {
        int iMax = 0;
        for (Emoji emoji : collection) {
            Node child = this.root;
            char[] charArray = emoji.getUnicode().toCharArray();
            iMax = Math.max(iMax, charArray.length);
            for (char c : charArray) {
                if (!child.hasChild(c)) {
                    child.addChild(c);
                }
                child = child.getChild(c);
            }
            child.setEmoji(emoji);
        }
        this.maxDepth = iMax;
    }

    public enum Matches {
        EXACTLY,
        POSSIBLY,
        IMPOSSIBLE;

        public boolean exactMatch() {
            return this == EXACTLY;
        }

        public boolean impossibleMatch() {
            return this == IMPOSSIBLE;
        }
    }

    public class Node {
        public Map<Character, Node> children;
        public Emoji emoji;

        public Node() {
            this.children = new HashMap();
        }

        public final void setEmoji(Emoji emoji) {
            this.emoji = emoji;
        }

        public final boolean hasChild(char c) {
            return this.children.containsKey(Character.valueOf(c));
        }

        public final void addChild(char c) {
            this.children.put(Character.valueOf(c), EmojiTrie.this.new Node());
        }

        public final Node getChild(char c) {
            return this.children.get(Character.valueOf(c));
        }
    }
}
