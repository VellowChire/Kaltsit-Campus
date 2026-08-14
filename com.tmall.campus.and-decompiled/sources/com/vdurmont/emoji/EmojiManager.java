package com.vdurmont.emoji;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class EmojiManager {
    public static final List<Emoji> ALL_EMOJIS;
    public static final Map<String, Emoji> EMOJIS_BY_ALIAS = new HashMap();
    public static final Map<String, Set<Emoji>> EMOJIS_BY_TAG = new HashMap();
    public static final EmojiTrie EMOJI_TRIE;

    static {
        try {
            InputStream resourceAsStream = EmojiLoader.class.getResourceAsStream("/emojis.json");
            List<Emoji> listLoadEmojis = EmojiLoader.loadEmojis(resourceAsStream);
            ALL_EMOJIS = listLoadEmojis;
            for (Emoji emoji : listLoadEmojis) {
                for (String str : emoji.getTags()) {
                    Map<String, Set<Emoji>> map = EMOJIS_BY_TAG;
                    if (map.get(str) == null) {
                        map.put(str, new HashSet());
                    }
                    map.get(str).add(emoji);
                }
                Iterator<String> it = emoji.getAliases().iterator();
                while (it.hasNext()) {
                    EMOJIS_BY_ALIAS.put(it.next(), emoji);
                }
            }
            EMOJI_TRIE = new EmojiTrie(listLoadEmojis);
            Collections.sort(ALL_EMOJIS, new Comparator<Emoji>() { // from class: com.vdurmont.emoji.EmojiManager.1
                @Override // java.util.Comparator
                public int compare(Emoji emoji2, Emoji emoji3) {
                    return emoji3.getUnicode().length() - emoji2.getUnicode().length();
                }
            });
            resourceAsStream.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static Emoji getForAlias(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return EMOJIS_BY_ALIAS.get(trimAlias(str));
    }

    public static String trimAlias(String str) {
        int length = str.length();
        int i = str.charAt(0) == ':' ? 1 : 0;
        int i2 = length - 1;
        if (str.charAt(i2) == ':') {
            length = i2;
        }
        return str.substring(i, length);
    }
}
