package defpackage;

import defpackage.f32;
import defpackage.pn2;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class i32 extends t {
    private final w81 a;
    private List b;
    private final ra1 c;

    public i32(w81 w81Var) {
        k61.e(w81Var, "baseClass");
        this.a = w81Var;
        this.b = j20.j();
        this.c = va1.b(ab1.n, new lv0() { // from class: g32
            @Override // defpackage.lv0
            public final Object invoke() {
                gn2 i;
                i = i32.i(i32.this);
                return i;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final gn2 i(final i32 i32Var) {
        return h80.a(mn2.b("kotlinx.serialization.Polymorphic", f32.a.a, new gn2[0], new nv0() { // from class: h32
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 j;
                j = i32.j(i32.this, (a10) obj);
                return j;
            }
        }), i32Var.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 j(i32 i32Var, a10 a10Var) {
        k61.e(a10Var, "$this$buildSerialDescriptor");
        a10.b(a10Var, "type", di.w(nu2.a).a(), null, false, 12, null);
        a10.b(a10Var, "value", mn2.c("kotlinx.serialization.Polymorphic<" + i32Var.f().b() + '>', pn2.a.a, new gn2[0], null, 8, null), null, false, 12, null);
        a10Var.h(i32Var.b);
        return b83.a;
    }

    @Override // defpackage.j91, defpackage.tn2
    public gn2 a() {
        return (gn2) this.c.getValue();
    }

    @Override // defpackage.t
    public w81 f() {
        return this.a;
    }

    public String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + f() + ')';
    }
}
