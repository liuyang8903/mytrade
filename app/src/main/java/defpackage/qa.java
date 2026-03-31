package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class qa extends tl0 {
    private final Integer a;
    private final Object b;
    private final e62 c;
    private final u62 d;

    qa(Integer num, Object obj, e62 e62Var, u62 u62Var) {
        this.a = num;
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.b = obj;
        if (e62Var == null) {
            throw new NullPointerException("Null priority");
        }
        this.c = e62Var;
        this.d = u62Var;
    }

    @Override // defpackage.tl0
    public Integer a() {
        return this.a;
    }

    @Override // defpackage.tl0
    public Object b() {
        return this.b;
    }

    @Override // defpackage.tl0
    public e62 c() {
        return this.c;
    }

    @Override // defpackage.tl0
    public u62 d() {
        return this.d;
    }

    public boolean equals(Object obj) {
        u62 u62Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof tl0) {
            tl0 tl0Var = (tl0) obj;
            Integer num = this.a;
            if (num != null ? num.equals(tl0Var.a()) : tl0Var.a() == null) {
                if (this.b.equals(tl0Var.b()) && this.c.equals(tl0Var.c()) && ((u62Var = this.d) != null ? u62Var.equals(tl0Var.d()) : tl0Var.d() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.a;
        int hashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        u62 u62Var = this.d;
        return hashCode ^ (u62Var != null ? u62Var.hashCode() : 0);
    }

    public String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + "}";
    }
}
