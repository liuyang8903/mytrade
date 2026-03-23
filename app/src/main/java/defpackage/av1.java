package defpackage;

import defpackage.oc2;
import defpackage.xu1;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class av1 extends r {
    private final c41 a;
    private List b;
    private final t51 c;

    public av1(c41 c41Var) {
        v11.e(c41Var, "baseClass");
        this.a = c41Var;
        this.b = j10.h();
        this.c = w51.b(b61.n, new jr0() { // from class: yu1
            @Override // defpackage.jr0
            public final Object b() {
                fc2 i;
                i = av1.i(av1.this);
                return i;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fc2 i(final av1 av1Var) {
        return b70.a(lc2.b("kotlinx.serialization.Polymorphic", xu1.a.a, new fc2[0], new lr0() { // from class: zu1
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                qu2 j;
                j = av1.j(av1.this, (h00) obj);
                return j;
            }
        }), av1Var.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qu2 j(av1 av1Var, h00 h00Var) {
        v11.e(h00Var, "$this$buildSerialDescriptor");
        h00.b(h00Var, "type", ph.w(qi2.a).a(), null, false, 12, null);
        h00.b(h00Var, "value", lc2.c("kotlinx.serialization.Polymorphic<" + av1Var.f().b() + '>', oc2.a.a, new fc2[0], null, 8, null), null, false, 12, null);
        h00Var.h(av1Var.b);
        return qu2.a;
    }

    @Override // defpackage.m41, defpackage.sc2
    public fc2 a() {
        return (fc2) this.c.getValue();
    }

    @Override // defpackage.r
    public c41 f() {
        return this.a;
    }

    public String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + f() + ')';
    }
}
