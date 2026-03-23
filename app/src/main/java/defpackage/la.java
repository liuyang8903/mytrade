package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class la extends gj0 {
    private final Integer a;
    private final Object b;
    private final ax1 c;
    private final qx1 d;

    la(Integer num, Object obj, ax1 ax1Var, qx1 qx1Var) {
        this.a = num;
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.b = obj;
        if (ax1Var == null) {
            throw new NullPointerException("Null priority");
        }
        this.c = ax1Var;
        this.d = qx1Var;
    }

    @Override // defpackage.gj0
    public Integer a() {
        return this.a;
    }

    @Override // defpackage.gj0
    public Object b() {
        return this.b;
    }

    @Override // defpackage.gj0
    public ax1 c() {
        return this.c;
    }

    @Override // defpackage.gj0
    public qx1 d() {
        return this.d;
    }

    public boolean equals(Object obj) {
        qx1 qx1Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof gj0) {
            gj0 gj0Var = (gj0) obj;
            Integer num = this.a;
            if (num != null ? num.equals(gj0Var.a()) : gj0Var.a() == null) {
                if (this.b.equals(gj0Var.b()) && this.c.equals(gj0Var.c()) && ((qx1Var = this.d) != null ? qx1Var.equals(gj0Var.d()) : gj0Var.d() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.a;
        int hashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        qx1 qx1Var = this.d;
        return hashCode ^ (qx1Var != null ? qx1Var.hashCode() : 0);
    }

    public String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + "}";
    }
}
