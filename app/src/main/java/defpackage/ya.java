package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ya extends c92 {
    private final p00 a;
    private final Map b;

    ya(p00 p00Var, Map map) {
        if (p00Var == null) {
            throw new NullPointerException("Null clock");
        }
        this.a = p00Var;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.b = map;
    }

    @Override // defpackage.c92
    p00 e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c92) {
            c92 c92Var = (c92) obj;
            if (this.a.equals(c92Var.e()) && this.b.equals(c92Var.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.c92
    Map h() {
        return this.b;
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.a + ", values=" + this.b + "}";
    }
}
