package defpackage;

import defpackage.nv2;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class px1 implements j91 {
    private final Object a;
    private List b;
    private final ra1 c;

    public px1(final String str, Object obj) {
        k61.e(str, "serialName");
        k61.e(obj, "objectInstance");
        this.a = obj;
        this.b = j20.j();
        this.c = va1.b(ab1.n, new lv0() { // from class: nx1
            @Override // defpackage.lv0
            public final Object invoke() {
                gn2 g;
                g = px1.g(str, this);
                return g;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final gn2 g(String str, final px1 px1Var) {
        return mn2.b(str, nv2.c.a, new gn2[0], new nv0() { // from class: ox1
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 h;
                h = px1.h(px1.this, (a10) obj);
                return h;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 h(px1 px1Var, a10 a10Var) {
        k61.e(a10Var, "$this$buildSerialDescriptor");
        a10Var.h(px1Var.b);
        return b83.a;
    }

    @Override // defpackage.j91, defpackage.tn2
    public gn2 a() {
        return (gn2) this.c.getValue();
    }

    @Override // defpackage.tn2
    public void c(rk0 rk0Var, Object obj) {
        k61.e(rk0Var, "encoder");
        k61.e(obj, "value");
        rk0Var.m(a()).i(a());
    }
}
