package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class a52 extends cc {
    public a52(n70 n70Var) {
        super(n70Var);
        if (n70Var != null && n70Var.e() != sh0.m) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // defpackage.n70
    public z70 e() {
        return sh0.m;
    }
}
