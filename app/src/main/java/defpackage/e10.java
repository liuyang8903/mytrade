package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class e10 {
    private static final e10 e = new a().b();
    private final d23 a;
    private final List b;
    private final mx0 c;
    private final String d;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        private d23 a = null;
        private List b = new ArrayList();
        private mx0 c = null;
        private String d = "";

        a() {
        }

        public a a(ee1 ee1Var) {
            this.b.add(ee1Var);
            return this;
        }

        public e10 b() {
            return new e10(this.a, Collections.unmodifiableList(this.b), this.c, this.d);
        }

        public a c(String str) {
            this.d = str;
            return this;
        }

        public a d(mx0 mx0Var) {
            this.c = mx0Var;
            return this;
        }

        public a e(d23 d23Var) {
            this.a = d23Var;
            return this;
        }
    }

    e10(d23 d23Var, List list, mx0 mx0Var, String str) {
        this.a = d23Var;
        this.b = list;
        this.c = mx0Var;
        this.d = str;
    }

    public static a e() {
        return new a();
    }

    public String a() {
        return this.d;
    }

    public mx0 b() {
        return this.c;
    }

    public List c() {
        return this.b;
    }

    public d23 d() {
        return this.a;
    }

    public byte[] f() {
        return m72.a(this);
    }
}
