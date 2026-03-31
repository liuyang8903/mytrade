package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class md2 implements Serializable {
    public static final a n = new a(null);
    private final Pattern m;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int b(int i) {
            return (i & 2) != 0 ? i | 64 : i;
        }

        public final String c(String str) {
            k61.e(str, "literal");
            String quote = Pattern.quote(str);
            k61.d(quote, "quote(...)");
            return quote;
        }

        private a() {
        }
    }

    public md2(Pattern pattern) {
        k61.e(pattern, "nativePattern");
        this.m = pattern;
    }

    public static /* synthetic */ wh1 c(md2 md2Var, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return md2Var.b(charSequence, i);
    }

    public final boolean a(CharSequence charSequence) {
        k61.e(charSequence, "input");
        return this.m.matcher(charSequence).find();
    }

    public final wh1 b(CharSequence charSequence, int i) {
        wh1 e;
        k61.e(charSequence, "input");
        Matcher matcher = this.m.matcher(charSequence);
        k61.d(matcher, "matcher(...)");
        e = nd2.e(matcher, i, charSequence);
        return e;
    }

    public final String d() {
        String pattern = this.m.pattern();
        k61.d(pattern, "pattern(...)");
        return pattern;
    }

    public final wh1 e(CharSequence charSequence) {
        wh1 f;
        k61.e(charSequence, "input");
        Matcher matcher = this.m.matcher(charSequence);
        k61.d(matcher, "matcher(...)");
        f = nd2.f(matcher, charSequence);
        return f;
    }

    public final boolean f(CharSequence charSequence) {
        k61.e(charSequence, "input");
        return this.m.matcher(charSequence).matches();
    }

    public final List g(CharSequence charSequence, int i) {
        k61.e(charSequence, "input");
        jv2.j0(i);
        Matcher matcher = this.m.matcher(charSequence);
        if (i == 1 || !matcher.find()) {
            return j20.d(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(i > 0 ? jc2.c(i, 10) : 10);
        int i2 = i - 1;
        int i3 = 0;
        do {
            arrayList.add(charSequence.subSequence(i3, matcher.start()).toString());
            i3 = matcher.end();
            if (i2 >= 0 && arrayList.size() == i2) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(i3, charSequence.length()).toString());
        return arrayList;
    }

    public String toString() {
        String pattern = this.m.toString();
        k61.d(pattern, "toString(...)");
        return pattern;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public md2(java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "pattern"
            defpackage.k61.e(r2, r0)
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            java.lang.String r0 = "compile(...)"
            defpackage.k61.d(r2, r0)
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.md2.<init>(java.lang.String):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public md2(java.lang.String r2, defpackage.od2 r3) {
        /*
            r1 = this;
            java.lang.String r0 = "pattern"
            defpackage.k61.e(r2, r0)
            java.lang.String r0 = "option"
            defpackage.k61.e(r3, r0)
            md2$a r0 = defpackage.md2.n
            int r3 = r3.e()
            int r3 = md2.a.a(r0, r3)
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2, r3)
            java.lang.String r3 = "compile(...)"
            defpackage.k61.d(r2, r3)
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.md2.<init>(java.lang.String, od2):void");
    }
}
