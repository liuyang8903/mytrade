package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class aa implements y9 {
    @Override // defpackage.y9
    public void a(hk2 hk2Var) {
        v11.e(hk2Var, "db");
        hk2Var.o("UPDATE WorkSpec SET `last_enqueue_time` = -1 WHERE `last_enqueue_time` = 0");
    }
}
