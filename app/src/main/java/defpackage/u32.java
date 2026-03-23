package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class u32 implements Serializable {
    public static final a n = new a(null);
    private final Pattern m;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int b(int i) {
            return (i & 2) != 0 ? i | 64 : i;
        }

        public final String c(String str) {
            v11.e(str, "literal");
            String quote = Pattern.quote(str);
            v11.d(quote, "quote(...)");
            return quote;
        }

        private a() {
        }
    }

    public u32(Pattern pattern) {
        v11.e(pattern, "nativePattern");
        this.m = pattern;
    }

    public static /* synthetic */ pc1 c(u32 u32Var, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return u32Var.b(charSequence, i);
    }

    public final boolean a(CharSequence charSequence) {
        v11.e(charSequence, "input");
        return this.m.matcher(charSequence).find();
    }

    public final pc1 b(CharSequence charSequence, int i) {
        pc1 e;
        v11.e(charSequence, "input");
        Matcher matcher = this.m.matcher(charSequence);
        v11.d(matcher, "matcher(...)");
        e = v32.e(matcher, i, charSequence);
        return e;
    }

    public final String d() {
        String pattern = this.m.pattern();
        v11.d(pattern, "pattern(...)");
        return pattern;
    }

    public final pc1 e(CharSequence charSequence) {
        pc1 f;
        v11.e(charSequence, "input");
        Matcher matcher = this.m.matcher(charSequence);
        v11.d(matcher, "matcher(...)");
        f = v32.f(matcher, charSequence);
        return f;
    }

    public final boolean f(CharSequence charSequence) {
        v11.e(charSequence, "input");
        return this.m.matcher(charSequence).matches();
    }

    public final List g(CharSequence charSequence, int i) {
        v11.e(charSequence, "input");
        lj2.X(i);
        Matcher matcher = this.m.matcher(charSequence);
        if (i == 1 || !matcher.find()) {
            return j10.d(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(i > 0 ? z22.c(i, 10) : 10);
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
        v11.d(pattern, "toString(...)");
        return pattern;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public u32(java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "pattern"
            defpackage.v11.e(r2, r0)
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            java.lang.String r0 = "compile(...)"
            defpackage.v11.d(r2, r0)
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u32.<init>(java.lang.String):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public u32(java.lang.String r2, defpackage.w32 r3) {
        /*
            r1 = this;
            java.lang.String r0 = "pattern"
            defpackage.v11.e(r2, r0)
            java.lang.String r0 = "option"
            defpackage.v11.e(r3, r0)
            u32$a r0 = defpackage.u32.n
            int r3 = r3.b()
            int r3 = u32.a.a(r0, r3)
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2, r3)
            java.lang.String r3 = "compile(...)"
            defpackage.v11.d(r2, r3)
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u32.<init>(java.lang.String, w32):void");
    }
}
