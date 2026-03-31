package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class db extends tj2 {
    private final i10 a;
    private final Map b;

    db(i10 i10Var, Map map) {
        if (i10Var == null) {
            throw new NullPointerException("Null clock");
        }
        this.a = i10Var;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.b = map;
    }

    @Override // defpackage.tj2
    i10 e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof tj2) {
            tj2 tj2Var = (tj2) obj;
            if (this.a.equals(tj2Var.e()) && this.b.equals(tj2Var.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.tj2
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
