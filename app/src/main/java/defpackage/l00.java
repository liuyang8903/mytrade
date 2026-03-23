package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class l00 {
    private static final l00 e = new a().b();
    private final tp2 a;
    private final List b;
    private final it0 c;
    private final String d;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        private tp2 a = null;
        private List b = new ArrayList();
        private it0 c = null;
        private String d = "";

        a() {
        }

        public a a(c91 c91Var) {
            this.b.add(c91Var);
            return this;
        }

        public l00 b() {
            return new l00(this.a, Collections.unmodifiableList(this.b), this.c, this.d);
        }

        public a c(String str) {
            this.d = str;
            return this;
        }

        public a d(it0 it0Var) {
            this.c = it0Var;
            return this;
        }

        public a e(tp2 tp2Var) {
            this.a = tp2Var;
            return this;
        }
    }

    l00(tp2 tp2Var, List list, it0 it0Var, String str) {
        this.a = tp2Var;
        this.b = list;
        this.c = it0Var;
        this.d = str;
    }

    public static a e() {
        return new a();
    }

    public String a() {
        return this.d;
    }

    public it0 b() {
        return this.c;
    }

    public List c() {
        return this.b;
    }

    public tp2 d() {
        return this.a;
    }

    public byte[] f() {
        return ey1.a(this);
    }
}
