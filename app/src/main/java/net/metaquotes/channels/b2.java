package net.metaquotes.channels;

import defpackage.re1;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class b2 {
    private static final Pattern a = Pattern.compile("^([\\-_a-z0-9]){1}([\\-._a-z0-9]){1,30}([\\-_a-z0-9]){1}$");

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public class a {
        public re1 a;
        public boolean b;

        public a() {
        }
    }

    private static re1 a(String str) {
        if (str == null) {
            return re1.ERR_NULL;
        }
        if (str.length() > 32) {
            return re1.ERR_NUM_OR_LETTERS_LIMIT;
        }
        if (str.startsWith("auto_")) {
            return re1.ERR_AUTO_LOGIN;
        }
        if (!a.matcher(str.toLowerCase()).matches()) {
            return re1.ERR_NOT_MATCH_PATTERN;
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
        return (i > 0 || i2 > 0) ? re1.VALID : re1.ERR_NUM_OR_LETTERS_LIMIT;
    }

    public a b(String str) {
        a aVar = new a();
        re1 a2 = a(str);
        aVar.a = a2;
        if (a2 == re1.VALID) {
            aVar.b = true;
        }
        return aVar;
    }
}
