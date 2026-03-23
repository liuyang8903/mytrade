package net.metaquotes.channels;

import defpackage.p91;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class a2 {
    private static final Pattern a = Pattern.compile("^([\\-_a-z0-9]){1}([\\-._a-z0-9]){1,30}([\\-_a-z0-9]){1}$");

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public class a {
        public p91 a;
        public boolean b;

        public a() {
        }
    }

    private static p91 a(String str) {
        if (str == null) {
            return p91.ERR_NULL;
        }
        if (str.length() > 32) {
            return p91.ERR_NUM_OR_LETTERS_LIMIT;
        }
        if (str.startsWith("auto_")) {
            return p91.ERR_AUTO_LOGIN;
        }
        if (!a.matcher(str.toLowerCase()).matches()) {
            return p91.ERR_NOT_MATCH_PATTERN;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            if (Character.isLetter(str.charAt(i3))) {
                i2++;
            }
            if (Character.isDigit(str.charAt(i3))) {
                i++;
            }
        }
        return (i > 0 || i2 > 0) ? p91.VALID : p91.ERR_NUM_OR_LETTERS_LIMIT;
    }

    public a b(String str) {
        a aVar = new a();
        p91 a2 = a(str);
        aVar.a = a2;
        if (a2 == p91.VALID) {
            aVar.b = true;
        }
        return aVar;
    }
}
