package defpackage;

import defpackage.z80;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class fi1 extends z80 {
    public fi1() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // defpackage.z80
    public Object a(z80.c cVar) {
        v11.e(cVar, "key");
        return b().get(cVar);
    }

    public final void c(z80.c cVar, Object obj) {
        v11.e(cVar, "key");
        b().put(cVar, obj);
    }

    public fi1(Map map) {
        v11.e(map, "initialExtras");
        b().putAll(map);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public fi1(z80 z80Var) {
        this(z80Var.b());
        v11.e(z80Var, "initialExtras");
    }

    public /* synthetic */ fi1(z80 z80Var, int i, sa0 sa0Var) {
        this((i & 1) != 0 ? z80.b.c : z80Var);
    }
}
