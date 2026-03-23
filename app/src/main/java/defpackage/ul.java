package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ul {
    private final wd2 a;

    public ul(wd2 wd2Var) {
        this.a = wd2Var;
    }

    public int a() {
        return this.a.getInt("Chat.AccessOverride", 0);
    }

    public void b(int i) {
        this.a.putInt("Chat.AccessOverride", i);
    }
}
